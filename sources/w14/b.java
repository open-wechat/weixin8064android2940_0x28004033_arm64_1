package w14;

import com.tencent.mm.autogen.mmdata.rpt.StoryPreviewReportStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.k16;
import wq4.m16;
import wq4.n16;

/* loaded from: classes4.dex */
public final class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final k16 f388406d;

    /* renamed from: e, reason: collision with root package name */
    public final x14.a f388407e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f388408f;

    /* renamed from: g, reason: collision with root package name */
    public u0 f388409g;

    public b(String clientId, k16 commentDetail, String str, x14.a aVar) {
        kotlin.jvm.internal.o.g(clientId, "clientId");
        kotlin.jvm.internal.o.g(commentDetail, "commentDetail");
        this.f388406d = commentDetail;
        this.f388407e = aVar;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new m16();
        lVar.f66575b = new n16();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmstorycomment";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.nfc.m.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f388408f = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StoryCommentRequest");
        m16 m16Var = (m16) fVar;
        m16Var.f404589d = clientId;
        m16Var.f404590e = commentDetail;
        d24.d dVar = d24.d.f207627a;
        StoryPreviewReportStruct storyPreviewReportStruct = d24.d.f207630d;
        m16Var.f404592g = (int) storyPreviewReportStruct.f57998e;
        m16Var.f404593h = (int) storyPreviewReportStruct.f57999f;
        m16Var.f404594i = str;
        m2.j("MicroMsg.StoryCgi.NetSceneStoryComment", "ClientId " + m16Var.f404589d + " PreviewEnterScene " + m16Var.f404592g + " sessionID: " + m16Var.f404594i + ' ', null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f388409g = callback;
        return dispatch(dispatcher, this.f388408f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.nfc.m.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.StoryCgi.NetSceneStoryComment", "netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str, null);
        k16 k16Var = this.f388406d;
        if (i17 == 0 && i18 == 0) {
            String str2 = k16Var.f402809m;
            if (str2 == null || str2.length() == 0) {
                g0.INSTANCE.B(994L, 6L, 1L);
            } else {
                g0.INSTANCE.B(994L, 5L, 1L);
            }
        } else {
            String str3 = k16Var.f402809m;
            if (str3 == null || str3.length() == 0) {
                g0 g0Var = g0.INSTANCE;
                g0Var.B(994L, 8L, 1L);
                if (i17 == 4) {
                    g0Var.B(994L, 10L, 1L);
                }
            } else {
                g0 g0Var2 = g0.INSTANCE;
                g0Var2.B(994L, 7L, 1L);
                if (i17 == 4) {
                    g0Var2.B(994L, 9L, 1L);
                }
            }
        }
        u0 u0Var = this.f388409g;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        } else {
            kotlin.jvm.internal.o.o("callback");
            throw null;
        }
    }
}
