package cv3;

import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import j15.i;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public class d extends i {

    /* renamed from: e, reason: collision with root package name */
    public boolean f206449e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, int i16) {
        super(context, i16);
        o.g(context, "context");
    }

    @Override // j15.i, android.app.Dialog
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.widget.MMAdFullScreenDialog");
        super.onCreate(bundle);
        if (this.f206449e) {
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
            if (attributes != null) {
                attributes.windowAnimations = 0;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.widget.MMAdFullScreenDialog");
    }
}
