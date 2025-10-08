package eq4;

import android.view.View;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HeroSeekBarView f223202d;

    public k0(HeroSeekBarView heroSeekBarView) {
        this.f223202d = heroSeekBarView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HeroSeekBarView heroSeekBarView = this.f223202d;
        View showInfoLayout = heroSeekBarView.getShowInfoLayout();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(showInfoLayout, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView$onUserOperate$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        showInfoLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(showInfoLayout, "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView$onUserOperate$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        heroSeekBarView.getHeroSeekBar().setVisibility(4);
        heroSeekBarView.i(heroSeekBarView.getLocal(), false);
        heroSeekBarView.setJumpSeekAnimation(true);
        g0 visibleChangeListener = heroSeekBarView.getVisibleChangeListener();
        if (visibleChangeListener != null) {
            visibleChangeListener.a(false);
        }
    }
}
