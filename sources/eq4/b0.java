package eq4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class b0 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HeroSeekBarView f223189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f223190e;

    public b0(HeroSeekBarView heroSeekBarView, Context context) {
        this.f223189d = heroSeekBarView;
        this.f223190e = context;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        HeroSeekBarView heroSeekBarView = this.f223189d;
        d0 heroSeekBarChangeListener = heroSeekBarView.getHeroSeekBarChangeListener();
        if (heroSeekBarChangeListener != null) {
            heroSeekBarChangeListener.onProgressChanged(seekBar, i16, z16);
        }
        if (z16) {
            heroSeekBarView.setUserSeekProgress(i16);
            heroSeekBarView.setLastProgressMs(heroSeekBarView.getMTotalTimeMs() * i16);
            heroSeekBarView.j(i16);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        HeroSeekBarView heroSeekBarView = this.f223189d;
        heroSeekBarView.setUserTouching(true);
        heroSeekBarView.setJumpSeekAnimation(true);
        de5.c hideTask = heroSeekBarView.getHideTask();
        if (hideTask != null) {
            hideTask.cancel(false);
        }
        Context context = this.f223190e;
        int iH = is4.a.h(context, R.dimen.f36550dv);
        ViewGroup.LayoutParams layoutParams = heroSeekBarView.getHeroSeekBar().getLayoutParams();
        layoutParams.height = iH;
        heroSeekBarView.getHeroSeekBar().setLayoutParams(layoutParams);
        heroSeekBarView.setHeroProgressDrawable(R.drawable.agf);
        View showInfoLayout = heroSeekBarView.getShowInfoLayout();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(showInfoLayout, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView$2", "onStartTrackingTouch", "(Landroid/widget/SeekBar;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        showInfoLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(showInfoLayout, "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView$2", "onStartTrackingTouch", "(Landroid/widget/SeekBar;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView indCurrentTimeTv = heroSeekBarView.getIndCurrentTimeTv();
        View view = (View) (indCurrentTimeTv != null ? indCurrentTimeTv.getParent() : null);
        if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView$2", "onStartTrackingTouch", "(Landroid/widget/SeekBar;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView$2", "onStartTrackingTouch", "(Landroid/widget/SeekBar;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        heroSeekBarView.getHeroSeekBar().setVisibility(0);
        g0 visibleChangeListener = heroSeekBarView.getVisibleChangeListener();
        if (visibleChangeListener != null) {
            visibleChangeListener.a(true);
        }
        heroSeekBarView.getHeroSeekBar().setThumb(is4.a.i(context, R.drawable.agi));
        d0 heroSeekBarChangeListener = heroSeekBarView.getHeroSeekBarChangeListener();
        if (heroSeekBarChangeListener != null) {
            heroSeekBarChangeListener.o3(seekBar, heroSeekBarView.getUserSeekProgress());
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        HeroSeekBarView heroSeekBarView = this.f223189d;
        heroSeekBarView.setUserTouching(false);
        d0 heroSeekBarChangeListener = heroSeekBarView.getHeroSeekBarChangeListener();
        if (heroSeekBarChangeListener != null) {
            heroSeekBarChangeListener.b0(seekBar, heroSeekBarView.getUserSeekProgress());
        }
        Context context = this.f223190e;
        int iH = is4.a.h(context, R.dimen.f36462bl);
        ViewGroup.LayoutParams layoutParams = heroSeekBarView.getHeroSeekBar().getLayoutParams();
        layoutParams.height = iH;
        heroSeekBarView.getHeroSeekBar().setLayoutParams(layoutParams);
        heroSeekBarView.setHeroProgressDrawable(R.drawable.age);
        heroSeekBarView.getHeroSeekBar().setThumb(is4.a.i(context, R.drawable.agh));
        View showInfoLayout = heroSeekBarView.getShowInfoLayout();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(showInfoLayout, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView$2", "onStopTrackingTouch", "(Landroid/widget/SeekBar;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        showInfoLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(showInfoLayout, "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView$2", "onStopTrackingTouch", "(Landroid/widget/SeekBar;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView indCurrentTimeTv = heroSeekBarView.getIndCurrentTimeTv();
        View view = (View) (indCurrentTimeTv != null ? indCurrentTimeTv.getParent() : null);
        if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView$2", "onStopTrackingTouch", "(Landroid/widget/SeekBar;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/seekbar/HeroSeekBarView$2", "onStopTrackingTouch", "(Landroid/widget/SeekBar;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        heroSeekBarView.e();
    }
}
