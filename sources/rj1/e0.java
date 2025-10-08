package rj1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class e0 implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f346477a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f346478b;

    public e0(f0 f0Var, di5.l lVar) {
        this.f346477a = f0Var;
        this.f346478b = lVar;
    }

    @Override // i90.t0
    public void a() {
        this.f346477a.getClass();
        m2.j("MicroMsg.BrandServiceImpl", "changeSwitchWechatForStatus2CommonTips onCancelBtn.", null);
        di5.l lVar = this.f346478b;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
    }

    @Override // i90.t0
    public void onSuccess() {
        ((h90.z0) ((i90.u0) bv4.n0.c(i90.u0.class))).aa(true, 256L);
        this.f346477a.getClass();
        m2.j("MicroMsg.BrandServiceImpl", "changeSwitchWechatForStatus2CommonTips onAgreeBtn.", null);
        di5.l lVar = this.f346478b;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }
}
