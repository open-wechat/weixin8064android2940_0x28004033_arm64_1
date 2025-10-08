package k41;

import android.text.TextUtils;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes8.dex */
public class m {

    /* renamed from: e, reason: collision with root package name */
    public static final m f286144e = new m(0, "", f51.f.f225946a, null);

    /* renamed from: f, reason: collision with root package name */
    public static final m f286145f = new m(-1, "fail:internal error", f51.c.H, null);

    /* renamed from: g, reason: collision with root package name */
    public static final m f286146g;

    /* renamed from: h, reason: collision with root package name */
    public static final m f286147h;

    /* renamed from: i, reason: collision with root package name */
    public static final m f286148i;

    /* renamed from: j, reason: collision with root package name */
    public static final m f286149j;

    /* renamed from: k, reason: collision with root package name */
    public static final m f286150k;

    /* renamed from: l, reason: collision with root package name */
    public static final m f286151l;

    /* renamed from: m, reason: collision with root package name */
    public static final m f286152m;

    /* renamed from: n, reason: collision with root package name */
    public static final m f286153n;

    /* renamed from: o, reason: collision with root package name */
    public static final m f286154o;

    /* renamed from: p, reason: collision with root package name */
    public static final m f286155p;

    /* renamed from: q, reason: collision with root package name */
    public static final m f286156q;

    /* renamed from: r, reason: collision with root package name */
    public static final m f286157r;

    /* renamed from: s, reason: collision with root package name */
    public static final m f286158s;

    /* renamed from: t, reason: collision with root package name */
    public static final m f286159t;

    /* renamed from: u, reason: collision with root package name */
    public static final m f286160u;

    /* renamed from: v, reason: collision with root package name */
    public static final m f286161v;

    /* renamed from: w, reason: collision with root package name */
    public static final m f286162w;

    /* renamed from: x, reason: collision with root package name */
    public static final m f286163x;

    /* renamed from: a, reason: collision with root package name */
    public final int f286164a;

    /* renamed from: b, reason: collision with root package name */
    public final String f286165b;

    /* renamed from: c, reason: collision with root package name */
    public final f51.d f286166c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f286167d;

    static {
        f51.d dVar = f51.c.f225914d;
        f286146g = new m(-1, "fail:internal error", dVar, null);
        f286147h = new m(10000, "fail:not init", f51.c.f225911a, null);
        f286148i = new m(10001, "fail:not available", f51.c.f225912b, null);
        f286149j = new m(CodecError.CONFIG_SURFACE_NOT_VALID, "fail:no service", f51.c.f225913c, null);
        f286150k = new m(10005, "fail:no characteristic", f51.c.f225910J, null);
        f286151l = new m(10006, "fail:no connection", f51.c.K, null);
        f51.d dVar2 = f51.c.L;
        f286152m = new m(CdnLogic.kMediaTypeFavoriteBigFile, "fail:property not support", dVar2, null);
        f286153n = new m(10008, "fail:system error", dVar, null);
        f286154o = new m(10009, "fail:system not support", f51.c.f225915e, null);
        f286155p = new m(10008, "fail:no descriptor", dVar, null);
        f286156q = new m(10008, "fail:fail to set descriptor", dVar, null);
        f286157r = new m(10008, "fail:fail to write descriptor", dVar, null);
        f286158s = new m(10012, "fail:operate time out", f51.c.M, null);
        f286159t = new m(-1, "fail:already connect", f51.c.N, null);
        f286160u = new m(10013, "fail:invalid data", f51.f.f225952g, null);
        f286161v = new m(10014, "fail:need pin", f51.c.P, null);
        f286162w = new m(-1, "fail:location permission is denied", f51.c.O, null);
        f286163x = new m(CdnLogic.kMediaTypeFavoriteBigFile, "fail:The writeType is not supported", dVar2, null);
    }

    public m(int i16, String str, f51.d dVar, Object obj) {
        this.f286164a = i16;
        this.f286165b = str;
        this.f286166c = dVar;
        this.f286167d = obj;
    }

    public static m a(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        f51.d dVar = f51.c.f225914d;
        if (zIsEmpty) {
            return new m(-1, "fail:system error", dVar, null);
        }
        return new m(-1, "fail:system error, " + str, dVar, null);
    }

    public static m b(String str) {
        return new m(10008, "fail:system error, " + str, f51.c.f225914d, null);
    }

    public String toString() {
        return "Result{errCode=" + this.f286164a + ", errMsg='" + this.f286165b + "', errorInfo=" + this.f286166c + ", retObj=" + this.f286167d + '}';
    }
}
