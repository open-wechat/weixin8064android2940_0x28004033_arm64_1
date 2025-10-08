package d01;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.q24;
import wq4.th5;
import wq4.wd3;
import wq4.xd3;

/* loaded from: classes4.dex */
public class f extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f207323d;

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wd3();
        lVar.f66575b = new xd3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getsafetyinfo";
        lVar.f66577d = 850;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f207323d = u0Var;
        return dispatch(sVar, oVarA, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 850;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        LinkedList linkedList;
        th5 th5Var;
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneGetSafetyInfo", "errType:%d, errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
        }
        xd3 xd3Var = (xd3) ((o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0) {
            if (xd3Var == null || (th5Var = xd3Var.f414224d) == null || (linkedList = th5Var.f410770d) == null) {
                linkedList = null;
            }
            if (linkedList != null) {
                m2.j("MicroMsg.NetSceneGetSafetyInfo", "NetSceneGetSafetyInfo onGYNetEnd get list.size = " + linkedList.size(), null);
                k.aa().execSQL("SafeDeviceInfo", "delete from SafeDeviceInfo");
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    k.aa().insertNotify(new h((q24) it.next()), false);
                }
                k.aa().doNotify();
            }
        }
        this.f207323d.onSceneEnd(i17, i18, str, this);
    }
}
