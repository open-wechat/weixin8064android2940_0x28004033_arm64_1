package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class k7 implements a12.c0 {

    /* renamed from: a */
    public final /* synthetic */ q7 f95546a;

    public k7(q7 q7Var) {
        this.f95546a = q7Var;
    }

    public void a(int i16, boolean z16) {
        q7 q7Var = this.f95546a;
        q7Var.f95683j.getLayoutParams().height = (is4.a.f(q7Var.f95674a, R.dimen.dv) * 2) + i16;
        q7Var.f95682i.getLayoutParams().height = i16 + (is4.a.f(q7Var.f95674a, R.dimen.bl) * 2) + (is4.a.f(q7Var.f95674a, R.dimen.dv) * 2);
        q7Var.f95682i.requestLayout();
        q7Var.f95683j.post(new j7(q7Var));
    }
}
