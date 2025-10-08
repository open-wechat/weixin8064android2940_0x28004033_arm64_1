package com.tencent.mm.mm7zip;

import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.tencent.cso.CsoLoader;
import com.tencent.mm.mm7zip.impl.OutArchiveImpl;
import ie0.a;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.AccessController;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.Random;

/* loaded from: classes11.dex */
public class SevenZip {
    private static final String PROPERTY_BUILD_REF = "build.ref";
    private static final String PROPERTY_SEVENZIPJBINDING_LIB_HASH = "lib.%s.hash";
    private static final String PROPERTY_SEVENZIPJBINDING_LIB_NAME = "lib.%s.name";
    private static final String SEVENZIPJBINDING_LIB_PROPERTIES = "build.ref=000000000000\n\nlib.1.name=lib7-Zip-JBinding.so\nlib.1.hash=0000000000000000000000000000000000000000\n";
    private static final String SEVENZIPJBINDING_LIB_PROPERTIES_FILENAME = "sevenzipjbinding-lib.properties";
    public static final String SEVENZIPJBINDING_MANIFEST_MF = "Manifest-Version: 1.0\nImplementation-Vendor: sevenzipjbind.sf.net\nImplementation-Title: 7-Zip-JBinding native lib (Linux-arm)\nImplementation-Version: 16.02-2.02\nBuilt-By: Boris Brodski\nCMake: 3.3.2\nCreated-By: 1.6.0_33-b03 (Sun Microsystems Inc.)\nBuilt-Date: 2020-01-20 21:44:51Z\n";
    private static final String SEVENZIPJBINDING_PLATFORMS_PROPRETIES_FILENAME = "/sevenzipjbinding-platforms.properties";
    private static final String SEVENZIPJBINDING_PLATFORM_PROPERTIES = "platform.1=Linux-arm";
    private static final String SEVENZIPJBINDING_VERSION = "16.02-2.02";
    private static final String SYSTEM_PROPERTY_SEVEN_ZIP_NO_DO_PRIVILEGED_INITIALIZATION = "sevenzip.no_doprivileged_initialization";
    private static final String SYSTEM_PROPERTY_TMP = "java.io.tmpdir";
    private static boolean autoInitializationWillOccur = true;
    private static List<String> availablePlatforms;
    private static boolean initializationSuccessful;
    private static SevenZipNativeInitializationException lastInitializationException;
    private static File[] temporaryArtifacts;
    private static String usedPlatform;
    private byte _hellAccFlag_;

    /* renamed from: com.tencent.mm.mm7zip.SevenZip$1 */
    public class AnonymousClass1 implements PrivilegedAction<Void> {
        final /* synthetic */ String[] val$errorMessage;
        final /* synthetic */ Throwable[] val$throwable;

        public AnonymousClass1(String[] strArr, Throwable[] thArr) {
            strArr = strArr;
            thArr = thArr;
        }

        @Override // java.security.PrivilegedAction
        public Void run() {
            try {
                strArr[0] = SevenZip.nativeInitSevenZipLibrary();
                return null;
            } catch (Throwable th6) {
                thArr[0] = th6;
                return null;
            }
        }
    }

    public static final class ArchiveOpenCryptoCallback implements IArchiveOpenCallback, ICryptoGetTextPassword {
        private final String passwordForOpen;

        public ArchiveOpenCryptoCallback(String str) {
            this.passwordForOpen = str;
        }

        @Override // com.tencent.mm.mm7zip.ICryptoGetTextPassword
        public String cryptoGetTextPassword() {
            return this.passwordForOpen;
        }

        @Override // com.tencent.mm.mm7zip.IArchiveOpenCallback
        public void setCompleted(Long l16, Long l17) {
        }

        @Override // com.tencent.mm.mm7zip.IArchiveOpenCallback
        public void setTotal(Long l16, Long l17) {
        }
    }

    public static class DummyOpenArchiveCallback implements IArchiveOpenCallback, ICryptoGetTextPassword {
        private DummyOpenArchiveCallback() {
        }

