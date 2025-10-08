package od2;

import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class a2 {
    public a2(kotlin.jvm.internal.i iVar) {
    }

    public final void a(b2 holder) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        MMNeat7extView mMNeat7extView = holder.f318002e;
        mMNeat7extView.setMaxLines(Integer.MAX_VALUE);
        mMNeat7extView.setEllipsize(null);
        mMNeat7extView.setSpacingAdd(0);
        View view = holder.f318004g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$Companion", "resetHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$Companion", "resetHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = holder.itemView;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$Companion", "resetHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$Companion", "resetHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view3 = holder.f318005h;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$Companion", "resetHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$Companion", "resetHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = holder.f318006i;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$Companion", "resetHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$Companion", "resetHolder", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        FrameLayout frameLayout = holder.f318007m;
        frameLayout.setVisibility(8);
        frameLayout.removeAllViews();
        FrameLayout frameLayout2 = holder.f318008n;
        frameLayout2.setVisibility(8);
        frameLayout2.removeAllViews();
        holder.f318003f.setBackground(holder.itemView.getContext().getResources().getDrawable(R.drawable.a1k));
    }
}
