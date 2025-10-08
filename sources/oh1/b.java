package oh1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f319521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f319522e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f319523f;

    public b(View view, int i16, di5.a aVar) {
        this.f319521d = view;
        this.f319522e = i16;
        this.f319523f = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f319521d.getLayoutParams().height = this.f319522e;
        View view = this.f319521d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/anim/AnimUtils$animCollapseGone$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/backup/roambackup/ui/anim/AnimUtils$animCollapseGone$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        di5.a aVar = this.f319523f;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
