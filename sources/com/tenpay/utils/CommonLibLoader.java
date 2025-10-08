package com.tenpay.utils;

import com.tencent.cso.CsoLoader;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes8.dex */
public class CommonLibLoader {
    private static boolean extractAndLoadLibFile(String str, String str2, String str3) throws IOException {
        String str4 = str + "/" + str2;
        File file = new File(str3, str2);
        try {
            if (file.exists()) {
                if (md5sum(CommonLibLoader.class.getResourceAsStream(str4)).equals(md5sum(new FileInputStream(file)))) {
                    return loadNativeLib(str3, str2);
                }
                if (!file.delete()) {
                    throw new IOException("failed to remove existing native library file: " + file.getAbsolutePath());
                }
            }
            InputStream resourceAsStream = CommonLibLoader.class.getResourceAsStream(str4);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i16 = resourceAsStream.read(bArr);
                if (i16 == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i16);
            }
            fileOutputStream.close();
            resourceAsStream.close();
            if (!System.getProperty("os.name").contains("Windows")) {
                try {
                    Runtime.getRuntime().exec(new String[]{"chmod", "755", file.getAbsolutePath()}).waitFor();
                } catch (Throwable unused) {
                }
            }
            return loadNativeLib(str3, str2);
        } catch (IOException e16) {
            System.err.println(e16.getMessage());
            return false;
        }
    }

    private static boolean extractResourceFiles(String str, String str2, String str3) {
        return extractAndLoadLibFile(str, new String[]{str2}[0], str3) & true;
    }

    private static String getNativeLibPath() {
        String lowerCase = System.getProperty("os.name").toLowerCase();
        if (lowerCase.contains("win")) {
            return "/win64";
        }
        if (lowerCase.contains("nux")) {
            return "/linux";
        }
        if (lowerCase.contains(TPDownloadProxyEnum.USER_MAC)) {
            return "/mac";
        }
        return null;
    }

    public static boolean load(String str) throws Exception {
        String strMapLibraryName = System.mapLibraryName(str);
        if (strMapLibraryName != null && strMapLibraryName.endsWith("dll")) {
            strMapLibraryName = ShareConstants.SO_PATH.concat(strMapLibraryName);
        }
        String nativeLibPath = "/" + Platform.getNativeLibraryResourcePrefix();
        System.out.println("jar lib path=" + nativeLibPath);
        if (CommonLibLoader.class.getResource(nativeLibPath + "/" + strMapLibraryName) == null) {
            nativeLibPath = getNativeLibPath();
            if (CommonLibLoader.class.getResource(nativeLibPath + "/" + strMapLibraryName) == null) {
                throw new Exception("Error loading native library: " + nativeLibPath + "/" + strMapLibraryName);
            }
        }
        return extractResourceFiles(nativeLibPath, strMapLibraryName, new File(System.getProperty("java.io.tmpdir")).getAbsolutePath());
    }

    private static synchronized boolean loadNativeLib(String str, String str2) {
        if (!new File(str, str2).exists()) {
            return false;
        }
        try {
            CsoLoader.g(new File(str, str2).getAbsolutePath());
            return true;
        } catch (UnsatisfiedLinkError e16) {
            System.err.println(e16);
            return false;
        }
    }

    public static String md5sum(InputStream inputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                while (new DigestInputStream(bufferedInputStream, messageDigest).read() >= 0) {
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(messageDigest.digest());
                return byteArrayOutputStream.toString();
            } catch (NoSuchAlgorithmException e16) {
                throw new IllegalStateException("MD5 algorithm is not available: " + e16);
            }
        } finally {
            bufferedInputStream.close();
        }
    }
}
