package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public class xf implements cg {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f152192a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f152193b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zf f152194c;

    public xf(zf zfVar, long j16, long j17) {
        this.f152194c = zfVar;
        this.f152192a = j16;
        this.f152193b = j17;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.cg
    public void a(boolean z16) {
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "showTipDialog, yes.", null);
            yp3.k0.a(this.f152194c.f152269d, 1, 1, this.f152192a, this.f152193b, new wf(this), false);
        }
    }
}
