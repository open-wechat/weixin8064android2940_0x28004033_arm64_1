package com.tencent.liteapp.ui;

import java.util.HashMap;

/* loaded from: classes12.dex */
public class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f27747d;

    public s0(c1 c1Var) {
        this.f27747d = c1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        qf5.n nVarI = qf5.n.i();
        c1 c1Var = this.f27747d;
        int i16 = c1Var.f27662e.f27561p;
        boolean z16 = c1Var.f27659b;
        int i17 = c1Var.f27658a;
        c1Var.getClass();
        HashMap map = new HashMap();
        map.put("shown", Boolean.valueOf(z16));
        map.put("height", Integer.valueOf(i17));
        nVarI.k(i16, "notifyKeyboardChanged", map);
    }
}
