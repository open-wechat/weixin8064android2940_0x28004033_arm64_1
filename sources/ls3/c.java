package ls3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d f300265d;

    /* renamed from: e */
    public final /* synthetic */ String f300266e;

    /* renamed from: f */
    public final /* synthetic */ Map f300267f;

    public c(d dVar, String str, Map map) {
        this.f300265d = dVar;
        this.f300266e = str;
        this.f300267f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext$callbackToJs$1");
        SnsMethodCalculate.markStartTimeMs("access$toJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        this.f300265d.f(this.f300266e, this.f300267f);
        SnsMethodCalculate.markEndTimeMs("access$toJs", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.FormJsApiContext$callbackToJs$1");
    }
}
