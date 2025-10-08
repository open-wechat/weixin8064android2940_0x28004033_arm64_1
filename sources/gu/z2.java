package gu;

import com.tencent.pigeon.biz_base.MassSendCardMsg;
import com.tencent.pigeon.biz_base.MassSendCardMsgItem;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;

/* loaded from: classes7.dex */
public final class z2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ di5.l f256088d;

    /* renamed from: e */
    public final /* synthetic */ long f256089e;

    /* renamed from: f */
    public final /* synthetic */ boolean f256090f;

    /* renamed from: g */
    public final /* synthetic */ boolean f256091g;

    public z2(di5.l lVar, long j16, boolean z16, boolean z17) {
        this.f256088d = lVar;
        this.f256089e = j16;
        this.f256090f = z16;
        this.f256091g = z17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        List listE1;
        Iterator it;
        MassSendCardMsg massSendCardMsg;
        String strC;
        Boolean boolValueOf;
        LinkedList linkedList;
        Iterator it5;
        Result.Companion companion = Result.INSTANCE;
        r rVar = r.f256012a;
        LinkedList linkedList2 = new LinkedList();
        if (this.f256090f) {
            listE1 = bu0.x2.Ra().d1(10, 285212721);
        } else {
            boolean z16 = this.f256091g;
            long j16 = this.f256089e;
            listE1 = z16 ? bu0.x2.Ra().e1(j16, 285212721) : bu0.x2.Ra().r1(10, j16, 285212721);
        }
        for (Iterator it6 = listE1.iterator(); it6.hasNext(); it6 = it) {
            com.tencent.mm.storage.y0 y0Var = (com.tencent.mm.storage.y0) it6.next();
            if (y0Var.E0()) {
                if (y0Var.E0()) {
                    String str = y0Var.field_talker;
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
                    rn0.p0 p0Var = (rn0.p0) ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(y0Var.field_msgId, y0Var.field_content);
                    long j17 = y0Var.field_orderFlag;
                    long j18 = y0Var.field_msgId;
                    long j19 = y0Var.field_msgSvrId;
                    boolean z17 = y0Var.field_isExpand;
                    long j26 = y0Var.field_createTime;
                    if (d3VarN != null) {
                        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                        strC = nt0.x1.c(str);
                    } else {
                        strC = null;
                    }
                    if (d3VarN != null) {
                        boolValueOf = Boolean.valueOf(d3VarN.z2());
                        it = it6;
                    } else {
                        it = it6;
                        boolValueOf = null;
                    }
                    Boolean bool = boolValueOf;
                    int i16 = 1;
                    massSendCardMsg = new MassSendCardMsg(str, strC, Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j19), Boolean.valueOf(y0Var.field_isRead == 1), Boolean.valueOf(y0Var.field_isValidExposed), Boolean.valueOf(z17), bool, Long.valueOf(j26), null, Boolean.valueOf((1 & y0Var.field_bitFlag) != 0), new LinkedList(), 1024, null);
                    LinkedList linkedList3 = p0Var.f347349i;
                    if (linkedList3 != null) {
                        Iterator it7 = linkedList3.iterator();
                        while (it7.hasNext()) {
                            rn0.q0 q0Var = (rn0.q0) it7.next();
                            List<MassSendCardMsgItem> items = massSendCardMsg.getItems();
                            LinkedList linkedList4 = items instanceof LinkedList ? (LinkedList) items : null;
                            if (linkedList4 != null) {
                                String str2 = q0Var.f347508d;
                                String str3 = q0Var.f347509e;
                                String strL = ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).l(q0Var.f347509e);
                                String str4 = q0Var.f347513i;
                                String str5 = q0Var.D;
                                String str6 = q0Var.f347515n;
                                long j27 = q0Var.f347516o;
                                boolean z18 = q0Var.I == i16 ? i16 : 0;
                                long j28 = q0Var.C;
                                linkedList = linkedList2;
                                it5 = it7;
                                linkedList4.add(new MassSendCardMsgItem(str2, str3, strL, Long.valueOf(q0Var.f347512h), str4, str5, str6, Long.valueOf(j27), Long.valueOf(q0Var.f347519q), q0Var.f347530z, q0Var.A, q0Var.G, Long.valueOf(j28), Long.valueOf(q0Var.E), Long.valueOf(q0Var.F), Boolean.valueOf(z18)));
                            } else {
                                linkedList = linkedList2;
                                it5 = it7;
                            }
                            i16 = 1;
                            linkedList2 = linkedList;
                            it7 = it5;
                        }
                    }
                    linkedList2 = linkedList2;
                } else {
                    it = it6;
                    massSendCardMsg = new MassSendCardMsg(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
                }
                linkedList2.add(massSendCardMsg);
            } else {
                it = it6;
            }
        }
        this.f256088d.invoke(Result.m310boximpl(Result.m311constructorimpl(ph5.n0.T0(linkedList2))));
    }
}
