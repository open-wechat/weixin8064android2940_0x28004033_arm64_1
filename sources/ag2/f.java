package ag2;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f3139d;

    public f(i iVar) {
        this.f3139d = iVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        i iVar = this.f3139d;
        View view = iVar.f3143c;
        if (view != null) {
            view.setTag(R.id.f42454k64, "loaded");
        }
        i.a(iVar);
        View view2 = iVar.f3143c;
        if (view2 == null) {
            m2.s("FinderLiveCardPreViewAnimationHelper", "startUIAlphaShowAnim: targetView is null, pos=" + iVar.f3144d, null);
            return;
        }
        View viewFindViewById = view2.findViewById(R.id.f41390fs4);
        if (viewFindViewById != null) {
            viewFindViewById.animate().cancel();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/guide/FinderLiveCardPreViewAnimationHelper", "startUIAlphaShowAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/guide/FinderLiveCardPreViewAnimationHelper", "startUIAlphaShowAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById.animate().alpha(1.0f).setDuration(300L).start();
        }
        View viewFindViewById2 = view2.findViewById(R.id.f4p);
        if (viewFindViewById2 != null) {
            viewFindViewById2.animate().cancel();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/guide/FinderLiveCardPreViewAnimationHelper", "startUIAlphaShowAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/nearby/guide/FinderLiveCardPreViewAnimationHelper", "startUIAlphaShowAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById2.animate().alpha(1.0f).setDuration(300L).start();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
    }
}
