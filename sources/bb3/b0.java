package bb3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class b0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMakerUI f14001d;

    public b0(MusicMvMakerUI musicMvMakerUI) {
        this.f14001d = musicMvMakerUI;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = MusicMvMakerUI.f142053v;
        View viewO6 = this.f14001d.O6();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewO6, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$4$2$onEditItem$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewO6.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewO6, "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$4$2$onEditItem$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
