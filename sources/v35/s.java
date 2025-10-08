package v35;

import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.y2;
import ht4.x0;
import ht4.y0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import r53.i3;
import rg0.j1;
import wq4.ft6;
import wq4.gt6;

/* loaded from: classes7.dex */
public final class s extends a implements x0 {

    /* renamed from: f */
    public final String f378099f = "PayPluginTopMsgTipsBarProcessor";

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        if (kotlin.jvm.internal.o.b(y0Var, j1.u().d()) && obj == y2.USERINFO_WALLET_COLLECT_TOPMSG_STRING_SYNC) {
            k0();
        }
    }

    @Override // v35.l
    public int h() {
        int i16 = u35.a.f369701g;
        return u35.a.f369702h;
    }

    @Override // v35.l
    public List i(nx4.c context, nx4.p talkerInfo) {
        String str;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talkerInfo, "talkerInfo");
        d73.g gVar = (d73.g) ((mq4.r) n0.c(mq4.r.class));
        String str2 = talkerInfo.f315289a;
        gt6 gt6VarAa = gVar.aa(str2);
        if (gt6VarAa != null && gt6VarAa.f400294e.size() > 0) {
            LinkedList linkedList = new LinkedList();
            LinkedList msg_list = gt6VarAa.f400294e;
            kotlin.jvm.internal.o.f(msg_list, "msg_list");
            Iterator it = msg_list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                str = this.f378099f;
                if (!zHasNext) {
                    break;
                }
                ft6 ft6Var = (ft6) it.next();
                long jA = kc.a() - ft6Var.f399374f;
                long j16 = ft6Var.f399375g;
                if (j16 <= 0) {
                    j16 = 604800000;
                }
                if (jA <= 0 || jA >= j16) {
                    m2.j(str, "invalid time gap is %s , ignore show", Long.valueOf(jA));
                } else {
                    String msg_svrId = ft6Var.f399372d;
                    kotlin.jvm.internal.o.f(msg_svrId, "msg_svrId");
                    i8 i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(str2, Long.parseLong(msg_svrId));
                    if ((i8VarH2.getMsgId() == 0 || i8VarH2.getType() == 268445456) ? false : true) {
                        linkedList.add(new u35.h(ft6Var, i8VarH2));
                    }
                }
            }
            if (linkedList.size() > 0) {
                g0.INSTANCE.c(27193, 1, 1);
                m2.j(str, "show %s pay plugin topmsg", Integer.valueOf(linkedList.size()));
                return linkedList;
            }
        }
        return null;
    }

    @Override // v35.a
    public void j0() {
    }

    @Override // v35.l
    public t35.c l(int i16, nx4.c ui6, com.tencent.mm.ui.tipsbar.d tipsBarContext) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        return new t35.u(ui6, tipsBarContext, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        j1.u().d().a(this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        j1.u().d().e(this);
    }
}
