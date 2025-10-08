package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;
import java.util.Collections;
import wq4.al2;
import wq4.ay2;
import wq4.zx2;

/* loaded from: classes3.dex */
public final class uf0 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final String f108538p;

    /* renamed from: q, reason: collision with root package name */
    public final View f108539q;

    /* renamed from: r, reason: collision with root package name */
    public final LiveBottomSheetPanel f108540r;

    /* renamed from: s, reason: collision with root package name */
    public final TextView f108541s;

    /* renamed from: t, reason: collision with root package name */
    public final ImageView f108542t;

    /* renamed from: u, reason: collision with root package name */
    public final View f108543u;

    /* renamed from: v, reason: collision with root package name */
    public ay2 f108544v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf0(ViewGroup root, aj0.c statusMonitor, Activity activity, al2 al2Var) {
        super(root, statusMonitor, al2Var);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f108538p = "Finder.FinderLiveVisitorGameRankSwitchGuidePlugin";
        View viewFindViewById = root.findViewById(R.id.f40423by4);
        this.f108539q = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(mf0.f107437d);
        }
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) root.findViewById(R.id.cgs);
        this.f108540r = liveBottomSheetPanel;
        if (liveBottomSheetPanel != null) {
            liveBottomSheetPanel.setOnVisibilityListener(new nf0(this));
        }
        Button button = (Button) root.findViewById(R.id.c9z);
        if (button != null) {
            button.setOnClickListener(new pf0(this, root));
        }
        Button button2 = (Button) root.findViewById(R.id.b5i);
        if (button2 != null) {
            button2.setOnClickListener(new qf0(this));
        }
        this.f108541s = (TextView) root.findViewById(R.id.f40666cu2);
        this.f108542t = (ImageView) root.findViewById(R.id.i0v);
        View viewFindViewById2 = root.findViewById(R.id.mn9);
        this.f108543u = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new rf0(this, activity));
        }
        Object layoutParams = viewFindViewById2 != null ? viewFindViewById2.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.bottomMargin = com.tencent.mm.ui.nk.c(root.getContext()) + ((int) root.getContext().getResources().getDimension(R.dimen.f36518cz));
        }
        if (viewFindViewById2 == null) {
            return;
        }
        viewFindViewById2.setLayoutParams(layoutParams2);
    }

    public static final void s1(uf0 uf0Var, zx2 zx2Var, boolean z16) {
        long j16 = ((zd2.x0) uf0Var.P0(zd2.x0.class)).f444317q.getLong(0);
        FinderObject finderObject = ((zd2.v0) uf0Var.P0(zd2.v0.class)).f444180m;
        long id6 = finderObject != null ? finderObject.getId() : -1L;
        rb2.e1 e1Var = rb2.f1.f343955u;
        String string = zx2Var.getString(0);
        if (string == null) {
            string = "";
        }
        new rb2.f1(j16, id6, 1, e1Var.b(string, z16)).j().K(new sf0(uf0Var, z16, zx2Var));
    }

    @Override // aj0.a
    public boolean B0() {
        if (u0() != 0) {
            return false;
        }
        zx2 zx2VarU3 = ((zd2.v0) P0(zd2.v0.class)).U3();
        if (zx2VarU3 != null) {
            u1(false, zx2VarU3);
        }
        t1();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        View view;
        super.K0(i16);
        if (i16 == 0 || (view = this.f108539q) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorGameRankSwitchGuidePlugin", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorGameRankSwitchGuidePlugin", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void t1() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f108538p, "back", null);
        View view = this.f108539q;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorGameRankSwitchGuidePlugin", "back", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorGameRankSwitchGuidePlugin", "back", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LiveBottomSheetPanel liveBottomSheetPanel = this.f108540r;
        if (liveBottomSheetPanel != null) {
            LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
        }
    }

    public final void u1(boolean z16, zx2 zx2Var) {
        new rb2.n0(1, z16 ? 1 : 2, S0(), zx2Var).j();
    }
}
