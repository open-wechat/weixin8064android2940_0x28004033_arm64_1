package ls0;

import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;

/* loaded from: classes6.dex */
public final class ha implements com.tencent.maas.camstudio.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f299671a;

    public ha(kotlinx.coroutines.q qVar) {
        this.f299671a = qVar;
    }

    @Override // com.tencent.maas.camstudio.q
    public final void onComplete(MJError mJError) {
        Result.Companion companion = Result.INSTANCE;
        this.f299671a.resumeWith(Result.m311constructorimpl(Boolean.valueOf(mJError == null)));
    }
}
