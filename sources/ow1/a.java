package ow1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kw1.i;
import wq4.fe0;
import wq4.ge0;
import wq4.he0;
import wq4.ie0;
import yw1.c;

/* loaded from: classes4.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f322739d;

    /* renamed from: e, reason: collision with root package name */
    public final List f322740e;

    /* renamed from: f, reason: collision with root package name */
    public final c f322741f;

    public a(List list, c cVar) {
        this.f322740e = list;
        this.f322741f = cVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f322739d = u0Var;
        l lVar = new l();
        lVar.f66574a = new he0();
        lVar.f66575b = new ie0();
        lVar.f66576c = "/cgi-bin/mmfddataecappsvr/edgerealtimereport";
        lVar.f66577d = 4871;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        ((he0) oVarA.f66620a.f66594a).f400746d.addAll(this.f322740e);
        return dispatch(sVar, oVarA, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4871;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        LinkedList linkedList;
        m2.j("MicroMsg.NetSceneEdgeComputingRtReport", "[onGYNetEnd] netId[%d] errType[%d] errCode[%d] errMsg[%s]", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        List<ge0> list = this.f322740e;
        c cVar = this.f322741f;
        if (i17 == 0 && i18 == 0) {
            ie0 ie0Var = (ie0) ((o) v0Var).f66621b.f66604a;
            long j16 = ie0Var.f401504d;
            LinkedList<fe0> linkedList2 = ie0Var.f401505e;
            yw1.a aVar = (yw1.a) cVar;
            aVar.getClass();
            r4 r4VarE = i.e();
            if (r4VarE != null) {
                r4VarE.putLong("mmkv_key_realtime_report_period", j16);
            }
            aVar.f440074b = j16;
            if (linkedList2 != null && list != null) {
                boolean z16 = false;
                for (fe0 fe0Var : linkedList2) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            ge0 ge0Var = (ge0) it.next();
                            if (ym5.l.c(ge0Var.f399840d, fe0Var.f399003d) && ge0Var.f399841e == fe0Var.f399004e) {
                                if (fe0Var.f399005f != 0 && (linkedList = ge0Var.f399842f) != null) {
                                    Iterator it5 = linkedList.iterator();
                                    while (it5.hasNext()) {
                                        g0.INSTANCE.kvStat(ge0Var.f399841e, (String) it5.next());
                                    }
                                    m2.e("EdgeComputingReporter", "report realtimeReport svr reject configID : " + ge0Var.f399840d + ", logID : " + ge0Var.f399841e + ", dropFlag : " + fe0Var.f399005f + ", contents size : " + linkedList.size(), null);
                                    z16 = true;
                                }
                            }
                        }
                    }
                }
                if (z16) {
                    xw1.a.d(4);
                } else {
                    xw1.a.d(5);
                }
            }
            xw1.a.d(2);
        } else {
            ((yw1.a) cVar).getClass();
            if (list != null && list.size() > 0) {
                for (ge0 ge0Var2 : list) {
                    Iterator it6 = ge0Var2.f399842f.iterator();
                    while (it6.hasNext()) {
                        g0.INSTANCE.kvStat(ge0Var2.f399841e, (String) it6.next());
                    }
                }
                xw1.a.d(3);
            }
        }
        this.f322739d.onSceneEnd(i17, i18, str, this);
    }
}
