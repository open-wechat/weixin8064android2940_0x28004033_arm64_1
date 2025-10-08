package t42;

import android.animation.AnimatorSet;
import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderHorizontalLongVideoPlayerSeekBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f361170d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(f1 f1Var) {
        super(0);
        this.f361170d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        f1 f1Var = this.f361170d;
        AnimatorSet animatorSet = f1Var.f360902x0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        f1Var.f360902x0 = null;
        View view = f1Var.W;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$dismissLoading$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$dismissLoading$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderHorizontalLongVideoPlayerSeekBar finderHorizontalLongVideoPlayerSeekBar = f1Var.T;
        if (finderHorizontalLongVideoPlayerSeekBar != null) {
            finderHorizontalLongVideoPlayerSeekBar.setVisibility(0);
        }
        return oh5.f0.f319900a;
    }
}
