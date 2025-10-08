package bv;

import bu0.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d2;
import com.tencent.mm.storage.n1;
import java.util.Map;
import nt0.g9;
import wq4.b4;
import wq4.oh5;

/* loaded from: classes7.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f18175d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.modelbase.p0 f18176e;

    public e(kotlin.jvm.internal.h0 h0Var, com.tencent.mm.modelbase.p0 p0Var) {
        this.f18175d = h0Var;
        this.f18176e = p0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oh5 oh5Var;
        boolean z16;
        Map map = (Map) this.f18175d.f292782d;
        com.tencent.mm.modelbase.p0 p0Var = this.f18176e;
        if ((p0Var != null ? p0Var.f66635a : null) == null || (oh5Var = p0Var.f66635a.f395287h) == null || map == null) {
            m2.s("MicroMsg.BizMergeMsgLogic", "onBizMergeMsgNotify data invalid", null);
            return;
        }
        String strG = yy0.j1.g(oh5Var);
        if (strG == null) {
            strG = "";
        }
        b4 addMsg = p0Var.f66635a;
        kotlin.jvm.internal.o.f(addMsg, "addMsg");
        if (!rg0.j1.a()) {
            m2.j("MicroMsg.BizMergeMsgLogic", "onBizMergeMsgNotify acc not ready", null);
            return;
        }
        m2.j("MicroMsg.BizMergeMsgLogic", "onBizMergeMsgNotify msgContent=".concat(strG), null);
        int iO = 0;
        if (strG.length() == 0) {
            m2.s("MicroMsg.BizMergeMsgLogic", "onBizMergeMsgNotify data invalid", null);
            z16 = false;
        } else {
            z16 = true;
        }
        if (!z16) {
            m2.j("MicroMsg.BizMergeMsgLogic", "onBizMergeMsgNotify data invalid", null);
            return;
        }
        final com.tencent.mm.storage.y0 y0Var = new com.tencent.mm.storage.y0();
        y0Var.field_msgId = x2.Sa().v1();
        y0Var.field_msgSvrId = addMsg.f395294r;
        y0Var.field_type = 318767153;
        y0Var.field_talker = "notifymessage";
        y0Var.field_talkerId = 0;
        int i16 = addMsg.f395291o;
        y0Var.field_createTime = i16 > 0 ? i16 * 1000 : g9.p();
        y0Var.field_status = 3;
        y0Var.field_content = strG;
        String str = addMsg.f395292p;
        if (str == null) {
            str = "";
        }
        y0Var.f250247J = str;
        y0Var.f250256o = true;
        Map mapO = d2.o(y0Var);
        if (mapO != null && !x8.K0((String) mapO.get(".msg.appmsg.mmreader.notify_msg.act"))) {
            int i17 = 0;
            while (true) {
                StringBuilder sb6 = new StringBuilder(".msg.appmsg.mmreader.notify_msg.merge_title.item.content_list");
                sb6.append(i17 == 0 ? "" : Integer.valueOf(i17));
                String string = sb6.toString();
                if (x8.K0((String) mapO.get(string + ".type"))) {
                    break;
                }
                if (4 == x8.O((String) mapO.get(string + ".type"), 0)) {
                    iO = x8.O((String) mapO.get(string + ".merge_count"), 0);
                    break;
                }
                i17++;
            }
        }
        y0Var.field_mergeCount = iO;
        y0Var.field_notifyMsgId = d2.l(y0Var);
        y0Var.field_mergeShowTime = y0Var.field_createTime;
        final n1 n1VarSa = x2.Sa();
        n1VarSa.getClass();
        final String str2 = y0Var.field_notifyMsgId;
        if (str2 == null || str2.isEmpty()) {
            m2.s("MicroMsg.BizTimeLineSingleMsgStorage", "mergeAndInsert notifyMsgId invalid", null);
        } else {
            ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.storage.n1$$a
                @Override // java.lang.Runnable
                public final void run() {
                    n1 n1Var = n1VarSa;
                    y0 y0VarE1 = n1Var.e1(str2);
                    y0 y0Var2 = y0Var;
                    if (y0VarE1 != null) {
                        int i18 = y0VarE1.field_mergeCount;
                        n1Var.G0(y0VarE1.field_msgId, false, false);
                        y0Var2.field_mergeCount += i18;
                        y0Var2.field_mergeShowTime = y0VarE1.field_mergeShowTime;
                    }
                    n1Var.insert(y0Var2);
                }
            }, "BizTimeLineInfoStorageThread");
        }
    }
}
