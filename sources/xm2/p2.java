package xm2;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class p2 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f425113d;

    public p2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        this.f425113d = finderFullSeekBarLayout;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout$tryDoNewSeekBarGuideAnimate$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int i16 = FinderFullSeekBarLayout.E1;
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.f425113d;
        finderFullSeekBarLayout.z();
        if (motionEvent.getAction() == 0) {
            ie0.a.i(true, this, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout$tryDoNewSeekBarGuideAnimate$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
        boolean zOnTouch = ((g1) finderFullSeekBarLayout.D1).onTouch(view, motionEvent);
        ie0.a.i(zOnTouch, this, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout$tryDoNewSeekBarGuideAnimate$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zOnTouch;
    }
}
