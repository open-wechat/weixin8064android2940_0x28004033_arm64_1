package com.eclipsesource.mmv8;

import com.tencent.cso.CsoLoader;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import ie0.a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
class LibraryLoader {
    static final String DELIMITER = System.getProperty("line.separator");
    static final String SEPARATOR = System.getProperty("file.separator");
    static final String SWT_LIB_DIR = ".j2v8";
    private byte _hellAccFlag_;

    public static void chmod(String str, String str2) {
        if (isWindows()) {
            return;
        }
        try {
            Runtime.getRuntime().exec(new String[]{"chmod", str, str2}).waitFor();
        } catch (Throwable unused) {
        }
    }

    private static String computeLibraryFullName() {
        return ShareConstants.SO_PATH + computeLibraryShortName() + "." + getOSFileExtension();
    }

    private static String computeLibraryShortName() {
        return "j2v8_" + getOS() + "_" + getArchSuffix();
    }

    public static boolean extract(String str, String str2, StringBuffer stringBuffer) throws IOException {
        InputStream resourceAsStream;
        boolean z16;
        File file = new File(str);
        FileOutputStream fileOutputStream = null;
        try {
            if (file.exists()) {
                file.delete();
            }
            resourceAsStream = LibraryLoader.class.getResourceAsStream("/" + str2);
            if (resourceAsStream != null) {
                z16 = true;
                try {
                    byte[] bArr = new byte[4096];
                    FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                    while (true) {
                        try {
                            int i16 = resourceAsStream.read(bArr);
                            if (i16 == -1) {
                                break;
                            }
                            fileOutputStream2.write(bArr, 0, i16);
                        } catch (Throwable unused) {
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (resourceAsStream != null) {
                                try {
                                    resourceAsStream.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (z16 && file.exists()) {
                                file.delete();
                            }
                            return false;
                        }
                    }
                    fileOutputStream2.close();
                    resourceAsStream.close();
                    chmod("755", str);
                    if (load(str, stringBuffer)) {
                        return true;
                    }
                } catch (Throwable unused4) {
                }
            }
        } catch (Throwable unused5) {
            resourceAsStream = null;
            z16 = false;
        }
        return false;
    }

    public static String getArchSuffix() {
        String property = System.getProperty("os.arch");
        return property.equals("i686") ? "x86" : property.equals("amd64") ? "x86_64" : (property.equals(Platform.NATIVE_CLIENT) || property.equals("aarch64")) ? "armv7l" : property;
    }

    public static String getOS() {
        if (isWindows()) {
            return "win32";
        }
        if (isMac()) {
            return Platform.MACOSX;
        }
        if (isLinux() && !isAndroid()) {
            return Platform.LINUX;
        }
        if (isAndroid()) {
            return Platform.ANDROID;
        }
        throw new UnsatisfiedLinkError("Unsupported platform: " + getOsName());
    }

    public static String getOSFileExtension() {
        if (isWindows()) {
            return "dll";
        }
        if (isMac()) {
            return "dylib";
        }
        if (isLinux() || isNativeClient()) {
            return "so";
        }
        throw new UnsatisfiedLinkError("Unsupported platform: " + getOsName());
    }

    public static String getOsName() {
        return System.getProperty("os.name") + System.getProperty("java.specification.vendor");
    }

    public static boolean isAndroid() {
        return getOsName().contains("Android");
    }

    public static boolean isLinux() {
        return getOsName().startsWith("Linux");
    }

    public static boolean isMac() {
        return getOsName().startsWith("Mac");
    }

    public static boolean isNativeClient() {
        return getOsName().startsWith(Platform.NATIVE_CLIENT);
    }

    public static boolean isWindows() {
        return getOsName().startsWith("Windows");
    }

    public static boolean load(String str, StringBuffer stringBuffer) {
        try {
            if (str.indexOf(SEPARATOR) != -1) {
                CsoLoader csoLoader = CsoLoader.f27464a;
                CsoLoader.h(str);
                return true;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/eclipsesource/mmv8/LibraryLoader", "load", "(Ljava/lang/String;Ljava/lang/StringBuffer;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            a.f(obj, "com/eclipsesource/mmv8/LibraryLoader", "load", "(Ljava/lang/String;Ljava/lang/StringBuffer;)Z", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            return true;
        } catch (UnsatisfiedLinkError e16) {
            if (stringBuffer.length() == 0) {
                stringBuffer.append(DELIMITER);
            }
            stringBuffer.append('\t');
            stringBuffer.append(e16.getMessage());
            stringBuffer.append(DELIMITER);
            return false;
        }
    }

    public static void loadLibrary(String str) {
        if (isAndroid()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("mmj2v8");
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/eclipsesource/mmv8/LibraryLoader", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            a.f(obj, "com/eclipsesource/mmv8/LibraryLoader", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        String strComputeLibraryShortName = computeLibraryShortName();
        String strComputeLibraryFullName = computeLibraryFullName();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(System.getProperty("user.dir"));
        String str2 = SEPARATOR;
        sb6.append(str2);
        sb6.append("jni");
        sb6.append(str2);
        sb6.append(computeLibraryFullName());
        String string = sb6.toString();
        if (load(strComputeLibraryFullName, stringBuffer) || load(strComputeLibraryShortName, stringBuffer)) {
            return;
        }
        if (new File(string).exists() && load(string, stringBuffer)) {
            return;
        }
        if (str == null) {
            str = System.getProperty("java.io.tmpdir");
        }
        if (extract(str + str2 + strComputeLibraryFullName, strComputeLibraryFullName, stringBuffer)) {
            return;
        }
        throw new UnsatisfiedLinkError("Could not load J2V8 library. Reasons: " + stringBuffer.toString());
    }
}
