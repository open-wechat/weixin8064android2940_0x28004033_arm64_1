package at0;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.t76;

/* loaded from: classes6.dex */
public final class s implements CdnLogic.DownloadCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t76 f9092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f9093e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r6 f9094f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Continuation f9095g;

    public s(t76 t76Var, String str, r6 r6Var, Continuation continuation) {
        this.f9092d = t76Var;
        this.f9093e = str;
        this.f9094f = r6Var;
        this.f9095g = continuation;
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onC2CDownloadCompleted(String str, CdnLogic.C2CDownloadResult c2CDownloadResult) {
        t76 t76Var = this.f9092d;
        boolean zB = kotlin.jvm.internal.o.b(str, t76Var.f410548f);
        Continuation continuation = this.f9095g;
        String str2 = this.f9093e;
        if (zB) {
            boolean z16 = false;
            if (c2CDownloadResult != null && c2CDownloadResult.errorCode == 0) {
                z16 = true;
            }
            if (z16) {
                m2.j("MicroMsg.Maas.MusicVideoResManager", "onC2CDownloadCompleted: " + t76Var.f410548f + " download successful at " + str2 + ", size: " + this.f9094f.z(), null);
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m311constructorimpl(str2));
                return;
            }
        }
        StringBuilder sb6 = new StringBuilder("onC2CDownloadCompleted: resource ");
        sb6.append(t76Var.f410548f);
        sb6.append(" download error error code: ");
        sb6.append(c2CDownloadResult != null ? Integer.valueOf(c2CDownloadResult.errorCode) : null);
        m2.e("MicroMsg.Maas.MusicVideoResManager", sb6.toString(), null);
        w6.h(str2);
        continuation.resumeWith(Result.m311constructorimpl(null));
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onDownloadProgressChanged(String str, long j16, long j17, boolean z16) {
    }
}
