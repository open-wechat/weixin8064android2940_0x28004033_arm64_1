package lp3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import wq4.q4;
import wq4.r4;
import wq4.uc6;

/* loaded from: classes2.dex */
public class v extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f299160d;

    /* renamed from: e, reason: collision with root package name */
    public final List f299161e;

    public v(List list) {
        this.f299161e = list;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f299160d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        q4 q4Var = new q4();
        ArrayList arrayList = new ArrayList();
        List list = this.f299161e;
        if (list != null) {
            for (int i16 = 0; i16 < list.size(); i16++) {
                uc6 uc6Var = new uc6();
                uc6Var.f411544d = (String) list.get(i16);
                arrayList.add(uc6Var);
            }
        }
        q4Var.f407991d.addAll(arrayList);
        lVar.f66574a = q4Var;
        lVar.f66575b = new r4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/addtrustedfriends";
        lVar.f66577d = 583;
        lVar.f66578e = 0;
        return dispatch(sVar, lVar.a(), this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 583;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        updateDispatchIdNew(i16);
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneGetTrustedFriends", "errType:%d, errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
        }
        this.f299160d.onSceneEnd(i17, i18, str, this);
    }
}
