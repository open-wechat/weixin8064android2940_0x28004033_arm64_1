package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public final class v4 implements yp3.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingManageFindMoreDetailUI f152108a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f152109b;

    public v4(SettingManageFindMoreDetailUI settingManageFindMoreDetailUI, boolean z16) {
        this.f152108a = settingManageFindMoreDetailUI;
        this.f152109b = z16;
    }

    @Override // yp3.j0
    public boolean a() {
        return this.f152109b;
    }

    @Override // yp3.j0
    public void b(boolean z16) {
        SettingManageFindMoreDetailUI activity = this.f152108a;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(zp3.k.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        zp3.l lVarI3 = ((zp3.k) c1VarA).I3("ITEM_KEY_IS_SHOW");
        zp3.w wVar = lVarI3 instanceof zp3.w ? (zp3.w) lVarI3 : null;
        if (wVar != null) {
            wVar.b(z16);
        }
    }
}
