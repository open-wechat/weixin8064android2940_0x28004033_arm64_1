package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Pair;
import com.tencent.mmkv.MMKV;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes11.dex */
public class r4 implements SharedPreferences, SharedPreferences.Editor {

    /* renamed from: i */
    public static final Set f182463i;

    /* renamed from: m */
    public static final Map f182464m;

    /* renamed from: n */
    public static final boolean f182465n;

    /* renamed from: o */
    public static final rj.l f182466o;

    /* renamed from: p */
    public static final Map f182467p;

    /* renamed from: d */
    public MMKV f182468d;

    /* renamed from: e */
    public final Pair f182469e;

    /* renamed from: f */
    public final int f182470f;

    /* renamed from: g */
    public final ReentrantReadWriteLock.ReadLock f182471g;

    /* renamed from: h */
    public final ReentrantReadWriteLock.WriteLock f182472h;

    static {
        HashSet hashSet = new HashSet();
        f182463i = hashSet;
        f182464m = new ConcurrentHashMap();
        f182466o = new rj.l(45, new p4());
        eo.d0.o("mmkv");
        Context context = a3.f181960a;
        MMKV.initialize(context, context.getFilesDir().getAbsolutePath() + "/mmkv", null, fb5.d.LevelInfo, q4.f182446a);
        MMKV.disableProcessModeChecker();
        int iDecodeInt = MMKV.defaultMMKV(2, null).decodeInt(com.tencent.mm.app.z.f51272c + "_mFdLimit", -1);
        boolean z16 = iDecodeInt <= 1024 && iDecodeInt > 0;
        f182465n = z16;
        m2.j("MicroMsg.MultiProcessMMKV", "mFdLimit = %d", Integer.valueOf(iDecodeInt));
        if (z16) {
            hashSet.add(Pair.create("MULTIPROCESSMMKV_SINGLE_DEFAULT", null));
            hashSet.add(Pair.create("MULTIPROCESSMMKV_MULTI_DEFAULT", null));
            hashSet.add(Pair.create("_webview_web_prefetcher_info", null));
        }
        f182467p = new ArrayMap();
    }

