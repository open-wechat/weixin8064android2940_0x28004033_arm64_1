package com.tencent.mm.plugin.finder.ui;

import android.widget.ImageView;

/* loaded from: classes9.dex */
public final class jf implements com.tencent.mm.ui.base.preference.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderSettingDetailInfoUI f121727a;

    public jf(FinderSettingDetailInfoUI finderSettingDetailInfoUI) {
        this.f121727a = finderSettingDetailInfoUI;
    }

    public void a(String username, ImageView icon, boolean z16) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(icon, "icon");
        FinderSettingDetailInfoUI finderSettingDetailInfoUI = this.f121727a;
        if (finderSettingDetailInfoUI.f121075n == null) {
            com.tencent.mm.sdk.platformtools.m2.e(finderSettingDetailInfoUI.f121069e, "error self contact is null", null);
            return;
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        b32.s1 s1Var = finderSettingDetailInfoUI.f121075n;
        kotlin.jvm.internal.o.d(s1Var);
        dVarA.c(new oe2.w(s1Var.field_avatarUrl, null, 2, null), icon, p1Var.h(oe2.o1.f319029h));
    }
}
