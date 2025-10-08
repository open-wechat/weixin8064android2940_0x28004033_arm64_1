package com.tencent.mm.plugin.finder.profile.widget;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import tw4.u7;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f117895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rv1 f117896e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f117897f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(s1 s1Var, rv1 rv1Var, String str) {
        super(0);
        this.f117895d = s1Var;
        this.f117896e = rv1Var;
        this.f117897f = str;
    }

    @Override // di5.a
    public Object invoke() {
        s1 s1Var = this.f117895d;
        boolean z16 = s1Var.f117851d;
        rv1 rv1Var = this.f117896e;
        if (z16 && md2.o.b(rv1Var, this.f117897f)) {
            AppCompatActivity appCompatActivity = s1Var.f117849b;
            u7.m(appCompatActivity, appCompatActivity.getString(R.string.dzx));
        } else if (!md2.o.c(rv1Var)) {
            s1Var.f117859l.performClick();
        }
        return oh5.f0.f319900a;
    }
}
