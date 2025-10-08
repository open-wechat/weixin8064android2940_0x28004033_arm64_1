package pq3;

import android.os.SystemClock;
import android.view.View;
import android.widget.SeekBar;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class r3 implements eq4.d0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u3 f330052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OnlineVideoView f330053e;

    public r3(u3 u3Var, OnlineVideoView onlineVideoView) {
        this.f330052d = u3Var;
        this.f330053e = onlineVideoView;
    }

    @Override // eq4.d0
    public void b0(SeekBar seekBar, int i16) {
        SnsMethodCalculate.markStartTimeMs("onStopTrackingTouch", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$4");
        SnsMethodCalculate.markStartTimeMs("access$getShowCutSameView$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        u3 u3Var = this.f330052d;
        boolean z16 = u3Var.f330082d;
        SnsMethodCalculate.markEndTimeMs("access$getShowCutSameView$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$getMjJumperView$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
            View view = u3Var.f330081c;
            SnsMethodCalculate.markEndTimeMs("access$getMjJumperView$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/SnsOnlineSeekBarHelper$init$4", "onStopTrackingTouch", "(Landroid/widget/SeekBar;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/SnsOnlineSeekBarHelper$init$4", "onStopTrackingTouch", "(Landroid/widget/SeekBar;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        OnlineVideoView onlineVideoView = this.f330053e;
        if (onlineVideoView != null) {
            HeroSeekBarView heroSeekBarViewA = u3.a(u3Var);
            kotlin.jvm.internal.o.d(heroSeekBarViewA);
            onlineVideoView.W((int) (heroSeekBarViewA.c(i16) / 1000), true);
        }
        if (onlineVideoView != null) {
            onlineVideoView.setAllowStart(true);
        }
        SnsMethodCalculate.markStartTimeMs("access$getDelaySeekTask$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        SnsMethodCalculate.markEndTimeMs("access$getDelaySeekTask$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        n3 n3Var = u3Var.f330089k;
        n3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("dispose", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$DelaySeekTask");
        SnsMethodCalculate.markStartTimeMs("access$getUiMainHandler$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        com.tencent.mm.sdk.platformtools.q3 q3Var = n3Var.f330023f.f330088j;
        SnsMethodCalculate.markEndTimeMs("access$getUiMainHandler$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        q3Var.removeCallbacks(n3Var);
        SnsMethodCalculate.markEndTimeMs("dispose", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$DelaySeekTask");
        SnsMethodCalculate.markEndTimeMs("onStopTrackingTouch", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$4");
    }

    @Override // eq4.d0
    public void o3(SeekBar seekBar, int i16) {
        SnsMethodCalculate.markStartTimeMs("onStartTrackingTouch", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$4");
        SnsMethodCalculate.markStartTimeMs("access$getMjJumperView$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        View view = this.f330052d.f330081c;
        SnsMethodCalculate.markEndTimeMs("access$getMjJumperView$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/SnsOnlineSeekBarHelper$init$4", "onStartTrackingTouch", "(Landroid/widget/SeekBar;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/SnsOnlineSeekBarHelper$init$4", "onStartTrackingTouch", "(Landroid/widget/SeekBar;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        OnlineVideoView onlineVideoView = this.f330053e;
        if (onlineVideoView != null) {
            onlineVideoView.C();
        }
        SnsMethodCalculate.markEndTimeMs("onStartTrackingTouch", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$4");
    }

    @Override // eq4.d0
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onProgressChanged", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$4");
        if (z16) {
            u3 u3Var = this.f330052d;
            HeroSeekBarView heroSeekBarViewA = u3.a(u3Var);
            kotlin.jvm.internal.o.d(heroSeekBarViewA);
            int iC = (int) (heroSeekBarViewA.c(i16) / 1000);
            SnsMethodCalculate.markStartTimeMs("access$getDelaySeekTask$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
            SnsMethodCalculate.markEndTimeMs("access$getDelaySeekTask$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
            n3 n3Var = u3Var.f330089k;
            n3Var.getClass();
            SnsMethodCalculate.markStartTimeMs("schedule", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$DelaySeekTask");
            n3Var.f330021d = iC;
            if (SystemClock.uptimeMillis() - n3Var.f330022e > 100) {
                n3Var.run();
            } else {
                SnsMethodCalculate.markStartTimeMs("access$getUiMainHandler$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                u3 u3Var2 = n3Var.f330023f;
                com.tencent.mm.sdk.platformtools.q3 q3Var = u3Var2.f330088j;
                SnsMethodCalculate.markEndTimeMs("access$getUiMainHandler$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                q3Var.removeCallbacks(n3Var);
                SnsMethodCalculate.markStartTimeMs("access$getUiMainHandler$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                com.tencent.mm.sdk.platformtools.q3 q3Var2 = u3Var2.f330088j;
                SnsMethodCalculate.markEndTimeMs("access$getUiMainHandler$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
                q3Var2.postDelayed(n3Var, 100L);
            }
            SnsMethodCalculate.markEndTimeMs("schedule", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$DelaySeekTask");
        }
        SnsMethodCalculate.markEndTimeMs("onProgressChanged", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$4");
    }
}
