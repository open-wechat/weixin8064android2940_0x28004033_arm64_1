package ar0;

import com.tencent.maas.camstudio.MJAsyncAIGCInfo;
import com.tencent.maas.camstudio.g0;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;

/* loaded from: classes6.dex */
public final class l implements g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f8757a;

    public l(kotlinx.coroutines.q qVar) {
        this.f8757a = qVar;
    }

    public final void a(MJAsyncAIGCInfo mJAsyncAIGCInfo, MJError mJError) {
        StringBuilder sb6 = new StringBuilder("saveAsyncAIGCDraft onComplete error ");
        sb6.append(mJError != null ? Integer.valueOf(mJError.getErrorCode()) : null);
        sb6.append(' ');
        sb6.append(mJError != null ? mJError.message : null);
        m2.j("MaterialImportPreviewFragment", sb6.toString(), null);
        kotlinx.coroutines.q qVar = this.f8757a;
        if (((kotlinx.coroutines.r) qVar).m()) {
            if (mJAsyncAIGCInfo != null && mJError == null) {
                qVar.resumeWith(Result.m311constructorimpl(new oh5.l(mJAsyncAIGCInfo, "")));
                return;
            }
            Result.Companion companion = Result.INSTANCE;
            StringBuilder sb7 = new StringBuilder("saveAsyncAIGCDraft onComplete error ");
            sb7.append(mJError != null ? Integer.valueOf(mJError.getErrorCode()) : null);
            sb7.append(' ');
            sb7.append(mJError != null ? mJError.message : null);
            qVar.resumeWith(Result.m311constructorimpl(new oh5.l(null, sb7.toString())));
        }
    }
}
