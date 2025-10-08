package rz0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.lq3;
import wq4.mq3;
import wq4.nq3;

/* loaded from: classes4.dex */
public class m1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f350971d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f350972e;

    /* renamed from: f */
    public final LinkedList f350973f;

    /* renamed from: g */
    public String f350974g;

    public m1(ArrayList arrayList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mq3();
        lVar.f66575b = new nq3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/invitegooglecontact";
        lVar.f66577d = 489;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f350971d = lVar.a();
        this.f350973f = new LinkedList();
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            lq3 lq3Var = new lq3();
            lq3Var.f404322d = (String) arrayList.get(i16);
            this.f350973f.add(lq3Var);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        m2.j("MicroMsg.GoogleContact.NetSceneInviteGoogleContact", "doScene", null);
        this.f350972e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f350971d;
        mq3 mq3Var = (mq3) oVar.f66620a.f66594a;
        LinkedList linkedList = this.f350973f;
        mq3Var.f405104d = linkedList.size();
        mq3Var.f405105e = linkedList;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 489;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.GoogleContact.NetSceneInviteGoogleContact", "NetId:%d, ErrType:%d, ErrCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f350972e.onSceneEnd(i17, i18, str, this);
        } else {
            this.f350972e.onSceneEnd(i17, i18, str, this);
        }
    }
}
