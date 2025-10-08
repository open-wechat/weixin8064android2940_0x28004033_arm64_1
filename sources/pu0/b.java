package pu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import nt0.b2;
import nt0.g9;
import nt0.n8;

/* loaded from: classes4.dex */
public class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final i8 f330722d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f330723e;

    /* renamed from: f, reason: collision with root package name */
    public final q3 f330724f = new a(this);

    public b(String str, String str2, String str3) {
        i8 i8Var = new i8();
        this.f330722d = i8Var;
        i8Var.C1(1);
        i8Var.G1(str2);
        i8Var.h1(g9.o(str2));
        i8Var.p1(1);
        i8Var.g1(str3);
        i8Var.setType(b2.A(str2));
        long jKa = ((k8) n8.b().v()).Ka(i8Var);
        nh5.a.g(null, jKa != -1);
        m2.j("MicroMsg.NetSceneSendMsgFake", "new msg inserted to db , local id = " + jKa, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f330723e = u0Var;
        m2.j("MicroMsg.NetSceneSendMsgFake", "send local msg, msgId = " + this.f330722d.getMsgId(), null);
        this.f330724f.sendEmptyMessageDelayed(0, 500L);
        return 999;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 522;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        StringBuilder sb6 = new StringBuilder("recv local msg, msgId = ");
        i8 i8Var = this.f330722d;
        sb6.append(i8Var.getMsgId());
        m2.j("MicroMsg.NetSceneSendMsgFake", sb6.toString(), null);
        i8Var.C1(2);
        i8Var.h1(g9.m(i8Var.V0(), System.currentTimeMillis() / 1000));
        ((k8) n8.b().v()).sb(i8Var.getMsgId(), i8Var);
        this.f330723e.onSceneEnd(0, 0, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }
}
