package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public final class g5 implements i90.s0 {

    /* renamed from: a */
    public final /* synthetic */ boolean f151597a;

    /* renamed from: b */
    public final /* synthetic */ int f151598b;

    /* renamed from: c */
    public final /* synthetic */ SettingManageFindMoreDetailUI f151599c;

    /* renamed from: d */
    public final /* synthetic */ i90.s0 f151600d;

    public g5(boolean z16, int i16, SettingManageFindMoreDetailUI settingManageFindMoreDetailUI, i90.s0 s0Var) {
        this.f151597a = z16;
        this.f151598b = i16;
        this.f151599c = settingManageFindMoreDetailUI;
        this.f151600d = s0Var;
    }

    @Override // i90.s0
    public void a() {
        SettingManageFindMoreDetailUI activity = this.f151599c;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(zp3.k.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        zp3.l lVarI3 = ((zp3.k) c1VarA).I3("ITEM_KEY_IS_SHOW");
        zp3.w wVar = lVarI3 instanceof zp3.w ? (zp3.w) lVarI3 : null;
        boolean z16 = this.f151597a;
        if (wVar != null) {
            wVar.b(!z16);
        }
        SettingManageFindMoreDetailUI.L6(activity, !z16);
        i90.s0 s0Var = this.f151600d;
        if (s0Var != null) {
            s0Var.a();
        }
    }

    @Override // i90.s0
    public void onSuccess() {
        SettingManageFindMoreDetailUI settingManageFindMoreDetailUI = this.f151599c;
        boolean z16 = this.f151597a;
        int i16 = this.f151598b;
        if (i16 == 3) {
            if (z16) {
                settingManageFindMoreDetailUI.R6(z16, 2097152L, 50);
            } else {
                settingManageFindMoreDetailUI.getClass();
                ((com.tencent.mm.plugin.websearch.r1) ((mh4.b1) bv4.n0.c(mh4.b1.class))).aa();
                settingManageFindMoreDetailUI.R6(z16, 2097152L, 50);
            }
        } else if (i16 == 10) {
            q4 q4Var = SettingManageFindMoreDetailUI.f150833x;
            settingManageFindMoreDetailUI.P6(z16);
        } else if (i16 == 11) {
            settingManageFindMoreDetailUI.R6(z16, 34359738368L, 57);
        } else if (i16 == 8) {
            q4 q4Var2 = SettingManageFindMoreDetailUI.f150833x;
            settingManageFindMoreDetailUI.R6(z16, 16777216L, 53);
        } else if (i16 == 7) {
            q4 q4Var3 = SettingManageFindMoreDetailUI.f150833x;
            settingManageFindMoreDetailUI.R6(z16, 8388608L, 52);
        }
        q4 q4Var4 = SettingManageFindMoreDetailUI.f150833x;
        if (i16 >= 0) {
            settingManageFindMoreDetailUI.f150842p.put(Integer.valueOf(i16), Integer.valueOf(z16 ? 1 : 0));
        } else {
            settingManageFindMoreDetailUI.getClass();
        }
        i90.s0 s0Var = this.f151600d;
        if (s0Var != null) {
            s0Var.onSuccess();
        }
    }
}
