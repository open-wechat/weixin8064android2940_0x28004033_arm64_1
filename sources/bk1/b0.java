package bk1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import rg0.j1;
import wq4.c03;
import wq4.d03;
import wq4.r0;

/* loaded from: classes4.dex */
public class b0 extends n1 implements l0 {

    /* renamed from: d */
    public u0 f16591d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f16592e;

    /* renamed from: f */
    public final LinkedList f16593f;

    public b0() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new c03();
        lVar.f66575b = new d03();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getapplist";
        lVar.f66577d = 387;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f16592e = oVarA;
        this.f16593f = new LinkedList();
        c03 c03Var = (c03) oVarA.f66620a.f66594a;
        j1.i();
        Object objL = j1.u().d().l(196610, null);
        Object[] objArr = new Object[2];
        objArr[0] = 196610;
        objArr[1] = objL == null ? "null" : objL.toString();
        m2.j("MicroMsg.BrandService.BrandServiceApplication", "get config, key[%d], value[%s]", objArr);
        int iJ1 = x8.j1((Integer) objL, 0);
        c03Var.f396033d = iJ1;
        m2.j("MicroMsg.BrandService.NetSceneGetAppList", "info: request hash code %d", Integer.valueOf(iJ1));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f16591d = u0Var;
        m2.j("MicroMsg.BrandService.NetSceneGetAppList", "do scene", null);
        return dispatch(sVar, this.f16592e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 387;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.s("MicroMsg.BrandService.NetSceneGetAppList", "on scene end code(%d, %d)", Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            d03 d03Var = (d03) this.f16592e.f66621b.f66604a;
            m2.j("MicroMsg.BrandService.NetSceneGetAppList", "ok, hash code is %d, count is %d", Integer.valueOf(d03Var.f396944f), Integer.valueOf(d03Var.f396942d));
            rj1.m.b(196610, Integer.valueOf(d03Var.f396944f));
            Iterator it = d03Var.f396943e.iterator();
            while (it.hasNext()) {
                this.f16593f.add(((r0) it.next()).f408605d);
            }
        }
        this.f16591d.onSceneEnd(i17, i18, str, this);
    }
}
