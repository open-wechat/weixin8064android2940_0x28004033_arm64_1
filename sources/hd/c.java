package hd;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.plugin.appbrand.utils.c3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import fk.k1;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class c implements c3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f260575a;

    /* renamed from: b, reason: collision with root package name */
    public final String f260576b;

    /* renamed from: c, reason: collision with root package name */
    public final long f260577c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f260578d = false;

    /* renamed from: e, reason: collision with root package name */
    public k1 f260579e = null;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicInteger f260580f = new AtomicInteger(2);

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f260581g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f260582h;

    public c(a aVar, String str, String str2, long j16, int i16, boolean z16) {
        this.f260582h = aVar;
        this.f260581g = i16;
        this.f260577c = j16;
        this.f260575a = str;
        this.f260576b = str2;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c3
    public void a(k1 k1Var) {
        this.f260579e = k1Var;
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void b(String str) {
        m2.e("Luggage.AppBrandGameServiceLogicImp", "Inject SDK WAGame Script Failed: %s", str);
        this.f260582h.getClass();
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(778L, 14L, 1L, false);
        this.f260578d = false;
        c();
    }

    public final void c() {
        if (this.f260580f.decrementAndGet() == 0) {
            k1 k1Var = this.f260579e;
            long j16 = k1Var == null ? this.f260577c : k1Var.f230023a;
            long jCurrentTimeMillis = k1Var == null ? System.currentTimeMillis() : k1Var.f230024b;
            com.tencent.luggage.sdk.jsapi.component.n nVar = new com.tencent.luggage.sdk.jsapi.component.n();
            String str = this.f260575a;
            nVar.f28882i = str;
            String str2 = this.f260576b;
            nVar.f28883j = str2;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            nVar.f28884k = str2.length();
            a aVar = this.f260582h;
            x xVar = (x) aVar.F();
            if (xVar != null) {
                xVar.L0(nVar, this.f260578d, j16, jCurrentTimeMillis, this.f260579e);
            }
            aVar.G0(this.f260578d, str, this.f260579e);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void onSuccess(String str) {
        m2.j("Luggage.AppBrandGameServiceLogicImp", "Inject SDK WAGame Script suc: %s, filelen: %d", str, Integer.valueOf(this.f260581g));
        this.f260582h.getClass();
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(778L, 15L, 1L, false);
        this.f260578d = true;
        c();
    }
}
