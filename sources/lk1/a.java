package lk1;

import bu0.x2;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.h1;
import com.tencent.mm.storage.o0;
import com.tencent.mm.storage.p0;
import com.tencent.mm.storage.t0;
import com.tencent.mm.storage.u0;
import com.tencent.mm.storage.y0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.g;
import wq4.aj;
import wq4.m66;
import wq4.v95;
import wq4.w95;
import wq4.x95;
import wq4.y95;

/* loaded from: classes12.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ aj f298580d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(aj ajVar) {
        super(0);
        this.f298580d = ajVar;
    }

    @Override // di5.a
    public Object invoke() {
        long j16;
        g gVar = u0.f183807a;
        LinkedList list = this.f298580d.f394829d;
        o.f(list, "list");
        p0[] p0VarArr = p0.f183673d;
        new HashSet();
        if (list.isEmpty()) {
            m2.j("MicroMsg.BizRecycleCardLogic", "handleRecycleCardResult list is empty", null);
        } else {
            LinkedList linkedList = new LinkedList();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i16 = ((v95) next).f412360f;
                o0[] o0VarArr = o0.f183656d;
                if (i16 == 2) {
                    arrayList.add(next);
                }
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                v95 v95Var = (v95) it5.next();
                y0 y0VarS0 = x2.Ra().S0(v95Var.f412359e);
                if (y0VarS0 != null && y0VarS0.J0()) {
                    w95 w95Var = new w95();
                    m66 m66VarD0 = y0VarS0.D0();
                    w95Var.f413220d = m66VarD0 != null ? m66VarD0.f404714s : null;
                    w95Var.f413221e = v95Var.f412359e;
                    w95Var.f413223g = v95Var.f412361g;
                    linkedList.add(w95Var);
                    x2.Ra().G0(v95Var.f412359e);
                    m2.j("MicroMsg.BizRecycleCardLogic", "handleRecycleCardResult ok " + y0VarS0.field_msgId, null);
                    g0.INSTANCE.B(1534L, 12L, 1L);
                }
            }
            m2.j("MicroMsg.BizRecycleCardLogic", "handleRecycleCardResult recycleReportList fromScene=3, size = " + linkedList.size() + '/' + list.size(), null);
            if (!linkedList.isEmpty()) {
                h1 h1VarRa = x2.Ra();
                h1 h1VarRa2 = x2.Ra();
                synchronized (h1VarRa2) {
                    j16 = h1VarRa2.f183426h;
                }
                int i17 = 0;
                int i18 = 0;
                for (y0 y0Var : h1VarRa.R0(h1VarRa.f183422d.l("BizTimeLineInfo", null, "orderFlag>=?", new String[]{"" + (j16 << 32)}, null, null, "orderFlag DESC"))) {
                    i17 += y0Var.E0() ? 1 : 0;
                    i18 += y0Var.J0() ? 1 : 0;
                }
                l lVar = new l();
                x95 x95Var = new x95();
                x95Var.f414125d = linkedList;
                x95Var.f414126e = i17;
                x95Var.f414127f = i18;
                lVar.f66574a = x95Var;
                lVar.f66575b = new y95();
                lVar.f66576c = "/cgi-bin/mmbiz-bin/timeline/recyclecardreport";
                lVar.f66577d = 4768;
                c3.d(lVar.a(), new t0(linkedList, 0), false);
            }
        }
        return f0.f319900a;
    }
}
