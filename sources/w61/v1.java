package w61;

import com.tenpay.tsm.TSMException;
import com.tenpay.tsm.TSMStorage;
import com.tenpay.tsm.TSMTypes;

/* loaded from: classes15.dex */
public final class v1 implements d {

    /* renamed from: i, reason: collision with root package name */
    public static final Object f389161i = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final String f389162d;

    /* renamed from: e, reason: collision with root package name */
    public final String f389163e;

    /* renamed from: f, reason: collision with root package name */
    public final String f389164f;

    /* renamed from: g, reason: collision with root package name */
    public final c f389165g = new u1(this);

    /* renamed from: h, reason: collision with root package name */
    public final b f389166h = new t1(this);

    public v1(String str, String str2, String str3, kotlin.jvm.internal.i iVar) {
        this.f389162d = str;
        this.f389163e = str2;
        this.f389164f = str3;
    }

    public String[] a(String desc, TSMTypes.TSMStorageSM2KeyFormat keyFormat) {
        String[] strArrExportSM2PriKey;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(keyFormat, "keyFormat");
        synchronized (f389161i) {
            TSMStorage.init(this.f389162d, this.f389163e, this.f389164f);
            strArrExportSM2PriKey = TSMStorage.exportSM2PriKey(desc, keyFormat);
            if (strArrExportSM2PriKey == null) {
                throw new TSMException(TSMException.ERR_KV_FILE_NOT_FOUND);
            }
        }
        return strArrExportSM2PriKey;
    }

    public String b(String desc, TSMTypes.TSMStorageSM2KeyFormat keyFormat) {
        String strExportSM2PubKey;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(keyFormat, "keyFormat");
        synchronized (f389161i) {
            TSMStorage.init(this.f389162d, this.f389163e, this.f389164f);
            strExportSM2PubKey = TSMStorage.exportSM2PubKey(desc, keyFormat);
            if (strExportSM2PubKey == null) {
                throw new TSMException(TSMException.ERR_KV_FILE_NOT_FOUND);
            }
        }
        return strExportSM2PubKey;
    }

    public byte[] c(String desc) {
        byte[] bArrExportSM4Key;
        kotlin.jvm.internal.o.g(desc, "desc");
        synchronized (f389161i) {
            TSMStorage.init(this.f389162d, this.f389163e, this.f389164f);
            bArrExportSM4Key = TSMStorage.exportSM4Key(desc);
            if (bArrExportSM4Key == null) {
                throw new TSMException(TSMException.ERR_KV_FILE_NOT_FOUND);
            }
        }
        return bArrExportSM4Key;
    }

    public void d(String desc, String priKey, TSMTypes.TSMStorageSM2KeyFormat keyFormat) {
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(priKey, "priKey");
        kotlin.jvm.internal.o.g(keyFormat, "keyFormat");
        synchronized (f389161i) {
            TSMStorage.init(this.f389162d, this.f389163e, this.f389164f);
            TSMStorage.importSM2PriKey(desc, priKey, keyFormat);
        }
    }

    public void e(String desc, String pubKey, TSMTypes.TSMStorageSM2KeyFormat keyFormat) {
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(pubKey, "pubKey");
        kotlin.jvm.internal.o.g(keyFormat, "keyFormat");
        synchronized (f389161i) {
            TSMStorage.init(this.f389162d, this.f389163e, this.f389164f);
            TSMStorage.importSM2PubKey(desc, pubKey, keyFormat);
        }
    }

    public void f(String desc, byte[] key) {
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(key, "key");
        synchronized (f389161i) {
            TSMStorage.init(this.f389162d, this.f389163e, this.f389164f);
            TSMStorage.importSM4Key(desc, key);
        }
    }

    public void g(String desc, String priKey, TSMTypes.TSMStorageSM2KeyFormat keyFormat) {
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(priKey, "priKey");
        kotlin.jvm.internal.o.g(keyFormat, "keyFormat");
        synchronized (f389161i) {
            TSMStorage.init(this.f389162d, this.f389163e, this.f389164f);
            TSMStorage.updateSM2PriKey(desc, priKey, keyFormat);
        }
    }

    public void h(String desc, String pubKey, TSMTypes.TSMStorageSM2KeyFormat keyFormat) {
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(pubKey, "pubKey");
        kotlin.jvm.internal.o.g(keyFormat, "keyFormat");
        synchronized (f389161i) {
            TSMStorage.init(this.f389162d, this.f389163e, this.f389164f);
            TSMStorage.updateSM2PubKey(desc, pubKey, keyFormat);
        }
    }

    public void i(String desc, byte[] key) {
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(key, "key");
        synchronized (f389161i) {
            TSMStorage.init(this.f389162d, this.f389163e, this.f389164f);
            TSMStorage.updateSM4Key(desc, key);
        }
    }
}
