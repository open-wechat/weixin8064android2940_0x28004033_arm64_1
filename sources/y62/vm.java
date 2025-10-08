package y62;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.g21;
import wq4.oj3;
import wq4.wr4;

/* loaded from: classes3.dex */
public final class vm extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public final String f431995m;

    /* renamed from: n, reason: collision with root package name */
    public View f431996n;

    /* renamed from: o, reason: collision with root package name */
    public View f431997o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f431998p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f431999q;

    /* renamed from: r, reason: collision with root package name */
    public MMPAGView f432000r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f432001s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f432002t;

    /* renamed from: u, reason: collision with root package name */
    public View f432003u;

    /* renamed from: v, reason: collision with root package name */
    public int f432004v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f432005w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f432006x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431995m = "LivePkgGiftBubbleGuideViewController";
        this.f432004v = 8;
        this.f432005w = oh5.h.a(new mm(this));
        this.f432006x = oh5.h.a(new nm(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean N3(y62.vm r14, wq4.wr4 r15) {
        /*
            Method dump skipped, instructions count: 725
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.vm.N3(y62.vm, wq4.wr4):boolean");
    }

    public static final void O3(vm vmVar) {
        lm lmVar;
        androidx.lifecycle.j0 j0Var;
        androidx.lifecycle.j0 j0Var2;
        lm lmVar2 = (lm) vmVar.controller(lm.class);
        if (lmVar2 != null && (j0Var2 = lmVar2.f431196o) != null) {
            j0Var2.postValue(null);
        }
        lm lmVar3 = (lm) vmVar.controller(lm.class);
        if (lmVar3 != null && (j0Var = lmVar3.f431197p) != null) {
            j0Var.postValue(null);
        }
        View view = vmVar.f431996n;
        Object tag = view != null ? view.getTag() : null;
        wr4 wr4Var = tag instanceof wr4 ? (wr4) tag : null;
        if (wr4Var == null || (lmVar = (lm) vmVar.controller(lm.class)) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(lmVar.f431194m, "[onBubbleTouchDismiss] info:" + ah0.b0.g(wr4Var), null);
        lmVar.N3();
    }

    public final boolean P3(View view) throws Resources.NotFoundException {
        View view2 = this.f431996n;
        if (view2 == null) {
            return false;
        }
        Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i16 = pointB.y;
        int i17 = pointB.x;
        int i18 = (!I3() || com.tencent.mm.ui.oj.a0()) ? i16 : i17;
        int i19 = (!I3() || com.tencent.mm.ui.oj.a0()) ? i17 : i16;
        int[] iArrS = ah0.v.s(view);
        int i26 = iArrS[0];
        if (i26 <= 0 || iArrS[1] <= 0) {
            return false;
        }
        int width = i26 + view.getWidth();
        int i27 = iArrS[1];
        float dimension = view2.getContext().getResources().getDimension(R.dimen.f36550dv);
        float dimension2 = view2.getContext().getResources().getDimension(R.dimen.f36490c9);
        float f16 = (i18 - i27) - dimension;
        float dimension3 = (i19 - width) - view2.getContext().getResources().getDimension(R.dimen.f36543dn);
        if (dimension3 >= dimension2) {
            dimension2 = dimension3;
        }
        view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), (int) dimension2, (int) f16);
        View view3 = this.f431996n;
        LinearLayout linearLayout = view3 instanceof LinearLayout ? (LinearLayout) view3 : null;
        if (linearLayout != null) {
            linearLayout.setGravity(85);
        }
        float width2 = ((i19 - dimension2) - width) + ((view.getWidth() / 2) - (view2.getContext().getResources().getDimension(R.dimen.f36506cn) / 2));
        View view4 = this.f431997o;
        ViewGroup.LayoutParams layoutParams = view4 != null ? view4.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.rightMargin = (int) width2;
            View view5 = this.f431997o;
            if (view5 != null) {
                view5.setLayoutParams(layoutParams2);
            }
        }
        if (md2.j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f431995m, "targetView = " + view + ",targetViewLoc-x = " + iArrS[0] + ", screenHeightHardWare = " + i16 + ", screenWidthHardWare = " + i17 + ", targetViewRight = " + width + ", targetViewTop = " + i27 + ", paddingBottom = " + f16 + ", paddingEnd = " + dimension2 + ", ", null);
        }
        return true;
    }

    public final void Q3(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f431995m, "[dismiss] scene = " + str, null);
        View view = this.f431996n;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LivePkgGiftBubbleGuideViewController", "dismiss", "(Ljava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/LivePkgGiftBubbleGuideViewController", "dismiss", "(Ljava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (z16) {
            this.f432004v = 8;
        }
    }

    public final int R3(wr4 wr4Var) {
        Object next;
        int iE = nt0.kc.e();
        LinkedList list = wr4Var.getList(3);
        kotlin.jvm.internal.o.f(list, "getBatch_list(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            oj3 oj3Var = (oj3) next;
            if (oj3Var.getLong(1) > 0 && oj3Var.getInteger(2) - iE > 0) {
                break;
            }
        }
        oj3 oj3Var2 = (oj3) next;
        if (oj3Var2 == null) {
            return -1;
        }
        int integer = (((oj3Var2.getInteger(2) - iE) / 60) / 60) / 24;
        if (integer < 1) {
            return 1;
        }
        return integer;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        ViewGroup viewGroupH1;
        View view;
        LiveMutableData liveMutableData;
        super.onLiveMsg(g21Var);
        if (this.f432004v == 0) {
            ld0 ld0Var = (ld0) E3(ld0.class);
            oh5.f0 f0Var = null;
            if (ld0Var != null && (viewGroupH1 = ld0Var.H1()) != null) {
                if (!viewGroupH1.isShown()) {
                    viewGroupH1 = null;
                }
                if (viewGroupH1 != null) {
                    if (P3(viewGroupH1)) {
                        View view2 = this.f431996n;
                        if (!(view2 != null && view2.getVisibility() == 0)) {
                            r7 r7Var = (r7) controller(r7.class);
                            if (!((r7Var == null || (liveMutableData = r7Var.A) == null) ? false : kotlin.jvm.internal.o.b(liveMutableData.getValue(), Boolean.TRUE)) && (view = this.f431996n) != null) {
                                ArrayList arrayList = new ArrayList();
                                ThreadLocal threadLocal = je0.c.f279565a;
                                arrayList.add(0);
                                Collections.reverse(arrayList);
                                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LivePkgGiftBubbleGuideViewController", "onLiveMsg", "(Lcom/tencent/mm/protocal/protobuf/FinderGetLiveMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/LivePkgGiftBubbleGuideViewController", "onLiveMsg", "(Lcom/tencent/mm/protocal/protobuf/FinderGetLiveMsgResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            }
                        }
                    } else {
                        Q3("onLiveMsg", false);
                    }
                    f0Var = oh5.f0.f319900a;
                }
            }
            if (f0Var == null) {
                Q3("onLiveMsg", true);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        LiveMutableData liveMutableData;
        LiveMutableData liveMutableData2;
        androidx.lifecycle.j0 j0Var;
        androidx.lifecycle.j0 j0Var2;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        com.tencent.mm.sdk.platformtools.m2.j(this.f431995m, "[onViewMount]", null);
        lm lmVar = (lm) controller(lm.class);
        if (lmVar != null && (j0Var2 = lmVar.f431196o) != null) {
            j0Var2.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new pm(this));
        }
        lm lmVar2 = (lm) controller(lm.class);
        if (lmVar2 != null && (j0Var = lmVar2.f431197p) != null) {
            j0Var.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new qm(this));
        }
        r7 r7Var = (r7) controller(r7.class);
        if (r7Var != null && (liveMutableData2 = r7Var.A) != null) {
            liveMutableData2.f105769d = true;
            liveMutableData2.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new rm(this));
        }
        e72.d0 d0Var = (e72.d0) controller(e72.d0.class);
        if (d0Var == null || (liveMutableData = d0Var.f219530v) == null) {
            return;
        }
        liveMutableData.f105769d = true;
        liveMutableData.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new sm(this));
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f431996n = null;
        this.f431997o = null;
        this.f431999q = null;
        this.f431998p = null;
        this.f432000r = null;
        this.f432001s = null;
        this.f432002t = null;
        this.f432003u = null;
    }
}
