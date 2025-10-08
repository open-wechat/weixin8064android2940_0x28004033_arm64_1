package g04;

import com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes10.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f234719d;

    /* renamed from: e */
    public final /* synthetic */ f f234720e;

    public e(f fVar, int i16) {
        this.f234720e = fVar;
        this.f234719d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$2$1");
        JsapiSnsLabelUI.M6(this.f234720e.f234721a).d(this.f234719d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.jsapi.JsapiSnsLabelUI$2$1");
    }
}
