package cu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.li;
import wq4.y13;
import wq4.z13;

/* loaded from: classes4.dex */
public class i0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f206042d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f206043e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f206044f = new HashMap();

    public i0(LinkedList linkedList) {
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            li liVar = (li) it.next();
            String str = liVar.f404078e;
            String str2 = liVar.f404077d;
            if (str2 != null && str != null) {
                this.f206044f.put(str, str2);
            }
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new y13();
        lVar.f66575b = new z13();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/getbizchatinfolist";
        lVar.f66577d = 1365;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f206043e = oVarA;
        ((y13) oVarA.f66620a.f66594a).f414827d = linkedList;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f206042d = u0Var;
        m2.j("MicroMsg.brandservice.NetSceneGetBizChatInfoList", "do scene", null);
        return dispatch(sVar, this.f206043e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1365;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f206042d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
