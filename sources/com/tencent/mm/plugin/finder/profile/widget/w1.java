package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import wq4.mj;

/* loaded from: classes2.dex */
public final class w1 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ b32.s1 f117913a;

    /* renamed from: b */
    public final /* synthetic */ mj f117914b;

    /* renamed from: c */
    public final /* synthetic */ z1 f117915c;

    public w1(b32.s1 s1Var, mj mjVar, z1 z1Var) {
        this.f117913a = s1Var;
        this.f117914b = mjVar;
        this.f117915c = z1Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            b32.s1 s1Var = this.f117913a;
            String strO0 = s1Var != null ? s1Var.O0() : "";
            String string = this.f117914b.getString(0);
            String str = string == null ? "" : string;
            AppCompatActivity activity = this.f117915c.f117959a;
            kotlin.jvm.internal.o.g(activity, "activity");
            f3Var.Oe(3, strO0, str, "", ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3());
        }
    }
}
