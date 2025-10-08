package oj1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.di3;
import wq4.ei3;

/* loaded from: classes2.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f320217d;

    /* renamed from: e, reason: collision with root package name */
    public final o f320218e;

    /* renamed from: f, reason: collision with root package name */
    public long f320219f;

    /* renamed from: g, reason: collision with root package name */
    public final String f320220g;

    /* renamed from: h, reason: collision with root package name */
    public ei3 f320221h;

    public a(String str, String str2) {
        this.f320220g = str;
        l lVar = new l();
        lVar.f66577d = 1869;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/getweappbox";
        lVar.f66574a = new di3();
        lVar.f66575b = new ei3();
        o oVarA = lVar.a();
        this.f320218e = oVarA;
        ((di3) oVarA.f66620a.f66594a).f397369d = str2;
        m2.j("MicroMsg.Box.NetSceneBox", "Create NetSceneBox %s %s", str, str2);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f320219f = System.currentTimeMillis();
        this.f320217d = u0Var;
        return dispatch(sVar, this.f320218e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1869;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Box.NetSceneBox", "netId %d | errType %d | errCode %d | errMsg %s useTime %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, Long.valueOf(System.currentTimeMillis() - this.f320219f));
        this.f320221h = (ei3) this.f320218e.f66621b.f66604a;
        this.f320217d.onSceneEnd(i17, i18, str, this);
    }
}
