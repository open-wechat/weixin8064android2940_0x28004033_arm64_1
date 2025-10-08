package jy3;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class m extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ n f284725a;

    public m(n nVar) {
        this.f284725a = nVar;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        SnsMethodCalculate.markStartTimeMs("getOutline", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeSimpleTwistAnimation$4");
        int width = view.getWidth();
        int height = view.getHeight();
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeSimpleTwistAnimation");
        float f16 = this.f284725a.f284727p;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeSimpleTwistAnimation");
        outline.setRoundRect(0, 0, width, height, f16);
        SnsMethodCalculate.markEndTimeMs("getOutline", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeSimpleTwistAnimation$4");
    }
}
