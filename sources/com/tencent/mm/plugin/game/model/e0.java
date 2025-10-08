package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.ek5;

/* loaded from: classes9.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f131840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f131841e;

    public e0(f0 f0Var, com.tencent.mm.modelbase.n1 n1Var) {
        this.f131841e = f0Var;
        this.f131840d = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        boolean z16 = f0.f131870e;
        f0 f0Var = this.f131841e;
        f0Var.f131873d += 20;
        ek5 ek5Var = (ek5) ((i3) this.f131840d).f131904e.f66621b.f66604a;
        if (ek5Var == null) {
            str = null;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSearchGameList", "resp == null", null);
        } else {
            str = ek5Var.f398248d;
        }
        u uVar = new u(str);
        JSONObject jSONObject = uVar.f131999a;
        LinkedList linkedListA = s.a(jSONObject.optJSONArray("items"));
        Iterator it = linkedListA.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            bVar.M = bVar.f131774c2;
            bVar.A = true;
        }
        aw2.n.c(linkedListA);
        LinkedList linkedList = f0.f131871f;
        linkedList.add(uVar);
        int iOptInt = jSONObject.optInt("remainingCount");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameListUpdater", "remainingCount: %d", Integer.valueOf(iOptInt));
        if (iOptInt > 0) {
            rg0.j1.d().g(new i3(f0Var.f131873d, 20));
            return;
        }
        f0.f131870e = false;
        f0.f131872g.quit();
        rg0.j1.d().s(1215, f0Var);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_GAME_SEARCH_LIST_UPDATE_TIME_LONG, Long.valueOf(System.currentTimeMillis()));
        if (x8.L0(linkedList)) {
            return;
        }
        rg0.j1.e().j(new t(linkedList));
    }
}
