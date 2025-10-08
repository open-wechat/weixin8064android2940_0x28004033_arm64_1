package tq4;

import java.io.IOException;
import wq4.qe6;

/* loaded from: classes11.dex */
public class eg extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public qe6 f366595a = new qe6();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        wq4.ab abVar;
        try {
            qe6 qe6Var = (qe6) this.f366595a.parseFrom(bArr);
            this.f366595a = qe6Var;
            qg.b(this, qe6Var.getBaseResponse());
            if (this.f366595a.getBaseResponse().f403044d == 0 && ((abVar = this.f366595a.f408226e) == null || abVar.f394572d == 0 || com.tencent.mm.sdk.platformtools.x8.M0(yy0.j1.d(abVar.f394574f)))) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAuth", "retcode 0 but invalid auth sect resp or invalid uin or invalid session", null);
                this.f366595a.getBaseResponse().f403044d = -1;
            }
            String errMsg = getErrMsg();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAuth", "summerauthkick auto errmsg[%s]", errMsg);
            rg0.m.f345540w = errMsg;
            return this.f366595a.getBaseResponse().f403044d;
        } catch (IOException e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAuth", "toProtoBuf :%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            this.f366595a.getBaseResponse().f403044d = -1;
            return -1;
        }
    }
}
