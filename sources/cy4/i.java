package cy4;

import android.animation.ValueAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.chatting.ChattingUIFragment;

/* loaded from: classes7.dex */
public final class i implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ m f206870d;

    public i(m mVar) {
        this.f206870d = mVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        kotlin.jvm.internal.o.g(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        m mVar = this.f206870d;
        int height = mVar.getHeight();
        mVar.getLayoutParams().height = iIntValue;
        mVar.setLayoutParams(mVar.getLayoutParams());
        Object listView = ((ChattingUIFragment) mVar.f206876f.L3().f186525f.f315266n).A.getListView();
        RecyclerView recyclerView = listView instanceof RecyclerView ? (RecyclerView) listView : null;
        if (recyclerView == null) {
            return;
        }
        mVar.getViewTreeObserver().addOnPreDrawListener(new h(recyclerView, iIntValue, height, mVar));
    }
}
