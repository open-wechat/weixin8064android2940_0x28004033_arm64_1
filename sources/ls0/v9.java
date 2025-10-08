package ls0;

import com.tencent.maas.camstudio.MJCamUseTemplateFinishInfo;
import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class v9 implements com.tencent.maas.camstudio.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f300084a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f300085b;

    public v9(Continuation continuation, long j16) {
        this.f300084a = continuation;
        this.f300085b = j16;
    }

    @Override // com.tencent.maas.camstudio.i0
    public final void a(MJCamUseTemplateFinishInfo mJCamUseTemplateFinishInfo, MJError mJError) throws JSONException {
        Object objM311constructorimpl;
        long j16 = this.f300085b;
        ms0.b bVar = ms0.b.f306467a;
        if (mJError == null) {
            bVar.c("1047", System.currentTimeMillis() - j16, ms0.a.f306466b);
            objM311constructorimpl = Result.m311constructorimpl(mJCamUseTemplateFinishInfo);
        } else {
            ms0.b.b(bVar, "1047", mJError, System.currentTimeMillis() - j16, 0, 8, null);
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(new Exception(mJError.message)));
        }
        this.f300084a.resumeWith(Result.m311constructorimpl(Result.m310boximpl(objM311constructorimpl)));
    }
}
