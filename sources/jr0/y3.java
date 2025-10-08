package jr0;

import com.tencent.maas.camerafun.MJAuditCaptureSettings;
import com.tencent.maas.instamovie.MJRecordingSettings;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f283047d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283048e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f283049f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f283050g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(z7 z7Var, String str, String str2, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f283047d = z7Var;
        this.f283048e = str;
        this.f283049f = str2;
        this.f283050g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y3(this.f283047d, this.f283048e, this.f283049f, this.f283050g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y3 y3Var = (y3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        xq0.e1 e1Var = this.f283047d.M1;
        if (e1Var != null) {
            String draftBundleDirPath = this.f283048e;
            String videoOutputFilePath = kk3.h.d(kk3.h.f290933a, null, null, 3, null);
            MJRecordingSettings mJRecordingSettingsP = this.f283047d.p();
            MJAuditCaptureSettings mJAuditCaptureSettingsA = uj2.a.a(uj2.a.f373432a, this.f283049f, false, 2, null);
            di5.l callback = this.f283050g;
            kotlin.jvm.internal.o.g(draftBundleDirPath, "draftBundleDirPath");
            kotlin.jvm.internal.o.g(videoOutputFilePath, "videoOutputFilePath");
            kotlin.jvm.internal.o.g(callback, "callback");
            if (e1Var.f426317b != xq0.d0.f426278d) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaterialImportHelper", "openAsyncAIGCDraft: importPreviewState " + e1Var.f426317b, null);
                callback.invoke(Boolean.FALSE);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaterialImportHelper", "openAsyncAIGCDraft: importPreviewState " + e1Var.f426317b, null);
                e1Var.f(xq0.d0.f426287p);
                kotlinx.coroutines.l.d(e1Var.f426320e, null, null, new xq0.t0(e1Var, callback, draftBundleDirPath, videoOutputFilePath, mJRecordingSettingsP, mJAuditCaptureSettingsA, null), 3, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
