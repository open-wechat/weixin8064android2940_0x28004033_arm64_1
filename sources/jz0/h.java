package jz0;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import eo.r0;
import java.util.LinkedList;
import rf4.g0;

/* loaded from: classes10.dex */
public class h extends d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f284799d;

    /* renamed from: e */
    public final wq4.k f284800e;

    /* renamed from: f */
    public wq4.l f284801f;

    /* renamed from: g */
    public u0 f284802g;

    /* renamed from: h */
    public final String f284803h;

    public h(String str, int i16, String str2, long j16, String str3, String str4, String str5, String str6, boolean z16, LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wq4.k();
        lVar.f66575b = new wq4.l();
        lVar.f66577d = 2831;
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaalaunchbypayercustomize";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284799d = oVarA;
        wq4.k kVar = (wq4.k) oVarA.f66620a.f66594a;
        this.f284800e = kVar;
        oVarA.setIsUserCmd(true);
        try {
            kVar.f402783d = r0.b(str, rv.f32703b);
            kVar.f402784e = i16;
            kVar.f402785f = str2;
            kVar.f402786g = g0.b();
            kVar.f402787h = j16;
            kVar.f402788i = str3;
            kVar.f402789m = str4;
            kVar.f402790n = str5;
            kVar.f402791o = str6;
            kVar.f402792p = z16;
            kVar.f402793q = linkedList;
        } catch (Exception e16) {
            m2.e("MicroMsg.NetSceneAALaunchByPersonCustomize", "build NetSceneAALaunchByPerson request error: %s", e16.getMessage());
        }
        this.f284803h = str2;
        Object[] objArr = new Object[8];
        wq4.k kVar2 = this.f284800e;
        objArr[0] = kVar2.f402783d;
        objArr[1] = Integer.valueOf(kVar2.f402784e);
        wq4.k kVar3 = this.f284800e;
        objArr[2] = kVar3.f402785f;
        objArr[3] = Long.valueOf(kVar3.f402787h);
        wq4.k kVar4 = this.f284800e;
        String str7 = kVar4.f402788i;
        objArr[4] = str7 == null ? "" : str7;
        String str8 = kVar4.f402789m;
        objArr[5] = str8 == null ? "" : str8;
        String str9 = kVar4.f402790n;
        objArr[6] = str9 == null ? "" : str9;
        String str10 = kVar4.f402791o;
        objArr[7] = str10 != null ? str10 : "";
        m2.j("MicroMsg.NetSceneAALaunchByPersonCustomize", "NetSceneAALaunchByPersonCustomize, title: %s, scene: %s, groupid: %s, timestamp: %s, pic_cdn_url: %s, pic_cdn_thumb_url: %s, pf_order_no: %s , pic_cdn_md5: %s", objArr);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f284802g = u0Var;
        return dispatch(sVar, this.f284799d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2831;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneAALaunchByPersonCustomize", "onGYNetEnd, errType: %s, errCode: %s", Integer.valueOf(i17), Integer.valueOf(i18));
        wq4.l lVar = (wq4.l) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f284801f = lVar;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(lVar.f403629d);
        wq4.l lVar2 = this.f284801f;
        objArr[1] = lVar2.f403630e;
        objArr[2] = lVar2.f403631f;
        objArr[3] = Boolean.valueOf(lVar2.f403632g == null);
        m2.j("MicroMsg.NetSceneAALaunchByPersonCustomize", "retcode: %s, retmsg: %s, bill_no: %s, msgxml==null: %s", objArr);
        String str2 = this.f284801f.f403632g;
        u0 u0Var = this.f284802g;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
