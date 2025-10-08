package rk2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.search.eventsearch.FinderActivitySearchLoader;
import com.tencent.mm.plugin.finder.search.ui.FinderSearchBaseUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import s65.o3;

/* loaded from: classes2.dex */
public final class l extends o3 {

    /* renamed from: a */
    public final /* synthetic */ FinderSearchBaseUI f346763a;

    public l(FinderSearchBaseUI finderSearchBaseUI) {
        this.f346763a = finderSearchBaseUI;
    }

    @Override // s65.o3
    public void b(int i16) {
        View viewFindViewById;
        TextView textView;
        TextView textView2;
        FinderSearchBaseUI finderSearchBaseUI = this.f346763a;
        m2.j(finderSearchBaseUI.f118492q, "onLoadMoreBegin", null);
        boolean z16 = ((FinderActivitySearchLoader) finderSearchBaseUI.T6()).f118239e == 1;
        String str = finderSearchBaseUI.f118492q;
        if (!z16) {
            m2.j(str, "showNoMoreFooter", null);
            View f200111x = finderSearchBaseUI.V6().getF200111x();
            if (f200111x != null && (textView = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                textView.setText(R.string.el3);
            }
            View f200111x2 = finderSearchBaseUI.V6().getF200111x();
            TextView textView3 = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            View f200111x3 = finderSearchBaseUI.V6().getF200111x();
            viewFindViewById = f200111x3 != null ? f200111x3.findViewById(R.id.ilg) : null;
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            View view = viewFindViewById;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI", "showNoMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI", "showNoMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        m2.j(str, "startSearchNextPage: " + finderSearchBaseUI.f118494s, null);
        FinderActivitySearchLoader finderActivitySearchLoader = (FinderActivitySearchLoader) finderSearchBaseUI.T6();
        finderActivitySearchLoader.getClass();
        BaseFeedLoader.requestLoadMore$default(finderActivitySearchLoader, false, 1, null);
        m2.j(str, "showLoadMoreFooter", null);
        View f200111x4 = finderSearchBaseUI.V6().getF200111x();
        if (f200111x4 != null && (textView2 = (TextView) f200111x4.findViewById(R.id.ili)) != null) {
            textView2.setText(R.string.el1);
        }
        View f200111x5 = finderSearchBaseUI.V6().getF200111x();
        TextView textView4 = f200111x5 != null ? (TextView) f200111x5.findViewById(R.id.ili) : null;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        View f200111x6 = finderSearchBaseUI.V6().getF200111x();
        viewFindViewById = f200111x6 != null ? f200111x6.findViewById(R.id.ilg) : null;
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        View view2 = viewFindViewById;
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI", "showLoadMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI", "showLoadMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
