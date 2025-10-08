package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class l2 extends n1 {

    /* renamed from: i, reason: collision with root package name */
    public int f101390i;

    /* renamed from: m, reason: collision with root package name */
    public String f101391m;

    /* renamed from: n, reason: collision with root package name */
    public final kz f101392n;

    /* renamed from: o, reason: collision with root package name */
    public IListener f101393o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(MMActivity context, int i16, int i17, hi2.a1 loader) {
        super(context, i16, i17, loader);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(loader, "loader");
        this.f101391m = "";
        kz kzVar = new kz(null, 1, null);
        kzVar.f101365a = (vr2) ((FinderActivityTabUIC) d05.z.f207384a.a(context).a(FinderActivityTabUIC.class)).f11280w;
        this.f101392n = kzVar;
    }

    public static final void c(l2 l2Var, hi2.a aVar) throws Resources.NotFoundException {
        TextView textView;
        TextView textView2;
        l2Var.getClass();
        if (aVar.f261751i != 0) {
            b2 b2Var = l2Var.f102685f;
            RefreshLoadMoreLayout refreshLoadMoreLayout = b2Var != null ? b2Var.f100461g : null;
            if (refreshLoadMoreLayout == null) {
                return;
            }
            refreshLoadMoreLayout.setEnableLoadMore(true);
            return;
        }
        StringBuilder sb6 = new StringBuilder("setNoMoreForActivity: size:");
        hi2.a1 a1Var = l2Var.f102684e;
        sb6.append(((ArrayList) a1Var.f261755d).size());
        sb6.append(" size: ");
        sb6.append(aVar.f261793a.size());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCampaginFeedUIContract.TopicFeedPresenter", sb6.toString(), null);
        b2 b2Var2 = l2Var.f102685f;
        q2 q2Var = b2Var2 instanceof q2 ? (q2) b2Var2 : null;
        if (q2Var != null) {
            int size = ((ArrayList) a1Var.f261755d).size();
            View f200111x = q2Var.f100461g.getF200111x();
            if (f200111x != null) {
                Context context = f200111x.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                boolean zO1 = ((com.tencent.mm.plugin.finder.activity.uic.o) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.activity.uic.o.class)).o1();
                View view = q2Var.f102931s;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTopicFeedUIContract.TopicFeedViewCallback", "setNoMoreForActivity size:" + size, null);
                if (size <= 0) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(f200111x, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    f200111x.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(f200111x, "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    if (view != null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View viewFindViewById = view != null ? view.findViewById(R.id.dft) : null;
                    if (viewFindViewById != null) {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View viewFindViewById2 = view != null ? view.findViewById(R.id.m2g) : null;
                    if (viewFindViewById2 != null) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(8);
                        Collections.reverse(arrayList4);
                        ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View viewFindViewById3 = view != null ? view.findViewById(R.id.lbi) : null;
                    if (viewFindViewById3 != null) {
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(8);
                        Collections.reverse(arrayList5);
                        ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    if (zO1) {
                        if (view == null || (textView2 = (TextView) view.findViewById(R.id.dft)) == null) {
                            return;
                        }
                        textView2.setTextColor(f200111x.getResources().getColor(R.color.BW_100_Alpha_0_3));
                        return;
                    }
                    if (view == null || (textView = (TextView) view.findViewById(R.id.dft)) == null) {
                        return;
                    }
                    textView.setTextColor(f200111x.getResources().getColor(R.color.FG_2));
                    return;
                }
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(f200111x, arrayList6.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f200111x.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(f200111x, "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById4 = f200111x.findViewById(R.id.ili);
                if (viewFindViewById4 != null) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(8);
                    Collections.reverse(arrayList7);
                    ie0.a.d(viewFindViewById4, arrayList7.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById4.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById5 = f200111x.findViewById(R.id.ilg);
                if (viewFindViewById5 != null) {
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(0);
                    Collections.reverse(arrayList8);
                    ie0.a.d(viewFindViewById5, arrayList8.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById5.setVisibility(((Integer) arrayList8.get(0)).intValue());
                    ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (view != null) {
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(8);
                    Collections.reverse(arrayList9);
                    ie0.a.d(view, arrayList9.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderCampaignFeedUIContract$TopicFeedViewCallback", "setNoMoreForActivity", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (zO1) {
                    int color = f200111x.getResources().getColor(R.color.BW_100_Alpha_0_3);
                    View viewFindViewById6 = f200111x.findViewById(R.id.bdv);
                    if (viewFindViewById6 != null) {
                        viewFindViewById6.setBackground(f200111x.getResources().getDrawable(R.drawable.f38440yr));
                    }
                    View viewFindViewById7 = f200111x.findViewById(R.id.i0a);
                    if (viewFindViewById7 != null) {
                        viewFindViewById7.setBackgroundColor(color);
                    }
                    View viewFindViewById8 = f200111x.findViewById(R.id.m3v);
                    if (viewFindViewById8 != null) {
                        viewFindViewById8.setBackgroundColor(color);
                        return;
                    }
                    return;
                }
                int color2 = f200111x.getResources().getColor(R.color.FG_2);
                View viewFindViewById9 = f200111x.findViewById(R.id.bdv);
                if (viewFindViewById9 != null) {
                    viewFindViewById9.setBackground(f200111x.getResources().getDrawable(R.drawable.f38442yt));
                }
                View viewFindViewById10 = f200111x.findViewById(R.id.i0a);
                if (viewFindViewById10 != null) {
                    viewFindViewById10.setBackgroundColor(color2);
                }
                View viewFindViewById11 = f200111x.findViewById(R.id.m3v);
                if (viewFindViewById11 != null) {
                    viewFindViewById11.setBackgroundColor(color2);
                }
            }
        }
    }

    @Override // gj2.a
    public void onDetach() {
        this.f102684e.f261762n = null;
        IListener iListener = this.f101393o;
        if (iListener != null) {
            iListener.dead();
        }
    }
}
