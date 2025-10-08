package jz0;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import eo.r0;
import java.util.LinkedList;
import java.util.List;
import rf4.g0;

/* loaded from: classes10.dex */
public class g extends d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f284794d;

    /* renamed from: e */
    public final wq4.m f284795e;

    /* renamed from: f */
    public wq4.n f284796f;

    /* renamed from: g */
    public u0 f284797g;

    /* renamed from: h */
    public final String f284798h;

    public g(String str, long j16, List list, int i16, String str2, long j17, String str3, String str4, String str5, String str6, boolean z16, LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wq4.m();
        lVar.f66575b = new wq4.n();
        lVar.f66577d = 1655;
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaalaunchbyperson";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284794d = oVarA;
        wq4.m mVar = (wq4.m) oVarA.f66620a.f66594a;
        this.f284795e = mVar;
        oVarA.setIsUserCmd(true);
        try {
            mVar.f404541d = r0.b(str, rv.f32703b);
            mVar.f404542e = j16;
            LinkedList linkedList2 = new LinkedList();
            mVar.f404543f = linkedList2;
            linkedList2.addAll(list);
            mVar.f404544g = i16;
            mVar.f404545h = str2;
            mVar.f404546i = g0.b();
            mVar.f404547m = j17;
            mVar.f404548n = str3;
            mVar.f404549o = str4;
            mVar.f404550p = str5;
            mVar.f404551q = str6;
            mVar.f404552r = z16;
            mVar.f404553s = linkedList;
        } catch (Exception e16) {
            m2.e("MicroMsg.NetSceneAALaunchByPerson", "build NetSceneAALaunchByPerson request error: %s", e16.getMessage());
        }
        this.f284798h = str2;
        Object[] objArr = new Object[10];
        wq4.m mVar2 = this.f284795e;
        objArr[0] = mVar2.f404541d;
        objArr[1] = Long.valueOf(mVar2.f404542e);
        wq4.m mVar3 = this.f284795e;
        objArr[2] = mVar3.f404543f;
        objArr[3] = Integer.valueOf(mVar3.f404544g);
        wq4.m mVar4 = this.f284795e;
        objArr[4] = mVar4.f404545h;
        objArr[5] = Long.valueOf(mVar4.f404547m);
        wq4.m mVar5 = this.f284795e;
        String str7 = mVar5.f404548n;
        objArr[6] = str7 == null ? "" : str7;
        String str8 = mVar5.f404549o;
        objArr[7] = str8 == null ? "" : str8;
        String str9 = mVar5.f404550p;
        objArr[8] = str9 == null ? "" : str9;
        String str10 = mVar5.f404551q;
        objArr[9] = str10 != null ? str10 : "";
        m2.j("MicroMsg.NetSceneAALaunchByPerson", "NetSceneAALaunchByPerson, title: %s, total_pay_amount: %s, payer_list: %s, scene: %s, groupid: %s, timestamp: %s, pic_cdn_url: %s, pic_cdn_thumb_url: %s, pf_order_no: %s , pic_cdn_md5:%s", objArr);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f284797g = u0Var;
        return dispatch(sVar, this.f284794d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1655;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneAALaunchByPerson", "onGYNetEnd, errType: %s, errCode: %s", Integer.valueOf(i17), Integer.valueOf(i18));
        wq4.n nVar = (wq4.n) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f284796f = nVar;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(nVar.f405287d);
        wq4.n nVar2 = this.f284796f;
        objArr[1] = nVar2.f405288e;
        objArr[2] = nVar2.f405289f;
        objArr[3] = Boolean.valueOf(nVar2.f405290g == null);
        m2.j("MicroMsg.NetSceneAALaunchByPerson", "retcode: %s, retmsg: %s, bill_no: %s, msgxml==null: %s", objArr);
        String str2 = this.f284796f.f405290g;
        u0 u0Var = this.f284797g;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
