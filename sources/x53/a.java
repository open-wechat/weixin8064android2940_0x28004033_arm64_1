package x53;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.al4;
import wq4.zk4;

/* loaded from: classes.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f420873d;

    /* renamed from: e, reason: collision with root package name */
    public final o f420874e;

    /* renamed from: f, reason: collision with root package name */
    public al4 f420875f;

    /* renamed from: g, reason: collision with root package name */
    public final int f420876g;

    public a(String str, String str2, String str3, int i16) {
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        objArr[1] = str == null ? "" : str;
        objArr[2] = str == null ? "" : str;
        objArr[3] = x8.G1(str3);
        m2.j("MicroMsg.openim.NetSceneOpenImNotAutoSucceed", "NetSceneNotAutoSucceed action:%s originTpusername:%s op:%s heirTpusername%s", objArr);
        l lVar = new l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/notautosucceed";
        lVar.f66577d = 3713;
        lVar.f66574a = new zk4();
        lVar.f66575b = new al4();
        o oVarA = lVar.a();
        this.f420874e = oVarA;
        this.f420876g = i16;
        zk4 zk4Var = (zk4) oVarA.f66620a.f66594a;
        zk4Var.f416128d = str == null ? "" : str;
        zk4Var.f416129e = str2 == null ? "" : str2;
        zk4Var.f416130f = str3 == null ? "" : str3;
        zk4Var.f416131g = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f420873d = u0Var;
        o oVar = this.f420874e;
        this.f420875f = (al4) oVar.f66621b.f66604a;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3713;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.openim.NetSceneOpenImNotAutoSucceed", "onGYNetEnd:[%d,%d,%s]", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f420873d.onSceneEnd(i17, i18, str, this);
    }
}
