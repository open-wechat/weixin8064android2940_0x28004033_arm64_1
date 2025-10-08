package cu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.e23;
import wq4.f23;
import wq4.hm;

/* loaded from: classes4.dex */
public class k0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f206055d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f206056e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f206057f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final Object f206058g;

    public k0(LinkedList linkedList, Object obj) {
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            hm hmVar = (hm) it.next();
            LinkedList linkedList2 = hmVar.f400895e;
            String str = hmVar.f400894d;
            if (str != null && linkedList2 != null && linkedList2.size() > 0) {
                Iterator it5 = linkedList2.iterator();
                while (it5.hasNext()) {
                    this.f206057f.put((String) it5.next(), str);
                }
            }
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new e23();
        lVar.f66575b = new f23();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/getbizchatuserinfolist";
        lVar.f66577d = k61.b.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f206056e = oVarA;
        ((e23) oVarA.f66620a.f66594a).f397853d = linkedList;
        this.f206058g = obj;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f206055d = u0Var;
        m2.j("MicroMsg.brandservice.NetSceneGetBizChatUserInfoList", "do scene", null);
        return dispatch(sVar, this.f206056e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return k61.b.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f206055d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
