package xg3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f423420d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f423421e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f423422f;

    public d0(ArrayList arrayList) {
        this.f423422f = arrayList;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new c();
        lVar.f66575b = new d();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkconversationfile";
        lVar.f66577d = 483;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f423421e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f423420d = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f423421e;
        c cVar = (c) oVar.f66620a.f66594a;
        ArrayList arrayList = this.f423422f;
        cVar.f423410d = arrayList.size();
        LinkedList linkedList = new LinkedList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Long) it.next()).longValue();
            h hVar = new h();
            hVar.f423449e = jLongValue;
            linkedList.add(hVar);
            m2.j("MicroMsg.NetSceneCheckConversationFile", "MsgId: %d", Long.valueOf(jLongValue));
        }
        cVar.f423411e = linkedList;
        m2.j("MicroMsg.NetSceneCheckConversationFile", "Count = %d, MsgInfoList.size = %d", Integer.valueOf(cVar.f423410d), Integer.valueOf(cVar.f423411e.size()));
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 483;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.u0 u0Var;
        m2.j("MicroMsg.NetSceneCheckConversationFile", "onGYNetEnd, netId: %d, errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if ((i17 != 0 || i18 != 0) && (u0Var = this.f423420d) != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
            return;
        }
        com.tencent.mm.modelbase.u0 u0Var2 = this.f423420d;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
