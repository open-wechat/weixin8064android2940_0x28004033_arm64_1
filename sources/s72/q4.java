package s72;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.an0;
import wq4.bz3;
import wq4.c36;
import wq4.jp3;
import wq4.o36;
import wq4.zd2;
import xm2.o9;

/* loaded from: classes2.dex */
public final class q4 extends u42.c implements u42.h {

    /* renamed from: e */
    public final di5.q f353254e;

    /* renamed from: f */
    public boolean f353255f;

    /* renamed from: g */
    public boolean f353256g;

    /* renamed from: h */
    public boolean f353257h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353254e = new p4(this);
    }

    @Override // u42.c
    public void C3() {
        jp3 jp3Var;
        jp3 jp3Var2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        an0 an0VarD;
        FinderItem feedObject;
        FinderItem feedObject2;
        FinderObject feedObject3;
        zd2 object_extend;
        bz3 bz3Var;
        LinkedList list;
        Object next;
        LinkedList list2;
        Object next2;
        FinderItem feedObject4;
        u42.g gVar = this.f369882d;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        FinderObject finderObject = (baseFinderFeed == null || (feedObject4 = baseFinderFeed.getFeedObject()) == null) ? null : feedObject4.getFinderObject();
        an0 an0VarD2 = finderObject != null ? FinderItem.Companion.d(finderObject) : null;
        if (an0VarD2 == null || (list2 = an0VarD2.getList(12)) == null) {
            jp3Var = null;
        } else {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                jp3 jp3Var3 = (jp3) next2;
                if (jp3Var3.getInteger(0) == 13 && ((o36) jp3Var3.getCustom(5)) != null) {
                    break;
                }
            }
            jp3Var = (jp3) next2;
        }
        this.f353255f = jp3Var != null;
        if (an0VarD2 == null || (list = an0VarD2.getList(12)) == null) {
            jp3Var2 = null;
        } else {
            Iterator it5 = list.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
                jp3 jp3Var4 = (jp3) next;
                if (jp3Var4.getInteger(0) == 15 && ((c36) jp3Var4.getCustom(7)) != null) {
                    break;
                }
            }
            jp3Var2 = (jp3) next;
        }
        this.f353256g = jp3Var2 != null;
        BaseFinderFeed baseFinderFeed2 = gVar.f369889h;
        this.f353257h = (baseFinderFeed2 == null || (feedObject2 = baseFinderFeed2.getFeedObject()) == null || (feedObject3 = feedObject2.getFeedObject()) == null || (object_extend = feedObject3.getObject_extend()) == null || (bz3Var = (bz3) object_extend.getCustom(44)) == null || !bz3Var.getBoolean(0)) ? false : true;
        c75.s0 s0Var = gVar.f369890i;
        Context context = s0Var != null ? s0Var.f20431e : null;
        if (context != null) {
            BaseFinderFeed baseFinderFeed3 = gVar.f369889h;
            FinderObject finderObject2 = (baseFinderFeed3 == null || (feedObject = baseFinderFeed3.getFeedObject()) == null) ? null : feedObject.getFinderObject();
            boolean z16 = ((finderObject2 == null || (an0VarD = FinderItem.Companion.d(finderObject2)) == null) ? 0 : an0VarD.getInteger(0)) > 0;
            v42.e eVar = (v42.e) B3(v42.e.class);
            View viewM3 = eVar != null ? ((v32.l) eVar).M3() : null;
            if (z16) {
                Object layoutParams = viewM3 != null ? viewM3.getLayoutParams() : null;
                marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = is4.a.b(context, 96);
                }
            } else {
                Object layoutParams2 = viewM3 != null ? viewM3.getLayoutParams() : null;
                marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = is4.a.b(context, 80);
                }
            }
        }
        N3();
    }

    @Override // u42.c
    public void D3() {
        M3();
    }

    @Override // u42.c
    public void I3() {
        c75.s0 s0Var = this.f369882d.f369890i;
        View viewN = s0Var != null ? s0Var.n(R.id.dk3) : null;
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertUIInitController", "onUnFocusFeedCenter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertUIInitController", "onUnFocusFeedCenter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        v42.e eVar = (v42.e) B3(v42.e.class);
        o9 o9VarN3 = eVar != null ? ((v32.l) eVar).N3() : null;
        FinderLivePlayView finderLivePlayView = o9VarN3 instanceof FinderLivePlayView ? (FinderLivePlayView) o9VarN3 : null;
        if (finderLivePlayView == null) {
            return;
        }
        finderLivePlayView.setOnVideoLayoutChangeCallback(null);
    }

    public final void M3() {
        an0 an0VarD;
        FinderItem feedObject;
        u42.g gVar = this.f369882d;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        FinderObject finderObject = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : feedObject.getFinderObject();
        if (((finderObject == null || (an0VarD = FinderItem.Companion.d(finderObject)) == null) ? 0 : an0VarD.getInteger(0)) > 0 || this.f353255f || this.f353256g || this.f353257h) {
            c75.s0 s0Var = gVar.f369890i;
            View viewN = s0Var != null ? s0Var.n(R.id.dk3) : null;
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                View view = viewN;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertUIInitController", "checkAndShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertUIInitController", "checkAndShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        v42.e eVar = (v42.e) B3(v42.e.class);
        pp2.k4 k4VarN3 = eVar != null ? ((v32.l) eVar).N3() : null;
        FinderLivePlayView finderLivePlayView = k4VarN3 instanceof FinderLivePlayView ? (FinderLivePlayView) k4VarN3 : null;
        if (finderLivePlayView == null) {
            return;
        }
        finderLivePlayView.setOnVideoLayoutChangeCallback(this.f353254e);
    }

    public final void N3() {
        c75.s0 s0Var;
        c75.s0 s0Var2;
        an0 an0VarD;
        FinderItem feedObject;
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        View viewN = null;
        FinderObject finderObject = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : feedObject.getFinderObject();
        if (((finderObject == null || (an0VarD = FinderItem.Companion.d(finderObject)) == null) ? 0 : an0VarD.getInteger(0)) > 0 || this.f353255f || this.f353256g || this.f353257h) {
            v42.e eVar = (v42.e) B3(v42.e.class);
            if (eVar != null && (s0Var2 = ((v32.l) eVar).f369882d.f369890i) != null) {
                viewN = s0Var2.n(R.id.ee1);
            }
            if (viewN == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            View view = viewN;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertUIInitController", "checkFooterVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertUIInitController", "checkFooterVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        v42.e eVar2 = (v42.e) B3(v42.e.class);
        if (eVar2 != null && (s0Var = ((v32.l) eVar2).f369882d.f369890i) != null) {
            viewN = s0Var.n(R.id.ee1);
        }
        if (viewN == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        View view2 = viewN;
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertUIInitController", "checkFooterVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertUIInitController", "checkFooterVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // u42.h
    public void onLiveEnd() {
        u42.g gVar = this.f369882d;
        c75.s0 s0Var = gVar.f369890i;
        View viewN = s0Var != null ? s0Var.n(R.id.dk3) : null;
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertUIInitController", "onLiveEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertUIInitController", "onLiveEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c75.s0 s0Var2 = gVar.f369890i;
        View viewN2 = s0Var2 != null ? s0Var2.n(R.id.djz) : null;
        if (viewN2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertUIInitController", "onLiveEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertUIInitController", "onLiveEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c75.s0 s0Var3 = gVar.f369890i;
        View viewN3 = s0Var3 != null ? s0Var3.n(R.id.dk2) : null;
        if (viewN3 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertUIInitController", "onLiveEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertUIInitController", "onLiveEnd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
