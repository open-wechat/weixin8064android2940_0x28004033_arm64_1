package com.tencent.mm.plugin.card.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class u1 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v1 f89799a;

    public u1(v1 v1Var) {
        this.f89799a = v1Var;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        v1 v1Var = this.f89799a;
        co.a.makeText(v1Var.f89803d.getContext(), v1Var.f89803d.getContext().getString(R.string.k7b, mt4.c.c(str2)), 1).show();
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        AppCompatActivity context = v1Var.f89803d.getContext();
        ((i70.e) oVar).getClass();
        mt4.c.f(str2, context);
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        v1 v1Var = this.f89799a;
        co.a.makeText(v1Var.f89803d.getContext(), v1Var.f89803d.getContext().getString(R.string.k7a), 1).show();
    }
}
