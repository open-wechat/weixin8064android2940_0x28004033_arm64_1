package com.tencent.mm.ui.chatting.component;

import android.os.Looper;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;

@ym.c(exportInterface = hx4.e.class)
/* loaded from: classes14.dex */
public final class g0 extends a implements hx4.e, s53.z {

    /* renamed from: r */
    public static final a0 f187392r = new a0(null);

    /* renamed from: e */
    public final String f187393e = "MicroMsg.AppMsgWxaReportComponent#" + hashCode();

    /* renamed from: f */
    public final oh5.g f187394f = oh5.h.b(oh5.i.f319905f, new d0(this));

    /* renamed from: g */
    public String f187395g = "";

    /* renamed from: h */
    public w f187396h;

    /* renamed from: i */
    public LongSparseArray f187397i;

    /* renamed from: m */
    public SparseArray f187398m;

    /* renamed from: n */
    public LongSparseArray f187399n;

    /* renamed from: o */
    public LongSparseArray f187400o;

    /* renamed from: p */
    public x f187401p;

    /* renamed from: q */
    public x f187402q;

    public static final void k0(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        hx4.e eVar;
        z zVarI0;
        if (cVar == null || i8Var == null || (eVar = (hx4.e) cVar.f315255c.a(hx4.e.class)) == null) {
            return;
        }
        g0 g0Var = (g0) eVar;
        p pVarO0 = g0Var.o0(i8Var);
        q qVar = (pVarO0 == null || (zVarI0 = g0Var.i0(pVarO0)) == null) ? null : zVarI0.f188393a;
        if (qVar == null) {
            return;
        }
        qVar.f187978p = true;
    }

    public static final void l0(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, boolean z16) {
        z zVarI0;
        z zVarI02;
        if (cVar == null || i8Var == null) {
            return;
        }
        q qVar = null;
        com.tencent.mm.ui.chatting.manager.i iVar = cVar.f315255c;
        if (z16) {
            hx4.e eVar = (hx4.e) iVar.a(hx4.e.class);
            if (eVar != null) {
                g0 g0Var = (g0) eVar;
                p pVarO0 = g0Var.o0(i8Var);
                if (pVarO0 != null && (zVarI02 = g0Var.i0(pVarO0)) != null) {
                    qVar = zVarI02.f188393a;
                }
                if (qVar == null) {
                    return;
                }
                qVar.f187976n = true;
                return;
            }
            return;
        }
        hx4.e eVar2 = (hx4.e) iVar.a(hx4.e.class);
        if (eVar2 != null) {
            g0 g0Var2 = (g0) eVar2;
            p pVarO02 = g0Var2.o0(i8Var);
            if (pVarO02 != null && (zVarI0 = g0Var2.i0(pVarO02)) != null) {
                qVar = zVarI0.f188393a;
            }
            if (qVar == null) {
                return;
            }
            qVar.f187977o = true;
        }
    }

    public static final void m0(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String scoreNumStr) {
        hx4.e eVar;
        z zVarI0;
        kotlin.jvm.internal.o.g(scoreNumStr, "scoreNumStr");
        if (cVar == null || i8Var == null || (eVar = (hx4.e) cVar.f315255c.a(hx4.e.class)) == null) {
            return;
        }
        g0 g0Var = (g0) eVar;
        p pVarO0 = g0Var.o0(i8Var);
        q qVar = (pVarO0 == null || (zVarI0 = g0Var.i0(pVarO0)) == null) ? null : zVarI0.f188393a;
        if (qVar == null) {
            return;
        }
        qVar.f187979q = scoreNumStr;
    }

    public static final void s0(nx4.c cVar, View view, com.tencent.mm.storage.i8 i8Var) {
        f187392r.a(cVar, view, i8Var);
    }