        public /* synthetic */ DummyOpenArchiveCallback(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.tencent.mm.mm7zip.ICryptoGetTextPassword
        public String cryptoGetTextPassword() throws SevenZipException {
            throw new SevenZipException("No password was provided for opening protected archive.");
        }

        @Override // com.tencent.mm.mm7zip.IArchiveOpenCallback
        public void setCompleted(Long l16, Long l17) {
        }

        @Override // com.tencent.mm.mm7zip.IArchiveOpenCallback
        public void setTotal(Long l16, Long l17) {
        }
    }

    public static class Version {
        public int build;
        public String copyright;
        public String date;
        public int major;
        public int minor;
        public String version;
    }

    private SevenZip() {
    }

    private static void applyTemporaryArtifacts(File file, List<File> list) {
        File[] fileArr = new File[list.size() + 1];
        temporaryArtifacts = fileArr;
        list.toArray(fileArr);
        temporaryArtifacts[r2.length - 1] = file;
    }

    private static String byteArrayToHex(byte[] bArr) {
        StringBuilder sb6 = new StringBuilder();
        for (byte b16 : bArr) {
            sb6.append(Integer.toHexString(b16 & 255));
        }
        return sb6.toString();
    }

    private static IInArchive callNativeOpenArchive(ArchiveFormat archiveFormat, IInStream iInStream, IArchiveOpenCallback iArchiveOpenCallback) {
        if (iInStream != null) {
            return nativeOpenArchive(archiveFormat, iInStream, iArchiveOpenCallback);
        }
        throw new NullPointerException("SevenZip.callNativeOpenArchive(...): inStream parameter is null");
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0045: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:68:0x0045 */
    /* JADX WARN: Removed duplicated region for block: B:84:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void copyLibraryToFS(java.io.File r6, java.io.InputStream r7) throws java.lang.Throwable {
        /*
            r0 = 0
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L20
            r0 = 65536(0x10000, float:9.1835E-41)
            byte[] r0 = new byte[r0]     // Catch: java.lang.Exception -> L1c java.lang.Throwable -> L44
        La:
            int r2 = r7.read(r0)     // Catch: java.lang.Exception -> L1c java.lang.Throwable -> L44
            if (r2 <= 0) goto L15
            r3 = 0
            r1.write(r0, r3, r2)     // Catch: java.lang.Exception -> L1c java.lang.Throwable -> L44
            goto La
        L15:
            r7.close()     // Catch: java.io.IOException -> L18
        L18:
            r1.close()     // Catch: java.io.IOException -> L1b
        L1b:
            return
        L1c:
            r0 = move-exception
            goto L24
        L1e:
            r6 = move-exception
            goto L46
        L20:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L24:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L44
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L44
            r3.<init>()     // Catch: java.lang.Throwable -> L44
            java.lang.String r4 = "Error initializing SevenZipJBinding native library: can't copy native library out of a resource file to the temporary location: '"
            r3.append(r4)     // Catch: java.lang.Throwable -> L44
            java.lang.String r6 = r6.getAbsolutePath()     // Catch: java.lang.Throwable -> L44
            r3.append(r6)     // Catch: java.lang.Throwable -> L44
            java.lang.String r6 = "'"
            r3.append(r6)     // Catch: java.lang.Throwable -> L44
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L44
            r2.<init>(r6, r0)     // Catch: java.lang.Throwable -> L44
            throw r2     // Catch: java.lang.Throwable -> L44
        L44:
            r6 = move-exception
            r0 = r1
        L46:
            r7.close()     // Catch: java.io.IOException -> L49
        L49:
            if (r0 == 0) goto L4e
            r0.close()     // Catch: java.io.IOException -> L4e
        L4e:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mm7zip.SevenZip.copyLibraryToFS(java.io.File, java.io.InputStream):void");
    }

    private static void determineAndSetUsedPlatform(String str) {
        if (str == null) {
            usedPlatform = getPlatformBestMatch();
        } else {
            usedPlatform = str;
        }
    }

    private static void ensureLibraryIsInitialized() {
        if (autoInitializationWillOccur) {
            autoInitializationWillOccur = false;
            try {
                initSevenZipFromPlatformJAR();
            } catch (SevenZipNativeInitializationException e16) {
                lastInitializationException = e16;
                throw new RuntimeException("SevenZipJBinding couldn't be initialized automaticly using initialization from platform depended JAR and the default temporary directory. Please, make sure the correct 'sevenzipjbinding-<Platform>.jar' file is on the class path or consider initializing SevenZipJBinding manualy using one of the offered initialization methods: 'com.tencent.mm.mm7zip.SevenZip.init*()'", e16);
            }
        }
        if (!initializationSuccessful) {
            throw new RuntimeException("SevenZipJBinding wasn't initialized successfully last time.", lastInitializationException);
        }
    }

    public static synchronized Throwable getLastInitializationException() {
        return lastInitializationException;
    }

    private static String getOrGenerateBuildRef(Properties properties) {
        String property = properties.getProperty(PROPERTY_BUILD_REF);
        return property == null ? Integer.toString(new Random().nextInt(10000000)) : property;
    }

    public static String getPlatformBestMatch() throws SevenZipNativeInitializationException {
        List<String> platformList = getPlatformList();
        if (platformList.size() == 1) {
            return platformList.get(0);
        }
        String property = System.getProperty("os.arch");
        String str = System.getProperty("os.name").split(" ")[0];
        if (platformList.contains(str + "-" + property)) {
            return str + "-" + property;
        }
        StringBuilder sb6 = new StringBuilder("Can't find suited platform for os.arch=");
        sb6.append(property);
        sb6.append(", os.name=");
        sb6.append(str);
        sb6.append("... Available list of platforms: ");
        Iterator<String> it = platformList.iterator();
        while (it.hasNext()) {
            sb6.append(it.next());
            sb6.append(", ");
        }
        sb6.setLength(sb6.length() - 2);
        throwInitException(sb6.toString());
        return null;
    }

    public static synchronized List<String> getPlatformList() {
        List<String> list = availablePlatforms;
        if (list != null) {
            return list;
        }
        InputStream byteArrayInputStream = System.getProperty("java.vendor", Platform.UNKNOWN).equals("The Android Project") ? new ByteArrayInputStream(SEVENZIPJBINDING_PLATFORM_PROPERTIES.getBytes()) : SevenZip.class.getResourceAsStream(SEVENZIPJBINDING_PLATFORMS_PROPRETIES_FILENAME);
        if (byteArrayInputStream == null) {
            throw new SevenZipNativeInitializationException("Can not find 7-Zip-JBinding platform property file /sevenzipjbinding-platforms.properties. Make sure the 'sevenzipjbinding-<Platform>.jar' file is on the class path or consider initializing SevenZipJBinding manualy using one of the offered initialization methods: 'com.tencent.mm.mm7zip.SevenZip.init*()'");
        }
        Properties properties = new Properties();
        try {
            properties.load(byteArrayInputStream);
        } catch (IOException e16) {
            throwInitException(e16, "Error loading existing property file /sevenzipjbinding-platforms.properties");
        }
        ArrayList arrayList = new ArrayList();
        int i16 = 1;
        while (true) {
            String property = properties.getProperty("platform." + i16);
            if (property == null) {
                availablePlatforms = arrayList;
                return arrayList;
            }
            arrayList.add(property);
            i16++;
        }
    }

    public static String getSevenZipJBindingVersion() {
        return SEVENZIPJBINDING_VERSION;
    }

    public static Version getSevenZipVersion() {
        ensureLibraryIsInitialized();
        Version version = new Version();
        version.major = nativeGetVersionMajor();
        version.minor = nativeGetVersionMinor();
        version.build = nativeGetVersionBuild();
        version.version = nativeGetVersionVersion();
        version.date = nativeGetVersionDate();
        version.copyright = nativeGetVersionCopyright();
        return version;
    }

    public static synchronized File[] getTemporaryArtifacts() {
        return temporaryArtifacts;
    }

    public static synchronized String getUsedPlatform() {
        return usedPlatform;
    }

    private static boolean hashMatched(File file, String str) throws NoSuchAlgorithmException, IOException, SevenZipNativeInitializationException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1);
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[131072];
                    while (true) {
                        try {
                            int i16 = fileInputStream.read(bArr);
                            if (i16 <= 0) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i16);
                        } catch (IOException e16) {
                            throwInitException(e16, "Error reading from library file opened from the temp directory: '" + file.getAbsolutePath() + "'");
                            try {
                                fileInputStream.close();
                            } catch (IOException unused) {
                            }
                            return false;
                        }
                    }
                    boolean zEquals = byteArrayToHex(messageDigest.digest()).equals(str.trim().toLowerCase());
                    try {
                    } catch (IOException e17) {
                        throwInitException(e17, "Error closing library file from the temp directory (opened for reading): '" + file.getAbsolutePath() + "'");
                    }
                    return zEquals;
                } finally {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused2) {
                    }
                }
            } catch (IOException e18) {
                throwInitException(e18, "Error opening library file from the temp directory for reading: '" + file.getAbsolutePath() + "'");
                return false;
            }
        } catch (NoSuchAlgorithmException e19) {
            throwInitException(e19, "Error initializing SHA1 algorithm");
            return false;
        }
    }

    public static synchronized void initLoadedLibraries() {
        if (initializationSuccessful) {
            return;
        }
        autoInitializationWillOccur = false;
        nativeInitialization();
    }

    public static void initSevenZipFromPlatformJAR() {
        initSevenZipFromPlatformJARIntern(null, null);
    }

    private static synchronized void initSevenZipFromPlatformJARIntern(String str, File file) {
        try {
            autoInitializationWillOccur = false;
            if (initializationSuccessful) {
                return;
            }
            determineAndSetUsedPlatform(str);
            loadNativeLibraries("MM7Zip");
            nativeInitialization();
        } catch (SevenZipNativeInitializationException e16) {
            lastInitializationException = e16;
            throw e16;
        }
    }

    public static synchronized boolean isAutoInitializationWillOccur() {
        return autoInitializationWillOccur;
    }

    public static synchronized boolean isInitializedSuccessfully() {
        return initializationSuccessful;
    }

    private static void loadNativeLibraries(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/mm7zip/SevenZip", "loadNativeLibraries", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/mm7zip/SevenZip", "loadNativeLibraries", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    private static native void nativeCreateArchive(OutArchiveImpl<?> outArchiveImpl, ArchiveFormat archiveFormat);

    private static native int nativeGetVersionBuild();

    private static native String nativeGetVersionCopyright();

    private static native String nativeGetVersionDate();

    private static native int nativeGetVersionMajor();

    private static native int nativeGetVersionMinor();

    private static native String nativeGetVersionVersion();

    public static native String nativeInitSevenZipLibrary();

    private static void nativeInitialization() throws SevenZipNativeInitializationException {
        String property = System.getProperty(SYSTEM_PROPERTY_SEVEN_ZIP_NO_DO_PRIVILEGED_INITIALIZATION);
        String[] strArr = new String[1];
        Throwable[] thArr = new Throwable[1];
        if (property == null || property.trim().equals("0")) {
            AccessController.doPrivileged(new PrivilegedAction<Void>() { // from class: com.tencent.mm.mm7zip.SevenZip.1
                final /* synthetic */ String[] val$errorMessage;
                final /* synthetic */ Throwable[] val$throwable;

                public AnonymousClass1(String[] strArr2, Throwable[] thArr2) {
                    strArr = strArr2;
                    thArr = thArr2;
                }

                @Override // java.security.PrivilegedAction
                public Void run() {
                    try {
                        strArr[0] = SevenZip.nativeInitSevenZipLibrary();
                        return null;
                    } catch (Throwable th6) {
                        thArr[0] = th6;
                        return null;
                    }
                }
            });
        } else {
            strArr2[0] = nativeInitSevenZipLibrary();
        }
        String str = strArr2[0];
        if (str == null && thArr2[0] == null) {
            initializationSuccessful = true;
            return;
        }
        if (str == null) {
            str = "No message";
        }
        SevenZipNativeInitializationException sevenZipNativeInitializationException = new SevenZipNativeInitializationException("Error initializing 7-Zip-JBinding: ".concat(str), thArr2[0]);
        lastInitializationException = sevenZipNativeInitializationException;
        throw sevenZipNativeInitializationException;
    }

    private static native IInArchive nativeOpenArchive(ArchiveFormat archiveFormat, IInStream iInStream, IArchiveOpenCallback iArchiveOpenCallback);

    public static IInArchive openInArchive(ArchiveFormat archiveFormat, IInStream iInStream, IArchiveOpenCallback iArchiveOpenCallback) {
        ensureLibraryIsInitialized();
        if (iArchiveOpenCallback == null) {
            iArchiveOpenCallback = new DummyOpenArchiveCallback();
        }
        return archiveFormat != null ? callNativeOpenArchive(archiveFormat, iInStream, iArchiveOpenCallback) : callNativeOpenArchive(null, iInStream, iArchiveOpenCallback);
    }

    public static IOutCreateArchive<IOutItemAllFormats> openOutArchive(ArchiveFormat archiveFormat) {
        return openOutArchiveIntern(archiveFormat);
    }

    public static IOutCreateArchive7z openOutArchive7z() {
        return (IOutCreateArchive7z) openOutArchiveIntern(ArchiveFormat.SEVEN_ZIP);
    }

    private static OutArchiveImpl<?> openOutArchiveIntern(ArchiveFormat archiveFormat) throws IllegalAccessException, InstantiationException {
        ensureLibraryIsInitialized();
        if (!archiveFormat.isOutArchiveSupported()) {
            throw new IllegalStateException("Archive format '" + archiveFormat + "' doesn't support archive creation.");
        }
        try {
            OutArchiveImpl<?> outArchiveImplNewInstance = archiveFormat.getOutArchiveImplementation().newInstance();
            nativeCreateArchive(outArchiveImplNewInstance, archiveFormat);
            return outArchiveImplNewInstance;
        } catch (Exception unused) {
            throw new IllegalStateException("Internal error: Can't create new instance of the class " + archiveFormat.getOutArchiveImplementation() + " using default constructor.");
        }
    }

    public static IOutCreateArchiveZip openOutArchiveZip() {
        return (IOutCreateArchiveZip) openOutArchiveIntern(ArchiveFormat.ZIP);
    }

    private static void throwInitException(String str) throws SevenZipNativeInitializationException {
        throwInitException(null, str);
    }

    public static void initSevenZipFromPlatformJAR(File file) {
        initSevenZipFromPlatformJARIntern(null, file);
    }

    private static void throwInitException(Exception exc, String str) throws SevenZipNativeInitializationException {
        throw new SevenZipNativeInitializationException("Error loading SevenZipJBinding native library into JVM: " + str + " [You may also try different SevenZipJBinding initialization methods 'com.tencent.mm.mm7zip.SevenZip.init*()' in order to solve this problem] ", exc);
    }

    public static void initSevenZipFromPlatformJAR(String str, File file) {
        initSevenZipFromPlatformJARIntern(str, file);
    }

    public static void initSevenZipFromPlatformJAR(String str) {
        initSevenZipFromPlatformJARIntern(str, null);
    }

    public static IInArchive openInArchive(ArchiveFormat archiveFormat, IInStream iInStream, String str) {
        ensureLibraryIsInitialized();
        if (str == null) {
            return openInArchive(archiveFormat, iInStream);
        }
        return callNativeOpenArchive(archiveFormat, iInStream, new ArchiveOpenCryptoCallback(str));
    }

    public static IInArchive openInArchive(ArchiveFormat archiveFormat, IInStream iInStream) {
        ensureLibraryIsInitialized();
        return callNativeOpenArchive(archiveFormat, iInStream, new DummyOpenArchiveCallback());
    }
}
