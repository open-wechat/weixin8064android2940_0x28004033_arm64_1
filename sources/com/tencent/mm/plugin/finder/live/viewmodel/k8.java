package com.tencent.mm.plugin.finder.live.viewmodel;

import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorRoleUI;
import wq4.ms0;

/* loaded from: classes.dex */
public final class k8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l8 f110747d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f110748e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(l8 l8Var, AppCompatActivity appCompatActivity) {
        super(1);
        this.f110747d = l8Var;
        this.f110748e = appCompatActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        cc2.c7.d(cc2.c7.f22139a, 2, 0, 1, zBooleanValue ? 2 : 3, null, 16, null);
        l8 l8Var = this.f110747d;
        ProgressBar progressBar = l8Var.f110774e;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        ms0 ms0VarE = rb2.f1.f343955u.e(zBooleanValue);
        new rb2.f1(l8Var.f110776g, l8Var.f110777h, this.f110748e instanceof FinderLiveVisitorRoleUI ? 1 : 2, ms0VarE).j().K(new j8(zBooleanValue, l8Var));
        return oh5.f0.f319900a;
    }
}
