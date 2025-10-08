package cu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.c23;
import wq4.d23;

/* loaded from: classes2.dex */
public class j0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f206049d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f206050e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f206051f;

    public j0(String str, Object obj) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new c23();
        lVar.f66575b = new d23();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/getbizchatmyuserinfo";
        lVar.f66577d = 1354;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f206050e = oVarA;
        ((c23) oVarA.f66620a.f66594a).f396096d = str;
        this.f206051f = obj;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f206049d = u0Var;
        m2.j("MicroMsg.brandservice.NetSceneGetBizChatMyUserInfo", "do scene", null);
        return dispatch(sVar, this.f206050e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1354;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f206049d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
