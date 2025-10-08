package t42;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.manager.ad.AdStackLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.is;

/* loaded from: classes2.dex */
public final class n7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f361118d;

    /* renamed from: e */
    public final /* synthetic */ y7 f361119e;

    /* renamed from: f */
    public final /* synthetic */ String f361120f;

    /* renamed from: g */
    public final /* synthetic */ is f361121g;

    /* renamed from: h */
    public final /* synthetic */ y42.l0 f361122h;

    public n7(View view, y7 y7Var, String str, is isVar, y42.l0 l0Var) {
        this.f361118d = view;
        this.f361119e = y7Var;
        this.f361120f = str;
        this.f361121g = isVar;
        this.f361122h = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f361118d;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) view.findViewById(R.id.eic);
        if (wxRecyclerView != null) {
            if (wxRecyclerView.getScrollState() != 0) {
                y7 y7Var = this.f361119e;
                com.tencent.mm.sdk.platformtools.m2.j(y7Var.f361389v, "checkLoopCard: don't loop scrollState=" + wxRecyclerView.getScrollState() + ", source=" + this.f361120f + ", carousel_time=" + this.f361121g.getInteger(5), null);
                y7Var.F(view, this.f361122h, "ScrollStateError");
                return;
            }
            RecyclerView.LayoutManager layoutManager = wxRecyclerView.getLayoutManager();
            AdStackLayoutManager adStackLayoutManager = layoutManager instanceof AdStackLayoutManager ? (AdStackLayoutManager) layoutManager : null;
            if (adStackLayoutManager != null) {
                adStackLayoutManager.f124627q = false;
                int iO = adStackLayoutManager.o() + 1;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iO));
                Collections.reverse(arrayList);
                ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FinderJumperCarouselCardObserver$checkLoopCard$2$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
                wxRecyclerView.b1(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/finder/feed/component/FinderJumperCarouselCardObserver$checkLoopCard$2$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            }
        }
    }
}
