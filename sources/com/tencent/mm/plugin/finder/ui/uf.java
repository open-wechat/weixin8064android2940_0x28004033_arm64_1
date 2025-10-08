package com.tencent.mm.plugin.finder.ui;

import android.widget.ImageView;

/* loaded from: classes9.dex */
public final class uf implements com.tencent.mm.ui.base.preference.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f122162a;

    public uf(b32.s1 s1Var) {
        this.f122162a = s1Var;
    }

    public final void a(String str, ImageView imageView, boolean z16) {
        b32.s1 s1Var = this.f122162a;
        if (s1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderSettingInfoUI", "error self contact is null", null);
            return;
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        kotlin.jvm.internal.o.d(s1Var);
        oe2.w wVar = new oe2.w(s1Var.field_avatarUrl, null, 2, null);
        kotlin.jvm.internal.o.d(imageView);
        dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
    }
}
