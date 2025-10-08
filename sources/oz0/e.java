package oz0;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import wq4.be6;
import wq4.ce6;

/* loaded from: classes2.dex */
public class e extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f323193d;

    /* renamed from: e, reason: collision with root package name */
    public final o f323194e;

    public e(String str) {
        l lVar = new l();
        lVar.f66574a = new be6();
        lVar.f66575b = new ce6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/unbindqq";
        lVar.f66577d = ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f323194e = oVarA;
        ((be6) oVarA.f66620a.f66594a).f395515d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f323193d = u0Var;
        return dispatch(sVar, this.f323194e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        this.f323193d.onSceneEnd(i17, i18, str, this);
    }
}
