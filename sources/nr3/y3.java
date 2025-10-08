package nr3;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class y3 implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ Context f313930d;

    /* renamed from: e */
    public final /* synthetic */ nx3.u f313931e;

    /* renamed from: f */
    public final /* synthetic */ Button f313932f;

    public y3(Context context, nx3.u uVar, Button button) {
        this.f313930d = context;
        this.f313931e = uVar;
        this.f313932f = button;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        Button button = this.f313932f;
        SnsMethodCalculate.markStartTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$1");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("BtnIconUpdateHelper", "after onLayoutChange, then updateBtnIconLogic", null);
            Context context = this.f313930d;
            nx3.u uVar = this.f313931e;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            d4.f(context, uVar, button);
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            button.removeOnLayoutChangeListener(this);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("BtnIconUpdateHelper", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper$1");
    }
}
