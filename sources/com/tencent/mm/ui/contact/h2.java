package com.tencent.mm.ui.contact;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.nr;

/* loaded from: classes.dex */
public class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f193821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i2 f193822e;

    public h2(i2 i2Var, LinkedList linkedList) {
        this.f193822e = i2Var;
        this.f193821d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        i2 i2Var = this.f193822e;
        ArrayList arrayList = i2Var.f193875a.F;
        if (arrayList != null && arrayList.size() != 0) {
            Iterator it = this.f193821d.iterator();
            while (it.hasNext()) {
                i2Var.f193875a.f193471z.add((nr) it.next());
            }
        }
        ContactRemarkInfoModUI contactRemarkInfoModUI = i2Var.f193875a;
        nt0.n8.e().g(new pv0.a(contactRemarkInfoModUI.f193459u, contactRemarkInfoModUI.f193471z));
    }
}
