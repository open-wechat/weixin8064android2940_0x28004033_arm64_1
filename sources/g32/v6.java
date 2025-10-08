package g32;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.cd2;
import wq4.kd;
import wq4.q72;
import wq4.r72;
import wq4.rq0;
import wq4.w74;

/* loaded from: classes2.dex */
public final class v6 extends qp2.u {

    /* renamed from: g */
    public final LinkedList f235763g;

    /* renamed from: h */
    public final String f235764h;

    /* renamed from: i */
    public final com.tencent.mm.modelbase.o f235765i;

    /* renamed from: m */
    public com.tencent.mm.modelbase.u0 f235766m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(LinkedList sendMarkReadList) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(sendMarkReadList, "sendMarkReadList");
        this.f235763g = sendMarkReadList;
        this.f235764h = "Finder.NetSceneMarkRead";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3520;
        q72 q72Var = new q72();
        q72Var.set(2, sendMarkReadList);
        rq0 rq0VarA = i4.f235504a.a(3520);
        Iterator it = sendMarkReadList.iterator();
        while (it.hasNext()) {
            w74 w74Var = (w74) it.next();
            LinkedList list = rq0VarA.getList(7);
            if (list != null) {
                cd2 cd2Var = new cd2();
                cd2Var.set(1, w74Var.getString(4));
                cd2Var.set(0, Long.valueOf(w74Var.getLong(0)));
                list.add(cd2Var);
            }
        }
        q72Var.set(1, rq0VarA);
        lVar.f66574a = q72Var;
        r72 r72Var = new r72();
        r72Var.set(0, new kd());
        lVar.f66575b = r72Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findermarkread";
        this.f235765i = lVar.a();
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f235764h, "onGYNetEnd " + i16 + ' ' + i17 + ' ' + i18 + ' ' + str + ' ' + this.f235763g.size(), null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235766m;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235766m = u0Var;
        return dispatch(sVar, this.f235765i, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3520;
    }
}
