package jf4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.mb3;
import wq4.nb3;

/* loaded from: classes2.dex */
public class k extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f279699d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f279700e;

    /* renamed from: f, reason: collision with root package name */
    public String f279701f = "";

    /* renamed from: g, reason: collision with root package name */
    public boolean f279702g = false;

    public k() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mb3();
        lVar.f66575b = new nb3();
        lVar.f66576c = "/cgi-bin/mmpay-bin/getpayuserduty";
        lVar.f66577d = 2541;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f279699d = oVarA;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f279700e = u0Var;
        ie3.c.a().getClass();
        return dispatch(sVar, this.f279699d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2541;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            this.f279700e.onSceneEnd(i17, i18, str, this);
            return;
        }
        nb3 nb3Var = (nb3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        String str2 = nb3Var.f405555f;
        this.f279701f = str2;
        String str3 = nb3Var.f405557h;
        boolean z16 = nb3Var.f405556g;
        this.f279702g = z16;
        m2.j("MircoMsg.NetSceneGetPayUserDuty", "duty_info %s ,duty_info_darkmode %s need_agree_duty %s", str2, str3, Boolean.valueOf(z16));
        this.f279700e.onSceneEnd(i17, i18, str, this);
    }
}
