package i61;

import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.plugin.appbrand.page.kd;

/* loaded from: classes8.dex */
public class e implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.c {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f267201a;

    /* renamed from: b */
    public final /* synthetic */ boolean f267202b;

    /* renamed from: c */
    public final /* synthetic */ int f267203c;

    /* renamed from: d */
    public final /* synthetic */ kd f267204d;

    public e(f fVar, com.tencent.mm.plugin.appbrand.jsapi.t tVar, boolean z16, int i16, kd kdVar) {
        this.f267201a = tVar;
        this.f267202b = z16;
        this.f267203c = i16;
        this.f267204d = kdVar;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.c
    public void c(int i16) {
        com.tencent.mm.plugin.appbrand.jsapi.s sVarQ = this.f267201a.q(this.f267202b);
        ((ba) sVarQ).i(this.f267203c, this.f267204d, i16);
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.c
    public void i() {
        ((ba) this.f267201a.q(this.f267202b)).j(this.f267203c);
    }
}
