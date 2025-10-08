package xq0;

import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g0 implements com.tencent.maas.camstudio.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f426367a;

    public g0(Continuation continuation) {
        this.f426367a = continuation;
    }

    @Override // com.tencent.maas.camstudio.b0
    public final void onComplete(MJError mJError) {
        if (mJError != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaterialImportHelper", "beginUseCameraInput: mjError " + mJError.message, null);
        }
        Result.Companion companion = Result.INSTANCE;
        this.f426367a.resumeWith(Result.m311constructorimpl(Boolean.valueOf(mJError == null)));
    }
}
