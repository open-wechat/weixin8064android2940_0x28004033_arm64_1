package com.tencent.mm.plugin.appbrand.ui;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ra0;
import wq4.t17;

/* loaded from: classes4.dex */
public class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t17 f84663d;

    /* renamed from: e */
    public final /* synthetic */ p0 f84664e;

    public o0(p0 p0Var, t17 t17Var) {
        this.f84664e = p0Var;
        this.f84663d = t17Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        p0 p0Var = this.f84664e;
        p0Var.f84682d.W.clear();
        p0Var.f84682d.W.addAll(this.f84663d.f410408d);
        ((com.tencent.mm.ui.base.preference.h0) p0Var.f84682d.f84085n).m("preference_key_voip_device_list", false);
        ArrayList arrayList = rc1.b.f344143a;
        LinkedList list = p0Var.f84682d.W;
        kotlin.jvm.internal.o.g(list, "list");
        ArrayList arrayList2 = rc1.b.f344143a;
        arrayList2.clear();
        arrayList2.addAll(list);
        Iterator it = p0Var.f84682d.W.iterator();
        while (it.hasNext()) {
            ra0 ra0Var = (ra0) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "model_id:%s, name:%s, sn:%s, status:%d", ra0Var.f408912d, ra0Var.f408914f, ra0Var.f408913e, Integer.valueOf(ra0Var.f408915g));
        }
    }
}
