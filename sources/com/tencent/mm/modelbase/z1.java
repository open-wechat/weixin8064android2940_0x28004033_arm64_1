package com.tencent.mm.modelbase;

import java.util.Iterator;

/* loaded from: classes10.dex */
public class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f66747d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f66748e;

    public z1(s1 s1Var, int i16) {
        this.f66748e = s1Var;
        this.f66747d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        s1 s1Var = this.f66748e;
        int i16 = this.f66747d;
        synchronized (s1Var.f66678p) {
            Iterator it = s1Var.f66672g.iterator();
            while (it.hasNext()) {
                n1 n1Var = (n1) it.next();
                if (n1Var != null && n1Var.hashCode() == i16) {
                    com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.NetSceneQueue", "cancelAllImp sceneHashCode:%d", Integer.valueOf(n1Var.hashCode()));
                    n1Var.cancel();
                    it.remove();
                }
            }
            j2.f66566a.a();
            Iterator it5 = s1Var.f66673h.iterator();
            while (it5.hasNext()) {
                n1 n1Var2 = (n1) it5.next();
                if (n1Var2 != null && n1Var2.hashCode() == i16) {
                    com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.NetSceneQueue", "cancelAllImp sceneHashCode:%d", Integer.valueOf(n1Var2.hashCode()));
                    n1Var2.cancel();
                    it5.remove();
                }
            }
            s1Var.e();
        }
    }

    public String toString() {
        return super.toString() + "|cancelImp_" + this.f66747d;
    }
}
