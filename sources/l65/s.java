package l65;

import android.os.SystemClock;
import com.tencent.tav.core.AssetExportSession;
import kotlin.jvm.internal.c0;

/* loaded from: classes13.dex */
public final class s implements AssetExportSession.ExportCallbackHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f296243a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f296244b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f296245c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f296246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f296247e;

    public s(di5.l lVar, c0 c0Var, long j16, w wVar, di5.p pVar) {
        this.f296243a = lVar;
        this.f296244b = c0Var;
        this.f296245c = j16;
        this.f296246d = wVar;
        this.f296247e = pVar;
    }

    @Override // com.tencent.tav.core.AssetExportSession.ExportCallbackHandler
    public final void handlerCallback(AssetExportSession assetExportSession) {
        di5.a aVar;
        AssetExportSession.AssetExportSessionStatus status = assetExportSession.getStatus();
        int errCode = assetExportSession.getErrCode();
        float progress = assetExportSession.getProgress();
        boolean z16 = status == AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusExporting;
        boolean z17 = status == AssetExportSession.AssetExportSessionStatus.AssetExportSessionStatusCompleted;
        if (z16) {
            di5.l lVar = this.f296243a;
            if (lVar != null) {
                lVar.invoke(Float.valueOf(progress));
                return;
            }
            return;
        }
        StringBuilder sb6 = new StringBuilder("export finish: finish:");
        c0 c0Var = this.f296244b;
        sb6.append(c0Var.f292771d);
        sb6.append(" status:");
        sb6.append(status);
        sb6.append(", progress:");
        sb6.append(progress);
        sb6.append(", cost:");
        sb6.append(SystemClock.elapsedRealtime() - this.f296245c);
        r65.b.c("VideoComposition", sb6.toString(), new Object[0]);
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        w wVar = this.f296246d;
        if (wVar.f296270q && (aVar = wVar.f296274u) != null) {
            aVar.invoke();
        }
        di5.p pVar = this.f296247e;
        if (pVar != null) {
            pVar.invoke(Boolean.valueOf(z17), Integer.valueOf(errCode));
        }
        if (z17) {
            return;
        }
        wVar.d();
    }
}
