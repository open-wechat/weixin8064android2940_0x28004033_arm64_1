package rz0;

import java.util.HashSet;
import java.util.LinkedList;
import wq4.ti4;
import wq4.ui4;
import wq4.xi4;

/* loaded from: classes8.dex */
public class f1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f350924d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f350925e;

    public f1(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ti4();
        lVar.f66575b = new ui4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/newgetinvitefriend";
        lVar.f66577d = 135;
        lVar.f66578e = 23;
        lVar.f66579f = 1000000023;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f350924d = oVarA;
        ((ti4) oVarA.f66620a.f66594a).f410789d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f350925e = u0Var;
        return dispatch(sVar, this.f350924d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 135;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        ui4 ui4Var = (ui4) this.f350924d.f66621b.f66604a;
        ui4Var.f411648e.size();
        ui4Var.f411650g.size();
        HashSet hashSet = new HashSet();
        LinkedList linkedList = new LinkedList();
        for (int i19 = 0; i19 < ui4Var.f411647d; i19++) {
            if (!hashSet.contains(((xi4) ui4Var.f411648e.get(i19)).f414361h)) {
                linkedList.add((xi4) ui4Var.f411648e.get(i19));
                hashSet.add(((xi4) ui4Var.f411648e.get(i19)).f414361h);
            }
        }
        ui4Var.f411648e = linkedList;
        ui4Var.f411647d = linkedList.size();
        this.f350925e.onSceneEnd(i17, i18, str, this);
    }
}
