package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.modelbase.h3;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.k07;
import wq4.q07;

/* loaded from: classes8.dex */
public class r implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f83300d;

    public r(LinkedList linkedList) {
        this.f83300d = linkedList;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandIDKeyBatchReport", "reportToSvr, cgi back, errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 0 && i17 == 0) {
            t.f83309d = ((k07) oVar.f66621b.f66604a).f402798d;
            t.a(t.f83309d);
            return 0;
        }
        Iterator it = this.f83300d.iterator();
        while (it.hasNext()) {
            t.c((q07) it.next());
        }
        return 0;
    }
}
