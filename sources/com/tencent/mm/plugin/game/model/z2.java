package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes6.dex */
public class z2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: f */
    public static final String f132134f = com.tencent.mm.plugin.game.commlib.util.m.b(com.tencent.mm.plugin.game.commlib.util.l.PERMANENT) + "tabnav/";

    /* renamed from: g */
    public static final com.tencent.mm.modelbase.u0 f132135g = new v2();

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f132136d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f132137e;

    public z2() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vv2.b2();
        lVar.f66575b = new vv2.c2();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getgameindex4tabnav";
        lVar.f66577d = 2641;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f132137e = lVar.a();
    }

    public static void K(List list, y2 y2Var) {
        if (x8.L0(list)) {
            if (y2Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGameIndex4TabNav", "nav icon download complete! save nav data", null);
                ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).sa().R0("game_index4_tab_nav", ((w2) y2Var).f132070a);
                return;
            }
            return;
        }
        String str = (String) list.remove(0);
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGameIndex4TabNav", "iconUrl is null", null);
            K(list, y2Var);
            return;
        }
        String str2 = f132134f + rj.k.g(str.getBytes());
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417285f = str2;
        vu0.a.b().d(str, fVar.a(), new x2(str, list, y2Var));
    }

    public static void L(vv2.c2 c2Var) {
        if (c2Var == null) {
            return;
        }
        LinkedList linkedList = c2Var.f386311d;
        if (x8.L0(linkedList)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGameIndex4TabNav", "nav list is null", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            vv2.g1 g1Var = (vv2.g1) it.next();
            if (g1Var != null) {
                arrayList.add(g1Var.f386410i);
                arrayList.add(g1Var.f386411m);
            }
        }
        K(arrayList, new w2(c2Var));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f132136d = u0Var;
        return dispatch(sVar, this.f132137e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2641;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGameIndex4TabNav", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        this.f132136d.onSceneEnd(i17, i18, str, this);
    }
}
