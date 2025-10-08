package h63;

import com.tencent.mm.plugin.appbrand.jsapi.f5;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class g {

    /* renamed from: l, reason: collision with root package name */
    public final int f259344l;

    /* renamed from: a, reason: collision with root package name */
    public long f259333a = 0;

    /* renamed from: b, reason: collision with root package name */
    public long f259334b = 0;

    /* renamed from: c, reason: collision with root package name */
    public long f259335c = -1;

    /* renamed from: d, reason: collision with root package name */
    public long f259336d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f259337e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f259338f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f259339g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f259340h = 10;

    /* renamed from: i, reason: collision with root package name */
    public boolean f259341i = true;

    /* renamed from: j, reason: collision with root package name */
    public boolean f259342j = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f259343k = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f259345m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f259346n = false;

    public g(boolean z16, int i16) {
        this.f259344l = i16;
    }

    public int a() {
        return this.f259344l == 1 ? f5.CTRL_INDEX : com.tencent.mm.plugin.appbrand.jsapi.nfc.m.CTRL_INDEX;
    }

    public int b() {
        return this.f259344l == 1 ? 20439 : 13836;
    }

    public String c() {
        return hashCode() + "";
    }

    public void d(String str) {
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.idkeyStat(a(), 153L, 1L, false);
        fVar.c(b(), 501, Long.valueOf(x8.i1()), str);
    }

    public void e(String str) {
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.idkeyStat(a(), 152L, 1L, false);
        fVar.c(b(), 500, Long.valueOf(x8.i1()), str);
    }
}
