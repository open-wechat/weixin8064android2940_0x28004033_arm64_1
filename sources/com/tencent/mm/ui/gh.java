package com.tencent.mm.ui;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.co5;
import wq4.de3;

/* loaded from: classes7.dex */
public class gh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ de3 f195545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ServiceNotifySettingsUI f195546e;

    public gh(ServiceNotifySettingsUI serviceNotifySettingsUI, de3 de3Var) {
        this.f195546e = serviceNotifySettingsUI;
        this.f195545d = de3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ServiceNotifySettingsUI serviceNotifySettingsUI = this.f195546e;
        if (serviceNotifySettingsUI.f185472m == 1) {
            LinkedList linkedList = this.f195545d.f397304g;
            serviceNotifySettingsUI.getClass();
            LinkedList linkedList2 = new LinkedList();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                co5 co5Var = (co5) it.next();
                kh khVar = new kh(null);
                khVar.f195881a = co5Var.f396613d;
                khVar.f195883c = co5Var.f396615f;
                khVar.f195882b = co5Var.f396616g;
                linkedList2.add(khVar);
            }
            LinkedList linkedList3 = serviceNotifySettingsUI.f185469g.f195999h;
            linkedList3.clear();
            if (!linkedList2.isEmpty()) {
                linkedList3.addAll(linkedList2);
            }
            serviceNotifySettingsUI.f185469g.notifyDataSetChanged();
        }
    }
}
