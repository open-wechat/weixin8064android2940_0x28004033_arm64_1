package ls0;

import com.tencent.maas.instamovie.MJExportSettings;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t5 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f300013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJExportSettings f300014e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f300015f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(MJExportSettings mJExportSettings, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        super(3, continuation);
        this.f300014e = mJExportSettings;
        this.f300015f = c0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        t5 t5Var = new t5(this.f300014e, this.f300015f, (Continuation) obj3);
        t5Var.f300013d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        t5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = (Throwable) this.f300013d;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_finder_maas_export_disable_export_retry, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasAlbumTemplateGlobalConfig", "disableExportRetry " + zNa, null);
        if (!(!zNa)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "export: disable retry", null);
            throw th6;
        }
        MJExportSettings mJExportSettings = this.f300014e;
        if (!kotlin.jvm.internal.o.b(mJExportSettings.getVideoEncoderName(), "VideoEncoderAMCHardware")) {
            throw th6;
        }
        this.f300015f.f292771d = true;
        mJExportSettings.f29565i = "VideoEncoderVCodec";
        return oh5.f0.f319900a;
    }
}
