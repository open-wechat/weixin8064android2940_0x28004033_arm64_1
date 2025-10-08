package rz0;

import java.util.LinkedList;
import wq4.om5;
import wq4.pm5;

/* loaded from: classes2.dex */
public class o1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f350995d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f350996e;

    public o1(int[] iArr) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new om5();
        lVar.f66575b = new pm5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendinviteemail";
        lVar.f66577d = 116;
        lVar.f66578e = 41;
        lVar.f66579f = 1000000041;
        this.f350996e = lVar.a();
        LinkedList linkedList = new LinkedList();
        for (int i16 : iArr) {
            linkedList.add(Integer.valueOf(i16));
        }
        com.tencent.mm.protobuf.f fVar = this.f350996e.f66620a.f66594a;
        ((om5) fVar).f406679e = linkedList;
        ((om5) fVar).f406678d = linkedList.size();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f350995d = u0Var;
        return dispatch(sVar, this.f350996e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 116;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        this.f350995d.onSceneEnd(i17, i18, str, this);
    }
}
