package e02;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.ay;
import wq4.cy;
import wq4.wl0;
import wq4.zx;

/* loaded from: classes4.dex */
public class a extends n1 implements l0 {

    /* renamed from: d */
    public final o f217654d;

    /* renamed from: e */
    public u0 f217655e = null;

    public a(List list) {
        l lVar = new l();
        lVar.f66574a = new zx();
        lVar.f66575b = new ay();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkfavitem";
        lVar.f66577d = 405;
        lVar.f66578e = 196;
        lVar.f66579f = 1000000196;
        o oVarA = lVar.a();
        this.f217654d = oVarA;
        zx zxVar = (zx) oVarA.f66620a.f66594a;
        LinkedList linkedList = new LinkedList();
        zxVar.f416451d = linkedList;
        linkedList.addAll(list);
        zxVar.f416452e = 1;
        m2.j("MicroMsg.Fav.NetSceneCheckFavItem", "NetSceneCheckFavItem CHECK_FAV_ITEM_SCENE_FIX_OBJECT %s", Integer.valueOf(list.size()));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f217655e = u0Var;
        return dispatch(sVar, this.f217654d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 405;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Fav.NetSceneCheckFavItem", "netId %d errType %d errCode %d errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        ay ayVar = (ay) ((o) v0Var).f66621b.f66604a;
        if (i17 != 0 || i18 != 0) {
            m2.j("MicroMsg.Fav.NetSceneCheckFavItem", "NetSceneCheckFavItem,cgi return error,errcode:%d,errType:%d", Integer.valueOf(i18), Integer.valueOf(i17));
            this.f217655e.onSceneEnd(i17, i18, str, this);
            return;
        }
        Iterator it = ayVar.f395167d.iterator();
        while (it.hasNext()) {
            cy cyVar = (cy) it.next();
            m2.j("MicroMsg.Fav.NetSceneCheckFavItem", "NetSceneCheckFavItem, onGYNetEnd,favid: %d, ret: %d", Integer.valueOf(cyVar.f396871d), Integer.valueOf(cyVar.f396872e));
        }
        this.f217655e.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 10;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }

    public a(wl0 wl0Var) {
        l lVar = new l();
        lVar.f66574a = new zx();
        lVar.f66575b = new ay();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkfavitem";
        lVar.f66577d = 405;
        lVar.f66578e = 196;
        lVar.f66579f = 1000000196;
        o oVarA = lVar.a();
        this.f217654d = oVarA;
        zx zxVar = (zx) oVarA.f66620a.f66594a;
        zxVar.f416453f = wl0Var;
        zxVar.f416452e = 2;
        m2.j("MicroMsg.Fav.NetSceneCheckFavItem", "NetSceneCheckFavItem CHECK_FAV_ITEM_SCENE_FIX_DATA %s", Integer.valueOf(wl0Var.f413521d));
    }
}
