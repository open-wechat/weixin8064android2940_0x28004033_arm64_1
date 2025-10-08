package ls0;

import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;

/* loaded from: classes6.dex */
public final class t0 implements com.tencent.maas.camstudio.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f300006a;

    public t0(kotlinx.coroutines.q qVar) {
        this.f300006a = qVar;
    }

    @Override // com.tencent.maas.camstudio.q
    public final void onComplete(MJError mJError) {
        Result.Companion companion = Result.INSTANCE;
        this.f300006a.resumeWith(Result.m311constructorimpl(Boolean.valueOf(mJError == null)));
    }
}
