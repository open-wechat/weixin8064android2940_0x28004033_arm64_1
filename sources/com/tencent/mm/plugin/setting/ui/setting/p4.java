package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public final class p4 implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f151895a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f151896b;

    public p4(boolean z16, di5.l lVar) {
        this.f151895a = z16;
        this.f151896b = lVar;
    }

    @Override // i90.t0
    public void a() {
        di5.l lVar = this.f151896b;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
    }

    @Override // i90.t0
    public void onSuccess() {
        nt0.w1.k();
        SettingManageFindMoreDetailUI.f150833x.a(this.f151895a);
        di5.l lVar = this.f151896b;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }
}
