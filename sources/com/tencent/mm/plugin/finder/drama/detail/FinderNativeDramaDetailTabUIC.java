package com.tencent.mm.plugin.finder.drama.detail;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderNativeDramaUnlockEvent;
import com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineUI;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.view.HardTouchableLayout;
import d05.z;
import dl.nc;
import fk2.f3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.al2;
import wq4.rb2;
import wq4.sb2;
import wq4.tb2;
import wq4.xe2;
import zo.a0;

/* loaded from: classes2.dex */
public final class FinderNativeDramaDetailTabUIC extends FinderTabUIC {
    public final FinderNativeDramaDetailTabUIC$unlockEvent$1 A;
    public boolean B;

    /* renamed from: v, reason: collision with root package name */
    public tb2 f99449v;

    /* renamed from: w, reason: collision with root package name */
    public FrameLayout f99450w;

    /* renamed from: x, reason: collision with root package name */
    public View f99451x;

    /* renamed from: y, reason: collision with root package name */
    public View f99452y;

    /* renamed from: z, reason: collision with root package name */
    public LinkedList f99453z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailTabUIC$unlockEvent$1] */
    public FinderNativeDramaDetailTabUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        final AppCompatActivity activity2 = getActivity();
        this.A = new IListener<FinderNativeDramaUnlockEvent>(activity2) { // from class: com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailTabUIC$unlockEvent$1
            {
                this.__eventId = -1031392004;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LinkedList linkedList;
                xe2 xe2Var;
                FinderNativeDramaUnlockEvent event = (FinderNativeDramaUnlockEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                FinderNativeDramaDetailTabUIC finderNativeDramaDetailTabUIC = this.f99454d;
                tb2 tb2Var = finderNativeDramaDetailTabUIC.f99449v;
                nc ncVar = event.f51654g;
                if ((tb2Var != null && tb2Var.getLong(0) == ncVar.f213660b) && (linkedList = finderNativeDramaDetailTabUIC.f99453z) != null) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        LinkedList<rb2> list = ((sb2) it.next()).getList(1);
                        kotlin.jvm.internal.o.f(list, "getFeed_list(...)");
                        for (rb2 rb2Var : list) {
                            if (rb2Var.getLong(0) == ncVar.f213659a && (xe2Var = (xe2) rb2Var.getCustom(1)) != null) {
                                xe2Var.set(1, 1);
                            }
                        }
                    }
                }
                return false;
            }
        };
        this.B = true;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void J3() {
        if (T3().isEmpty()) {
            HardTouchableLayout hardTouchableLayoutH = Q3().h();
            if (hardTouchableLayoutH == null) {
                return;
            }
            hardTouchableLayoutH.setVisibility(8);
            return;
        }
        HardTouchableLayout hardTouchableLayoutH2 = Q3().h();
        if (hardTouchableLayoutH2 == null) {
            return;
        }
        hardTouchableLayoutH2.setVisibility(0);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public IFinderTabProvider K3() {
        return new j(this);
    }

    public final View k4() {
        View view = this.f99452y;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("retryView");
        throw null;
    }

    public final void l4(tb2 tb2Var) {
        FrameLayout frameLayout = this.f99450w;
        String strMd = null;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("loadingLayout");
            throw null;
        }
        frameLayout.setVisibility(0);
        View view = this.f99451x;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailTabUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailTabUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewK4 = k4();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewK4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailTabUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewK4.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewK4, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailTabUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        long longExtra = getIntent().getLongExtra("native_drama_object_id", 0L);
        Activity context2 = getContext();
        VASActivity vASActivity = context2 instanceof VASActivity ? (VASActivity) context2 : null;
        boolean z16 = (vASActivity != null ? vASActivity.getParentActivity() : null) instanceof FinderNativeDramaTimelineUI;
        long longExtra2 = getIntent().getLongExtra("native_drama_enter_object_id", 0L);
        int intExtra = getIntent().getIntExtra("native_drama_enter_promotion_comment_scene", -1);
        if (z16 && intExtra != -1) {
            strMd = ((f3) n0.c(f3.class)).Md(longExtra2, intExtra);
        }
        e65.d dVarS = ah0.v.S(new a0(al2VarJ3, tb2Var.getLong(0), longExtra, tb2Var.getInteger(8), z16 ? longExtra2 : 0L, strMd).j(), new m(this, tb2Var, longExtra, longExtra2));
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
        dVarS.m((MMFinderUI) activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4(int r8) {
        /*
            r7 = this;
            java.util.LinkedList r0 = r7.f99453z
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L3a
            java.util.Iterator r0 = r0.iterator()
            r4 = r3
        Lc:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L3a
            java.lang.Object r5 = r0.next()
            wq4.sb2 r5 = (wq4.sb2) r5
            com.tencent.mm.protobuf.f r5 = r5.getCustom(r3)
            wq4.zh4 r5 = (wq4.zh4) r5
            if (r5 == 0) goto L33
            int r6 = r5.getInteger(r3)
            int r5 = r5.getInteger(r2)
            if (r8 > r5) goto L2e
            if (r6 > r8) goto L2e
            r5 = r2
            goto L2f
        L2e:
            r5 = r3
        L2f:
            if (r5 == 0) goto L33
            r5 = r2
            goto L34
        L33:
            r5 = r3
        L34:
            if (r5 == 0) goto L37
            goto L3b
        L37:
            int r4 = r4 + 1
            goto Lc
        L3a:
            r4 = r1
        L3b:
            r7.B = r2
            r5 = 0
            if (r4 != r1) goto L4a
            com.tencent.mm.plugin.finder.viewmodel.component.i70 r0 = new com.tencent.mm.plugin.finder.viewmodel.component.i70
            r0.<init>(r7, r3, r3)
            ah0.v.T(r5, r0)
            goto L52
        L4a:
            com.tencent.mm.plugin.finder.viewmodel.component.i70 r0 = new com.tencent.mm.plugin.finder.viewmodel.component.i70
            r0.<init>(r7, r4, r3)
            ah0.v.T(r5, r0)
        L52:
            java.util.List r0 = r7.M3()
            java.util.Iterator r0 = r0.iterator()
        L5a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L8b
            java.lang.Object r1 = r0.next()
            com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment r1 = (com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment) r1
            java.lang.String r2 = "fragment"
            kotlin.jvm.internal.o.g(r1, r2)
            d05.z r2 = d05.z.f207384a
            d05.v r1 = r2.b(r1)
            java.lang.Class<com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailEpisodeUIC> r2 = com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailEpisodeUIC.class
            d05.b0 r1 = r1.e(r2)
            com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailEpisodeUIC r1 = (com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailEpisodeUIC) r1
            if (r1 == 0) goto L5a
            r1.f99442f = r8
            androidx.recyclerview.widget.RecyclerView r1 = r1.f99440d
            if (r1 == 0) goto L5a
            androidx.recyclerview.widget.c2 r1 = r1.getAdapter()
            if (r1 == 0) goto L5a
            r1.notifyDataSetChanged()
            goto L5a
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailTabUIC.m4(int):void");
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        com.tencent.mm.protobuf.f from = new tb2().parseFrom(getIntent().getByteArrayExtra("native_drama_info"));
        kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderNativeDramaInfo");
        this.f99449v = (tb2) from;
        View viewFindViewById = getRootView().findViewById(R.id.tix);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f99450w = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = getRootView().findViewById(R.id.oai);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f99451x = viewFindViewById2;
        View viewFindViewById3 = getRootView().findViewById(R.id.oav);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f99452y = viewFindViewById3;
        tb2 tb2Var = this.f99449v;
        if (tb2Var != null) {
            l4(tb2Var);
        }
        alive();
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        super.onDestroy();
        dead();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailTabUIC$unlockEvent$1] */
    public FinderNativeDramaDetailTabUIC(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        final AppCompatActivity activity = getActivity();
        this.A = new IListener<FinderNativeDramaUnlockEvent>(activity) { // from class: com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailTabUIC$unlockEvent$1
            {
                this.__eventId = -1031392004;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LinkedList linkedList;
                xe2 xe2Var;
                FinderNativeDramaUnlockEvent event = (FinderNativeDramaUnlockEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                FinderNativeDramaDetailTabUIC finderNativeDramaDetailTabUIC = this.f99454d;
                tb2 tb2Var = finderNativeDramaDetailTabUIC.f99449v;
                nc ncVar = event.f51654g;
                if ((tb2Var != null && tb2Var.getLong(0) == ncVar.f213660b) && (linkedList = finderNativeDramaDetailTabUIC.f99453z) != null) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        LinkedList<rb2> list = ((sb2) it.next()).getList(1);
                        kotlin.jvm.internal.o.f(list, "getFeed_list(...)");
                        for (rb2 rb2Var : list) {
                            if (rb2Var.getLong(0) == ncVar.f213659a && (xe2Var = (xe2) rb2Var.getCustom(1)) != null) {
                                xe2Var.set(1, 1);
                            }
                        }
                    }
                }
                return false;
            }
        };
        this.B = true;
    }
}
