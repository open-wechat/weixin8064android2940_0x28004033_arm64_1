package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class sw extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ yw f113165d;

    /* renamed from: e */
    public final /* synthetic */ List f113166e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw(yw ywVar, List list) {
        super(1);
        this.f113165d = ywVar;
        this.f113166e = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        zd2.d4 d4Var;
        List list;
        int iIntValue = ((Number) obj).intValue();
        yw ywVar = this.f113165d;
        List list2 = this.f113166e;
        Object obj2 = null;
        qp2.f fVarA = qp2.c.a(qp2.f.f338740d, ywVar.f111732d, null, 0L, null, 14, null);
        fVarA.a();
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null && (d4Var = (zd2.d4) k0Var.business(zd2.d4.class)) != null && (list = d4Var.f443714w) != null) {
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422719a, ((zd2.v0) k0Var.business(zd2.v0.class)).k5())) {
                        obj2 = next;
                        break;
                    }
                }
            }
            obj2 = (xd2.p) obj2;
        }
        if ((obj2 != null) && (ywVar.f111732d instanceof Activity)) {
            fVarA.b();
            if (k0Var != null) {
                Context context = ywVar.f111732d;
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                k0Var.showAlertDialog((Activity) context, "", ywVar.f111732d.getResources().getString(R.string.eij), "");
            }
        } else {
            new i62.i0(np2.c.e(ywVar.f111732d), iIntValue, null, null, new xw(fVarA, iIntValue, list2, ywVar), 12, null).j();
        }
        return oh5.f0.f319900a;
    }
}