    public static final void u0(nx4.c cVar, View view, com.tencent.mm.storage.i8 i8Var) {
        f187392r.b(cVar, view, i8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ee  */
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void G() {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.g0.G():void");
    }

    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) {
        LongSparseArray longSparseArray;
        q qVar;
        if (j0() && d0Var != null && kotlin.jvm.internal.o.b("update", d0Var.f351945b) && (longSparseArray = this.f187397i) != null) {
            ArrayList msgList = d0Var.f351946c;
            kotlin.jvm.internal.o.f(msgList, "msgList");
            ArrayList arrayList = new ArrayList();
            Iterator it = msgList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (4 == (((com.tencent.mm.storage.i8) next).F & 4)) {
                    arrayList.add(next);
                }
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                z zVar = (z) longSparseArray.get(((com.tencent.mm.storage.i8) it5.next()).P0());
                if (zVar != null && (qVar = zVar.f188393a) != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxaReportComponent", "markRevoked, msgId: " + qVar.f187963a, null);
                    if (qVar.f187975m) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxaReportComponent", "markRevoked, already revoked", null);
                    } else {
                        qVar.b(null);
                        qVar.f187975m = true;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0187  */
    @Override // ym.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f0(android.view.View r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.g0.f0(android.view.View, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.ui.chatting.component.z i0(com.tencent.mm.ui.chatting.component.p r21) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.g0.i0(com.tencent.mm.ui.chatting.component.p):com.tencent.mm.ui.chatting.component.z");
    }

    public final boolean j0() {
        return ((Boolean) this.f187394f.getValue()).booleanValue();
    }

    public final rn0.q n0(com.tencent.mm.storage.i8 i8Var) {
        LongSparseArray longSparseArray = this.f187399n;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            this.f187399n = longSparseArray;
        }
        long jP0 = i8Var.P0();
        Object tVar = longSparseArray.get(jP0);
        if (tVar == null) {
            String strX1 = i8Var.X1();
            tVar = new t(strX1 != null ? rn0.q.u(strX1) : null);
            longSparseArray.put(jP0, tVar);
        }
        return ((t) tVar).f188096a;
    }

    public final p o0(com.tencent.mm.storage.i8 i8Var) {
        MsgQuoteItem msgQuoteItem;
        p pVarP0 = null;
        if (i8Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = this.f187400o;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            this.f187400o = longSparseArray;
        }
        long jP0 = i8Var.P0();
        Object vVar = longSparseArray.get(jP0);
        if (vVar == null) {
            int type = i8Var.getType();
            String strV0 = i8Var.V0();
            if (strV0 == null) {
                strV0 = "";
            }
            p pVarP02 = p0(new e0(i8Var, this, type, strV0), i8Var);
            if (pVarP02 == null) {
                if (822083633 != i8Var.getType()) {
                    msgQuoteItem = null;
                } else {
                    rn0.q qVarN0 = n0(i8Var);
                    msgQuoteItem = qVarN0 != null ? qVarN0.f347482t2 : null;
                }
                if (msgQuoteItem != null) {
                    int i16 = msgQuoteItem.f140681d;
                    String str = msgQuoteItem.f140684g;
                    pVarP0 = p0(new f0(this, i8Var, msgQuoteItem, i16, str == null ? "" : str), i8Var);
                }
            } else {
                pVarP0 = pVarP02;
            }
            vVar = new v(pVarP0);
            longSparseArray.put(jP0, vVar);
        }
        return ((v) vVar).f188225a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:197:0x00f8, code lost:
    
        if ((r0 == null || r0.length() == 0) != false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0110, code lost:
    
        if ((r2 == null || r2.length() == 0) != false) goto L232;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.ui.chatting.component.p p0(com.tencent.mm.ui.chatting.component.y r9, com.tencent.mm.storage.i8 r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.g0.p0(com.tencent.mm.ui.chatting.component.y, com.tencent.mm.storage.i8):com.tencent.mm.ui.chatting.component.p");
    }

    public final String q0(com.tencent.mm.storage.i8 i8Var) {
        return "MsgInfo(msgId = " + i8Var.getMsgId() + ", msgType = " + i8Var.getType() + ", msgSvrId = " + i8Var.P0() + ')';
    }

    public final String r0(String str) throws UnsupportedEncodingException {
        if (str.length() > 1024) {
            str = str.substring(0, 1024);
            kotlin.jvm.internal.o.f(str, "substring(...)");
        }
        if (!wk5.n0.y(str, ",", false)) {
            return str;
        }
        String strB = eo.r0.b(str, rv.f32703b);
        return strB == null ? "" : strB;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        LongSparseArray longSparseArray = this.f187397i;
        if (longSparseArray != null) {
            int size = longSparseArray.size();
            for (int i16 = 0; i16 < size; i16++) {
                longSparseArray.keyAt(i16);
                q qVar = ((z) longSparseArray.valueAt(i16)).f188393a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxaReportComponent", "markForeground, msgId: " + qVar.f187963a, null);
                if (qVar.f187975m) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxaReportComponent", "markForeground, already revoked", null);
                } else if (qVar.f187973k) {
                    qVar.f187973k = false;
                    qVar.c(null);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        LongSparseArray longSparseArray = this.f187397i;
        if (longSparseArray != null) {
            int size = longSparseArray.size();
            for (int i16 = 0; i16 < size; i16++) {
                longSparseArray.keyAt(i16);
                q qVar = ((z) longSparseArray.valueAt(i16)).f188393a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxaReportComponent", "markBackground, msgId: " + qVar.f187963a, null);
                if (qVar.f187975m) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxaReportComponent", "markBackground, already revoked", null);
                } else if (0 < qVar.f187972j) {
                    qVar.b(null);
                    qVar.f187973k = true;
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        r53.i3 i3Var;
        com.tencent.mm.storage.k8 k8VarKa;
        if (j0() && (i3Var = (r53.i3) rg0.j1.s(r53.i3.class)) != null && (k8VarKa = ((com.tencent.mm.plugin.messenger.foundation.u1) i3Var).Ka()) != null) {
            k8VarKa.s0(this, Looper.getMainLooper());
        }
        String str = this.f187395g;
        nx4.c cVar = this.f186947d;
        String strV = cVar != null ? cVar.v() : null;
        if (strV == null) {
            strV = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f187393e, "cleanStatInfoOnEnter, theLastTalker: " + str + ", theTalker: " + strV, null);
        if (kotlin.jvm.internal.o.b(str, strV)) {
            LongSparseArray longSparseArray = this.f187397i;
            if (longSparseArray != null) {
                int size = longSparseArray.size();
                for (int i16 = 0; i16 < size; i16++) {
                    longSparseArray.keyAt(i16);
                    ((z) longSparseArray.valueAt(i16)).f188394b = false;
                }
            }
        } else {
            LongSparseArray longSparseArray2 = this.f187397i;
            if (longSparseArray2 != null) {
                longSparseArray2.clear();
            }
            this.f187397i = null;
            SparseArray sparseArray = this.f187398m;
            if (sparseArray != null) {
                sparseArray.clear();
            }
            this.f187398m = null;
            LongSparseArray longSparseArray3 = this.f187399n;
            if (longSparseArray3 != null) {
                longSparseArray3.clear();
            }
            this.f187399n = null;
            LongSparseArray longSparseArray4 = this.f187400o;
            if (longSparseArray4 != null) {
                longSparseArray4.clear();
            }
            this.f187400o = null;
        }
        nx4.c cVar2 = this.f186947d;
        String str2 = cVar2 != null ? cVar2.f315269q : null;
        if (str2 == null) {
            str2 = "";
        }
        String strV2 = cVar2 != null ? cVar2.v() : null;
        String str3 = strV2 != null ? strV2 : "";
        int iA = vt0.d.a(str3);
        this.f187396h = com.tencent.mm.storage.d3.E4(str3) ? new w(str2, str3, iA, ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str3)) : new w(str2, str3, iA, -1);
    }
}
