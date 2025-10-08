package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;
import java.util.Collections;
import wq4.al2;

/* loaded from: classes3.dex */
public final class uh0 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final String f108551p;

    /* renamed from: q, reason: collision with root package name */
    public final View f108552q;

    /* renamed from: r, reason: collision with root package name */
    public final LiveBottomSheetPanel f108553r;

    /* renamed from: s, reason: collision with root package name */
    public final View f108554s;

    /* renamed from: t, reason: collision with root package name */
    public di5.a f108555t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh0(ViewGroup root, aj0.c statusMonitor, Activity activity, al2 al2Var) {
        super(root, statusMonitor, al2Var);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f108551p = "FinderLiveVisitorRoleGuidePlugin";
        View viewFindViewById = root.findViewById(R.id.f40423by4);
        this.f108552q = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new ph0(this));
        }
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) root.findViewById(R.id.cgs);
        this.f108553r = liveBottomSheetPanel;
        if (liveBottomSheetPanel != null) {
            liveBottomSheetPanel.setOnVisibilityListener(new qh0(this));
        }
        View viewFindViewById2 = root.findViewById(R.id.f39209fc);
        this.f108554s = viewFindViewById2;
        int iC = com.tencent.mm.ui.nk.c(root.getContext());
        if (viewFindViewById2 != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += iC;
        }
        Button button = (Button) root.findViewById(R.id.bun);
        if (button != null) {
            button.setOnClickListener(new rh0(this, activity));
        }
        Button button2 = (Button) root.findViewById(R.id.gt7);
        if (button2 != null) {
            button2.setOnClickListener(new sh0(this));
        }
        bv4.m mVarC = bv4.n0.c(dz0.pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.pa.v3((dz0.pa) mVarC, 14, null, 2, null);
    }

    @Override // aj0.a
    public void A0(int i16, int i17, Intent intent) {
        if (i16 == 1009) {
            String str = this.f108551p;
            if (i17 != -1) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "REQUEST_FINDER_LIVE_ROLE resultCode:" + i17 + ",data:" + intent, null);
                return;
            }
            boolean booleanExtra = intent != null ? intent.getBooleanExtra("KEY_IS_FROM_SETTING", false) : false;
            com.tencent.mm.sdk.platformtools.m2.j(str, "REQUEST_FINDER_LIVE_ROLE fromUserGuide:" + booleanExtra, null);
            if (booleanExtra) {
                s1(!(V0() != null ? ((qb2.e4) r6).p(intent) : false));
            }
        }
    }

    @Override // aj0.a
    public boolean B0() {
        if (u0() != 0) {
            return false;
        }
        s1(true);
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
        if (i16 == 0 || (view = this.f108552q) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorRoleGuidePlugin", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorRoleGuidePlugin", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(boolean z16) {
        di5.a aVar;
        View view = this.f108552q;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorRoleGuidePlugin", "back", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorRoleGuidePlugin", "back", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LiveBottomSheetPanel liveBottomSheetPanel = this.f108553r;
        if (liveBottomSheetPanel != null) {
            LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
        }
        if (!z16 || (aVar = this.f108555t) == null) {
            return;
        }
        aVar.invoke();
    }
}
