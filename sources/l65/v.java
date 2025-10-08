package l65;

import android.os.SystemClock;
import com.tencent.tav.core.AssetExportSession;
import com.tencent.tav.core.AssetParallelExportSession;
import com.tencent.tav.core.parallel.info.PipelineIndicatorInfo;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class v implements AssetParallelExportSession.ExportCallbackHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f296250a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f296251b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.q f296252c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f296253d;

    public v(di5.l lVar, long j16, di5.q qVar, w wVar) {
        this.f296250a = lVar;
        this.f296251b = j16;
        this.f296252c = qVar;
        this.f296253d = wVar;
    }

    @Override // com.tencent.tav.core.AssetParallelExportSession.ExportCallbackHandler
    public final void handlerCallback(AssetParallelExportSession assetParallelExportSession) {
        AssetExportSession.AssetExportSessionStatus assetExportSessionStatus = assetParallelExportSession.status;
        int errCode = assetParallelExportSession.getErrCode();
        float f16 = assetParallelExportSession.progress;
        int i16 = assetExportSessionStatus == null ? -1 : u.f296249a[assetExportSessionStatus.ordinal()];
        if (i16 == 1) {
            di5.l lVar = this.f296250a;
            if (lVar != null) {
                lVar.invoke(Float.valueOf(f16));
                return;
            }
            return;
        }
        di5.q qVar = this.f296252c;
        if (i16 == 2) {
            r65.b.c("VideoComposition", "export completed: " + f16 + ", cost:" + (SystemClock.elapsedRealtime() - this.f296251b), new Object[0]);
            if (qVar != null) {
                Boolean bool = Boolean.TRUE;
                Integer numValueOf = Integer.valueOf(errCode);
                ArrayList<PipelineIndicatorInfo> indicatorInfo = assetParallelExportSession.getIndicatorInfo();
                kotlin.jvm.internal.o.f(indicatorInfo, "getIndicatorInfo(...)");
                qVar.invoke(bool, numValueOf, indicatorInfo);
                return;
            }
            return;
        }
        if (i16 == 3) {
            r65.b.c("VideoComposition", "export canceled: " + f16, new Object[0]);
            di5.a aVar = this.f296253d.f296274u;
            if (aVar != null) {
                if (aVar != null) {
                    aVar.invoke();
                    return;
                }
                return;
            } else {
                if (qVar != null) {
                    Boolean bool2 = Boolean.FALSE;
                    Integer numValueOf2 = Integer.valueOf(errCode);
                    ArrayList<PipelineIndicatorInfo> indicatorInfo2 = assetParallelExportSession.getIndicatorInfo();
                    kotlin.jvm.internal.o.f(indicatorInfo2, "getIndicatorInfo(...)");
                    qVar.invoke(bool2, numValueOf2, indicatorInfo2);
                    return;
                }
                return;
            }
        }
        if (i16 == 4 || i16 == 5) {
            r65.b.c("VideoComposition", "export failed: status:" + assetExportSessionStatus + ", progress:" + f16, new Object[0]);
            if (qVar != null) {
                Boolean bool3 = Boolean.FALSE;
                Integer numValueOf3 = Integer.valueOf(errCode);
                ArrayList<PipelineIndicatorInfo> indicatorInfo3 = assetParallelExportSession.getIndicatorInfo();
                kotlin.jvm.internal.o.f(indicatorInfo3, "getIndicatorInfo(...)");
                qVar.invoke(bool3, numValueOf3, indicatorInfo3);
                return;
            }
            return;
        }
        r65.b.c("VideoComposition", "export failed other status:" + assetExportSessionStatus + ", progress:" + f16, new Object[0]);
        if (qVar != null) {
            Boolean bool4 = Boolean.FALSE;
            Integer numValueOf4 = Integer.valueOf(errCode);
            ArrayList<PipelineIndicatorInfo> indicatorInfo4 = assetParallelExportSession.getIndicatorInfo();
            kotlin.jvm.internal.o.f(indicatorInfo4, "getIndicatorInfo(...)");
            qVar.invoke(bool4, numValueOf4, indicatorInfo4);
        }
    }
}
