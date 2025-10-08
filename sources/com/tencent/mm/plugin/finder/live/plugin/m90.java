package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m90 implements qa0.x {

    /* renamed from: a */
    public final /* synthetic */ View f107419a;

    /* renamed from: b */
    public final /* synthetic */ w90 f107420b;

    /* renamed from: c */
    public final /* synthetic */ qd2.g0 f107421c;

    /* renamed from: d */
    public final /* synthetic */ boolean f107422d;

    public m90(View view, w90 w90Var, qd2.g0 g0Var, boolean z16) {
        this.f107419a = view;
        this.f107420b = w90Var;
        this.f107421c = g0Var;
        this.f107422d = z16;
    }

    @Override // qa0.x
    public void a(qa0.z zVar) {
        oh5.f0 f0Var;
        boolean z16 = this.f107422d;
        qd2.g0 g0Var = this.f107421c;
        w90 w90Var = this.f107420b;
        View view = this.f107419a;
        if (zVar != null) {
            view.setBackgroundColor(x3.b.g(zVar.f334043b, -1));
            w90Var.c(g0Var, false, z16);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            view.setBackgroundResource(R.drawable.a8s);
            w90Var.c(g0Var, true, z16);
        }
    }
}
