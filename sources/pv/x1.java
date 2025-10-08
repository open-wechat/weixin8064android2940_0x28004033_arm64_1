package pv;

import com.tencent.pigeon.biz_base.MassSendCardMsg;
import com.tencent.pigeon.biz_base.MassSendCardMsgItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;

/* loaded from: classes7.dex */
public final class x1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ di5.l f331025d;

    /* renamed from: e */
    public final /* synthetic */ long f331026e;

    /* renamed from: f */
    public final /* synthetic */ boolean f331027f;

    /* renamed from: g */
    public final /* synthetic */ boolean f331028g;

    public x1(di5.l lVar, long j16, boolean z16, boolean z17) {
        this.f331025d = lVar;
        this.f331026e = j16;
        this.f331027f = z16;
        this.f331028g = z17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List listE1;
        LinkedList linkedList;
        Iterator it;
        String strC;
        LinkedList linkedList2;
        long j16;
        boolean z16;
        String str;
        boolean z17;
        boolean z18;
        long j17;
        long j18;
        long j19;
        boolean z19;
        LinkedList linkedList3;
        MassSendCardMsg massSendCardMsg;
        Result.Companion companion = Result.INSTANCE;
        cv.w0 w0Var = cv.w0.f206343a;
        LinkedList linkedList4 = new LinkedList();
        if (this.f331027f) {
            listE1 = bu0.x2.Ra().d1(10, 285212721);
        } else {
            boolean z26 = this.f331028g;
            long j26 = this.f331026e;
            listE1 = z26 ? bu0.x2.Ra().e1(j26, 285212721) : bu0.x2.Ra().r1(10, j26, 285212721);
        }
        Iterator it5 = listE1.iterator();
        while (it5.hasNext()) {
            com.tencent.mm.storage.y0 y0Var = (com.tencent.mm.storage.y0) it5.next();
            if (y0Var.E0()) {
                if (y0Var.E0()) {
                    String str2 = y0Var.field_talker;
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
                    rn0.p0 p0Var = (rn0.p0) ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(y0Var.field_msgId, y0Var.field_content);
                    long j27 = y0Var.field_orderFlag;
                    long j28 = y0Var.field_msgId;
                    long j29 = y0Var.field_msgSvrId;
                    boolean z27 = y0Var.field_isExpand;
                    it = it5;
                    long j36 = y0Var.field_createTime;
                    if (d3VarN != null) {
                        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                        strC = nt0.x1.c(str2);
                    } else {
                        strC = null;
                    }
                    Boolean boolValueOf = d3VarN != null ? Boolean.valueOf(d3VarN.z2()) : null;
                    boolean z28 = y0Var.field_isRead == 1;
                    boolean z29 = y0Var.field_isValidExposed;
                    boolean z36 = (1 & y0Var.field_bitFlag) != 0;
                    LinkedList linkedList5 = p0Var.f347349i;
                    if (linkedList5 != null) {
                        linkedList2 = linkedList4;
                        str = str2;
                        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList5, 10));
                        Iterator it6 = linkedList5.iterator();
                        while (it6.hasNext()) {
                            rn0.q0 q0Var = (rn0.q0) it6.next();
                            String str3 = q0Var.f347508d;
                            Iterator it7 = it6;
                            String str4 = q0Var.f347509e;
                            boolean z37 = z36;
                            long j37 = j36;
                            String strL = ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).l(q0Var.f347509e);
                            String str5 = q0Var.f347513i;
                            String str6 = q0Var.D;
                            String str7 = q0Var.f347515n;
                            boolean z38 = z27;
                            boolean z39 = z28;
                            boolean z46 = z29;
                            long j38 = q0Var.f347516o;
                            long j39 = j29;
                            boolean z47 = q0Var.I == 1;
                            long j46 = q0Var.C;
                            long j47 = j28;
                            ArrayList arrayList2 = arrayList;
                            arrayList2.add(new MassSendCardMsgItem(str3, str4, strL, Long.valueOf(q0Var.f347512h), str5, str6, str7, Long.valueOf(j38), Long.valueOf(q0Var.f347519q), q0Var.f347530z, q0Var.A, q0Var.G, Long.valueOf(j46), Long.valueOf(q0Var.E), Long.valueOf(q0Var.F), Boolean.valueOf(z47)));
                            arrayList = arrayList2;
                            it6 = it7;
                            z27 = z38;
                            z36 = z37;
                            j36 = j37;
                            z28 = z39;
                            z29 = z46;
                            j29 = j39;
                            j28 = j47;
                            j27 = j27;
                        }
                        j16 = j36;
                        z16 = z36;
                        z17 = z28;
                        z18 = z29;
                        j17 = j27;
                        j18 = j28;
                        j19 = j29;
                        z19 = z27;
                        linkedList3 = new LinkedList(arrayList);
                    } else {
                        linkedList2 = linkedList4;
                        j16 = j36;
                        z16 = z36;
                        str = str2;
                        z17 = z28;
                        z18 = z29;
                        j17 = j27;
                        j18 = j28;
                        j19 = j29;
                        z19 = z27;
                        linkedList3 = null;
                    }
                    massSendCardMsg = new MassSendCardMsg(str, strC, Long.valueOf(j17), Long.valueOf(j18), Long.valueOf(j19), Boolean.valueOf(z17), Boolean.valueOf(z18), Boolean.valueOf(z19), boolValueOf, Long.valueOf(j16), null, Boolean.valueOf(z16), linkedList3, 1024, null);
                    linkedList = linkedList2;
                } else {
                    massSendCardMsg = new MassSendCardMsg(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
                    linkedList = linkedList4;
                    it = it5;
                }
                linkedList.add(massSendCardMsg);
            } else {
                linkedList = linkedList4;
                it = it5;
            }
            linkedList4 = linkedList;
            it5 = it;
        }
        this.f331025d.invoke(Result.m310boximpl(Result.m311constructorimpl(ph5.n0.T0(linkedList4))));
    }
}
