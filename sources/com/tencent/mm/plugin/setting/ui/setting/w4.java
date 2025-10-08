package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public final class w4 implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f152146a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SettingManageFindMoreDetailUI f152147b;

    public w4(boolean z16, SettingManageFindMoreDetailUI settingManageFindMoreDetailUI) {
        this.f152146a = z16;
        this.f152147b = settingManageFindMoreDetailUI;
    }

    @Override // i90.t0
    public void a() {
        SettingManageFindMoreDetailUI activity = this.f152147b;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(zp3.k.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        zp3.l lVarI3 = ((zp3.k) c1VarA).I3("ITEM_KEY_IS_SHOW");
        zp3.w wVar = lVarI3 instanceof zp3.w ? (zp3.w) lVarI3 : null;
        boolean z16 = this.f152146a;
        if (wVar != null) {
            wVar.b(!z16);
        }
        SettingManageFindMoreDetailUI.L6(activity, !z16);
    }

    @Override // i90.t0
    public void onSuccess() {
        nt0.w1.k();
        SettingManageFindMoreDetailUI settingManageFindMoreDetailUI = this.f152147b;
        boolean z16 = this.f152146a;
        settingManageFindMoreDetailUI.R6(z16, 34359738368L, 57);
        settingManageFindMoreDetailUI.f150842p.put(11, Integer.valueOf(z16 ? 1 : 0));
    }
}
