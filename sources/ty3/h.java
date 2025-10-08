package ty3;

import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes3.dex */
public final class h extends UIComponent {

    /* renamed from: d */
    public float f368160d;

    /* renamed from: e */
    public float f368161e;

    /* renamed from: f */
    public final boolean f368162f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f368160d = -1.0f;
        this.f368161e = -1.0f;
        this.f368162f = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_hdr_high_light, false);
    }

    public final void B3(float f16) {
        SnsMethodCalculate.markStartTimeMs("setAppScreenBrightness", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleBrightnessUIC");
        if (this.f368161e <= this.f368160d) {
            SnsMethodCalculate.markEndTimeMs("setAppScreenBrightness", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleBrightnessUIC");
            return;
        }
        Window window = getContext().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        kotlin.jvm.internal.o.f(attributes, "getAttributes(...)");
        float f17 = this.f368160d;
        float f18 = f17 + ((this.f368161e - f17) * f16);
        attributes.screenBrightness = f18 > 0.0f ? f18 / 255.0f : -1.0f;
        window.setAttributes(attributes);
        SnsMethodCalculate.markEndTimeMs("setAppScreenBrightness", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleBrightnessUIC");
    }
}
