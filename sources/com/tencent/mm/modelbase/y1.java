package com.tencent.mm.modelbase;

import java.util.Iterator;

/* loaded from: classes10.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f66740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f66741e;

    public y1(s1 s1Var, int i16) {
        this.f66741e = s1Var;
        this.f66740d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        s1 s1Var = this.f66741e;
        int i16 = this.f66740d;
        synchronized (s1Var.f66678p) {
            Iterator it = s1Var.f66672g.iterator();
            while (it.hasNext()) {
                n1 n1Var = (n1) it.next();
                if (n1Var != null && n1Var.hashCode() == i16) {
                    s1Var.d(n1Var);
                    return;
                }
            }
            Iterator it5 = s1Var.f66673h.iterator();
            while (it5.hasNext()) {
                n1 n1Var2 = (n1) it5.next();
                if (n1Var2 != null && n1Var2.hashCode() == i16) {
                    s1Var.d(n1Var2);
                    s1Var.e();
                    return;
                }
            }
        }
    }

    public String toString() {
        return super.toString() + "|cancelImp_" + this.f66740d;
    }
}
