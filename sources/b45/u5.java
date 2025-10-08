package b45;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.modelmulti.SourceImgInfo;
import com.tencent.mm.modelscan.ScanCodeInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.wa;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import dl.mt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import nt0.n8;
import nt0.ub;
import wq4.mm6;
import wq4.qm2;
import wq4.u26;
import wq4.vj;

@cv4.b
/* loaded from: classes7.dex */
public class u5 extends bv4.w implements p53.z0 {
    public void Ba(Context context, String str, String str2, int i16, String str3, String str4, nt0.u6 u6Var, ScanCodeInfo scanCodeInfo) {
        Ca(context, str, str2, i16, str3, str4, u6Var, scanCodeInfo, null);
    }

    public void Ca(Context context, String str, String str2, int i16, String str3, String str4, nt0.u6 u6Var, ScanCodeInfo scanCodeInfo, SourceImgInfo sourceImgInfo) {
        un4.p pVar;
        if (str == null || str2 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendMsgMgr", "sendImg: args error, toUser[%s], fileName[%s]", str, str2);
            return;
        }
        if (!n8.b().F()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendMsgMgr", "sdcard not ready, send video fail", null);
            com.tencent.mm.sdk.platformtools.x3.h(new z5(this, context));
            return;
        }
        ((cs.g) ((ds.n0) bv4.n0.c(ds.n0.class))).getClass();
        com.tencent.mm.pluginsdk.ui.tools.p0.a();
        d30.o0 o0Var = new d30.o0();
        o0Var.f207679a = 4;
        o0Var.f207693o = u6Var;
        if (sourceImgInfo != null) {
            o0Var.f207690l = sourceImgInfo.b();
        }
        if (scanCodeInfo != null) {
            String str5 = scanCodeInfo.f67132d;
            if (str5.length() == 0) {
                pVar = null;
            } else {
                pVar = new un4.p();
                pVar.o(str5);
                pVar.p(scanCodeInfo.f67133e);
            }
            o0Var.f207694p = pVar;
        }
        if (!x8.K0("")) {
            o0Var.f207695q = "";
        }
        String strS = nt0.w1.s();
        k30.g gVar = new k30.g(str2, i16, strS == null ? "" : strS, str, o0Var);
        gVar.f285961i = "msg_mgr_send_img";
        ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Ta(gVar);
        ub.d().a(ub.f314497c, null);
    }

    public void Fa(String str, String str2, int i16, int i17) {
        Ia(str, str2, i16, i17, 0L, "", "");
    }

