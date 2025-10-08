package se4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import com.tencent.mm.wallet_core.ui.r1;
import wq4.kq;
import wq4.lq;

/* loaded from: classes4.dex */
public abstract class a extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f355206d;

    /* renamed from: e, reason: collision with root package name */
    public final o f355207e;

    public a(String str, int i16, int i17) {
        l lVar = new l();
        kq kqVar = new kq();
        kqVar.f403346f = str;
        kqVar.f403344d = i16;
        kqVar.f403345e = i17;
        lVar.f66574a = kqVar;
        lVar.f66575b = new lq();
        lVar.f66576c = getUri();
        lVar.f66577d = getFuncId();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        r1.L(str);
        lVar.f66581h = 0;
        this.f355207e = lVar.a();
        m2.j("MicroMsg.NetSceneCancelPay", "request uri: %s, reqKey: %s, payScene: %d, payChannel:%d", getUri(), str, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f355206d = u0Var;
        return dispatch(sVar, this.f355207e, this);
    }

    public abstract int getFuncId();

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return getFuncId();
    }

    public abstract String getUri();

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        getUri();
        if (i17 == 0 && i18 == 0) {
            try {
                lq lqVar = (lq) ((o) v0Var).f66621b.f66604a;
                m2.j("MicroMsg.NetSceneCancelPay", "NetSceneCancelPay BaseResponse.Ret is %d, BaseResponse.ErrMsg is %s", Integer.valueOf(lqVar.BaseResponse.f403044d), lqVar.BaseResponse.f403045e);
            } catch (Exception e16) {
                m2.j("MicroMsg.NetSceneCancelPay", e16.getMessage(), null);
            }
        }
        u0 u0Var = this.f355206d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
