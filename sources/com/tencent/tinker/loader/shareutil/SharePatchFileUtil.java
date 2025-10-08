package com.tencent.tinker.loader.shareutil;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.tencent.tinker.loader.TinkerRuntimeException;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public class SharePatchFileUtil {
    private static final String TAG = "Tinker.PatchFileUtil";
    private static char[] hexDigits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: com.tencent.tinker.loader.shareutil.SharePatchFileUtil$1 */
    public static class AnonymousClass1 implements Runnable {
        final /* synthetic */ File val$file;

        public AnonymousClass1(File file) {
            file = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            SharePatchFileUtil.deleteDir(file);
        }
    }

    /* renamed from: com.tencent.tinker.loader.shareutil.SharePatchFileUtil$2 */
    public static class AnonymousClass2 extends Thread {
        public AnonymousClass2(Runnable runnable, String str) {
            super(runnable, str);
            setPriority(4);
        }
    }

    public static boolean checkIfMd5Valid(String str) {
        return str != null && str.length() == 32;
    }

    public static boolean checkResourceArscMd5(File file, String str) throws IOException {
        ZipFile zipFile;
        ZipEntry entry;
        ZipFile zipFile2 = null;
        InputStream inputStream = null;
        try {
            zipFile = new ZipFile(file);
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            entry = zipFile.getEntry(ShareConstants.RES_ARSC);
        } catch (Throwable th7) {
            th = th7;
            zipFile2 = zipFile;
            try {
                ShareTinkerLog.i(TAG, "checkResourceArscMd5 throwable:" + th.getMessage(), new Object[0]);
                return false;
            } finally {
                closeZip(zipFile2);
            }
        }
        if (entry == null) {
            ShareTinkerLog.i(TAG, "checkResourceArscMd5 resources.arsc not found", new Object[0]);
            closeZip(zipFile);
            return false;
        }
        try {
            inputStream = zipFile.getInputStream(entry);
            String md52 = getMD5(inputStream);
            if (md52 != null) {
                if (md52.equals(str)) {
                    closeZip(zipFile);
                    return true;
                }
            }
            closeZip(zipFile);
            return false;
        } finally {
            closeQuietly(inputStream);
        }
    }

    public static String checkTinkerLastUncaughtCrash(Context context) throws Throwable {
        BufferedReader bufferedReader;
        File patchLastCrashFile = getPatchLastCrashFile(context);
        BufferedReader bufferedReader2 = null;
        if (!isLegalFile(patchLastCrashFile)) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(patchLastCrashFile)));
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            closeQuietly(bufferedReader);
                            return stringBuffer.toString();
                        }
                        stringBuffer.append(line);
                        stringBuffer.append("\n");
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader2 = bufferedReader;
                        closeQuietly(bufferedReader2);
                        throw th;
                    }
                } catch (Exception e16) {
                    e = e16;
                    ShareTinkerLog.e(TAG, "checkTinkerLastUncaughtCrash exception: " + e, new Object[0]);
                    closeQuietly(bufferedReader);
                    return null;
                }
            }
        } catch (Exception e17) {
            e = e17;
            bufferedReader = null;
        } catch (Throwable th7) {
            th = th7;
            closeQuietly(bufferedReader2);
            throw th;
        }
    }

    public static void closeQuietly(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof Closeable) {
                ((Closeable) obj).close();
            } else if (obj instanceof AutoCloseable) {
                ((AutoCloseable) obj).close();
            } else {
                if (!(obj instanceof ZipFile)) {
                    throw new IllegalArgumentException("obj: " + obj + " cannot be closed.");
                }
                ((ZipFile) obj).close();
            }
        } catch (Throwable unused) {
        }
    }

    public static void closeZip(ZipFile zipFile) throws IOException {
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (IOException e16) {
                ShareTinkerLog.w(TAG, "Failed to close resource", e16);
            }
        }
    }

    public static void copyFileUsingStream(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        if (!isLegalFile(file) || file2 == null || file.getAbsolutePath().equals(file2.getAbsolutePath())) {
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2, false);
            } catch (Throwable th6) {
                th = th6;
                fileOutputStream = null;
            }
        } catch (Throwable th7) {
            th = th7;
            fileOutputStream = null;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i16 = fileInputStream.read(bArr);
                if (i16 <= 0) {
                    closeQuietly(fileInputStream);
                    closeQuietly(fileOutputStream);
                    return;
                }
                fileOutputStream.write(bArr, 0, i16);
            }
        } catch (Throwable th8) {
            th = th8;
            fileInputStream2 = fileInputStream;
            closeQuietly(fileInputStream2);
            closeQuietly(fileOutputStream);
            throw th;
        }
    }

    public static final boolean deleteDir(String str) {
        if (str == null) {
            return false;
        }
        return deleteDir(new File(str));
    }

    public static void deleteDirAsync(String str) {
        deleteDirAsync(new File(str));
    }

    public static void ensureFileDirectory(File file) {
        if (file == null) {
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile.exists()) {
            return;
        }
        parentFile.mkdirs();
    }

    public static long getFileOrDirectorySize(File file) {
        long fileOrDirectorySize = 0;
        if (file != null && file.exists()) {
            if (file.isFile()) {
                return file.length();
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    fileOrDirectorySize += file2.isDirectory() ? getFileOrDirectorySize(file2) : file2.length();
                }
            }
        }
        return fileOrDirectorySize;
    }

    public static File getGuardDirectory(String str) {
        return new File(str, ShareConstants.PATCH_GUARD_DIRECTORY_NAME);
    }

    public static final String getMD5(InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        int i16;
        if (inputStream == null) {
            return null;
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            StringBuilder sb6 = new StringBuilder(32);
            byte[] bArr = new byte[4096];
            while (true) {
                int i17 = bufferedInputStream.read(bArr);
                if (i17 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i17);
            }
            for (byte b16 : messageDigest.digest()) {
                sb6.append(Integer.toString((b16 & 255) + 256, 16).substring(1));
            }
            return sb6.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static File getPatchDirectory(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo == null) {
            return null;
        }
        "oppo".equalsIgnoreCase(Build.MANUFACTURER);
        return new File(applicationInfo.dataDir, ShareConstants.PATCH_DIRECTORY_NAME);
    }

    public static File getPatchInfoFile(String str) {
        return new File(str + "/patch_meta.info");
    }

    public static File getPatchInfoLockFile(String str) {
        return new File(str + "/info.lock");
    }

    public static File getPatchLastCrashFile(Context context) {
        File patchTempDirectory = getPatchTempDirectory(context);
        if (patchTempDirectory == null) {
            return null;
        }
        return new File(patchTempDirectory, ShareConstants.PATCH_TEMP_LAST_CRASH_NAME);
    }

    public static File getPatchTempDirectory(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo == null) {
            return null;
        }
        return new File(applicationInfo.dataDir, ShareConstants.PATCH_TEMP_DIRECTORY_NAME);
    }

    public static String getPatchVersionDirectory(String str) {
        if (str == null || str.length() != 32) {
            return null;
        }
        return ShareConstants.PATCH_BASE_NAME + str.substring(0, 8);
    }

    public static String getPatchVersionFile(String str) {
        if (str == null || str.length() != 32) {
            return null;
        }
        return getPatchVersionDirectory(str) + ".apk";
    }

    public static final boolean isLegalFile(File file) {
        return file != null && file.exists() && file.canRead() && file.isFile() && file.length() > 0;
    }

    public static boolean isRawDexFile(String str) {
        if (str == null) {
            return false;
        }
        return str.endsWith(ShareConstants.DEX_SUFFIX);
    }

    public static String loadDigestes(JarFile jarFile, JarEntry jarEntry) throws Throwable {
        StringBuilder sb6 = new StringBuilder();
        BufferedInputStream bufferedInputStream = null;
        try {
            InputStream inputStream = jarFile.getInputStream(jarEntry);
            byte[] bArr = new byte[4096];
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
            while (true) {
                try {
                    int i16 = bufferedInputStream2.read(bArr);
                    if (i16 <= 0) {
                        closeQuietly(bufferedInputStream2);
                        return sb6.toString();
                    }
                    sb6.append(new String(bArr, 0, i16));
                } catch (Throwable th6) {
                    th = th6;
                    bufferedInputStream = bufferedInputStream2;
                    closeQuietly(bufferedInputStream);
                    throw th;
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public static String optimizedPathFor(File file, File file2) {
        if (!ShareTinkerInternals.isAfterAndroidO()) {
            String name = file.getName();
            if (!name.endsWith(ShareConstants.DEX_SUFFIX)) {
                int iLastIndexOf = name.lastIndexOf(".");
                if (iLastIndexOf < 0) {
                    name = name.concat(ShareConstants.DEX_SUFFIX);
                } else {
                    StringBuilder sb6 = new StringBuilder(iLastIndexOf + 4);
                    sb6.append((CharSequence) name, 0, iLastIndexOf);
                    sb6.append(ShareConstants.DEX_SUFFIX);
                    name = sb6.toString();
                }
            }
            return new File(file2, name).getPath();
        }
        try {
            String currentInstructionSet = ShareTinkerInternals.getCurrentInstructionSet();
            File parentFile = file.getParentFile();
            String name2 = file.getName();
            int iLastIndexOf2 = name2.lastIndexOf(46);
            if (iLastIndexOf2 > 0) {
                name2 = name2.substring(0, iLastIndexOf2);
            }
            return parentFile.getAbsolutePath() + "/oat/" + currentInstructionSet + "/" + name2 + ShareConstants.ODEX_SUFFIX;
        } catch (Exception e16) {
            throw new TinkerRuntimeException("getCurrentInstructionSet fail:", e16);
        }
    }

    public static final boolean safeDeleteFile(File file) {
        boolean zDelete = true;
        if (file == null) {
            return true;
        }
        if (file.exists()) {
            ShareTinkerLog.i(TAG, "safeDeleteFile, try to delete path: " + file.getPath(), new Object[0]);
            zDelete = file.delete();
            if (!zDelete) {
                ShareTinkerLog.e(TAG, "Failed to delete file, try to delete when exit. path: " + file.getPath(), new Object[0]);
                file.deleteOnExit();
            }
        }
        return zDelete;
    }

    public static final boolean shouldAcceptEvenIfIllegal(File file) {
        String str = Build.MANUFACTURER;
        return (("vivo".equalsIgnoreCase(str) || "oppo".equalsIgnoreCase(str) || "meizu".equalsIgnoreCase(str)) || (ShareTinkerInternals.isNewerOrEqualThanVersion(29, true) || ShareTinkerInternals.isArkHotRuning())) && (!file.exists() || (file.length() > 0L ? 1 : (file.length() == 0L ? 0 : -1)) == 0);
    }

    public static boolean verifyDexFileMd5(File file, String str) {
        return verifyDexFileMd5(file, ShareConstants.DEX_IN_JAR, str);
    }

    public static boolean verifyFileMd5(File file, String str) {
        String md52;
        if (str == null || (md52 = getMD5(file)) == null) {
            return false;
        }
        return str.equals(md52);
    }

    public static final boolean deleteDir(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isFile()) {
            safeDeleteFile(file);
            return true;
        }
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return true;
        }
        for (File file2 : fileArrListFiles) {
            deleteDir(file2);
        }
        safeDeleteFile(file);
        return true;
    }

    public static void deleteDirAsync(File file) {
        new Thread(new Runnable() { // from class: com.tencent.tinker.loader.shareutil.SharePatchFileUtil.1
            final /* synthetic */ File val$file;

            public AnonymousClass1(File file2) {
                file = file2;
            }

            @Override // java.lang.Runnable
            public void run() {
                SharePatchFileUtil.deleteDir(file);
            }
        }, "tinker-clean") { // from class: com.tencent.tinker.loader.shareutil.SharePatchFileUtil.2
            public AnonymousClass2(Runnable runnable, String str) {
                super(runnable, str);
                setPriority(4);
            }
        }.start();
    }

    public static boolean verifyDexFileMd5(File file, String str, String str2) throws Throwable {
        ZipFile zipFile;
        String md52;
        if (file == null || str2 == null || str == null) {
            return false;
        }
        if (isRawDexFile(file.getName())) {
            md52 = getMD5(file);
        } else {
            ZipFile zipFile2 = null;
            InputStream inputStream = null;
            try {
                zipFile = new ZipFile(file);
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                ZipEntry entry = zipFile.getEntry(str);
                if (entry == null) {
                    ShareTinkerLog.e(TAG, "There's no entry named: classes.dex in " + file.getAbsolutePath(), new Object[0]);
                    closeZip(zipFile);
                    return false;
                }
                try {
                    inputStream = zipFile.getInputStream(entry);
                    String md53 = getMD5(inputStream);
                    closeQuietly(inputStream);
                    md52 = md53;
                } catch (Throwable th7) {
                    try {
                        ShareTinkerLog.e(TAG, "exception occurred when get md5: " + file.getAbsolutePath(), th7);
                        md52 = "";
                    } finally {
                        closeQuietly(inputStream);
                    }
                }
                closeZip(zipFile);
            } catch (Throwable th8) {
                th = th8;
                zipFile2 = zipFile;
                try {
                    ShareTinkerLog.e(TAG, "Bad dex jar file: " + file.getAbsolutePath(), th);
                    return false;
                } finally {
                    closeZip(zipFile2);
                }
            }
        }
        return str2.equals(md52);
    }

    public static String getMD5(byte[] bArr) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr = new char[bArrDigest.length * 2];
            int i16 = 0;
            for (byte b16 : bArrDigest) {
                int i17 = i16 + 1;
                char[] cArr2 = hexDigits;
                cArr[i16] = cArr2[(b16 >>> 4) & 15];
                i16 = i17 + 1;
                cArr[i17] = cArr2[b16 & 15];
            }
            return new String(cArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getMD5(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Exception e16) {
            e = e16;
            fileInputStream = null;
        } catch (Throwable th6) {
            th = th6;
            closeQuietly(fileInputStream2);
            throw th;
        }
        try {
            try {
                String md52 = getMD5(fileInputStream);
                closeQuietly(fileInputStream);
                return md52;
            } catch (Throwable th7) {
                th = th7;
                fileInputStream2 = fileInputStream;
                closeQuietly(fileInputStream2);
                throw th;
            }
        } catch (Exception e17) {
            e = e17;
            ShareTinkerLog.e(TAG, e.getMessage(), new Object[0]);
            closeQuietly(fileInputStream);
            return null;
        }
    }
}
