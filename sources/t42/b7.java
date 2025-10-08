package t42;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class b7 extends d7 {
    public b7() {
        super(7);
    }

    @Override // t42.d7, b52.j
    public ViewGroup a(View view) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        LinearLayout linearLayout = (LinearLayout) super.a(view);
        int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R.dimen.f36464bn);
        int dimensionPixelSize2 = view.getContext().getResources().getDimensionPixelSize(R.dimen.f36491ca);
        if (linearLayout != null) {
            linearLayout.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize2);
        }
        View viewFindViewById = view.findViewById(R.id.eak);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FinderFeedJumperUIC$CommentBottomObserver", "getContainLayout", "(Landroid/view/View;)Landroid/widget/LinearLayout;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/component/FinderFeedJumperUIC$CommentBottomObserver", "getContainLayout", "(Landroid/view/View;)Landroid/widget/LinearLayout;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return linearLayout;
    }
}
