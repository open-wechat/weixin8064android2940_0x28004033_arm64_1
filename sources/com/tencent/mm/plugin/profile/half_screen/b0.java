package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f144656d;

    /* renamed from: e */
    public final /* synthetic */ ModImageDescriptionUI f144657e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(kotlin.jvm.internal.h0 h0Var, ModImageDescriptionUI modImageDescriptionUI) {
        super(0);
        this.f144656d = h0Var;
        this.f144657e = modImageDescriptionUI;
    }

    @Override // di5.a
    public Object invoke() {
        kotlin.jvm.internal.h0 h0Var = this.f144656d;
        if (h0Var.f292782d == null) {
            ModImageDescriptionUI modImageDescriptionUI = this.f144657e;
            h0Var.f292782d = tw4.e1.P(modImageDescriptionUI, modImageDescriptionUI.getString(R.string.yv), modImageDescriptionUI.getString(R.string.gga), true, true, null);
        }
        return oh5.f0.f319900a;
    }
}
