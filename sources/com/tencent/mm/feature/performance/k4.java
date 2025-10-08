package com.tencent.mm.feature.performance;

import android.os.Handler;
import java.util.Map;

/* loaded from: classes11.dex */
public final class k4 extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r4 f63652b;

    public k4(r4 r4Var) {
        this.f63652b = r4Var;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        Map mapA = l3.a(r4.f63713h);
        r4 r4Var = this.f63652b;
        synchronized (mapA) {
            if (!l3.a(r0).isEmpty()) {
                ((m3) r4Var.f63717d.getValue()).a();
                ((m3) r4Var.f63718e.getValue()).a();
            }
        }
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        r4 r4Var = this.f63652b;
        m3 m3Var = (m3) r4Var.f63717d.getValue();
        m3Var.getClass();
        oh5.g gVar = r4.f63714i;
        ((Handler) ((oh5.n) gVar).getValue()).removeCallbacks(m3Var);
        m3 m3Var2 = (m3) r4Var.f63718e.getValue();
        m3Var2.getClass();
        ((Handler) ((oh5.n) gVar).getValue()).removeCallbacks(m3Var2);
    }
}
