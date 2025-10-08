package t42;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f1 f361211d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f361212e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f361213f;

    public s0(f1 f1Var, ViewGroup viewGroup, c75.s0 s0Var) {
        this.f361211d = f1Var;
        this.f361212e = viewGroup;
        this.f361213f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$showCard$6$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f1 f1Var = this.f361211d;
        FinderThumbPlayerProxy finderThumbPlayerProxy = f1Var.f360900w;
        boolean z16 = finderThumbPlayerProxy != null && finderThumbPlayerProxy.isPlaying();
        c75.s0 s0Var = this.f361213f;
        fk2.x1 x1Var = fk2.x1.f230685a;
        if (z16) {
            FinderThumbPlayerProxy finderThumbPlayerProxy2 = f1Var.f360900w;
            if (finderThumbPlayerProxy2 != null) {
                finderThumbPlayerProxy2.setShouldPlayResume(false);
            }
            FinderThumbPlayerProxy finderThumbPlayerProxy3 = f1Var.f360900w;
            if (finderThumbPlayerProxy3 != null) {
                finderThumbPlayerProxy3.setVideoViewFocused(false);
            }
            FinderThumbPlayerProxy finderThumbPlayerProxy4 = f1Var.f360900w;
            if (finderThumbPlayerProxy4 != null) {
                finderThumbPlayerProxy4.pause();
            }
            View view2 = f1Var.f360894p0;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$showCard$6$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$showCard$6$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            f1Var.E = true;
            fk2.x1.j(x1Var, this.f361212e, "ad_card", "video_pause", false, f1.G(f1Var, s0Var), null, 40, null);
        } else {
            FinderThumbPlayerProxy finderThumbPlayerProxy5 = f1Var.f360900w;
            if (finderThumbPlayerProxy5 != null) {
                finderThumbPlayerProxy5.setShouldPlayResume(true);
            }
            FinderThumbPlayerProxy finderThumbPlayerProxy6 = f1Var.f360900w;
            if (finderThumbPlayerProxy6 != null) {
                finderThumbPlayerProxy6.setVideoViewFocused(true);
            }
            FinderThumbPlayerProxy finderThumbPlayerProxy7 = f1Var.f360900w;
            if (finderThumbPlayerProxy7 != null) {
                finderThumbPlayerProxy7.play();
            }
            View view3 = f1Var.f360894p0;
            if (view3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$showCard$6$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$showCard$6$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            f1Var.E = false;
            fk2.x1.j(x1Var, this.f361212e, "ad_card", "video_play", false, f1.G(f1Var, s0Var), null, 40, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$showCard$6$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
