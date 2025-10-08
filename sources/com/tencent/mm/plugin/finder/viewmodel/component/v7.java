package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class v7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y7 f128072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f128073e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(y7 y7Var, AppCompatActivity appCompatActivity) {
        super(0);
        this.f128072d = y7Var;
        this.f128073e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        y7 y7Var = this.f128072d;
        y7Var.f128370d = true;
        String stringExtra = y7Var.getIntent().getStringExtra("finder_username");
        boolean z16 = false;
        boolean booleanExtra = y7Var.getIntent().getBooleanExtra("KEY_FINDER_SELF_FLAG", false);
        if ((stringExtra != null ? stringExtra.equals(np2.c.e(y7Var.getContext())) : false) && booleanExtra) {
            z16 = true;
        }
        com.tencent.mm.plugin.finder.view.q4 q4Var = com.tencent.mm.plugin.finder.view.s4.f124977i;
        AppCompatActivity appCompatActivity = this.f128073e;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        MMFragmentActivity mMFragmentActivity = (MMFragmentActivity) appCompatActivity;
        View decorView = mMFragmentActivity.getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        com.tencent.mm.plugin.finder.view.s4 s4VarB = q4Var.b(mMFragmentActivity, decorView, z16 ? 1 : 2, false, 58);
        Activity context = y7Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((z7) zVar.a((AppCompatActivity) context).a(z7.class)).C3();
        ArrayList arrayList = ((com.tencent.mm.plugin.finder.feed.i7) ((oh5.n) y7Var.f128373g).getValue()).f101124b;
        if (!arrayList.contains(y7Var)) {
            arrayList.add(y7Var);
        }
        return s4VarB;
    }
}
