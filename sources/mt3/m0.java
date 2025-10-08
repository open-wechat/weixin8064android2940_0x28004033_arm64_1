package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import java.util.List;
import tq4.lf;
import wq4.f3;
import wq4.g3;
import wq4.yt3;
import wq4.zt3;

/* loaded from: classes.dex */
public class m0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f306740d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f306741e;

    /* renamed from: f, reason: collision with root package name */
    public final List f306742f;

    public m0(List list) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        this.f306742f = list;
        lVar.f66574a = new f3();
        lVar.f66575b = new g3();
        lVar.f66576c = "/cgi-bin/mmux-bin/adlog";
        lVar.f66577d = 1802;
        int i16 = 0;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f306740d = oVarA;
        f3 f3Var = (f3) oVarA.f66620a.f66594a;
        yt3 yt3Var = new yt3();
        yt3Var.f415510d = lf.f366622c;
        yt3Var.f415511e = lf.f366621b;
        yt3Var.f415512f = lf.f366624e;
        yt3Var.f415513g = vn.q.f384897f;
        yt3Var.f415514h = k2.d();
        yt3Var.f415515i = (int) (System.currentTimeMillis() / 1000);
        f3Var.f398732d = yt3Var;
        while (true) {
            int size = list.size();
            LinkedList linkedList = f3Var.f398733e;
            if (i16 >= size) {
                m2.j("MicroMsg.NetSceneAdLog", "report count: " + linkedList.size(), null);
                return;
            }
            linkedList.add((zt3) list.get(i16));
            i16++;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.ad.model.NetSceneAdLog");
        this.f306741e = u0Var;
        int iDispatch = dispatch(sVar, this.f306740d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.ad.model.NetSceneAdLog");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.ad.model.NetSceneAdLog");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.ad.model.NetSceneAdLog");
        return 1802;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.ad.model.NetSceneAdLog");
        if (i17 == 0 && i18 == 0) {
            int i19 = ((g3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f399582d;
            rg0.j1.i();
            rg0.j1.u().d().x(y2.BUSINESS_SNS_ADLOG_FREQUENCY_INT, Integer.valueOf(i19));
        }
        this.f306741e.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.ad.model.NetSceneAdLog");
    }
}
