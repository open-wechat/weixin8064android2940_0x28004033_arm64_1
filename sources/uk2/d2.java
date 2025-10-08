package uk2;

import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.r5;

/* loaded from: classes3.dex */
public final class d2 implements j11.v0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tb2.e f373644a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j11.w0 f373645b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f373646c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f373647d;

    public d2(tb2.e eVar, j11.w0 w0Var, long j16, boolean z16) {
        this.f373644a = eVar;
        this.f373645b = w0Var;
        this.f373646c = j16;
        this.f373647d = z16;
    }

    @Override // j11.v0
    public void a(int i16, String str) {
        e2 e2Var = e2.f373655a;
        com.tencent.mm.sdk.platformtools.m2.j("MiniProgramPreloadHelper", "prerender mini pro fail,errCode:" + i16 + ",errMsg:" + str, null);
        if (this.f373647d) {
            e2Var.c(this.f373645b);
            com.tencent.mm.sdk.platformtools.m2.j("MiniProgramPreloadHelper", "[prepareEnv]", null);
            ((h4) bv4.n0.c(h4.class)).ze(r5.f83600x);
            e2.f373656b = true;
        }
        tb2.e eVar = this.f373644a;
        if (eVar != null) {
            j2.f373767a.a(eVar, this.f373645b, this.f373646c, System.currentTimeMillis());
        }
    }

    @Override // j11.v0
    public void onSuccess() {
        e2 e2Var = e2.f373655a;
        com.tencent.mm.sdk.platformtools.m2.j("MiniProgramPreloadHelper", "prerender mini pro success!", null);
        tb2.e eVar = this.f373644a;
        if (eVar != null) {
            j2.f373767a.a(eVar, this.f373645b, this.f373646c, System.currentTimeMillis());
        }
    }
}
