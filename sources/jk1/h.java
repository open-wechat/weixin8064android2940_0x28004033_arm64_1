package jk1;

import wq4.m90;
import wq4.n90;
import wq4.nj;

/* loaded from: classes3.dex */
public final class h extends com.tencent.mm.modelbase.i {
    public h(nj appMsgInfo) {
        kotlin.jvm.internal.o.g(appMsgInfo, "appMsgInfo");
        m90 m90Var = new m90();
        m90Var.f404771d = 1;
        m90Var.f404772e = appMsgInfo.f405694n;
        m90Var.f404773f = appMsgInfo.f405695o;
        m90Var.f404774g = appMsgInfo.f405696p;
        m90Var.f404775h = appMsgInfo.f405691h;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = m90Var;
        lVar.f66575b = new n90();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/timeline/bizdeletereadrecord";
        lVar.f66577d = 4987;
        k(lVar.a());
    }
}
