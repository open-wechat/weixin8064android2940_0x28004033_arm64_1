package s90;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.t9;
import nt0.kc;
import rd5.t0;

/* loaded from: classes4.dex */
public class e0 implements qo3.q {

    /* renamed from: a */
    public final /* synthetic */ int f354055a;

    public e0(f0 f0Var, int i16) {
        this.f354055a = i16;
    }

    @Override // qo3.q
    public void a(int i16, boolean z16, t9 t9Var, com.tencent.mm.protobuf.f fVar) {
        SnsMethodCalculate.markStartTimeMs("onActionDone", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener$1");
        jx3.s sVar = (jx3.s) fVar;
        SnsMethodCalculate.markStartTimeMs("onActionDone", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener$1");
        if (sVar == null || TextUtils.isEmpty(sVar.f284558d)) {
            SnsMethodCalculate.markEndTimeMs("onActionDone", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener$1");
        } else {
            String str = sVar.f284558d;
            ((t0) t0.f344539d).h(new d0(this, kc.e(), str), "WebSearchReportLogic.TagSearchReport");
            SnsMethodCalculate.markEndTimeMs("onActionDone", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener$1");
        }
        SnsMethodCalculate.markEndTimeMs("onActionDone", "com.tencent.mm.feature.sns.extension.SnsCoreOnUploadListener$1");
    }
}