    public void Ia(final String str, String str2, int i16, int i17, long j16, String str3, String str4) {
        HashMap mapA;
        if (str == null || str2 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendMsgMgr", "send msg args error, toUser[%s] content[%s]", str, str2);
            return;
        }
        ((cs.g) ((ds.n0) bv4.n0.c(ds.n0.class))).getClass();
        com.tencent.mm.pluginsdk.ui.tools.p0.a();
        int i18 = 4;
        if (com.tencent.mm.storage.d3.E4(str)) {
            mapA = com.tencent.mm.ui.k1.a(str2);
            if (mapA != null) {
                i18 = 5;
                i17 = 1;
            }
        } else {
            mapA = null;
        }
        if (dv0.v1.a(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendMsgMgr", "use ppc send Msg", null);
            dv0.t1 t1VarA = dv0.u1.a(str);
            t1VarA.h(str);
            t1VarA.e(str2);
            t1VarA.i(i16);
            t1VarA.f216435f = i17;
            t1VarA.f216437h = mapA;
            nt0.u6 u6Var = new nt0.u6();
            u6Var.f314487b = j16;
            u6Var.f314488c = str3;
            t1VarA.f(u6Var);
            t1VarA.f216442m = !x8.K0(str4);
            t1VarA.f216443n = str4;
            t1VarA.c(new di5.l() { // from class: b45.u5$$a
                @Override // di5.l
                public final Object invoke(Object obj) {
                    MsgRetransmitUI.G6(str, (Long) obj);
                    return null;
                }
            });
            return;
        }
        dv0.t1 t1VarA2 = dv0.u1.a(str);
        t1VarA2.h(str);
        t1VarA2.e(str2);
        t1VarA2.i(i16);
        t1VarA2.f216435f = i17;
        t1VarA2.f216437h = mapA;
        t1VarA2.f216438i = i18;
        nt0.u6 u6Var2 = new nt0.u6();
        u6Var2.f314487b = j16;
        u6Var2.f314488c = str3;
        t1VarA2.f(u6Var2);
        dv0.o1 o1VarA = t1VarA2.a();
        o1VarA.a();
        MsgRetransmitUI.F6(o1VarA);
    }

    public void Ka(Context context, String str, String str2, String str3, int i16, int i17, u26 u26Var, boolean z16, boolean z17, String str4, String str5, g73.a aVar) {
        Ma(context, str, str2, str3, i16, i17, u26Var, z16, z17, str4, str5, aVar, null, "", null);
    }

    public final void Ma(Context context, String str, String str2, String str3, int i16, int i17, u26 u26Var, boolean z16, boolean z17, String str4, String str5, g73.a aVar, mm6 mm6Var, String str6, p53.y0 y0Var) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendMsgMgr", "send vedio context is null", null);
            return;
        }
        if (str == null || str2 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendMsgMgr", "send vedio args error, toUser[%s] fileName[%s]", str, str2);
            return;
        }
        if (!n8.b().F()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendMsgMgr", "sdcard not ready, send video fail", null);
            yd5.g gVar = new yd5.g(context);
            gVar.f435029b = yd5.g.f435026j;
            gVar.f(new v5(this));
            return;
        }
        ((cs.g) ((ds.n0) bv4.n0.c(ds.n0.class))).getClass();
        com.tencent.mm.pluginsdk.ui.tools.p0.a();
        e2 e2Var = new e2();
        yd5.g gVar2 = new yd5.g(context);
        gVar2.f435029b = yd5.g.f435026j;
        Dialog dialog = (Dialog) gVar2.f(new x5(this, e2Var)).g();
        e2Var.f12041b = context;
        e2Var.f12045f = str2;
        e2Var.f12046g = str3;
        e2Var.f12040a = dialog;
        e2Var.f12047h = str;
        e2Var.f12048i = str4;
        e2Var.f12052m = z16;
        e2Var.f12043d = i16 > 0 ? 1 : 0;
        e2Var.f12044e = i17;
        e2Var.f12049j = z17;
        e2Var.f12053n = u26Var;
        e2Var.f12057r = str5;
        e2Var.f12061v = y0Var;
        e2Var.f12056q = aVar;
        e2Var.f12063x = mm6Var;
        e2Var.f12064y = str6;
        e2Var.execute(new Object[0]);
    }

    public void Na(Context context, String str, String str2, String str3, int i16, int i17, boolean z16, boolean z17, String str4, String str5) {
        Ka(context, str, str2, str3, i16, i17, null, z16, z17, str4, str5, null);
    }

    public void Pa(Context context, String str, String str2, String str3, int i16, int i17, boolean z16, boolean z17, String str4, String str5, mm6 mm6Var, String str6, p53.y0 y0Var) {
        Ma(context, str, str2, str3, i16, i17, null, z16, z17, str4, str5, null, mm6Var, str6, y0Var);
    }

    public void aa(Context context, int i16, List list, p53.w0 w0Var) {
        a6 a6Var = new a6(this, context, i16, w0Var);
        ox0.t tVar = new ox0.t(list);
        rg0.j1.d().a(9146, new b6(this, a6Var));
        rg0.j1.d().g(tVar);
    }

    public void da(String str, byte[] bArr, String str2, String str3) {
        fa(str, bArr, str2, str3, null, g73.a.f236579c, "", false);
    }

    public void fa(String str, byte[] bArr, String str2, String str3, String str4, g73.a aVar, String str5, boolean z16) {
        String strE;
        String str6;
        com.tencent.mm.pluginsdk.model.app.d dVar = null;
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendMsgMgr", "sendAppMsg: args error, toUser is null", null);
            return;
        }
        boolean z17 = x8.f182599a;
        rn0.q qVarU = rn0.q.u(str2);
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendMsgMgr", "send: parse app msg content return null", null);
            return;
        }
        ((cs.g) ((ds.n0) bv4.n0.c(ds.n0.class))).getClass();
        com.tencent.mm.pluginsdk.ui.tools.p0.a();
        com.tencent.mm.pluginsdk.model.app.d dVar2 = new com.tencent.mm.pluginsdk.model.app.d();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendMsgMgr", "content.attachid %s", qVarU.f347459o);
        if (!x8.K0(qVarU.f347459o)) {
            long jU = x8.U(qVarU.f347459o, -1L);
            if (jU != -1) {
                com.tencent.mm.pluginsdk.model.app.l5.aa().get(jU, dVar2);
                if (dVar2.systemRowid != jU) {
                    com.tencent.mm.pluginsdk.model.app.d dVarO0 = com.tencent.mm.pluginsdk.model.app.l5.aa().O0(qVarU.f347459o);
                    if (dVarO0 != null && dVarO0.field_mediaSvrId.equals(qVarU.f347459o)) {
                        dVar = dVarO0;
                    }
                    if (dVar == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendMsgMgr", "appAttachInfo1  %s", qVarU.f347459o);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendMsgMgr", "appAttachInfo2  %s : %s : %s", qVarU.f347459o, Long.valueOf(dVar.systemRowid), dVar.field_fileFullPath);
                    }
                }
            } else {
                com.tencent.mm.pluginsdk.model.app.d dVarO02 = com.tencent.mm.pluginsdk.model.app.l5.aa().O0(qVarU.f347459o);
                if (dVarO02 != null && dVarO02.field_mediaSvrId.equals(qVarU.f347459o)) {
                    dVar = dVarO02;
                }
                if (dVar == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendMsgMgr", "appAttachInfo3  %s", qVarU.f347459o);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendMsgMgr", "appAttachInfo4  %s : %s : %s", qVarU.f347459o, Long.valueOf(dVar.systemRowid), dVar.field_fileFullPath);
                }
            }
            dVar2 = dVar;
        }
        if (dVar2 == null || (str6 = dVar2.field_fileFullPath) == null || str6.equals("")) {
            strE = "";
        } else {
            strE = com.tencent.mm.pluginsdk.model.app.t0.e(n8.b().d(), qVarU.f347423f, qVarU.f347455n);
            com.tencent.mm.vfs.w6.c(dVar2.field_fileFullPath, strE);
            String str7 = dVar2.field_fileFullPath;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendMsgMgr", "copy from src %s to dest %s size: %s", str7, strE, Long.valueOf(com.tencent.mm.vfs.w6.l(str7)));
        }
        rn0.q qVarI = rn0.q.i(qVarU);
        qVarI.f347471r = 3;
        rn0.a aVar2 = (rn0.a) qVarI.x(rn0.a.class);
        if (aVar2 != null) {
            aVar2.K = false;
            aVar2.P = str5 != null ? str5 : "";
        }
        pp2.i iVar = (pp2.i) qVarI.x(pp2.i.class);
        if (iVar != null && !x8.K0(iVar.f329481b.getString(0))) {
            qm2 qm2Var = new qm2();
            qm2Var.set(0, Boolean.valueOf(z16));
            if (!x8.K0(aVar.a())) {
                if (com.tencent.mm.storage.d3.E4(aVar.a())) {
                    qm2Var.set(3, 3);
                } else {
                    qm2Var.set(3, 2);
                }
            }
            iVar.f329481b.set(30, qm2Var);
        }
        Object obj = com.tencent.mm.pluginsdk.model.app.t0.K(qVarI, qVarU.f347415d, qVarU.G, str, strE, bArr, str3, "", str4, aVar).second;
        if (obj != null) {
            MsgRetransmitUI.G6(str, (Long) obj);
        }
    }

    public void ga(String str, final String str2, boolean z16, vj vjVar) {
        ((cs.g) ((ds.n0) bv4.n0.c(ds.n0.class))).getClass();
        com.tencent.mm.pluginsdk.ui.tools.p0.a();
        if (z16) {
            boolean z17 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            String strA = wa.a(str, vjVar);
            if (dv0.v1.a(str2)) {
                dv0.t1 t1VarA = dv0.u1.a(str2);
                t1VarA.h(str2);
                t1VarA.e(strA);
                t1VarA.i(com.tencent.mm.storage.d3.d4(str) ? 66 : 42);
                t1VarA.c(new di5.l() { // from class: b45.u5$$b
                    @Override // di5.l
                    public final Object invoke(Object obj) {
                        MsgRetransmitUI.G6(str2, (Long) obj);
                        return null;
                    }
                });
                return;
            }
            dv0.t1 t1VarA2 = dv0.u1.a(str2);
            t1VarA2.h(str2);
            t1VarA2.e(strA);
            t1VarA2.i(com.tencent.mm.storage.d3.d4(str) ? 66 : 42);
            t1VarA2.f216435f = 0;
            t1VarA2.f216438i = 4;
            dv0.o1 o1VarA = t1VarA2.a();
            MsgRetransmitUI.F6(o1VarA);
            o1VarA.a();
            return;
        }
        boolean z18 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        ArrayList arrayListP1 = x8.P1(str2.split(","));
        String strA2 = wa.a(str, vjVar);
        for (int i16 = 0; i16 < arrayListP1.size(); i16++) {
            final String str3 = (String) arrayListP1.get(i16);
            if (dv0.v1.a(str3)) {
                dv0.t1 t1VarA3 = dv0.u1.a(str3);
                t1VarA3.h(str3);
                t1VarA3.e(strA2);
                t1VarA3.i(com.tencent.mm.storage.d3.d4(str) ? 66 : 42);
                t1VarA3.c(new di5.l() { // from class: b45.u5$$c
                    @Override // di5.l
                    public final Object invoke(Object obj) {
                        MsgRetransmitUI.G6(str3, (Long) obj);
                        return null;
                    }
                });
            } else {
                dv0.t1 t1VarA4 = dv0.u1.a(str3);
                t1VarA4.h(str3);
                t1VarA4.e(strA2);
                t1VarA4.i(com.tencent.mm.storage.d3.d4(str) ? 66 : 42);
                t1VarA4.f216435f = 0;
                t1VarA4.f216438i = 4;
                dv0.o1 o1VarA2 = t1VarA4.a();
                MsgRetransmitUI.F6(o1VarA2);
                o1VarA2.a();
            }
        }
    }

    public void ma(String str, String str2) {
        ((cs.g) ((ds.n0) bv4.n0.c(ds.n0.class))).getClass();
        com.tencent.mm.pluginsdk.ui.tools.p0.a();
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        ArrayList arrayListP1 = x8.P1(str2.split(","));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap mapA = com.tencent.mm.ui.k1.a(str);
        if (arrayListP1.size() > 0) {
            String str3 = (String) arrayListP1.get(0);
            boolean zE4 = com.tencent.mm.storage.d3.E4(str3);
            if (arrayListP1.size() != 1 || !zE4 || mapA == null) {
                Iterator it = arrayListP1.iterator();
                while (it.hasNext()) {
                    String str4 = (String) it.next();
                    SendMsgEvent sendMsgEvent = new SendMsgEvent();
                    mt mtVar = sendMsgEvent.f52094g;
                    mtVar.f213611a = str4;
                    mtVar.f213612b = str;
                    mtVar.f213613c = nt0.b2.A(str4);
                    mtVar.f213614d = 0;
                    sendMsgEvent.e();
                }
                return;
            }
            if (dv0.v1.a(str3)) {
                dv0.t1 t1VarA = dv0.u1.a(str3);
                t1VarA.e(str);
                t1VarA.i(nt0.b2.A(str3));
                t1VarA.f216435f = 1;
                t1VarA.f216437h = mapA;
                t1VarA.b();
                return;
            }
            dv0.t1 t1VarA2 = dv0.u1.a(str3);
            t1VarA2.h(str3);
            t1VarA2.e(str);
            t1VarA2.i(nt0.b2.A(str3));
            t1VarA2.f216435f = 1;
            t1VarA2.f216437h = mapA;
            t1VarA2.f216438i = 5;
            t1VarA2.a().a();
        }
    }

    public void sa(Context context, String str, String str2, int i16, String str3, String str4, String str5, nt0.u6 u6Var) {
        if (str == null || str2 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendMsgMgr", "sendImg: args error, toUser[%s], fileName[%s]", str, str2);
            return;
        }
        if (!n8.b().F()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendMsgMgr", "sdcard not ready, send video fail", null);
            com.tencent.mm.sdk.platformtools.x3.h(new y5(this, context));
            return;
        }
        nt0.w1.s();
        ((cs.g) ((ds.n0) bv4.n0.c(ds.n0.class))).getClass();
        com.tencent.mm.pluginsdk.ui.tools.p0.a();
        d30.o0 o0Var = new d30.o0();
        o0Var.f207679a = 4;
        o0Var.f207693o = u6Var;
        o0Var.f207688j = str3;
        String strS = nt0.w1.s();
        boolean z16 = x8.f182599a;
        k30.g gVar = new k30.g(str2, i16, strS == null ? "" : strS, str == null ? "" : str, o0Var);
        gVar.f285961i = "msg_mgr_send_img";
        ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Ta(gVar);
        ub.d().a(ub.f314497c, null);
    }

    public void ya(Context context, String str, String str2, int i16, String str3, String str4, nt0.u6 u6Var) {
        Ba(context, str, str2, i16, str3, str4, u6Var, null);
    }
}
