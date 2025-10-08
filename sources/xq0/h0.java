package xq0;

import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h0 implements com.tencent.maas.camstudio.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f426392a;

    public h0(Continuation continuation) {
        this.f426392a = continuation;
    }

    @Override // com.tencent.maas.camstudio.b0
    public final void onComplete(MJError mJError) {
        if (mJError != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaterialImportHelper", "cancelExportingVideo: mjError " + mJError.message, null);
        }
        Result.Companion companion = Result.INSTANCE;
        this.f426392a.resumeWith(Result.m311constructorimpl(Boolean.valueOf(mJError == null)));
    }
}
