package com.tencent.liteapp.ui;

import java.util.HashMap;

/* loaded from: classes12.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f27652d;

    public b0(j0 j0Var) {
        this.f27652d = j0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        qf5.n nVarI = qf5.n.i();
        j0 j0Var = this.f27652d;
        int i16 = j0Var.f27709e.f27604n;
        boolean z16 = j0Var.f27706b;
        int i17 = j0Var.f27705a;
        j0Var.getClass();
        HashMap map = new HashMap();
        map.put("shown", Boolean.valueOf(z16));
        map.put("height", Integer.valueOf(i17));
        nVarI.k(i16, "notifyKeyboardChanged", map);
    }
}
