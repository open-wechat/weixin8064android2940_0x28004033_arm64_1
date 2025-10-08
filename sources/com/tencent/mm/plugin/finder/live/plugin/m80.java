package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class m80 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ q80 f107415d;

    public m80(q80 q80Var) {
        this.f107415d = q80Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSubtitlePlugin", "isOpenSubtitleData " + bool, null);
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        q80 q80Var = this.f107415d;
        q80Var.getClass();
        md2.k4.f304092a.L0().putInt(q80Var.x1(), zBooleanValue ? 1 : 0);
        if (kotlin.jvm.internal.o.b(bool, Boolean.FALSE)) {
            q80.s1(q80Var);
        }
    }
}
