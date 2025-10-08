package jz0;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import java.net.URLEncoder;
import java.util.LinkedList;
import java.util.List;
import rf4.g0;

/* loaded from: classes10.dex */
public class f extends d1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f284789d;

    /* renamed from: e */
    public final wq4.i f284790e;

    /* renamed from: f */
    public wq4.j f284791f;

    /* renamed from: g */
    public u0 f284792g;

    /* renamed from: h */
    public final String f284793h;

    public f(long j16, String str, List list, int i16, long j17, String str2, String str3, String str4, String str5, String str6, boolean z16, LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wq4.i();
        lVar.f66575b = new wq4.j();
        lVar.f66577d = 1624;
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaalaunchbymoney";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f284793h = str2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284789d = oVarA;
        wq4.i iVar = (wq4.i) oVarA.f66620a.f66594a;
        this.f284790e = iVar;
        oVarA.setIsUserCmd(true);
        if (list != null) {
            try {
                if (list.size() > 0) {
                    iVar.f401193d = list.size();
                    iVar.f401194e = j16;
                    iVar.f401195f = URLEncoder.encode(str, rv.f32703b);
                    LinkedList linkedList2 = new LinkedList();
                    iVar.f401196g = linkedList2;
                    linkedList2.addAll(list);
                    iVar.f401197h = i16;
                    iVar.f401198i = str2;
                    iVar.f401199m = g0.b();
                    iVar.f401200n = j17;
                    iVar.f401201o = str3;
                    iVar.f401202p = str4;
                    iVar.f401203q = str5;
                    iVar.f401204r = str6;
                    iVar.f401205s = z16;
                    iVar.f401206t = linkedList;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.NetSceneAALaunchByMoney", "build NetSceneAALaunchByMoney request error: %s", e16.getMessage());
            }
        }
        Object[] objArr = new Object[11];
        objArr[0] = Integer.valueOf(this.f284790e.f401193d);
        objArr[1] = Long.valueOf(this.f284790e.f401194e);
        wq4.i iVar2 = this.f284790e;
        objArr[2] = iVar2.f401195f;
        objArr[3] = iVar2.f401196g;
        objArr[4] = Integer.valueOf(iVar2.f401197h);
        wq4.i iVar3 = this.f284790e;
        objArr[5] = iVar3.f401198i;
        objArr[6] = Long.valueOf(iVar3.f401200n);
        wq4.i iVar4 = this.f284790e;
        String str7 = iVar4.f401201o;
        objArr[7] = str7 == null ? "" : str7;
        String str8 = iVar4.f401202p;
        objArr[8] = str8 == null ? "" : str8;
        String str9 = iVar4.f401203q;
        objArr[9] = str9 == null ? "" : str9;
        String str10 = iVar4.f401204r;
        objArr[10] = str10 != null ? str10 : "";
        m2.j("MicroMsg.NetSceneAALaunchByMoney", "NetSceneAALaunchByMoney, total_num: %s, per_amount: %s, title: %s, payer_list: %s, scene: %s, groupid: %s, timestamp: %s, pic_cdn_url: %s, pic_cdn_thumb_url: %s, pf_order_no: %s,pic_cdn_md5:%s", objArr);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        m2.j("MicroMsg.NetSceneAALaunchByMoney", "doScene", null);
        this.f284792g = u0Var;
        return dispatch(sVar, this.f284789d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1624;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneAALaunchByMoney", "onGYNetEnd, errType: %s, errCode: %s", Integer.valueOf(i17), Integer.valueOf(i18));
        wq4.j jVar = (wq4.j) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f284791f = jVar;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(jVar.f401994d);
        wq4.j jVar2 = this.f284791f;
        objArr[1] = jVar2.f401995e;
        objArr[2] = Boolean.valueOf(jVar2.f401997g == null);
        objArr[3] = this.f284791f.f401996f;
        m2.j("MicroMsg.NetSceneAALaunchByMoney", "retcode: %s, retmsg: %s, msgxml==null: %s, billNo: %s", objArr);
        String str2 = this.f284791f.f401997g;
        u0 u0Var = this.f284792g;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    public f(long j16, String str, int i16, int i17, long j17, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wq4.i();
        lVar.f66575b = new wq4.j();
        lVar.f66577d = 1624;
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaalaunchbymoney";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284789d = oVarA;
        wq4.i iVar = (wq4.i) oVarA.f66620a.f66594a;
        this.f284790e = iVar;
        this.f284793h = str2;
        try {
            iVar.f401193d = i16;
            iVar.f401194e = j16;
            iVar.f401195f = URLEncoder.encode(str, rv.f32703b);
            iVar.f401196g = new LinkedList();
            iVar.f401197h = i17;
            iVar.f401198i = str2;
            iVar.f401199m = g0.b();
            iVar.f401200n = j17;
        } catch (Exception e16) {
            m2.e("MicroMsg.NetSceneAALaunchByMoney", "build NetSceneAALaunchByMoney request error: %s", e16.getMessage());
        }
        Integer numValueOf = Integer.valueOf(this.f284790e.f401193d);
        Long lValueOf = Long.valueOf(this.f284790e.f401194e);
        wq4.i iVar2 = this.f284790e;
        String str3 = iVar2.f401195f;
        LinkedList linkedList = iVar2.f401196g;
        Integer numValueOf2 = Integer.valueOf(iVar2.f401197h);
        wq4.i iVar3 = this.f284790e;
        m2.j("MicroMsg.NetSceneAALaunchByMoney", "NetSceneAALaunchByMoney, total_num: %s, per_amount: %s, title: %s, payer_list: %s, scene: %s, groupid: %s, timestamp", numValueOf, lValueOf, str3, linkedList, numValueOf2, iVar3.f401198i, Long.valueOf(iVar3.f401200n));
    }
}
