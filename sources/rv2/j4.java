package rv2;

/* loaded from: classes5.dex */
public final class j4 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ zt2.d f349862a;

    public j4(zt2.d dVar) {
        this.f349862a = dVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        if (i16 == 0 && i17 == 0 && oVar != null) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.videougc.ReportLocalWxagVideoResponse");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniGameVideoProcessor", "gamelog.report , manage video , reportlocalwxagvideo reso RET = " + ((zt2.e) fVar).f447390d, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MiniGameVideoProcessor", "gamelog.report , manage video , reportlocalwxagvideo, doReportCgi failed errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + "  op = " + this.f349862a.f447388d, null);
    }
}
