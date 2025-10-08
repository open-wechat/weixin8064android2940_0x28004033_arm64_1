package lp3;

import com.tencent.mm.modelbase.n1;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import wq4.hm5;
import wq4.im5;

/* loaded from: classes4.dex */
public class f0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f299098d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f299099e;

    public f0(String str, String str2, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hm5();
        lVar.f66575b = new im5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendfeedback";
        lVar.f66577d = ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f299099e = oVarA;
        hm5 hm5Var = (hm5) oVarA.f66620a.f66594a;
        hm5Var.f400902d = str;
        hm5Var.f400903e = str2;
        hm5Var.f400904f = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f299098d = u0Var;
        return dispatch(sVar, this.f299099e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f299098d.onSceneEnd(i17, i18, str, this);
    }
}
