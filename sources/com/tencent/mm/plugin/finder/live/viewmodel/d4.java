package com.tencent.mm.plugin.finder.live.viewmodel;

import android.animation.ObjectAnimator;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerView;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import gl.dd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class d4 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f110574d;

    /* renamed from: e, reason: collision with root package name */
    public View f110575e;

    /* renamed from: f, reason: collision with root package name */
    public View f110576f;

    /* renamed from: g, reason: collision with root package name */
    public WxRecyclerView f110577g;

    /* renamed from: h, reason: collision with root package name */
    public View f110578h;

    /* renamed from: i, reason: collision with root package name */
    public final LiveMutableData f110579i;

    /* renamed from: m, reason: collision with root package name */
    public final int f110580m;

    /* renamed from: n, reason: collision with root package name */
    public int f110581n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f110582o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f110583p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f110584q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110574d = "FinderLiveMentionUIC";
        this.f110579i = new LiveMutableData();
        this.f110580m = 1;
        this.f110581n = 0;
        this.f110582o = new LinkedList();
        this.f110583p = new LinkedList();
        this.f110584q = oh5.h.a(new v3(this));
    }

    public static final void B3(d4 d4Var, s3 s3Var) {
        if (d4Var.f110582o.size() > 1) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(s3Var.f110940f, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.start();
        }
        View view = s3Var.f110939e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC", "setFold", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC$MentionViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC", "setFold", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC$MentionViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        s3Var.f110941g.setOnClickListener(new c4(d4Var));
    }

    public static final void C3(d4 d4Var, int i16) {
        d4Var.getClass();
        Integer numValueOf = Integer.valueOf(i16);
        int iIntValue = numValueOf.intValue();
        LinkedList linkedList = d4Var.f110582o;
        if (!(iIntValue >= 0 && iIntValue < linkedList.size())) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            long j16 = ((dd) linkedList.get(numValueOf.intValue())).field_id;
            dd2.k kVar = (dd2.k) ((oh5.n) ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).D).getValue();
            com.tencent.mm.sdk.platformtools.m2.j(kVar.f210256d, "[delById] id:" + j16 + ", succ:" + kVar.execSQL(kVar.getTableName(), "DELETE FROM " + kVar.getTableName() + " WHERE id=" + j16), null);
        }
    }

    public final void D3() {
        View view = this.f110578h;
        if (view == null) {
            kotlin.jvm.internal.o.o("zipBtn");
            throw null;
        }
        int i16 = (this.f110581n != this.f110580m || this.f110582o.size() <= 1) ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC", "checkZipBtnVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC", "checkZipBtnVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final u3 E3() {
        return (u3) ((oh5.n) this.f110584q).getValue();
    }

    public final void F3() {
        FinderLiveTaskBannerView finderLiveTaskBannerView;
        if (this.f110582o.isEmpty()) {
            View view = this.f110576f;
            if (view == null) {
                kotlin.jvm.internal.o.o("mentionRootView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC", "refreshUIOnEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC", "refreshUIOnEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            w7 w7Var = (w7) d05.z.f207384a.a(activity).a(w7.class);
            if (w7Var.f111023J == 0 && (finderLiveTaskBannerView = w7Var.f111041x) != null) {
                finderLiveTaskBannerView.setVisibility(0);
            }
            this.f110579i.postValue(Boolean.TRUE);
        }
    }

    public final void G3(String str, dd ddVar) {
        lf0.g gVar = new lf0.g();
        if (ddVar != null) {
            gVar.p("msg_id", ddVar.field_id);
        }
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j(this.f110574d, "[report] actionStr:" + str + " , chnlExtra:" + strR, null);
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        yc2.a1 a1Var = yc2.a1.f433727e;
        h0Var.Na(28L, str, strR);
    }

    public final void I3(int i16) {
        this.f110581n = i16;
        D3();
        int i17 = this.f110581n;
        LinkedList linkedList = this.f110583p;
        LinkedList linkedList2 = this.f110582o;
        if (i17 != 0) {
            linkedList.clear();
            linkedList.addAll(linkedList2);
            WxRecyclerView wxRecyclerView = this.f110577g;
            if (wxRecyclerView == null) {
                kotlin.jvm.internal.o.o("mentionRv");
                throw null;
            }
            androidx.recyclerview.widget.h3 h3VarO0 = wxRecyclerView.o0(0);
            s3 s3Var = h3VarO0 instanceof s3 ? (s3) h3VarO0 : null;
            if (s3Var != null) {
                J3(s3Var);
            }
            E3().notifyItemRangeInserted(1, linkedList2.size() - 1);
            return;
        }
        if (linkedList.isEmpty()) {
            linkedList.add(linkedList2.getFirst());
            E3().notifyDataSetChanged();
            WxRecyclerView wxRecyclerView2 = this.f110577g;
            if (wxRecyclerView2 == null) {
                kotlin.jvm.internal.o.o("mentionRv");
                throw null;
            }
            wxRecyclerView2.post(new w3(this));
        } else {
            int size = linkedList2.size();
            for (int i18 = 1; i18 < size; i18++) {
                linkedList.remove(1);
            }
            WxRecyclerView wxRecyclerView3 = this.f110577g;
            if (wxRecyclerView3 == null) {
                kotlin.jvm.internal.o.o("mentionRv");
                throw null;
            }
            wxRecyclerView3.setHasFixedSize(true);
            E3().notifyItemRangeRemoved(1, linkedList2.size() - 1);
            WxRecyclerView wxRecyclerView4 = this.f110577g;
            if (wxRecyclerView4 == null) {
                kotlin.jvm.internal.o.o("mentionRv");
                throw null;
            }
            wxRecyclerView4.postDelayed(new x3(this), 200L);
        }
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            G3("1", (dd) it.next());
        }
    }

    public final void J3(s3 s3Var) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(s3Var.f110940f, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
        View view = s3Var.f110939e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC", "setExpand", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC$MentionViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC", "setExpand", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC$MentionViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        s3Var.f110941g.setOnClickListener(new a4(this, s3Var));
        s3Var.f110939e.setOnClickListener(new b4(this, s3Var));
    }

    public final void K3(boolean z16) {
        View view = this.f110576f;
        if (view == null) {
            kotlin.jvm.internal.o.o("mentionRootView");
            throw null;
        }
        float f16 = z16 ? 0.0f : 1.0f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC", "tempShowOrHide", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC", "tempShowOrHide", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
