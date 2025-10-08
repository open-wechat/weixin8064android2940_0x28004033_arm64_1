package os0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.ResultKt;
import ls0.n7;
import ls0.pc;
import wq4.bi0;

/* loaded from: classes6.dex */
public final class x0 implements MJMovieSession.SnapshotAndExportClipBundleCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f322082a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f322083b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f322084c;

    public x0(kotlinx.coroutines.q qVar, String str, long j16) {
        this.f322082a = qVar;
        this.f322083b = str;
        this.f322084c = j16;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.SnapshotAndExportClipBundleCallback
    public void onError(MJError mJError) {
        Result.Companion companion = Result.INSTANCE;
        this.f322082a.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new n7(mJError))));
        pc.i(this.f322083b, this.f322084c, mJError, false, 0, 24, null);
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.SnapshotAndExportClipBundleCallback
    public void onSuccess(MJMovieSession.ClipBundleInfo clipBundleInfo) {
        bi0 bi0Var;
        if (clipBundleInfo != null) {
            bi0Var = new bi0();
            bi0Var.f395577d = clipBundleInfo.getClipbundleId();
            bi0Var.f395578e = clipBundleInfo.getClipbundlePath();
            bi0Var.f395579f = clipBundleInfo.coverPath;
            bi0Var.f395580g = clipBundleInfo.sizeInDisk;
        } else {
            bi0Var = null;
        }
        StringBuilder sb6 = new StringBuilder("snapshotAndExportClipBundle onSuccess: ");
        sb6.append(bi0Var != null ? pc.j(pc.c(bi0Var), 0) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", sb6.toString(), null);
        this.f322082a.resumeWith(Result.m311constructorimpl(bi0Var));
        pc.i(this.f322083b, this.f322084c, null, false, 0, 28, null);
    }
}
