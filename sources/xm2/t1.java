package xm2;

import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f425193d;

    public t1(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        this.f425193d = finderFullSeekBarLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout$longVideoLayout$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f425193d.getOnLongVideoBtnClickListener().invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout$longVideoLayout$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
