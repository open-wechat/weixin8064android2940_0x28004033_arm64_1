package com.tencent.mm.plugin.appbrand.jsapi.finder;

import java.util.LinkedList;
import wq4.ka0;
import wq4.l15;
import wq4.m15;
import wq4.o05;
import wq4.pf2;
import wq4.qz6;
import wq4.r47;
import wq4.rc0;
import wq4.vc0;

/* loaded from: classes7.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ rn0.q f76428d;

    /* renamed from: e */
    public final /* synthetic */ String f76429e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(rn0.q qVar, String str) {
        super(1);
        this.f76428d = qVar;
        this.f76429e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        o05 o05Var;
        o05 o05Var2;
        ka0 ka0Var;
        qz6 qz6Var;
        ka0 ka0Var2;
        qz6 qz6Var2;
        LinkedList list;
        String string2;
        m15 m15Var;
        r47 r47Var;
        ka0 ka0Var3;
        qz6 qz6Var3;
        rc0 rc0Var = (rc0) obj;
        pp2.j jVar = new pp2.j();
        vc0 vc0Var = rc0Var != null ? (vc0) rc0Var.getCustom(1) : null;
        pf2 pf2Var = new pf2();
        pf2Var.set(6, (vc0Var == null || (ka0Var3 = (ka0) vc0Var.getCustom(7)) == null || (qz6Var3 = (qz6) ka0Var3.getCustom(0)) == null) ? null : qz6Var3.getString(1));
        pf2Var.set(0, vc0Var != null ? vc0Var.getString(0) : null);
        String str = "";
        if (vc0Var == null || (list = vc0Var.getList(2)) == null) {
            string = "";
        } else {
            int i16 = 0;
            String str2 = "";
            string = str2;
            for (Object obj2 : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                l15 l15Var = (l15) obj2;
                if (i16 < (vc0Var.getList(2) != null ? r16.size() : 0) - 1) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(str2);
                    m15 m15Var2 = (m15) l15Var.getCustom(0);
                    sb6.append(m15Var2 != null ? m15Var2.getString(2) : null);
                    sb6.append('\u3001');
                    string2 = sb6.toString();
                } else {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(str2);
                    m15 m15Var3 = (m15) l15Var.getCustom(0);
                    sb7.append(m15Var3 != null ? m15Var3.getString(2) : null);
                    string2 = sb7.toString();
                }
                str2 = string2;
                if (string.length() == 0) {
                    string = (l15Var == null || (m15Var = (m15) l15Var.getCustom(0)) == null || (r47Var = (r47) m15Var.getCustom(5)) == null) ? null : r47Var.getString(1);
                    if (string == null) {
                        string = "";
                    }
                }
                i16 = i17;
            }
            str = str2;
        }
        pf2Var.set(1, str);
        pf2Var.set(5, string);
        pf2Var.set(7, (vc0Var == null || (ka0Var2 = (ka0) vc0Var.getCustom(7)) == null || (qz6Var2 = (qz6) ka0Var2.getCustom(0)) == null) ? null : qz6Var2.getString(0));
        pf2Var.set(6, (vc0Var == null || (ka0Var = (ka0) vc0Var.getCustom(7)) == null || (qz6Var = (qz6) ka0Var.getCustom(0)) == null) ? null : qz6Var.getString(1));
        pf2Var.set(4, vc0Var != null ? vc0Var.getString(6) : null);
        StringBuilder sb8 = new StringBuilder();
        sb8.append((vc0Var == null || (o05Var2 = (o05) vc0Var.getCustom(4)) == null) ? null : o05Var2.getString(2));
        sb8.append((vc0Var == null || (o05Var = (o05) vc0Var.getCustom(4)) == null) ? null : o05Var.getString(1));
        pf2Var.set(3, sb8.toString());
        pf2Var.set(1, str);
        pf2Var.set(2, Integer.valueOf(vc0Var != null ? vc0Var.getInteger(3) : 0));
        pf2Var.set(8, Integer.valueOf(vc0Var != null ? vc0Var.getInteger(8) : 0));
        pf2Var.set(9, vc0Var != null ? vc0Var.getString(9) : null);
        pf2Var.set(10, vc0Var != null ? vc0Var.getString(10) : null);
        pf2Var.set(11, Integer.valueOf(vc0Var != null ? vc0Var.getInteger(11) : 0));
        jVar.f329491b = pf2Var;
        this.f76428d.f(jVar);
        ((ww.w0) rn0.d1.a()).aa(this.f76428d, "", "", this.f76429e, "", null, false);
        return oh5.f0.f319900a;
    }
}
