package ed4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;

/* loaded from: classes13.dex */
public class v implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f220561d;

    public v(w wVar) {
        this.f220561d = wVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        nd4.d0.c("MicroMsg.NetSceneVoipSpeedResult", "VoipContext onVoipSpeedResultResp errType=" + i16 + " errCode=" + i17 + " errMsg=" + str);
        this.f220561d.f220548g.h();
    }
}
