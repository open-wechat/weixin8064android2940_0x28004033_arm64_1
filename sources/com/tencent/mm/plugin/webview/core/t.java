package com.tencent.mm.plugin.webview.core;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes6.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f171951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f171952e;

    public t(int i16, q0 q0Var) {
        this.f171951d = i16;
        this.f171952e = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = this.f171952e;
        String strU = q0Var.U();
        StringBuilder sb6 = new StringBuilder("checkStatus:");
        int i16 = this.f171951d;
        sb6.append(i16);
        sb6.append(" to [");
        ConcurrentSkipListSet concurrentSkipListSet = q0Var.A0;
        sb6.append(ph5.n0.e0(concurrentSkipListSet, ",", null, null, 0, null, null, 62, null));
        sb6.append("] [");
        sb6.append(ph5.n0.e0(q0Var.f171931z0, ",", null, null, 0, null, null, 62, null));
        sb6.append("] [");
        ConcurrentSkipListSet concurrentSkipListSet2 = q0Var.B0;
        sb6.append(ph5.n0.e0(concurrentSkipListSet2, ",", null, null, 0, null, null, 62, null));
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j(strU, sb6.toString(), null);
        concurrentSkipListSet.add(Integer.valueOf(i16));
        q0Var.a1(q0Var.f171927x0, q0Var.C0, null);
        String str = q0Var.D;
        if (!(str == null || wk5.n0.K(str))) {
            q0Var.a1(q0Var.f171929y0, concurrentSkipListSet2, q0Var.D);
        }
        ConcurrentHashMap concurrentHashMap = q0Var.Z;
        ConcurrentLinkedDeque concurrentLinkedDeque = (ConcurrentLinkedDeque) concurrentHashMap.get(Integer.valueOf(i16));
        if (concurrentLinkedDeque == null) {
            concurrentLinkedDeque = new ConcurrentLinkedDeque();
            concurrentHashMap.put(Integer.valueOf(i16), concurrentLinkedDeque);
        }
        ph5.h0.z(concurrentLinkedDeque, s.f171940d);
    }
}
