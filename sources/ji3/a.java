package ji3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import wq4.x64;
import wq4.y64;

/* loaded from: classes2.dex */
public final class a extends n1 implements l0 {

    /* renamed from: d */
    public final o f280250d;

    /* renamed from: e */
    public u0 f280251e;

    public a(long j16, List feedbackList) {
        kotlin.jvm.internal.o.g(feedbackList, "feedbackList");
        l lVar = new l();
        lVar.f66574a = new x64();
        lVar.f66575b = new y64();
        lVar.f66576c = "/cgi-bin/spr-bin/mmsprreportrecommendedmusicfeedback";
        lVar.f66577d = 3822;
        o oVarA = lVar.a();
        this.f280250d = oVarA;
        f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MMSPRReportRecommendedMusicFeedbackRequest");
        x64 x64Var = (x64) fVar;
        x64Var.f414055d = j16;
        x64Var.f414056e.addAll(feedbackList);
        m2.j("MicroMsg.NetSceneStoryAudioReport", "LogStory: report music " + j16 + ' ' + feedbackList.size(), null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f280251e = callback;
        return dispatch(dispatcher, this.f280250d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3822;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneStoryAudioReport", "onGYNetEnd " + i16 + ", " + i17 + ", " + i18 + ", " + str, null);
        u0 u0Var = this.f280251e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
