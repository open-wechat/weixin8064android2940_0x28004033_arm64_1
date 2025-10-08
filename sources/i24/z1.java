package i24;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.StoryActionView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class z1 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgView f266486d;

    public z1(StoryMsgView storyMsgView) {
        this.f266486d = storyMsgView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = this.f266486d.f162126i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryMsgView$animateClose$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/story/ui/view/StoryMsgView$animateClose$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(animation, "animation");
        StoryMsgView storyMsgView = this.f266486d;
        di5.q onMsgPanelStateCallback = storyMsgView.getOnMsgPanelStateCallback();
        if (onMsgPanelStateCallback != null) {
            onMsgPanelStateCallback.invoke(0, Integer.valueOf(storyMsgView.f162123f.getCurrentItem()), Boolean.valueOf(storyMsgView.f162132r));
        }
        StoryActionView storyActionView = storyMsgView.f162128n;
        storyActionView.f162032w = false;
        if (storyActionView.f162027r) {
            Drawable drawable = storyActionView.getResources().getDrawable(R.drawable.b3s);
            TextView textView = storyActionView.f162023n;
            textView.setBackground(drawable);
            Drawable drawable2 = storyActionView.getResources().getDrawable(R.drawable.b3s);
            TextView textView2 = storyActionView.f162024o;
            textView2.setBackground(drawable2);
            z14.a aVar = storyActionView.f162034y;
            if (aVar != null && aVar.f441060f) {
                storyActionView.d(true, textView2);
            } else {
                storyActionView.d(false, textView2);
            }
            z14.a aVar2 = storyActionView.f162034y;
            if (aVar2 != null && aVar2.f441059e) {
                storyActionView.d(true, textView);
            } else {
                storyActionView.d(false, textView);
            }
            storyActionView.b(textView);
            storyActionView.b(textView2);
        } else {
            View view = storyActionView.f162026q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryActionView", "onMsgClosed", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/story/ui/view/StoryActionView", "onMsgClosed", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        storyMsgView.getCommentInputView().b();
        storyMsgView.getCommentInputView().setVisibility(8);
        d24.d dVar = d24.d.f207627a;
        d24.d.f207634h = true;
        d24.d.f207635i = true;
    }
}
