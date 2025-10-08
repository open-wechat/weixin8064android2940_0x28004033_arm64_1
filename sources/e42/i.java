package e42;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c75.s;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.mi;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class i extends mi {

    /* renamed from: r */
    public View f218469r;

    /* renamed from: s */
    public View f218470s;

    /* renamed from: t */
    public long f218471t;

    /* renamed from: u */
    public c4 f218472u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MMActivity context, e presenter, int i16, int i17) {
        super(context, presenter, i16, i17);
        o.g(context, "context");
        o.g(presenter, "presenter");
        this.f218471t = -1L;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public WxRecyclerAdapter a(s convertFactory, ArrayList data, boolean z16) {
        o.g(convertFactory, "convertFactory");
        o.g(data, "data");
        return new g(convertFactory, data, z16, this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public View g() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public void p(ArrayList data) {
        o.g(data, "data");
        super.p(data);
        w();
        RecyclerView recyclerView = getRecyclerView();
        RecyclerView.LayoutManager layoutManager = getRecyclerView().getLayoutManager();
        o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        recyclerView.P(new f(new e0(), new c0(), (LinearLayoutManager) layoutManager, this));
    }

    public final void w() {
        MMActivity mMActivity = this.f103030d;
        int dimension = (int) mMActivity.getResources().getDimension(R.dimen.dj);
        int dimension2 = (int) mMActivity.getResources().getDimension(R.dimen.cf);
        View viewInflate = ad.b(mMActivity).inflate(R.layout.d0x, (ViewGroup) null);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.MarginLayoutParams(-1, dimension2);
        }
        layoutParams.height = dimension2;
        viewInflate.setMinimumHeight(dimension2);
        viewInflate.setLayoutParams(layoutParams);
        l().setEnableRefresh(true);
        l().setRefreshHeaderView(viewInflate);
        l().setLimitTopRequest(dimension2 - dimension);
        l().setRefreshTargetY(dimension - dimension2);
        l().setDamping(1.6f);
    }

    public final void x(String str) {
        TextView textView = (TextView) this.f103030d.findViewById(R.id.ggm);
        if (str == null || str.length() == 0) {
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
        } else {
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (textView == null) {
                return;
            }
            textView.setText(str);
        }
    }

    public final void y() {
        View view = this.f218469r;
        if (view == null) {
            o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$ViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$ViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f218470s;
        if (view2 == null) {
            o.o("retryView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$ViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$ViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void z(boolean z16) {
        if (!z16) {
            l().setEnableRefresh(false);
            return;
        }
        View f200111x = l().getF200111x();
        if (f200111x != null) {
            TextView textView = (TextView) f200111x.findViewById(R.id.ili);
            if (textView != null) {
                textView.setText(R.string.el3);
            }
            TextView textView2 = (TextView) f200111x.findViewById(R.id.ili);
            if (textView2 != null) {
                textView2.setTextColor(this.f103030d.getResources().getColor(R.color.FG_2, null));
            }
            TextView textView3 = (TextView) f200111x.findViewById(R.id.ili);
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            View viewFindViewById = f200111x.findViewById(R.id.ilg);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$ViewCallback", "showNoMore", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$ViewCallback", "showNoMore", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        l().setEnableLoadMore(false);
    }
}
