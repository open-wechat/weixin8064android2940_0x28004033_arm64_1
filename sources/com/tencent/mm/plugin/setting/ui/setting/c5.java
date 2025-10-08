package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public final class c5 implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f151439a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SettingManageFindMoreDetailUI f151440b;

    public c5(boolean z16, SettingManageFindMoreDetailUI settingManageFindMoreDetailUI) {
        this.f151439a = z16;
        this.f151440b = settingManageFindMoreDetailUI;
    }

    @Override // i90.t0
    public void a() {
        SettingManageFindMoreDetailUI activity = this.f151440b;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(zp3.k.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        zp3.l lVarI3 = ((zp3.k) c1VarA).I3("ITEM_KEY_IS_SHOW");
        zp3.w wVar = lVarI3 instanceof zp3.w ? (zp3.w) lVarI3 : null;
        boolean z16 = this.f151439a;
        if (wVar != null) {
            wVar.b(!z16);
        }
        SettingManageFindMoreDetailUI.L6(activity, !z16);
    }

    @Override // i90.t0
    public void onSuccess() {
        nt0.w1.k();
        q4 q4Var = SettingManageFindMoreDetailUI.f150833x;
        SettingManageFindMoreDetailUI settingManageFindMoreDetailUI = this.f151440b;
        boolean z16 = this.f151439a;
        settingManageFindMoreDetailUI.R6(z16, 16777216L, 53);
        settingManageFindMoreDetailUI.f150842p.put(8, Integer.valueOf(z16 ? 1 : 0));
    }
}
