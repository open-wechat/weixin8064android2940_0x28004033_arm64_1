package xq0;

import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s0 implements com.tencent.maas.camstudio.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f426693a;

    public s0(Continuation continuation) {
        this.f426693a = continuation;
    }

    @Override // com.tencent.maas.camstudio.b0
    public final void onComplete(MJError mJError) {
        StringBuilder sb6 = new StringBuilder("openAsyncAIGCDraft: mjError ");
        sb6.append(mJError != null ? Integer.valueOf(mJError.getErrorCode()) : null);
        sb6.append(' ');
        sb6.append(mJError != null ? mJError.message : null);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaterialImportHelper", sb6.toString(), null);
        Result.Companion companion = Result.INSTANCE;
        this.f426693a.resumeWith(Result.m311constructorimpl(Boolean.valueOf(mJError == null)));
    }
}
