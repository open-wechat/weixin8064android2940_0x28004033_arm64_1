package com.tencent.mm.plugin.finder.profile.widget;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import tw4.u7;
import wq4.rv1;
import wq4.xu4;

/* loaded from: classes2.dex */
public final class v0 implements e10.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rv1 f117907a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s1 f117908b;

    public v0(rv1 rv1Var, s1 s1Var) {
        this.f117907a = rv1Var;
        this.f117908b = s1Var;
    }

    @Override // e10.n
    public void a(boolean z16) {
        rv1 rv1Var = this.f117907a;
        if (md2.o.a(rv1Var) != null) {
            return;
        }
        s1 s1Var = this.f117908b;
        boolean z17 = s1Var.B;
        xu4 xu4Var = (xu4) rv1Var.getCustom(10);
        boolean z18 = xu4Var != null && xu4Var.getBoolean(0);
        AppCompatActivity appCompatActivity = s1Var.f117849b;
        if (z17) {
            u7.m(appCompatActivity, appCompatActivity.getString(R.string.e0o));
            return;
        }
        String string = z18 ? appCompatActivity.getString(R.string.e0k) : appCompatActivity.getString(R.string.e0j);
        kotlin.jvm.internal.o.d(string);
        u7.m(appCompatActivity, string);
    }
}
