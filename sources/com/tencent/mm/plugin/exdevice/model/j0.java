package com.tencent.mm.plugin.exdevice.model;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class j0 extends yv1.f1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f93383d;

    public j0(o0 o0Var) {
        this.f93383d = o0Var;
    }

    @Override // yv1.g1
    public void I3(long j16, int i16, int i17, String str) {
        LinkedList linkedList;
        o0 o0Var = this.f93383d;
        String strF = ew1.i.f(j16);
        if (i17 == 0) {
            o0Var.getClass();
            return;
        }
        synchronized (o0Var.f93467a) {
            linkedList = new LinkedList(o0Var.f93467a);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((m0) it.next()).s1(strF, null, false);
        }
        linkedList.clear();
        Iterator it5 = ((HashMap) o0Var.f93468b).values().iterator();
        while (it5.hasNext()) {
            ((m0) it5.next()).s1(strF, null, false);
        }
    }
}
