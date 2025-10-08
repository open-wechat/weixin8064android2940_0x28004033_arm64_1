package com.tencent.mm.plugin.finder.viewmodel.component;

import wq4.wc2;

/* loaded from: classes2.dex */
public final class os extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ bu f127313d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f127314e;

    /* renamed from: f */
    public final /* synthetic */ wc2 f127315f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os(bu buVar, c75.s0 s0Var, wc2 wc2Var) {
        super(0);
        this.f127313d = buVar;
        this.f127314e = s0Var;
        this.f127315f = wc2Var;
    }

    @Override // di5.a
    public Object invoke() {
        bu buVar = this.f127313d;
        buVar.getClass();
        StringBuilder sb6 = new StringBuilder("popupSurveyLayout questionStyle=");
        wc2 wc2Var = this.f127315f;
        sb6.append(wc2Var.getInteger(3));
        sb6.append(" questionType=");
        sb6.append(wc2Var.getInteger(4));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb6.toString(), null);
        int integer = wc2Var.getInteger(4);
        c75.s0 s0Var = this.f127314e;
        if (integer == 2) {
            buVar.a4(s0Var, wc2Var, null);
        } else if (wc2Var.getInteger(4) == 1 && wc2Var.getInteger(3) == 2) {
            buVar.b4(s0Var, wc2Var, null);
        } else if (wc2Var.getInteger(4) == 1 && wc2Var.getInteger(3) == 1) {
            buVar.Y3(s0Var, wc2Var, null);
        }
        return oh5.f0.f319900a;
    }
}
