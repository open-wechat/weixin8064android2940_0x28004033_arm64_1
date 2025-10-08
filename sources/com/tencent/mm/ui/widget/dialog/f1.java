package com.tencent.mm.ui.widget.dialog;

import tw4.h4;
import tw4.m4;

/* loaded from: classes6.dex */
public class f1 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f198398a;

    public f1(h1 h1Var, g1 g1Var) {
        this.f198398a = g1Var;
    }

    public void a(h4 h4Var) {
        g1 g1Var = this.f198398a;
        Object tag = g1Var.f198423f.getTag();
        if ((tag instanceof h4) && h4Var.equals((h4) tag)) {
            g1Var.f198423f.setVisibility(0);
            g1Var.f198423f.setImageDrawable(h4Var.getIcon());
        }
    }
}
