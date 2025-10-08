package com.tencent.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.o2;
import com.tencent.mm.sdk.platformtools.q4;
import dalvik.annotation.optimization.FastNative;
import fb5.a;
import fb5.b;
import fb5.c;
import fb5.d;
import fb5.f;
import fb5.g;
import fb5.h;
import fb5.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public class MMKV implements SharedPreferences, SharedPreferences.Editor {
    private static final int ASHMEM_MODE = 8;
    private static final int BACKUP_MODE = 16;
    private static final int CONTEXT_MODE_MULTI_PROCESS = 4;
    public static final int ExpireInDay = 86400;
    public static final int ExpireInHour = 3600;
    public static final int ExpireInMinute = 60;
    public static final int ExpireInMonth = 2592000;
    public static final int ExpireInYear = 946080000;
    public static final int ExpireNever = 0;
    public static final int MULTI_PROCESS_MODE = 2;
    public static final int READ_ONLY_MODE = 32;
    public static final int SINGLE_PROCESS_MODE = 1;
    private static final Set<Long> checkedHandleSet;
    private static c gCallbackHandler;
    private static b gContentChangeNotify;
    private static boolean gWantLogReDirecting;
    private static final d[] index2LogLevel;
    private static boolean isNativeLibLoaded;
    private static boolean isProcessModeCheckerEnabled;
    private static final EnumMap<d, Integer> logLevel2Index;
    private static final HashMap<String, Parcelable.Creator<?>> mCreators;
    private static final EnumMap<f, Integer> recoverIndex;
    private static String rootDir;
    private byte _hellAccFlag_;
    private final long nativeHandle;

    static {
        EnumMap<f, Integer> enumMap = new EnumMap<>(f.class);
        recoverIndex = enumMap;
        enumMap.put((EnumMap<f, Integer>) f.OnErrorDiscard, (f) 0);
        enumMap.put((EnumMap<f, Integer>) f.OnErrorRecover, (f) 1);
        EnumMap<d, Integer> enumMap2 = new EnumMap<>(d.class);
        logLevel2Index = enumMap2;
        d dVar = d.LevelDebug;
        enumMap2.put((EnumMap<d, Integer>) dVar, (d) 0);
        d dVar2 = d.LevelInfo;
        enumMap2.put((EnumMap<d, Integer>) dVar2, (d) 1);
        d dVar3 = d.LevelWarning;
        enumMap2.put((EnumMap<d, Integer>) dVar3, (d) 2);
        d dVar4 = d.LevelError;
        enumMap2.put((EnumMap<d, Integer>) dVar4, (d) 3);
        d dVar5 = d.LevelNone;
        enumMap2.put((EnumMap<d, Integer>) dVar5, (d) 4);
        index2LogLevel = new d[]{dVar, dVar2, dVar3, dVar4, dVar5};
        checkedHandleSet = new HashSet();
        isNativeLibLoaded = false;
        rootDir = null;
        isProcessModeCheckerEnabled = true;
        mCreators = new HashMap<>();
        gCallbackHandler = null;
        gWantLogReDirecting = false;
    }

    private MMKV(long j16) {
        this.nativeHandle = j16;
    }

    private native long actualSize(long j16);

    private native String[] allKeys(long j16, boolean z16);

    public static MMKV backedUpMMKVWithID(String str, int i16, String str2, String str3) {
        if (rootDir == null) {
            throw new IllegalStateException("You should Call MMKV.initialize() first.");
        }
        int i17 = i16 | 16;
        return checkProcessMode(getMMKVWithID(str, i17, str2, str3, 0L), str, i17);
    }

    public static native long backupAllToDirectory(String str);

    public static native boolean backupOneToDirectory(String str, String str2, String str3);

    public static boolean checkExist(String str) {
        return checkExist(str, null);
    }

    public static native boolean checkExist(String str, String str2);

    public static MMKV checkProcessMode(long j16, String str, int i16) {
        String str2;
        if (j16 == 0) {
            throw new RuntimeException("Fail to create an MMKV instance [" + str + "] in JNI");
        }
        if (!isProcessModeCheckerEnabled) {
            return new MMKV(j16);
        }
        Set<Long> set = checkedHandleSet;
        synchronized (set) {
            if (!set.contains(Long.valueOf(j16))) {
                if (!checkProcessMode(j16)) {
                    if (i16 == 1) {
                        str2 = "Opening a multi-process MMKV instance [" + str + "] with SINGLE_PROCESS_MODE!";
                    } else {
                        str2 = ("Opening an MMKV instance [" + str + "] with MULTI_PROCESS_MODE, ") + "while it's already been opened with SINGLE_PROCESS_MODE by someone somewhere else!";
                    }
                    throw new IllegalArgumentException(str2);
                }
                set.add(Long.valueOf(j16));
            }
        }
        return new MMKV(j16);
    }

    private static native boolean checkProcessMode(long j16);

    private native boolean containsKey(long j16, String str);

    private native long count(long j16, boolean z16);

    private static native long createNB(int i16);

    public static h createNativeBuffer(int i16) {
        long jCreateNB = createNB(i16);
        if (jCreateNB <= 0) {
            return null;
        }
        return new h(jCreateNB, i16);
    }

    private native boolean decodeBool(long j16, String str, boolean z16);

    private native byte[] decodeBytes(long j16, String str);

    private native double decodeDouble(long j16, String str, double d16);

    private native float decodeFloat(long j16, String str, float f16);

    private native int decodeInt(long j16, String str, int i16);

    private native long decodeLong(long j16, String str, long j17);

    private native String decodeString(long j16, String str, String str2);

    private native String[] decodeStringSet(long j16, String str);

    public static MMKV defaultMMKV() {
        if (rootDir != null) {
            return checkProcessMode(getDefaultMMKV(1, null), "DefaultMMKV", 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public static g defaultNameSpace() {
        String str = rootDir;
        if (str != null) {
            return new g(str);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    private static native void destroyNB(long j16, int i16);

    public static void destroyNativeBuffer(h hVar) {
        destroyNB(hVar.f227696a, hVar.f227697b);
    }

    public static void disableProcessModeChecker() {
        synchronized (checkedHandleSet) {
            isProcessModeCheckerEnabled = false;
        }
        enableDisableProcessMode(false);
    }

    private static String doInitialize(String str, String str2, a aVar, d dVar, boolean z16, boolean z17, long j16) {
        tryLoadNativeLib(aVar);
        jniInitialize(str, str2, logLevel2Int(dVar), z16, z17, j16);
        rootDir = str;
        return str;
    }

    private static native void enableDisableProcessMode(boolean z16);

    public static void enableProcessModeChecker() {
        synchronized (checkedHandleSet) {
            isProcessModeCheckerEnabled = true;
        }
        enableDisableProcessMode(true);
    }

    private native boolean encodeBool(long j16, String str, boolean z16);

    private native boolean encodeBool_2(long j16, String str, boolean z16, int i16);

    private native boolean encodeBytes(long j16, String str, byte[] bArr);

    private native boolean encodeBytes_2(long j16, String str, byte[] bArr, int i16);

    private native boolean encodeDouble(long j16, String str, double d16);

    private native boolean encodeDouble_2(long j16, String str, double d16, int i16);

    private native boolean encodeFloat(long j16, String str, float f16);

    private native boolean encodeFloat_2(long j16, String str, float f16, int i16);

    private native boolean encodeInt(long j16, String str, int i16);

    private native boolean encodeInt_2(long j16, String str, int i16, int i17);

    private native boolean encodeLong(long j16, String str, long j17);

    private native boolean encodeLong_2(long j16, String str, long j17, int i16);

    private native boolean encodeSet(long j16, String str, String[] strArr);

    private native boolean encodeSet_2(long j16, String str, String[] strArr, int i16);

    private native boolean encodeString(long j16, String str, String str2);

    private native boolean encodeString_2(long j16, String str, String str2, int i16);

    private static native long getDefaultMMKV(int i16, String str);

    private static native long getMMKVWithAshmemFD(String str, int i16, int i17, String str2);

    public static native long getMMKVWithID(String str, int i16, String str2, String str3, long j16);

    private static native long getMMKVWithIDAndSize(String str, int i16, int i17, String str2);

    private static native boolean getNameSpace(String str);

    private byte[] getParcelableByte(Parcelable parcelable) {
        Parcel parcelObtain = Parcel.obtain();
        parcelable.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    public static String getRootDir() {
        return rootDir;
    }

    private native long importFrom(long j16, long j17);

    public static String initialize(Context context) {
        return initialize(context, context.getFilesDir().getAbsolutePath() + "/mmkv", null, d.LevelInfo, null);
    }

    private native boolean isCompareBeforeSetEnabled();

    @FastNative
    private native boolean isEncryptionEnabled();

    @FastNative
    private native boolean isExpirationEnabled();

    public static boolean isFileValid(String str) {
        return isFileValid(str, null);
    }

    public static native boolean isFileValid(String str, String str2);

    private static native void jniInitialize(String str, String str2, int i16, boolean z16, boolean z17, long j16);

    private static int logLevel2Int(d dVar) {
        int iOrdinal = dVar.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        if (iOrdinal == 2) {
            return 2;
        }
        if (iOrdinal != 3) {
            return iOrdinal != 4 ? 1 : 4;
        }
        return 3;
    }

    private static void mmkvLogImp(int i16, String str, int i17, String str2, String str3) {
        if (gCallbackHandler == null || !gWantLogReDirecting) {
            index2LogLevel[i16].ordinal();
        } else {
            d dVar = index2LogLevel[i16];
            m2.j("MMKV", "[%s:%d][%s] %s", str, Integer.valueOf(i17), str2, str3);
        }
    }

    public static MMKV mmkvWithAshmemFD(String str, int i16, int i17, String str2) {
        long mMKVWithAshmemFD = getMMKVWithAshmemFD(str, i16, i17, str2);
        if (mMKVWithAshmemFD != 0) {
            return new MMKV(mMKVWithAshmemFD);
        }
        throw new RuntimeException("Fail to create an ashmem MMKV instance [" + str + "] in JNI");
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mmkv.MMKV mmkvWithAshmemID(android.content.Context r7, java.lang.String r8, int r9, int r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mmkv.MMKV.mmkvWithAshmemID(android.content.Context, java.lang.String, int, int, java.lang.String):com.tencent.mmkv.MMKV");
    }

    public static MMKV mmkvWithID(String str) {
        if (rootDir != null) {
            return checkProcessMode(getMMKVWithID(str, 1, null, null, 0L), str, 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public static g nameSpace(String str) {
        tryLoadNativeLib(null);
        if (getNameSpace(str)) {
            return new g(str);
        }
        throw new RuntimeException("Fail to get NameSpace[" + str + "] in JNI.");
    }

    @FastNative
    private native void nativeEnableCompareBeforeSet();

    private static void onContentChangedByOuterProcess(String str) {
    }

    public static native void onExit();

    private static int onMMKVCRCCheckFail(String str) {
        f fVar = f.OnErrorDiscard;
        if (gCallbackHandler != null) {
            m2.j("MicroMsg.MultiProcessMMKV", "onMMKVCRCCheckFail:%s", str);
            ql3.f fVar2 = ql3.f.INSTANCE;
            fVar2.idkeyStat(941L, 3L, 1L, true);
            fVar2.c(24632, str, 1, 0, 0);
        }
        simpleLog(d.LevelInfo, "Recover strategic for " + str + " is " + fVar);
        Integer num = recoverIndex.get(fVar);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private static int onMMKVFileLengthError(String str) {
        f fVar = f.OnErrorDiscard;
        if (gCallbackHandler != null) {
            m2.j("MicroMsg.MultiProcessMMKV", "onMMKVFileLengthError:%s", str);
            ql3.f fVar2 = ql3.f.INSTANCE;
            fVar2.idkeyStat(941L, 4L, 1L, true);
            fVar2.c(24632, str, 2, 0, 0);
        }
        simpleLog(d.LevelInfo, "Recover strategic for " + str + " is " + fVar);
        Integer num = recoverIndex.get(fVar);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static native int pageSize();

    public static void registerContentChangeNotify(b bVar) {
        setWantsContentChangeNotify(false);
    }

    public static void registerHandler(c cVar) {
        gCallbackHandler = cVar;
        cVar.getClass();
        gWantLogReDirecting = true;
        ((q4) gCallbackHandler).getClass();
        o2 o2Var = m2.f182329b;
        long nativeWriteLogFunc = o2Var != null ? o2Var.getNativeWriteLogFunc() : 0L;
        m2.j("MMKV", "getNativeWriteLogFunc: %x", Long.valueOf(nativeWriteLogFunc));
        setCallbackHandler(gWantLogReDirecting, true, nativeWriteLogFunc);
    }

    public static boolean removeStorage(String str) {
        return removeStorage(str, null);
    }

    public static native boolean removeStorage(String str, String str2);

    private native void removeValueForKey(long j16, String str);

    public static native long restoreAllFromDirectory(String str);

    public static native boolean restoreOneMMKVFromDirectory(String str, String str2, String str3);

    private static native void setCallbackHandler(boolean z16, boolean z17, long j16);

    private static native void setLogLevel(int i16);

    public static void setLogLevel(d dVar) {
        setLogLevel(logLevel2Int(dVar));
    }

    private static native void setWantsContentChangeNotify(boolean z16);

    private static void simpleLog(d dVar, String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[r0.length - 1];
        Integer num = logLevel2Index.get(dVar);
        mmkvLogImp(num == null ? 0 : num.intValue(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), stackTraceElement.getMethodName(), str);
    }

    private native void sync(boolean z16);

    private native long totalSize(long j16);

    private static void tryLoadNativeLib(a aVar) {
        if (isNativeLibLoaded) {
            return;
        }
        if (aVar != null) {
            aVar.loadLibrary("c++_shared");
            aVar.loadLibrary("mmkv");
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add("c++_shared");
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mmkv/MMKV", "tryLoadNativeLib", "(Lcom/tencent/mmkv/MMKV$LibLoader;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            System.loadLibrary((String) arrayList.get(0));
            ie0.a.f(obj, "com/tencent/mmkv/MMKV", "tryLoadNativeLib", "(Lcom/tencent/mmkv/MMKV$LibLoader;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("mmkv");
            Object obj2 = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mmkv/MMKV", "tryLoadNativeLib", "(Lcom/tencent/mmkv/MMKV$LibLoader;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            System.loadLibrary((String) arrayList2.get(0));
            ie0.a.f(obj2, "com/tencent/mmkv/MMKV", "tryLoadNativeLib", "(Lcom/tencent/mmkv/MMKV$LibLoader;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        }
        isNativeLibLoaded = true;
    }

    public static void unregisterContentChangeNotify() {
        setWantsContentChangeNotify(false);
    }

    public static void unregisterHandler() {
        gCallbackHandler = null;
        setCallbackHandler(false, false, 0L);
        gWantLogReDirecting = false;
    }

    private native int valueSize(long j16, String str, boolean z16);

    public static native String version();

    private native int writeValueToNB(long j16, String str, long j17, int i16);

    public long actualSize() {
        return actualSize(this.nativeHandle);
    }

    public String[] allKeys() {
        return allKeys(this.nativeHandle, false);
    }

    public String[] allNonExpireKeys() {
        return allKeys(this.nativeHandle, true);
    }

    @Override // android.content.SharedPreferences.Editor
    @Deprecated
    public void apply() {
        sync(false);
    }

    public native int ashmemFD();

    public native int ashmemMetaFD();

    public void async() {
        sync(false);
    }

    public native void checkContentChangedByOuterProcess();

    public native void checkReSetCryptKey(String str);

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        clearAll();
        return this;
    }

    public native void clearAll();

    public native void clearAllWithKeepingSpace();

    public native void clearMemoryCache();

    public native void close();

    @Override // android.content.SharedPreferences.Editor
    @Deprecated
    public boolean commit() {
        sync(true);
        return true;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return containsKey(str);
    }

    public boolean containsKey(String str) {
        return containsKey(this.nativeHandle, str);
    }

    public long count() {
        return count(this.nativeHandle, false);
    }

    public long countNonExpiredKeys() {
        return count(this.nativeHandle, true);
    }

    public native String cryptKey();

    public boolean decodeBool(String str) {
        return decodeBool(this.nativeHandle, str, false);
    }

    public byte[] decodeBytes(String str) {
        return decodeBytes(str, (byte[]) null);
    }

    public double decodeDouble(String str) {
        return decodeDouble(this.nativeHandle, str, 0.0d);
    }

    public float decodeFloat(String str) {
        return decodeFloat(this.nativeHandle, str, 0.0f);
    }

    public int decodeInt(String str) {
        return decodeInt(this.nativeHandle, str, 0);
    }

    public long decodeLong(String str) {
        return decodeLong(this.nativeHandle, str, 0L);
    }

    public <T extends Parcelable> T decodeParcelable(String str, Class<T> cls) {
        return (T) decodeParcelable(str, cls, null);
    }

    public String decodeString(String str) {
        return decodeString(this.nativeHandle, str, null);
    }

    public Set<String> decodeStringSet(String str) {
        return decodeStringSet(str, (Set<String>) null);
    }

    public native boolean disableAutoKeyExpire();

    public native void disableCompareBeforeSet();

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this;
    }

    public native boolean enableAutoKeyExpire(int i16);

    public void enableCompareBeforeSet() {
        isExpirationEnabled();
        isEncryptionEnabled();
        nativeEnableCompareBeforeSet();
    }

    public boolean encode(String str, boolean z16) {
        return encodeBool(this.nativeHandle, str, z16);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        throw new UnsupportedOperationException("Intentionally Not Supported. Use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z16) {
        return decodeBool(this.nativeHandle, str, z16);
    }

    public byte[] getBytes(String str, byte[] bArr) {
        return decodeBytes(str, bArr);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f16) {
        return decodeFloat(this.nativeHandle, str, f16);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i16) {
        return decodeInt(this.nativeHandle, str, i16);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j16) {
        return decodeLong(this.nativeHandle, str, j16);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return decodeStringSet(str, set);
    }

    public int getValueActualSize(String str) {
        return valueSize(this.nativeHandle, str, true);
    }

    public int getValueSize(String str) {
        return valueSize(this.nativeHandle, str, false);
    }

    public long importFrom(MMKV mmkv) {
        return importFrom(this.nativeHandle, mmkv.nativeHandle);
    }

    public int importFromSharedPreferences(SharedPreferences sharedPreferences) {
        Map<String, ?> all = sharedPreferences.getAll();
        if (all == null || all.size() <= 0) {
            return 0;
        }
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key != null && value != null) {
                if (value instanceof Boolean) {
                    encodeBool(this.nativeHandle, key, ((Boolean) value).booleanValue());
                } else if (value instanceof Integer) {
                    encodeInt(this.nativeHandle, key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    encodeLong(this.nativeHandle, key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    encodeFloat(this.nativeHandle, key, ((Float) value).floatValue());
                } else if (value instanceof Double) {
                    encodeDouble(this.nativeHandle, key, ((Double) value).doubleValue());
                } else if (value instanceof String) {
                    encodeString(this.nativeHandle, key, (String) value);
                } else if (value instanceof Set) {
                    encode(key, (Set<String>) value);
                } else {
                    simpleLog(d.LevelError, "unknown type: " + value.getClass());
                }
            }
        }
        return all.size();
    }

    public native boolean isMultiProcess();

    public native boolean isReadOnly();

    public native void lock();

    public native String mmapID();

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z16) {
        encodeBool(this.nativeHandle, str, z16);
        return this;
    }

    public SharedPreferences.Editor putBytes(String str, byte[] bArr) {
        encode(str, bArr);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f16) {
        encodeFloat(this.nativeHandle, str, f16);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i16) {
        encodeInt(this.nativeHandle, str, i16);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j16) {
        encodeLong(this.nativeHandle, str, j16);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        encodeString(this.nativeHandle, str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        encode(str, set);
        return this;
    }

    public native boolean reKey(String str);

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        removeValueForKey(str);
        return this;
    }

    public void removeValueForKey(String str) {
        removeValueForKey(this.nativeHandle, str);
    }

    public native void removeValuesForKeys(String[] strArr);

    public void sync() {
        sync(true);
    }

    public long totalSize() {
        return totalSize(this.nativeHandle);
    }

    public native void trim();

    public native boolean tryLock();

    public native void unlock();

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    public int writeValueToNativeBuffer(String str, h hVar) {
        return writeValueToNB(this.nativeHandle, str, hVar.f227696a, hVar.f227697b);
    }

    public boolean decodeBool(String str, boolean z16) {
        return decodeBool(this.nativeHandle, str, z16);
    }

    public byte[] decodeBytes(String str, byte[] bArr) {
        byte[] bArrDecodeBytes = decodeBytes(this.nativeHandle, str);
        return bArrDecodeBytes != null ? bArrDecodeBytes : bArr;
    }

    public double decodeDouble(String str, double d16) {
        return decodeDouble(this.nativeHandle, str, d16);
    }

    public float decodeFloat(String str, float f16) {
        return decodeFloat(this.nativeHandle, str, f16);
    }

    public int decodeInt(String str, int i16) {
        return decodeInt(this.nativeHandle, str, i16);
    }

    public long decodeLong(String str, long j16) {
        return decodeLong(this.nativeHandle, str, j16);
    }

    public <T extends Parcelable> T decodeParcelable(String str, Class<T> cls, T t16) {
        byte[] bArrDecodeBytes;
        Parcelable.Creator<?> creator;
        if (cls == null || (bArrDecodeBytes = decodeBytes(this.nativeHandle, str)) == null) {
            return t16;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArrDecodeBytes, 0, bArrDecodeBytes.length);
        parcelObtain.setDataPosition(0);
        try {
            String string = cls.toString();
            HashMap<String, Parcelable.Creator<?>> map = mCreators;
            synchronized (map) {
                creator = map.get(string);
                if (creator == null && (creator = (Parcelable.Creator) cls.getField("CREATOR").get(null)) != null) {
                    map.put(string, creator);
                }
            }
            if (creator != null) {
                return (T) creator.createFromParcel(parcelObtain);
            }
            throw new Exception("Parcelable protocol requires a non-null static Parcelable.Creator object called CREATOR on class " + string);
        } catch (Exception e16) {
            simpleLog(d.LevelError, e16.toString());
            return t16;
        } finally {
            parcelObtain.recycle();
        }
    }

    public String decodeString(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    public Set<String> decodeStringSet(String str, Set<String> set) {
        return decodeStringSet(str, set, HashSet.class);
    }

    public boolean encode(String str, boolean z16, int i16) {
        return encodeBool_2(this.nativeHandle, str, z16, i16);
    }

    public SharedPreferences.Editor putBoolean(String str, boolean z16, int i16) {
        encodeBool_2(this.nativeHandle, str, z16, i16);
        return this;
    }

    public SharedPreferences.Editor putBytes(String str, byte[] bArr, int i16) {
        encode(str, bArr, i16);
        return this;
    }

    public SharedPreferences.Editor putFloat(String str, float f16, int i16) {
        encodeFloat_2(this.nativeHandle, str, f16, i16);
        return this;
    }

    public SharedPreferences.Editor putInt(String str, int i16, int i17) {
        encodeInt_2(this.nativeHandle, str, i16, i17);
        return this;
    }

    public SharedPreferences.Editor putLong(String str, long j16, int i16) {
        encodeLong_2(this.nativeHandle, str, j16, i16);
        return this;
    }

    public SharedPreferences.Editor putString(String str, String str2, int i16) {
        encodeString_2(this.nativeHandle, str, str2, i16);
        return this;
    }

    public SharedPreferences.Editor putStringSet(String str, Set<String> set, int i16) {
        encode(str, set, i16);
        return this;
    }

    public Set<String> decodeStringSet(String str, Set<String> set, Class<? extends Set> cls) throws IllegalAccessException, InstantiationException {
        String[] strArrDecodeStringSet = decodeStringSet(this.nativeHandle, str);
        if (strArrDecodeStringSet == null) {
            return set;
        }
        try {
            Set<String> setNewInstance = cls.newInstance();
            setNewInstance.addAll(Arrays.asList(strArrDecodeStringSet));
            return setNewInstance;
        } catch (IllegalAccessException | InstantiationException unused) {
            return set;
        }
    }

    public boolean encode(String str, int i16) {
        return encodeInt(this.nativeHandle, str, i16);
    }

    public static String initialize(Context context, d dVar) {
        return initialize(context, context.getFilesDir().getAbsolutePath() + "/mmkv", null, dVar, null);
    }

    public boolean encode(String str, int i16, int i17) {
        return encodeInt_2(this.nativeHandle, str, i16, i17);
    }

    public static MMKV defaultMMKV(int i16, String str) {
        if (rootDir != null) {
            return checkProcessMode(getDefaultMMKV(i16, str), "DefaultMMKV", i16);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public static MMKV mmkvWithID(String str, int i16) {
        if (rootDir != null) {
            return checkProcessMode(getMMKVWithID(str, i16, null, null, 0L), str, i16);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public boolean encode(String str, long j16) {
        return encodeLong(this.nativeHandle, str, j16);
    }

    public static String initialize(Context context, a aVar) {
        return initialize(context, context.getFilesDir().getAbsolutePath() + "/mmkv", aVar, d.LevelInfo, null);
    }

    public boolean encode(String str, long j16, int i16) {
        return encodeLong_2(this.nativeHandle, str, j16, i16);
    }

    public boolean encode(String str, float f16) {
        return encodeFloat(this.nativeHandle, str, f16);
    }

    public boolean encode(String str, float f16, int i16) {
        return encodeFloat_2(this.nativeHandle, str, f16, i16);
    }

    public static String initialize(Context context, a aVar, d dVar) {
        return initialize(context, context.getFilesDir().getAbsolutePath() + "/mmkv", aVar, dVar, null);
    }

    public static MMKV mmkvWithID(String str, int i16, long j16) {
        if (rootDir != null) {
            return checkProcessMode(getMMKVWithID(str, i16, null, null, j16), str, i16);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public boolean encode(String str, double d16) {
        return encodeDouble(this.nativeHandle, str, d16);
    }

    public boolean encode(String str, double d16, int i16) {
        return encodeDouble_2(this.nativeHandle, str, d16, i16);
    }

    public static String initialize(Context context, String str) {
        return initialize(context, str, null, d.LevelInfo, null);
    }

    public boolean encode(String str, String str2) {
        return encodeString(this.nativeHandle, str, str2);
    }

    public boolean encode(String str, String str2, int i16) {
        return encodeString_2(this.nativeHandle, str, str2, i16);
    }

    public static String initialize(Context context, String str, d dVar) {
        return initialize(context, str, null, dVar, null);
    }

    public static MMKV mmkvWithID(String str, int i16, String str2) {
        if (rootDir != null) {
            return checkProcessMode(getMMKVWithID(str, i16, str2, null, 0L), str, i16);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public boolean encode(String str, Set<String> set) {
        return encodeSet(this.nativeHandle, str, set == null ? null : (String[]) set.toArray(new String[0]));
    }

    public static String initialize(Context context, String str, a aVar) {
        return initialize(context, str, aVar, d.LevelInfo, null);
    }

    public boolean encode(String str, Set<String> set, int i16) {
        return encodeSet_2(this.nativeHandle, str, set == null ? null : (String[]) set.toArray(new String[0]), i16);
    }

    public boolean encode(String str, byte[] bArr) {
        return encodeBytes(this.nativeHandle, str, bArr);
    }

    public static String initialize(Context context, String str, a aVar, d dVar) {
        return initialize(context, str, aVar, dVar, null);
    }

    public boolean encode(String str, byte[] bArr, int i16) {
        return encodeBytes_2(this.nativeHandle, str, bArr, i16);
    }

    public static String initialize(Context context, String str, a aVar, d dVar, c cVar) {
        boolean z16;
        if (Process.is64Bit()) {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            gCallbackHandler = cVar;
            if (cVar != null) {
                z16 = true;
                gWantLogReDirecting = true;
                o2 o2Var = m2.f182329b;
                nativeWriteLogFunc = o2Var != null ? o2Var.getNativeWriteLogFunc() : 0L;
                m2.j("MMKV", "getNativeWriteLogFunc: %x", Long.valueOf(nativeWriteLogFunc));
            } else {
                z16 = false;
            }
            String strDoInitialize = doInitialize(str, absolutePath, aVar, dVar, gWantLogReDirecting, z16, nativeWriteLogFunc);
            if ((context.getApplicationInfo().flags & 2) == 0) {
                disableProcessModeChecker();
            } else {
                enableProcessModeChecker();
            }
            return strDoInitialize;
        }
        throw new j("MMKV 2.0+ requires 64-bit App, use 1.3.x instead.");
    }

    public static MMKV mmkvWithID(String str, String str2) {
        if (rootDir != null) {
            return checkProcessMode(getMMKVWithID(str, 1, null, str2, 0L), str, 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public boolean encode(String str, Parcelable parcelable) {
        if (parcelable == null) {
            return encodeBytes(this.nativeHandle, str, null);
        }
        return encodeBytes(this.nativeHandle, str, getParcelableByte(parcelable));
    }

    public boolean encode(String str, Parcelable parcelable, int i16) {
        if (parcelable == null) {
            return encodeBytes_2(this.nativeHandle, str, null, i16);
        }
        return encodeBytes_2(this.nativeHandle, str, getParcelableByte(parcelable), i16);
    }

    public static MMKV mmkvWithID(String str, String str2, long j16) {
        if (rootDir != null) {
            return checkProcessMode(getMMKVWithID(str, 1, null, str2, j16), str, 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public static MMKV mmkvWithID(String str, int i16, String str2, String str3, long j16) {
        if (rootDir != null) {
            return checkProcessMode(getMMKVWithID(str, i16, str2, str3, j16), str, i16);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @Deprecated
    public static String initialize(String str) {
        return doInitialize(str, str + "/.tmp", null, d.LevelInfo, false, false, 0L);
    }

    public static MMKV mmkvWithID(String str, int i16, String str2, String str3) {
        if (rootDir != null) {
            return checkProcessMode(getMMKVWithID(str, i16, str2, str3, 0L), str, i16);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @Deprecated
    public static String initialize(String str, d dVar) {
        return doInitialize(str, str + "/.tmp", null, dVar, false, false, 0L);
    }

    @Deprecated
    public static String initialize(String str, a aVar) {
        return doInitialize(str, str + "/.tmp", aVar, d.LevelInfo, false, false, 0L);
    }

    @Deprecated
    public static String initialize(String str, a aVar, d dVar) {
        return doInitialize(str, str + "/.tmp", aVar, dVar, false, false, 0L);
    }
}
