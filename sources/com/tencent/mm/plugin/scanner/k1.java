package com.tencent.mm.plugin.scanner;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f149419d;

    public k1(l1 l1Var) {
        this.f149419d = l1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (rg0.j1.a()) {
            l1 l1Var = this.f149419d;
            if (x8.K0(l1Var.f149422d)) {
                m2.e("MicroMsg.scanner.SubCoreScanner", "accPath == null in onAccountPostReset", null);
                return;
            }
            x8.i(l1Var.f149422d + "image/scan/img", "scanbook", 604800000L);
        }
    }

    public String toString() {
        return super.toString() + "|onAccountPostReset";
    }
}
