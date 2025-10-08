package com.tencent.mm.plugin.textstatus.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class l8 implements i7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164135a;

    public l8(TextStatusEditActivity textStatusEditActivity) {
        this.f164135a = textStatusEditActivity;
    }

    public void a(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        TextStatusEditActivity textStatusEditActivity = this.f164135a;
        k7 k7VarU6 = textStatusEditActivity.U6();
        s44.d1 d1Var = textStatusEditActivity.f163664r1;
        AppCompatActivity context = textStatusEditActivity.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k7VarU6.c(d1Var, path, context);
        s65.a1.f(new k8(textStatusEditActivity));
    }
}
