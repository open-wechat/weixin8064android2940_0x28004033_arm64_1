package xq0;

import com.tencent.maas.camerafun.MJRecordingFinishInfo;
import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b1 implements com.tencent.maas.camstudio.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f426240a;

    public b1(Continuation continuation) {
        this.f426240a = continuation;
    }

    @Override // com.tencent.maas.camstudio.h0
    public final void a(MJRecordingFinishInfo mJRecordingFinishInfo, MJError mJError) {
        Continuation continuation = this.f426240a;
        if (mJError == null && mJRecordingFinishInfo != null) {
            continuation.resumeWith(Result.m311constructorimpl(mJRecordingFinishInfo));
            return;
        }
        StringBuilder sb6 = new StringBuilder("startExportingVideoForMaterialImport: mjError ");
        sb6.append(mJError != null ? mJError.message : null);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaterialImportHelper", sb6.toString(), null);
        continuation.resumeWith(Result.m311constructorimpl(null));
    }
}
