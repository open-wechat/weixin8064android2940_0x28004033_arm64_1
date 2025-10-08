package p62;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import qb2.dd;
import wq4.j47;

/* loaded from: classes3.dex */
public final class x8 implements hb {

    /* renamed from: d, reason: collision with root package name */
    public final Context f325222d;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f325223e;

    /* renamed from: f, reason: collision with root package name */
    public final aj0.c f325224f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f325225g;

    /* renamed from: h, reason: collision with root package name */
    public ib f325226h;

    /* renamed from: i, reason: collision with root package name */
    public od2.y8 f325227i;

    public x8(Context context, tb2.e liveData, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f325222d = context;
        this.f325223e = liveData;
        this.f325224f = statusMonitor;
        this.f325225g = basePlugin;
    }

    @Override // p62.l0
    public void M(boolean z16, j47 j47Var, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f325225g;
        if (iVar.V0() == null) {
            callback.invoke(0);
            return;
        }
        dd ddVarV0 = iVar.V0();
        if (ddVarV0 != null) {
            tb2.e eVar = this.f325223e;
            ((qb2.e4) ddVarV0).O(((zd2.v0) eVar.a(zd2.v0.class)).f444185n, ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, new t8(this, callback));
        }
    }

    public void c() {
        l0.w0(this, false, null, new w8(this), 3, null);
        ib ibVar = this.f325226h;
        if (ibVar != null) {
            e9 e9Var = (e9) ibVar;
            View view = e9Var.f324727m;
            boolean z16 = false;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongViewCallback", "showLoadingView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongViewCallback", "showLoadingView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            FrameLayout frameLayout = e9Var.f324731q;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            TextView textView = e9Var.f324730p;
            if (textView != null) {
                textView.setVisibility(8);
            }
            View view2 = e9Var.f324734t;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongViewCallback", "showLoadingView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongViewCallback", "showLoadingView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            WxRecyclerView wxRecyclerView = e9Var.f324733s;
            if (wxRecyclerView != null) {
                wxRecyclerView.setVisibility(8);
            }
            ProgressBar progressBar = e9Var.f324732r;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            LiveBottomSheetPanel liveBottomSheetPanel = e9Var.f324728n;
            if (liveBottomSheetPanel != null && !liveBottomSheetPanel.isShowing) {
                z16 = true;
            }
            if (!z16 || liveBottomSheetPanel == null) {
                return;
            }
            liveBottomSheetPanel.post(new c9(e9Var));
        }
    }

    @Override // p62.l0
    public boolean i1(int i16, j47 j47Var) {
        return false;
    }
}