    public r4(String str, String str2, int i16, MMKV mmkv) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f182471g = reentrantReadWriteLock.readLock();
        this.f182472h = reentrantReadWriteLock.writeLock();
        this.f182468d = mmkv;
        this.f182469e = Pair.create(str, str2);
        this.f182470f = i16;
    }

    public static r4 E(String str, int i16, int i17) throws NoSuchAlgorithmException {
        return J(str, vj0.b.e() + rj.k.g(("mm" + i16).getBytes()) + "/mmkv_private", i17, null);
    }

    public static MMKV F(String str, String str2, int i16) {
        try {
            return MMKV.mmkvWithID(str, i16, null, str2);
        } catch (IllegalArgumentException unused) {
            m2.e("MicroMsg.MultiProcessMMKV", "getCoreMMKV mode error name : %s ,mode : %d", str, Integer.valueOf(i16));
            ql3.f.INSTANCE.idkeyStat(941L, 150L, 1L, true);
            return i16 == 2 ? MMKV.mmkvWithID(str, 1, null, str2) : MMKV.mmkvWithID(str, i16, null, str2);
        }
    }

    public static r4 G() {
        return I("MULTIPROCESSMMKV_MULTI_DEFAULT", 2, MMKV.defaultMMKV(2, null));
    }

    public static r4 H(String str) {
        return I(str, 2, null);
    }

    public static r4 I(String str, int i16, MMKV mmkv) {
        if (!x8.K0(str) && !x8.D0(str, "MULTIPROCESSMMKV_PERSERVED_NAME")) {
            return J(str, null, i16, mmkv);
        }
        m2.j("MicroMsg.MultiProcessMMKV", "getMMKV name is illegal", null);
        return null;
    }

    public static r4 J(String str, String str2, int i16, MMKV mmkv) {
        ReentrantLock reentrantLock;
        boolean z16;
        Pair pairCreate = Pair.create(str, str2);
        r4 r4VarK = K(pairCreate, i16);
        if (r4VarK == null) {
            Map map = f182467p;
            synchronized (map) {
                ArrayMap arrayMap = (ArrayMap) map;
                reentrantLock = (ReentrantLock) arrayMap.get(pairCreate);
                z16 = true;
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock(true);
                    arrayMap.put(pairCreate, reentrantLock);
                }
            }
            try {
                reentrantLock.lock();
                r4 r4VarK2 = K(pairCreate, i16);
                if (r4VarK2 != null) {
                    return r4VarK2;
                }
                r4VarK = mmkv == null ? new r4(str, str2, i16, F(str, str2, i16)) : new r4(str, str2, i16, mmkv);
                long jT = r4VarK.T();
                if (jT > 1048576) {
                    m2.e("MicroMsg.MultiProcessMMKV", "MMKV file is too big, name : %s, path : %s, size : %d, please contact with leafjia", str, str2, Long.valueOf(jT));
                    if (jT <= 5242880) {
                        ql3.f.INSTANCE.idkeyStat(941L, 10L, 1L, true);
                    } else if (jT <= 10485760) {
                        ql3.f.INSTANCE.idkeyStat(941L, 11L, 1L, true);
                    } else if (jT <= DownloadHelper.SAVE_LENGTH) {
                        ql3.f.INSTANCE.idkeyStat(941L, 12L, 1L, true);
                    } else {
                        ql3.f.INSTANCE.idkeyStat(941L, 13L, 1L, true);
                    }
                    ql3.f fVar = ql3.f.INSTANCE;
                    fVar.c(18378, str, Long.valueOf(jT));
                    if (jT > 5242880) {
                        fVar.idkeyStat(941L, 100L, 1L, true);
                        m2.j("MicroMsg.MultiProcessMMKV", "start to trim, before size : %d", Long.valueOf(jT));
                        r4VarK.V();
                        m2.j("MicroMsg.MultiProcessMMKV", "trim is over, after size : %d", Long.valueOf(r4VarK.T()));
                        if (jT > 52428800) {
                            fVar.c(24632, str, 3, Long.valueOf(jT), Long.valueOf(r4VarK.T()), z.f182620e);
                        }
                    }
                }
                if (!f182465n || f182466o == null || ((HashSet) f182463i).contains(pairCreate)) {
                    z16 = false;
                }
                if (z16) {
                    f182466o.put(pairCreate, r4VarK);
                    ((ConcurrentHashMap) f182464m).put(pairCreate, r4VarK);
                } else {
                    ((ConcurrentHashMap) f182464m).put(pairCreate, r4VarK);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        return r4VarK;
    }

    public static r4 K(Pair pair, int i16) {
        boolean z16 = f182465n;
        rj.l lVar = f182466o;
        boolean z17 = (!z16 || lVar == null || ((HashSet) f182463i).contains(pair)) ? false : true;
        Map map = f182464m;
        if (!z17) {
            return (r4) ((ConcurrentHashMap) map).get(pair);
        }
        r4 r4Var = (r4) lVar.get(pair);
        if (r4Var != null) {
            return r4Var;
        }
        r4 r4Var2 = (r4) ((ConcurrentHashMap) map).get(pair);
        if (r4Var2 == null) {
            return r4Var2;
        }
        ReentrantReadWriteLock.ReadLock readLock = r4Var2.f182471g;
        readLock.lock();
        r4Var2.c(pair);
        lVar.put(pair, r4Var2);
        readLock.unlock();
        return r4Var2;
    }

    public static r4 L(String str) {
        r4 r4VarH = H(str);
        U(a3.f181960a.getSharedPreferences(str, 4), r4VarH);
        return r4VarH;
    }

    public static r4 M(String str) {
        return I(str, 1, null);
    }

    public static boolean Q(String str) {
        try {
            return J("MULTIPROCESSMMKV_PERSERVED_NAME", null, 2, null).i(str, false);
        } catch (Throwable unused) {
            MMKV.class.getClassLoader();
            eo.d0.n("mmkv");
            return J("MULTIPROCESSMMKV_PERSERVED_NAME", null, 2, null).i(str, false);
        }
    }

    public static int U(SharedPreferences sharedPreferences, r4 r4Var) {
        if (sharedPreferences == null || r4Var == null) {
            return 0;
        }
        Pair pair = r4Var.f182469e;
        String str = (String) pair.first;
        if (x8.K0(str)) {
            return 0;
        }
        m2.j("MicroMsg.MultiProcessMMKV", "transport2MMKV, name : %s", str);
        if (Q(str)) {
            m2.j("MicroMsg.MultiProcessMMKV", "%s transport2MMKV has Done, return", str);
            return 0;
        }
        J("MULTIPROCESSMMKV_PERSERVED_NAME", null, 2, null).C(str, true);
        ql3.f.INSTANCE.idkeyStat(941L, 2L, 1L, true);
        if (!r4Var.P()) {
            return r4Var.f182468d.importFromSharedPreferences(sharedPreferences);
        }
        ReentrantReadWriteLock.ReadLock readLock = r4Var.f182471g;
        readLock.lock();
        r4Var.c(pair);
        int iImportFromSharedPreferences = r4Var.f182468d.importFromSharedPreferences(sharedPreferences);
        readLock.unlock();
        return iImportFromSharedPreferences;
    }

    public boolean A(String str, String str2) {
        if (!O(str, str2)) {
            return false;
        }
        if (!P()) {
            return this.f182468d.encode(str, str2);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        boolean zEncode = this.f182468d.encode(str, str2);
        readLock.unlock();
        return zEncode;
    }

    public boolean B(String str, Set set) {
        if (!O(str, set)) {
            return false;
        }
        if (!P()) {
            return this.f182468d.encode(str, (Set<String>) set);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        boolean zEncode = this.f182468d.encode(str, (Set<String>) set);
        readLock.unlock();
        return zEncode;
    }

    public boolean C(String str, boolean z16) {
        if (!O(str, Boolean.valueOf(z16))) {
            return false;
        }
        if (!P()) {
            return this.f182468d.encode(str, z16);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        boolean zEncode = this.f182468d.encode(str, z16);
        readLock.unlock();
        return zEncode;
    }

    public boolean D(String str, byte[] bArr) {
        if (!O(str, bArr)) {
            return false;
        }
        if (!P()) {
            return this.f182468d.encode(str, bArr);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        boolean zEncode = this.f182468d.encode(str, bArr);
        readLock.unlock();
        return zEncode;
    }

    public final boolean N() {
        String strMmapID;
        if (P()) {
            ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
            readLock.lock();
            String strMmapID2 = this.f182468d.mmapID();
            readLock.unlock();
            strMmapID = strMmapID2;
        } else {
            strMmapID = this.f182468d.mmapID();
        }
        return strMmapID == null;
    }

    public final boolean O(String str, Object obj) {
        return (x8.K0(str) || obj == null || x8.K0((String) this.f182469e.first)) ? false : true;
    }

    public boolean P() {
        return f182465n && f182466o != null;
    }

    public void R(String str) {
        if (!P()) {
            this.f182468d.removeValueForKey(str);
            return;
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        this.f182468d.removeValueForKey(str);
        readLock.unlock();
    }

    public void S(String[] strArr) {
        if (!P()) {
            this.f182468d.removeValuesForKeys(strArr);
            return;
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        this.f182468d.removeValuesForKeys(strArr);
        readLock.unlock();
    }

    public long T() {
        if (!P()) {
            return this.f182468d.totalSize();
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        long j16 = this.f182468d.totalSize();
        readLock.unlock();
        return j16;
    }

    public void V() {
        if (!P()) {
            this.f182468d.trim();
            return;
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        this.f182468d.trim();
        readLock.unlock();
    }

    public long a() {
        if (!P()) {
            return this.f182468d.actualSize();
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        long jActualSize = this.f182468d.actualSize();
        readLock.unlock();
        return jActualSize;
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
    }

    public String[] b() {
        if (!P()) {
            return this.f182468d.allKeys();
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        String[] strArrAllKeys = this.f182468d.allKeys();
        readLock.unlock();
        return strArrAllKeys;
    }

    public final void c(Pair pair) {
        if (f182463i.contains(pair)) {
            return;
        }
        rj.l lVar = f182466o;
        lVar.m(pair);
        if (N()) {
            ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
            readLock.unlock();
            ReentrantReadWriteLock.WriteLock writeLock = this.f182472h;
            writeLock.lock();
            if (N()) {
                m2.e("MicroMsg.MultiProcessMMKV", "MMKV : %s has bean closed, reopen now, my hashcode = %d, core mmkv hashcode = %d ", pair.first, Integer.valueOf(hashCode()), Integer.valueOf(this.f182468d.hashCode()));
                Pair pair2 = this.f182469e;
                this.f182468d = F((String) pair2.first, (String) pair2.second, this.f182470f);
                m2.e("MicroMsg.MultiProcessMMKV", "MMKV : %s has bean closed, reopen done", pair.first);
                lVar.put(pair, this);
                m2.e("MicroMsg.MultiProcessMMKV", "MMKV : %s checkReopen done", pair.first);
            }
            readLock.lock();
            writeLock.unlock();
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        if (P()) {
            ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
            readLock.lock();
            c(this.f182469e);
            this.f182468d.clear();
            readLock.unlock();
        } else {
            this.f182468d.clear();
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        return true;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        if (!P()) {
            return this.f182468d.contains(str);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        boolean zContains = this.f182468d.contains(str);
        readLock.unlock();
        return zContains;
    }

    public void d() {
        if (!P()) {
            this.f182468d.clearAll();
            return;
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        this.f182468d.clearAll();
        readLock.unlock();
    }

    public void e() {
        if (!P()) {
            this.f182468d.clearMemoryCache();
            return;
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        this.f182468d.clearMemoryCache();
        readLock.unlock();
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this;
    }

    public boolean f(String str) {
        if (!P()) {
            return this.f182468d.containsKey(str);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        boolean zContainsKey = this.f182468d.containsKey(str);
        readLock.unlock();
        return zContainsKey;
    }

    public void finalize() {
    }

    public long g() {
        if (!P()) {
            return this.f182468d.count();
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        long jCount = this.f182468d.count();
        readLock.unlock();
        return jCount;
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        if (!P()) {
            return this.f182468d.getAll();
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        Map<String, ?> all = this.f182468d.getAll();
        readLock.unlock();
        return all;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z16) {
        if (!P()) {
            return this.f182468d.getBoolean(str, z16);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        boolean z17 = this.f182468d.getBoolean(str, z16);
        readLock.unlock();
        return z17;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f16) {
        if (!P()) {
            return this.f182468d.getFloat(str, f16);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        float f17 = this.f182468d.getFloat(str, f16);
        readLock.unlock();
        return f17;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i16) {
        if (!P()) {
            return this.f182468d.getInt(str, i16);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        int i17 = this.f182468d.getInt(str, i16);
        readLock.unlock();
        return i17;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j16) {
        if (!P()) {
            return this.f182468d.getLong(str, j16);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        long j17 = this.f182468d.getLong(str, j16);
        readLock.unlock();
        return j17;
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        if (!P()) {
            return this.f182468d.getString(str, str2);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        String string = this.f182468d.getString(str, str2);
        readLock.unlock();
        return string;
    }

    @Override // android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        if (!P()) {
            return this.f182468d.getStringSet(str, set);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        Set<String> stringSet = this.f182468d.getStringSet(str, set);
        readLock.unlock();
        return stringSet;
    }

    public boolean h(String str) {
        if (!P()) {
            return this.f182468d.decodeBool(str);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        boolean zDecodeBool = this.f182468d.decodeBool(str);
        readLock.unlock();
        return zDecodeBool;
    }

    public boolean i(String str, boolean z16) {
        if (!P()) {
            return this.f182468d.decodeBool(str, z16);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        boolean zDecodeBool = this.f182468d.decodeBool(str, z16);
        readLock.unlock();
        return zDecodeBool;
    }

    public byte[] j(String str) {
        if (!P()) {
            return this.f182468d.decodeBytes(str);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        byte[] bArrDecodeBytes = this.f182468d.decodeBytes(str);
        readLock.unlock();
        return bArrDecodeBytes;
    }

    public float k(String str) {
        if (!P()) {
            return this.f182468d.decodeFloat(str);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        float fDecodeFloat = this.f182468d.decodeFloat(str);
        readLock.unlock();
        return fDecodeFloat;
    }

    public float l(String str, float f16) {
        if (!P()) {
            return this.f182468d.decodeFloat(str, f16);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        float fDecodeFloat = this.f182468d.decodeFloat(str, f16);
        readLock.unlock();
        return fDecodeFloat;
    }

    public int m(String str) {
        if (!P()) {
            return this.f182468d.decodeInt(str);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        int iDecodeInt = this.f182468d.decodeInt(str);
        readLock.unlock();
        return iDecodeInt;
    }

    public int n(String str, int i16) {
        if (!P()) {
            return this.f182468d.decodeInt(str, i16);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        int iDecodeInt = this.f182468d.decodeInt(str, i16);
        readLock.unlock();
        return iDecodeInt;
    }

    public long o(String str) {
        if (!P()) {
            return this.f182468d.decodeLong(str);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        long jDecodeLong = this.f182468d.decodeLong(str);
        readLock.unlock();
        return jDecodeLong;
    }

    public long p(String str, long j16) {
        if (!P()) {
            return this.f182468d.decodeLong(str, j16);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        long jDecodeLong = this.f182468d.decodeLong(str, j16);
        readLock.unlock();
        return jDecodeLong;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z16) {
        if (!O(str, Boolean.valueOf(z16))) {
            return this;
        }
        if (P()) {
            ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
            readLock.lock();
            c(this.f182469e);
            this.f182468d.putBoolean(str, z16);
            readLock.unlock();
        } else {
            this.f182468d.putBoolean(str, z16);
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f16) {
        if (!O(str, Float.valueOf(f16))) {
            return this;
        }
        if (P()) {
            ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
            readLock.lock();
            c(this.f182469e);
            this.f182468d.putFloat(str, f16);
            readLock.unlock();
        } else {
            this.f182468d.putFloat(str, f16);
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i16) {
        if (!O(str, Integer.valueOf(i16))) {
            return this;
        }
        if (P()) {
            ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
            readLock.lock();
            c(this.f182469e);
            this.f182468d.putInt(str, i16);
            readLock.unlock();
        } else {
            this.f182468d.putInt(str, i16);
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j16) {
        if (!O(str, Long.valueOf(j16))) {
            return this;
        }
        if (P()) {
            ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
            readLock.lock();
            c(this.f182469e);
            this.f182468d.putLong(str, j16);
            readLock.unlock();
        } else {
            this.f182468d.putLong(str, j16);
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        if (!O(str, str2)) {
            return this;
        }
        if (P()) {
            ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
            readLock.lock();
            c(this.f182469e);
            this.f182468d.putString(str, str2);
            readLock.unlock();
        } else {
            this.f182468d.putString(str, str2);
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set set) {
        if (!O(str, set)) {
            return this;
        }
        if (P()) {
            ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
            readLock.lock();
            c(this.f182469e);
            this.f182468d.putStringSet(str, set);
            readLock.unlock();
        } else {
            this.f182468d.putStringSet(str, set);
        }
        return this;
    }

    public Parcelable q(String str, Class cls) {
        if (!P()) {
            return this.f182468d.decodeParcelable(str, cls);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        Parcelable parcelableDecodeParcelable = this.f182468d.decodeParcelable(str, cls);
        readLock.unlock();
        return parcelableDecodeParcelable;
    }

    public Parcelable r(String str, Class cls, Parcelable parcelable) {
        if (!P()) {
            return this.f182468d.decodeParcelable(str, cls, parcelable);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        Parcelable parcelableDecodeParcelable = this.f182468d.decodeParcelable(str, cls, parcelable);
        readLock.unlock();
        return parcelableDecodeParcelable;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        if (P()) {
            ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
            readLock.lock();
            c(this.f182469e);
            this.f182468d.remove(str);
            readLock.unlock();
        } else {
            this.f182468d.remove(str);
        }
        return this;
    }

    public String s(String str) {
        if (!P()) {
            return this.f182468d.decodeString(str);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        String strDecodeString = this.f182468d.decodeString(str);
        readLock.unlock();
        return strDecodeString;
    }

    public String t(String str, String str2) {
        if (!P()) {
            return this.f182468d.decodeString(str, str2);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        String strDecodeString = this.f182468d.decodeString(str, str2);
        readLock.unlock();
        return strDecodeString;
    }

    public Set u(String str) {
        if (!P()) {
            return this.f182468d.decodeStringSet(str);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        Set<String> setDecodeStringSet = this.f182468d.decodeStringSet(str);
        readLock.unlock();
        return setDecodeStringSet;
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    public Set v(String str, Set set) {
        if (!P()) {
            return this.f182468d.decodeStringSet(str, (Set<String>) set);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        Set<String> setDecodeStringSet = this.f182468d.decodeStringSet(str, (Set<String>) set);
        readLock.unlock();
        return setDecodeStringSet;
    }

    public boolean w(String str, float f16) {
        if (!O(str, Float.valueOf(f16))) {
            return false;
        }
        if (!P()) {
            return this.f182468d.encode(str, f16);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        boolean zEncode = this.f182468d.encode(str, f16);
        readLock.unlock();
        return zEncode;
    }

    public boolean x(String str, int i16) {
        if (!O(str, Integer.valueOf(i16))) {
            return false;
        }
        if (!P()) {
            return this.f182468d.encode(str, i16);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        boolean zEncode = this.f182468d.encode(str, i16);
        readLock.unlock();
        return zEncode;
    }

    public boolean y(String str, long j16) {
        if (!O(str, Long.valueOf(j16))) {
            return false;
        }
        if (!P()) {
            return this.f182468d.encode(str, j16);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        boolean zEncode = this.f182468d.encode(str, j16);
        readLock.unlock();
        return zEncode;
    }

    public boolean z(String str, Parcelable parcelable) {
        if (!O(str, parcelable)) {
            return false;
        }
        if (!P()) {
            return this.f182468d.encode(str, parcelable);
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f182471g;
        readLock.lock();
        c(this.f182469e);
        boolean zEncode = this.f182468d.encode(str, parcelable);
        readLock.unlock();
        return zEncode;
    }
}
