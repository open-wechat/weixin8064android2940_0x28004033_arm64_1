package ty3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class a0 implements eq4.g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f368094a;

    public a0(f0 f0Var) {
        this.f368094a = f0Var;
    }

    @Override // eq4.g0
    public void a(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onVisibleChange", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$5");
        if (!fz3.d.f234378a.r()) {
            SnsMethodCalculate.markStartTimeMs("access$getSeekBarBgImg", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            f0 f0Var = this.f368094a;
            f0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getSeekBarBgImg", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            View view = (View) ((oh5.n) f0Var.f368142h).getValue();
            SnsMethodCalculate.markEndTimeMs("getSeekBarBgImg", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            SnsMethodCalculate.markEndTimeMs("access$getSeekBarBgImg", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            if (view != null) {
                int i16 = z16 ? 0 : 4;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/flexible/FlexibleSeekbarUIC$initSeekBar$5", "onVisibleChange", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleSeekbarUIC$initSeekBar$5", "onVisibleChange", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onVisibleChange", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$5");
    }
}
