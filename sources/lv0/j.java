package lv0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s53.i0;
import wq4.b20;
import wq4.c20;
import wq4.mq4;
import wq4.nh5;

/* loaded from: classes7.dex */
public class j extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f300837d;

    /* renamed from: e, reason: collision with root package name */
    public final g f300838e;

    /* renamed from: f, reason: collision with root package name */
    public final List f300839f;

    public j(List list) {
        ArrayList arrayList = new ArrayList();
        this.f300839f = arrayList;
        arrayList.addAll(list);
        g gVar = new g();
        this.f300838e = gVar;
        mq4 mq4Var = ((h) gVar.getReqObj()).f300835a;
        c20 c20Var = new c20();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i0 i0Var = (i0) it.next();
            byte[] bArrA = i0Var.a();
            b20 b20Var = new b20();
            b20Var.f395256d = i0Var.b();
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrA);
            b20Var.f395257e = nh5Var;
            c20Var.f396095e.add(b20Var);
        }
        c20Var.f396094d = list.size();
        list.size();
        mq4Var.f405106d = c20Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f300837d = u0Var;
        return dispatch(sVar, this.f300838e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.pay.x.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f300837d.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 5;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }
}
