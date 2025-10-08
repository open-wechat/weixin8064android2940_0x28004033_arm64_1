package com.tencent.mm.plugin.lite.logic;

import com.tencent.mm.sdk.platformtools.e4;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class n1 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f135371a;

    public n1(z0 z0Var) {
        this.f135371a = z0Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        if (rg0.j1.a()) {
            z0 z0Var = this.f135371a;
            synchronized (z0Var.f135467n) {
                Iterator it = ((ConcurrentHashMap) z0Var.f135466m).keySet().iterator();
                while (it.hasNext()) {
                    ((e4) ((ConcurrentHashMap) z0Var.f135466m).get((String) it.next())).d();
                }
                ((ConcurrentHashMap) z0Var.f135466m).clear();
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            o1 o1Var = new o1(z0Var);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(o1Var, 30000L, false);
        }
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
    }
}
