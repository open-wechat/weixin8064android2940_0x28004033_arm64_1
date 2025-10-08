package com.tencent.mm.ui.chatting.viewitems;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes7.dex */
public class jh implements com.tencent.mm.storage.d8 {

    /* renamed from: d */
    public final String f191575d;

    /* renamed from: e */
    public final rn0.q f191576e;

    public jh(String str, com.tencent.mm.storage.i8 i8Var) {
        this.f191575d = str;
        String strX1 = i8Var.X1();
        if (strX1 != null) {
            this.f191576e = rn0.q.u(strX1);
        } else {
            this.f191576e = null;
        }
    }

    @Override // com.tencent.mm.storage.d8
    public boolean U(Object obj) {
        rn0.a aVar;
        boolean z16;
        List list;
        jh jhVar = (jh) obj;
        rn0.q qVar = this.f191576e;
        if (qVar == null || jhVar.f191576e == null || (aVar = (rn0.a) qVar.x(rn0.a.class)) == null || aVar.f347165e) {
            return false;
        }
        rn0.q qVar2 = jhVar.f191576e;
        rn0.a aVar2 = (rn0.a) qVar2.x(rn0.a.class);
        if (aVar2 == null || aVar2.f347165e) {
            return false;
        }
        vt0.q0 q0Var = (vt0.q0) bv4.n0.c(vt0.q0.class);
        String str = qVar.f347450l2;
        ((ca1.k2) q0Var).getClass();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (list = (List) ((HashMap) ca1.k2.f21177e).get(this.f191575d)) == null) {
            z16 = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (str.equals(((ca1.e2) it.next()).f21135b)) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        return z16 && aVar.O && aVar2.O && Objects.equals(qVar.f347450l2, qVar2.f347450l2);
    }
}
