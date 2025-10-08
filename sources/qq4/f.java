package qq4;

import android.graphics.Rect;
import android.view.View;
import android.view.animation.Animation;
import gk.z;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class f implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f339111a;

    public f(n nVar) {
        this.f339111a = nVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        n nVar = this.f339111a;
        View rubbishView = nVar.f339129a.getRubbishView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(rubbishView, arrayList.toArray(), "com/tencent/mm/presenter/DrawingPresenter$5", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        rubbishView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(rubbishView, "com/tencent/mm/presenter/DrawingPresenter$5", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        nVar.f339129a.getRubbishView().post(new Runnable() { // from class: qq4.f$$a
            @Override // java.lang.Runnable
            public final void run() {
                n nVar2 = this.f339112d.f339111a;
                if (nVar2.f339152x.m() == gk.a.EMOJI_AND_TEXT) {
                    z zVar = (z) nVar2.f339152x;
                    View rubbishView2 = nVar2.f339129a.getRubbishView();
                    zVar.f247841t.set(new Rect(rubbishView2.getLeft() + 25, rubbishView2.getTop() + 25, rubbishView2.getLeft() + rubbishView2.getWidth() + 25, rubbishView2.getTop() + rubbishView2.getHeight() + 25));
                }
            }
        });
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
