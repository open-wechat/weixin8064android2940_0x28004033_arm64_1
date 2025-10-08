package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import tq4.lf;
import wq4.gq3;
import wq4.xs3;
import wq4.ys3;
import wq4.yt3;

/* loaded from: classes.dex */
public class h1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f172870d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f172871e;

    public h1(List list) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new xs3();
        lVar.f66575b = new ys3();
        lVar.f66576c = "/cgi-bin/mmux-bin/jslog";
        lVar.f66577d = 1803;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172871e = oVarA;
        xs3 xs3Var = (xs3) oVarA.f66620a.f66594a;
        yt3 yt3Var = new yt3();
        yt3Var.f415510d = lf.f366622c;
        yt3Var.f415511e = lf.f366621b;
        yt3Var.f415512f = lf.f366624e;
        yt3Var.f415513g = vn.q.f384897f;
        yt3Var.f415514h = com.tencent.mm.sdk.platformtools.k2.d();
        yt3Var.f415515i = (int) (System.currentTimeMillis() / 1000);
        xs3Var.f414615d = yt3Var;
        xs3Var.f414616e.addAll(list);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f172870d = u0Var;
        return dispatch(sVar, this.f172871e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1803;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneJsLog", "onGYNetEnd, netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str, null);
        if (i17 == 0 && i18 == 0) {
            ys3 ys3Var = (ys3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneJsLog", "received InvalidLogList: ", null);
            StringBuilder sb6 = new StringBuilder("{ ");
            boolean zL0 = x8.L0(ys3Var.f415486d);
            LinkedList<gq3> linkedList = ys3Var.f415486d;
            if (zL0) {
                sb6.append("{  }");
            } else {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    gq3 gq3Var = (gq3) it.next();
                    sb6.append(String.format(" { logId(%d), interval(%d) },", Integer.valueOf(gq3Var.f400154d), Integer.valueOf(gq3Var.f400155e)));
                }
            }
            sb6.append(" }");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneJsLog", sb6.toString(), null);
            r0.f173008a.getClass();
            if (!x8.L0(linkedList)) {
                for (gq3 gq3Var2 : linkedList) {
                    com.tencent.mm.plugin.webview.modeltools.z.ya().f172984e.c(Integer.valueOf(gq3Var2.f400154d), Long.valueOf(x8.i1() + gq3Var2.f400155e));
                }
                com.tencent.mm.plugin.webview.modeltools.z.ya().f172984e.a(true);
            }
        }
        this.f172870d.onSceneEnd(i17, i18, str, this);
    }
}
