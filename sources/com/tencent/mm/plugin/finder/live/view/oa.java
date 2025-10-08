package com.tencent.mm.plugin.finder.live.view;

import org.json.JSONException;
import wq4.w12;

/* loaded from: classes.dex */
public final class oa extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ab f110195d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa(ab abVar) {
        super(1);
        this.f110195d = abVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        int i16;
        String strB;
        int i17;
        w12 w12Var;
        rc2.n2 it = (rc2.n2) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ab abVar = this.f110195d;
        yk2.a aVar = abVar.S;
        if (aVar != null) {
            aVar.c3(it.e(), null);
        }
        tb2.e eVarR = abVar.R();
        if (eVarR != null) {
            int type = it.getType();
            if (type != 4) {
                i16 = 7;
                if (type != 7) {
                    i16 = 15;
                    if (type == 15) {
                        i16 = 11;
                    } else if (type == 19) {
                        i16 = 12;
                    } else if (type != 20) {
                        i16 = -1;
                    }
                }
            } else {
                i16 = 4;
            }
            Integer numValueOf = Integer.valueOf(i16);
            if (!(numValueOf.intValue() > 0)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                if (it.getType() == 4) {
                    rc2.o2 o2Var = it instanceof rc2.o2 ? (rc2.o2) it : null;
                    if (o2Var != null && (w12Var = o2Var.f344269b) != null) {
                        int integer = w12Var.getInteger(10);
                        strB = ah0.v.t(w12Var.getLong(0));
                        i17 = integer;
                        w62.c.f389175a.a(eVarR, 3, iIntValue, strB, i17);
                    }
                } else {
                    strB = it.b();
                    if (strB == null) {
                    }
                    i17 = -1;
                    w62.c.f389175a.a(eVarR, 3, iIntValue, strB, i17);
                }
                strB = "";
                i17 = -1;
                w62.c.f389175a.a(eVarR, 3, iIntValue, strB, i17);
            }
        }
        com.tencent.mm.plugin.finder.live.widget.d0.h(abVar, false, 1, null);
        return oh5.f0.f319900a;
    }
}
