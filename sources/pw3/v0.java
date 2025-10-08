package pw3;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.plugin.sns.model.k4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.q1;
import com.tencent.mm.plugin.sns.ui.vs;

/* loaded from: classes4.dex */
public class v0 extends q1 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vs f331588e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pp f331589f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(Activity activity, int i16, k4 k4Var, vs vsVar, pp ppVar) {
        super(activity, i16, k4Var);
        this.f331588e = vsVar;
        this.f331589f = ppVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.q1, com.tencent.mm.pluginsdk.ui.span.a1
    public void a(View view, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.data.SnsUtil$1");
        SnsInfo snsInfo = this.f331588e.f160842a;
        pp ppVar = this.f331589f;
        if (snsInfo == null || !snsInfo.isAd()) {
            ppVar.f160264v.f160311b = 14;
        } else {
            ppVar.f160264v.f160311b = 0;
        }
        ppVar.f160264v.a(view, obj);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.data.SnsUtil$1");
    }
}
