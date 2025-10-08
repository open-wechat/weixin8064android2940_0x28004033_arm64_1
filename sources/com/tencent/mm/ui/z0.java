package com.tencent.mm.ui;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.g27;
import wq4.ij3;

/* loaded from: classes7.dex */
public class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ij3 f199301d;

    /* renamed from: e */
    public final /* synthetic */ a1 f199302e;

    public z0(a1 a1Var, ij3 ij3Var) {
        this.f199302e = a1Var;
        this.f199301d = ij3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ij3 ij3Var = this.f199301d;
        LinkedList linkedList = ij3Var.f401639e;
        if (linkedList == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandNotifySettingsUI", "getNotifyMsgInfo, configList is null", null);
            return;
        }
        a1 a1Var = this.f199302e;
        AppBrandNotifySettingsUI appBrandNotifySettingsUI = a1Var.f185522d;
        int i16 = AppBrandNotifySettingsUI.f184983n;
        appBrandNotifySettingsUI.getClass();
        LinkedList linkedList2 = new LinkedList();
        com.tencent.mm.plugin.appbrand.service.z4 z4Var = (com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            g27 g27Var = (g27) it.next();
            c1 c1Var = new c1(null);
            String str = g27Var.f399580d;
            h21.b5 b5VarAa = ((h21.m3) z4Var).aa(str);
            if (b5VarAa == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandNotifySettingsUI", "can't find local record, appId:%s", str);
            } else {
                c1Var.f186446a = b5VarAa.field_username;
                c1Var.f186448c = b5VarAa.field_nickname;
                c1Var.f186447b = b5VarAa.field_brandIconURL;
                c1Var.f186449d = g27Var.f399581e == 0;
                linkedList2.add(c1Var);
            }
        }
        LinkedList linkedList3 = appBrandNotifySettingsUI.f184985f.f195617e;
        linkedList3.clear();
        if (!linkedList2.isEmpty()) {
            linkedList3.addAll(linkedList2);
        }
        appBrandNotifySettingsUI.f184985f.notifyDataSetChanged();
        AppBrandNotifySettingsUI.K6(a1Var.f185522d, ij3Var.f401639e);
    }
}
