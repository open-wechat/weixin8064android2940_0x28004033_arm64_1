package com.tencent.mm.plugin.aa.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public class w3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x3 f68649d;

    public w3(x3 x3Var) {
        this.f68649d = x3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        x3 x3Var = this.f68649d;
        String string = x3Var.f68660d.D.getContentEt().getText().toString();
        AppCompatActivity activity = x3Var.f68660d.getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((iz0.b) d05.z.f207384a.a(activity).a(iz0.b.class)).setValue("LAUNCH_AA_TOTAL_MONEY_EDIT_FORM_VALUE_KEY", string);
    }
}
