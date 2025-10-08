package com.tencent.mm.plugin.appbrand.debugger;

import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f73317d;

    public f2(l2 l2Var) {
        this.f73317d = l2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        l2 l2Var = this.f73317d;
        a1 a1Var = l2Var.f73358d;
        synchronized (a1Var) {
            z16 = a1Var.f73188o;
        }
        if (z16) {
            l2Var.f73370s.setImageResource(R.drawable.f37631dk);
            l2Var.f73363i.setText(l2Var.getContext().getString(R.string.f46242q8));
        } else if (l2Var.f73358d.d()) {
            l2Var.f73370s.setImageResource(R.drawable.f37631dk);
            l2Var.f73363i.setText(l2Var.getContext().getString(R.string.q_));
        } else {
            l2Var.f73370s.setImageResource(R.drawable.f37630dj);
            l2Var.f73363i.setText(l2Var.getContext().getString(R.string.f46241q7));
        }
        l2.b(l2Var);
    }
}
