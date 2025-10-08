package com.tencent.mm.ui;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class d1 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f1 f195378a;

    public d1(f1 f1Var) {
        this.f195378a = f1Var;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        f1 f1Var = this.f195378a;
        e1 e1Var = f1Var.f195451b;
        if (e1Var != null) {
            c1 c1Var = f1Var.f195450a;
            b1 b1Var = (b1) e1Var;
            if (c1Var == null) {
                b1Var.getClass();
                return;
            }
            h1 h1Var = b1Var.f185610a;
            Iterator it = h1Var.f195617e.iterator();
            while (it.hasNext()) {
                c1 c1Var2 = (c1) it.next();
                if (c1Var2 != null) {
                    String str = c1Var2.f186446a;
                    boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (str == null) {
                        str = "";
                    }
                    if (str.equals(c1Var.f186446a)) {
                        boolean z18 = c1Var.f186449d;
                        LinkedList linkedList = h1Var.f195618f;
                        if (z18 != z16) {
                            linkedList.add(c1Var2);
                            return;
                        } else {
                            linkedList.remove(c1Var2);
                            return;
                        }
                    }
                }
            }
        }
    }
}
