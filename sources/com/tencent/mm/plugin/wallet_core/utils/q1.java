package com.tencent.mm.plugin.wallet_core.utils;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.c7;
import wq4.jh5;

/* loaded from: classes4.dex */
public class q1 implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w1 f170934a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jh5 f170935b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f170936c;

    public q1(w1 w1Var, jh5 jh5Var, Context context) {
        this.f170934a = w1Var;
        this.f170935b = jh5Var;
        this.f170936c = context;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        Context context = this.f170936c;
        jh5 jh5Var = this.f170935b;
        w1 w1Var = this.f170934a;
        if (w1Var == null || w1Var.a(jh5Var, view)) {
            y1.c(context, jh5Var, null);
        } else {
            y1.c(context, jh5Var, null);
            w1Var.b(jh5Var, view);
        }
    }
}
