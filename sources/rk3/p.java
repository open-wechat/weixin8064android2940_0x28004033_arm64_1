package rk3;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import bv4.n0;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.app.l2;
import com.tencent.mm.app.x;
import com.tencent.mm.autogen.events.JsApiOpenC2CTransferMsgViewEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.remittance.model.t1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.p3;
import com.tencent.mm.ui.widget.dialog.r1;
import dl.xh;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import nt0.b2;
import nt0.kc;
import nt0.w1;
import r53.i3;
import rd5.t0;
import rg0.j1;
import sn0.g0;

@cv4.b
/* loaded from: classes10.dex */
public class p extends w implements l2 {

    /* renamed from: d */
    public t1 f346780d = null;

    /* renamed from: e */
    public yk3.b f346781e = null;

    /* renamed from: f */
    public yk3.d f346782f = null;

    static {
        com.tencent.mm.wallet_core.a.h("RemittanceProcess", i.class);
    }

    public static p da() {
        return (p) n0.c(p.class);
    }

    public static void ya(Context context, boolean z16) {
        r1 r1Var = new r1(context);
        r1Var.g(context.getString(z16 ? R.string.i0a : R.string.i0_));
        r1Var.k(context.getResources().getColor(R.color.aaq));
        r1Var.m(R.string.fz1);
        r1Var.l(new m());
        r1Var.o();
    }

