package cy4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import kotlin.jvm.internal.h0;

/* loaded from: classes7.dex */
public final class g extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ h0 f206863d;

    /* renamed from: e */
    public final /* synthetic */ m f206864e;

    public g(h0 h0Var, m mVar) {
        this.f206863d = h0Var;
        this.f206864e = mVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation, boolean z16) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f206864e.f206889v = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        int iY;
        View viewFindViewByPosition;
        kotlin.jvm.internal.o.g(animation, "animation");
        y yVar = this.f206864e.f206876f;
        oh5.g gVar = y.E;
        Object listView = ((ChattingUIFragment) yVar.L3().f186525f.f315266n).A.getListView();
        oh5.l lVar = null;
        RecyclerView recyclerView = listView instanceof RecyclerView ? (RecyclerView) listView : null;
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null && (viewFindViewByPosition = linearLayoutManager.findViewByPosition((iY = linearLayoutManager.y()))) != null) {
                lVar = new oh5.l(Integer.valueOf(iY), Integer.valueOf(recyclerView.getHeight() - viewFindViewByPosition.getBottom()));
            }
        }
        this.f206863d.f292782d = lVar;
    }
}
