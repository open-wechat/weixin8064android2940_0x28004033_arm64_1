package com.tencent.mm.plugin.appbrand.debugger;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f73339d;

    public h2(l2 l2Var) {
        this.f73339d = l2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l2 l2Var = this.f73339d;
        l2.b(l2Var);
        Context context = l2Var.getContext();
        a1 a1Var = l2Var.f73358d;
        l2Var.f73364m.setText(context.getString(R.string.f46245qb, Integer.valueOf(a1Var.f73190q.size()), Integer.valueOf(a1Var.f73189p.size()), Long.valueOf(a1Var.f73196w)));
    }
}
