package com.tencent.mm.plugin.appbrand.widget.input;

import java.util.HashSet;

/* loaded from: classes12.dex */
public class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f86232d;

    public i1(g1 g1Var) {
        this.f86232d = g1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g1 g1Var = this.f86232d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIdRootFrameLayout", "callOnPanelChanged, size %d", Integer.valueOf(((HashSet) g1Var.f86205t).size()));
        if (((HashSet) g1Var.f86205t).size() <= 0) {
            return;
        }
        int size = ((HashSet) g1Var.f86205t).size();
        k1[] k1VarArr = new k1[size];
        ((HashSet) g1Var.f86205t).toArray(k1VarArr);
        if (size <= 0) {
            return;
        }
        k1 k1Var = k1VarArr[0];
        throw null;
    }
}
