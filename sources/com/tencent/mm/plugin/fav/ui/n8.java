package com.tencent.mm.plugin.fav.ui;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.gm0;

/* loaded from: classes3.dex */
public final class n8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f95618d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(p8 p8Var) {
        super(0);
        this.f95618d = p8Var;
    }

    @Override // di5.a
    public Object invoke() {
        p8 p8Var = this.f95618d;
        p8Var.f95654e.clear();
        boolean zE = vz1.o1.E();
        List list = p8Var.f95654e;
        if (zE) {
            Iterator it = ((ArrayList) a02.b.f63a.c()).iterator();
            while (it.hasNext()) {
                a02.a aVar = (a02.a) it.next();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(aVar.field_name)) {
                    list.add(aVar);
                }
            }
        } else {
            List<gm0> listA = new o6().a();
            ArrayList arrayList = new ArrayList();
            for (gm0 gm0Var : listA) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(gm0Var.f400044d)) {
                    a02.a aVar2 = new a02.a();
                    aVar2.field_id = -1;
                    aVar2.field_name = gm0Var.f400044d;
                    arrayList.add(aVar2);
                }
            }
            list.addAll(arrayList);
        }
        return oh5.f0.f319900a;
    }
}
