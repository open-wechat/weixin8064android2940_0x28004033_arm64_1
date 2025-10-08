package xm2;

import android.view.View;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class i2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f424946d;

    public i2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        this.f424946d = finderFullSeekBarLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout$setFloatPlayIcon$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zIsAccessibilityEnabled = AccUtil.INSTANCE.isAccessibilityEnabled();
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.f424946d;
        if (zIsAccessibilityEnabled) {
            finderFullSeekBarLayout.getOnResumePlayListener().invoke();
        } else {
            a20 a20Var = a20.f118939a;
            if (((Boolean) ((o32.g) ((oh5.n) a20.Lc).getValue()).p()).booleanValue()) {
                FinderFullSeekBarLayout.M(finderFullSeekBarLayout, null, false, 3, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/FinderFullSeekBarLayout$setFloatPlayIcon$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
