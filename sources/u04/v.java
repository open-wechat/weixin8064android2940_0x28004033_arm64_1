package u04;

import android.os.Bundle;
import aw0.m2;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.sns.model.g6;
import com.tencent.mm.plugin.sns.ui.SnsUploadUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import e80.g1;
import java.util.List;
import nt0.kc;
import wq4.e74;

/* loaded from: classes4.dex */
public final class v extends t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(s04.b pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
    }

    @Override // s04.a
    public String d() {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc");
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc");
        return "SnsPublish.PicCapturePc";
    }

    public final void p() {
        SnsMethodCalculate.markStartTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc");
        int iF = 9 - m().v().f();
        if (iF <= 0) {
            e("has select the max image count");
            SnsMethodCalculate.markEndTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc");
            return;
        }
        SightParams sightParams = new SightParams(2, 0);
        String strK = s63.d.k(m2.fa().da());
        String strM = s63.d.m(strK);
        com.tencent.mm.plugin.sns.statistics.k kVar = com.tencent.mm.plugin.sns.statistics.k.f155107a;
        kotlin.jvm.internal.o.d(strK);
        kotlin.jvm.internal.o.d(strM);
        VideoTransPara videoParams = sightParams.f140016f;
        kotlin.jvm.internal.o.f(videoParams, "videoParams");
        RecordConfigProvider recordConfigProviderB = kVar.b(strK, strM, videoParams, sightParams.f140016f.f66757h * 1000, 49);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_ignore_remux_without_edit, false)) {
            recordConfigProviderB.f146455d = 2;
        }
        VideoCaptureReportInfo videoCaptureReportInfo = new VideoCaptureReportInfo();
        videoCaptureReportInfo.f146476d = 7;
        recordConfigProviderB.I = videoCaptureReportInfo;
        long jC = kc.c();
        if (iF < 9) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 1, 2, pw3.x0.l(), Long.valueOf(jC));
            recordConfigProviderB.f146468t = Boolean.FALSE;
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 1, 2, pw3.x0.l(), Long.valueOf(jC));
        }
        kotlinx.coroutines.l.d(o().q(), null, null, new u(this, recordConfigProviderB, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc");
    }

    public final void q(Object o16) {
        SnsMethodCalculate.markStartTimeMs("handleMediaOptResult", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc");
        kotlin.jvm.internal.o.g(o16, "o");
        if (o16 instanceof g1) {
            StringBuilder sb6 = new StringBuilder("handleMediaOptResult: resultCode=");
            g1 g1Var = (g1) o16;
            int i16 = g1Var.f219659b;
            sb6.append(i16);
            sb6.append(", optCode=");
            int i17 = g1Var.f219660c;
            sb6.append(i17);
            f(sb6.toString());
            if (i16 == -1 && i17 == 0) {
                e80.f1 f1VarA = g1Var.a();
                g6 g6Var = g6.f154420a;
                kotlin.jvm.internal.o.d(f1VarA);
                String str = f1VarA.f219648b;
                kotlin.jvm.internal.o.d(str);
                Bundle bundle = g1Var.f219662e;
                g6Var.c(str, bundle, "key_edit_safe_strategy_emotion_info_list");
                if (!f1VarA.a()) {
                    e74 e74Var = new e74();
                    e74Var.f397992e = true;
                    e74Var.f397991d = false;
                    String str2 = f1VarA.f219648b;
                    SightCaptureResult sightCaptureResult = new SightCaptureResult(true, str2, f1VarA.f219649c, w6.r(str2), gg5.y.c(str2), (int) (f1VarA.f219650d / 1000), e74Var);
                    c().getIntent().putExtra("key_extra_data", bundle);
                    ((SnsUploadUI) c()).h7(sightCaptureResult);
                } else if (!x8.K0(str)) {
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_clear_sns_tmp_file, true)) {
                        kk3.c0.f290904a.v(str);
                    }
                    SnsPublishBaseMultiPicItem snsPublishBaseMultiPicItemC = m().v().c(str, 0, true);
                    z0 z0VarM = m();
                    List listK = ph5.c0.k(snsPublishBaseMultiPicItemC);
                    SnsMethodCalculate.markStartTimeMs("addPreviewPublishPicItem$default", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
                    z0VarM.r(listK, true, false, false);
                    SnsMethodCalculate.markEndTimeMs("addPreviewPublishPicItem$default", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
                    SnsMethodCalculate.markEndTimeMs("handleMediaOptResult", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc");
                    return;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleMediaOptResult", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicCapturePc");
    }
}