    public void Ba(String str, i8 i8Var, yk3.c cVar) {
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_update_remittace_conversation_flag, 0) == 1;
        m2.j("MicroMsg.SubCoreRemittance", "clicfg_android_update_remittance_conversation_flag is %s", Boolean.valueOf(z16));
        if (!z16) {
            ((t0) t0.f344539d).h(new n(this, str), "update_remit_red_flag");
            return;
        }
        boolean zSa = sa(str);
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(str);
        if (p3VarP != null) {
            m2.j("MicroMsg.SubCoreRemittance", "update red flag: %s, %s", str, Boolean.valueOf(zSa));
            p3VarP.X1(zSa ? 1 : 0);
            if (i8Var == null && cVar != null) {
                i8Var = g0.ch(cVar.field_talker, cVar.field_locaMsgId);
            }
            if (i8Var == null || i8Var.getMsgId() <= 0) {
                m2.j("MicroMsg.SubCoreRemittance", "msgInfo has delete\uff0ccan notsetFlag ", null);
            } else {
                p3VarP.H1(s53.a.b(p3VarP, 1, i8Var.getCreateTime()));
            }
            m2.j("MicroMsg.SubCoreRemittance", "update ret: %s", Integer.valueOf(((u1) ((i3) j1.s(i3.class))).ga().a0(p3VarP, str, false, true)));
        }
    }

    public final void Ca(String str, long j16) {
        yk3.c cVarG0 = ma().G0(str);
        if (cVarG0 != null) {
            i8 i8VarCh = g0.ch(cVarG0.field_talker, cVarG0.field_locaMsgId);
            if (i8VarCh == null || i8VarCh.getMsgId() <= 0) {
                m2.j("MicroMsg.SubCoreRemittance", "has delete msg", null);
                return;
            }
            i8VarCh.v1(j16);
            g0.U0.s(i8VarCh.V0(), i8VarCh.getMsgId(), i8VarCh);
        }
    }

    public boolean aa(JsApiOpenC2CTransferMsgViewEvent jsApiOpenC2CTransferMsgViewEvent, boolean z16) {
        i8 i8Var;
        if (!x8.K0(jsApiOpenC2CTransferMsgViewEvent.f51794g.f214577c)) {
            xh xhVar = jsApiOpenC2CTransferMsgViewEvent.f51794g;
            if (!x8.K0(xhVar.f214576b)) {
                boolean z17 = b2.H(xhVar.f214577c) || d3.A4(xhVar.f214577c);
                m2.j("MicroMsg.SubCoreRemittance", "handle JsApiOpenC2CTransferMsgViewEvent, isContact: %s, createTime: %s", Boolean.valueOf(z17), xhVar.f214578d);
                Context context = xhVar.f214575a;
                if (context == null) {
                    context = a3.f181960a;
                }
                if (!z17) {
                    ya(context, true);
                    return false;
                }
                Long lValueOf = xhVar.f214578d;
                if (lValueOf.longValue() < 10000000000L) {
                    lValueOf = Long.valueOf((xhVar.f214578d.longValue() * 1000) - 1000);
                }
                k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
                String str = xhVar.f214577c;
                Cursor cursorA = k8VarKa.f183579r.a("SELECT * FROM " + k8VarKa.ya(str) + " WHERE" + k8VarKa.Ba(str) + "AND createTime > " + lValueOf.longValue() + " ORDER BY createTime ASC ", null, 0);
                int i16 = 0;
                while (cursorA.moveToNext() && i16 < 50) {
                    i16++;
                    i8Var = new i8();
                    i8Var.convertFrom(cursorA);
                    rn0.q qVarU = rn0.q.u(i8Var.X1());
                    if (qVarU != null && xhVar.f214576b.equals(qVarU.K0)) {
                        m2.j("MicroMsg.SubCoreRemittance", "handle JsApiOpenC2CTransferMsgViewEvent, found local msg, createTime: %s", xhVar.f214578d);
                        break;
                    }
                }
                i8Var = null;
                cursorA.close();
                if (i8Var != null && i8Var.getMsgId() > 0) {
                    m2.j("MicroMsg.SubCoreRemittance", "handle JsApiOpenC2CTransferMsgViewEvent, localMsgId: %s, createTime: %s", Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.getCreateTime()));
                    oq4.l.u(context, ".ui.chatting.ChattingUI", new Intent().putExtra("Chat_User", xhVar.f214577c).putExtra("finish_direct", true).putExtra("from_global_search", true).putExtra("msg_local_id", i8Var.getMsgId()).putExtra("need_hight_item", true), null);
                    return true;
                }
                m2.j("MicroMsg.SubCoreRemittance", "handle JsApiOpenC2CTransferMsgViewEvent, cannot find local msg", null);
                if (z16) {
                    ya(context, false);
                }
            }
        }
        return false;
    }

    public yk3.b fa() {
        if (da().f346781e == null) {
            p pVarDa = da();
            j1.i();
            pVarDa.f346781e = new yk3.b(j1.u().f345459f);
        }
        return da().f346781e;
    }

    public t1 ga() {
        if (this.f346780d == null) {
            this.f346780d = new t1();
        }
        return this.f346780d;
    }

    public yk3.d ma() {
        if (da().f346782f == null) {
            p pVarDa = da();
            j1.i();
            pVarDa.f346782f = new yk3.d(j1.u().f345459f);
        }
        return da().f346782f;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        x.INSTANCE.a(this);
        ((t0) t0.f344539d).j(new l(this), 12000L);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        x.INSTANCE.p(this);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        ((t0) t0.f344539d).h(new o(this), "check_remit_red_flag_background");
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
    }

    public boolean sa(String str) {
        Cursor cursorK;
        ArrayList<yk3.c> arrayList;
        int i16;
        int i17;
        yk3.d dVarMa = ma();
        dVarMa.getClass();
        if (x8.K0(str)) {
            arrayList = null;
        } else {
            try {
                cursorK = dVarMa.f437495d.k("RemittanceRecord", yk3.d.f437493f, "talker=?", new String[]{str}, null, null, null, 2);
                try {
                } finally {
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.RemittanceSendRecordStorage", e16, "getRecordByTransferId error: %s", e16.getMessage());
            }
            if (cursorK.moveToFirst()) {
                arrayList = new ArrayList();
                do {
                    yk3.c cVar = new yk3.c();
                    cVar.convertFrom(cursorK);
                    arrayList.add(cVar);
                } while (cursorK.moveToNext());
                cursorK.close();
                cursorK.close();
            } else {
                cursorK.close();
                cursorK.close();
                arrayList = null;
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            for (yk3.c cVar2 : arrayList) {
                if (w1.s().equals(cVar2.field_receiverName)) {
                    long jC = (cVar2.field_invalidtime * 1000) - kc.c();
                    m2.j("MicroMsg.SubCoreRemittance", "remittance status: %s, %s, %s", Integer.valueOf(cVar2.field_receiveStatus), Long.valueOf(cVar2.field_locaMsgId), cVar2.field_talker);
                    if (jC < 0 && ((i17 = cVar2.field_receiveStatus) == 1 || i17 == 21 || i17 == 7 || i17 == 27)) {
                        m2.j("MicroMsg.SubCoreRemittance", "timeout, change status", null);
                        cVar2.field_receiveStatus = 2;
                        ma().replace(cVar2);
                    } else if (jC >= 0 && ((i16 = cVar2.field_receiveStatus) == 1 || i16 == 21 || i16 == 7 || i16 == 27)) {
                        i8 i8VarCh = g0.ch(cVar2.field_talker, cVar2.field_locaMsgId);
                        if (i8VarCh.getMsgId() > 0 && (i8VarCh.F & 4) != 4 && i8VarCh.getType() != 10000 && i8VarCh.getType() != 268445456) {
                            return true;
                        }
                        if (i8VarCh.getType() == 10000 || (i8VarCh.F & 4) == 4) {
                            m2.j("MicroMsg.SubCoreRemittance", "is revoke msg", null);
                        }
                    }
                }
            }
        }
        return false;
    }
}
