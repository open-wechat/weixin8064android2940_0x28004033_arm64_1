package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ActivityToggleAnimEndEvent;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.FinderFeedBubbleTipsLayout;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class FinderSpeedControlUIC extends UIComponent {
    public static final b50 B = new b50(null);
    public boolean A;

    /* renamed from: d */
    public List f125624d;

    /* renamed from: e */
    public final oh5.g f125625e;

    /* renamed from: f */
    public final oh5.g f125626f;

    /* renamed from: g */
    public final oh5.g f125627g;

    /* renamed from: h */
    public final oh5.g f125628h;

    /* renamed from: i */
    public final oh5.g f125629i;

    /* renamed from: m */
    public final oh5.g f125630m;

    /* renamed from: n */
    public final oh5.g f125631n;

    /* renamed from: o */
    public int f125632o;

    /* renamed from: p */
    public final FinderSpeedControlUIC$toggleAnimEndListener$1 f125633p;

    /* renamed from: q */
    public Long f125634q;

    /* renamed from: r */
    public c75.s0 f125635r;

    /* renamed from: s */
    public float f125636s;

    /* renamed from: t */
    public long f125637t;

    /* renamed from: u */
    public MotionEvent f125638u;

    /* renamed from: v */
    public final oh5.g f125639v;

    /* renamed from: w */
    public final jn2.j f125640w;

    /* renamed from: x */
    public final jn2.a f125641x;

    /* renamed from: y */
    public boolean f125642y;

    /* renamed from: z */
    public float f125643z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC$toggleAnimEndListener$1] */
    public FinderSpeedControlUIC(final AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125625e = oh5.h.a(new s50(activity));
        this.f125626f = oh5.h.a(u50.f127980d);
        this.f125627g = oh5.h.a(c50.f125946d);
        this.f125628h = oh5.h.a(n50.f127167d);
        this.f125629i = oh5.h.a(k50.f126871d);
        this.f125630m = oh5.h.a(j50.f126734d);
        this.f125631n = oh5.h.a(i50.f126614d);
        this.f125633p = new IListener<ActivityToggleAnimEndEvent>(this) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC$toggleAnimEndListener$1

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ FinderSpeedControlUIC f125645e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.f125644d);
                this.f125645e = this;
                this.__eventId = 2063121603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ActivityToggleAnimEndEvent event = (ActivityToggleAnimEndEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (this.f125644d.hashCode() != event.f51313g.f212876a) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderSpeedControlUIC", "ActivityToggleAnimEndEvent: notify resize speed tips", null);
                jn2.j jVar = this.f125645e.f125640w;
                c75.s0 s0Var = jVar.f281438f;
                if (s0Var == null || !jVar.f281437e) {
                    return false;
                }
                jn2.j.f281431i = null;
                jn2.j.f281432j = null;
                jVar.a(true, s0Var, true);
                return false;
            }
        };
        this.f125636s = 1.0f;
        oh5.g gVarA = oh5.h.a(new t50(this));
        this.f125639v = gVarA;
        Activity context = getContext();
        View view = (View) ((oh5.n) gVarA).getValue();
        kotlin.jvm.internal.o.f(view, "<get-speedPlayLayout>(...)");
        this.f125640w = new jn2.j(context, view);
        this.f125641x = new jn2.a();
        this.f125643z = 1.0f;
    }

    public static void M3(FinderSpeedControlUIC finderSpeedControlUIC, boolean z16, boolean z17, float f16, int i16, Object obj) throws JSONException {
        int width;
        boolean z18 = (i16 & 1) != 0 ? true : z16;
        boolean z19 = (i16 & 2) != 0 ? true : z17;
        float f17 = (i16 & 4) != 0 ? 0.0f : f16;
        List<View> list = finderSpeedControlUIC.f125624d;
        if (list == null) {
            return;
        }
        for (View view : list) {
            if (z19) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "hideSpeedControlArea", "(ZZF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "hideSpeedControlArea", "(ZZF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (z18) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "hideSpeedControlArea", "(ZZF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "hideSpeedControlArea", "(ZZF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.animate().alpha(1.0f).setDuration(300L).setListener(new l50(view)).start();
            }
        }
        View viewFindViewById = finderSpeedControlUIC.K3().findViewById(R.id.kx2);
        if (viewFindViewById != null) {
            if (z18) {
                int height = finderSpeedControlUIC.f125632o == -90 ? -viewFindViewById.getHeight() : viewFindViewById.getHeight();
                if (finderSpeedControlUIC.getContext().getResources().getConfiguration().orientation == 2) {
                    width = viewFindViewById.getWidth();
                    height = 0;
                } else {
                    width = 0;
                }
                viewFindViewById.animate().translationY(height).translationX(width).setDuration(300L).setListener(new m50(finderSpeedControlUIC, viewFindViewById)).start();
            } else {
                View decorView = finderSpeedControlUIC.getActivity().getWindow().getDecorView();
                ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
                if (viewGroup != null) {
                    viewGroup.removeView(finderSpeedControlUIC.K3());
                }
            }
        }
        finderSpeedControlUIC.f125624d = null;
        finderSpeedControlUIC.f125632o = 0;
        fk2.p5 p5Var = fk2.p5.f230556a;
        AppCompatActivity context = finderSpeedControlUIC.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("speedplay_click_result", f17 == 3.0f ? 6 : (f17 > 1.25f ? 1 : (f17 == 1.25f ? 0 : -1)) == 0 ? 5 : (int) (2 * f17));
        Long l16 = finderSpeedControlUIC.f125634q;
        if (l16 != null) {
            jSONObject.put("feedid", ah0.v.t(l16.longValue()));
        }
        fk2.p5.e(p5Var, al2VarJ3, "speedplayresult", 1, jSONObject, false, 16, null);
        finderSpeedControlUIC.f125634q = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:282:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x01f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void P3(com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC r19, c75.s0 r20, java.util.List r21, com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy r22, int r23, boolean r24, di5.a r25, int r26, java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 1288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC.P3(com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC, c75.s0, java.util.List, com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, int, boolean, di5.a, int, java.lang.Object):void");
    }

    public final void B3(c75.s0 s0Var, MotionEvent motionEvent, FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayout, di5.l lVar) {
        View viewN;
        if (!((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.j0().p()).booleanValue()) {
            RecyclerView recyclerViewL = s0Var.l();
            RecyclerView.LayoutManager layoutManager = recyclerViewL != null ? recyclerViewL.getLayoutManager() : null;
            FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
            if (finderLinearLayoutManager != null) {
                finderLinearLayoutManager.C = false;
                return;
            }
            return;
        }
        this.A = false;
        com.tencent.mm.sdk.platformtools.m2.j("FinderSpeedControlUIC", "showLockSpeedArea", null);
        View viewN2 = s0Var.n(R.id.tmu);
        if (viewN2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "showLockSpeedArea", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "showLockSpeedArea", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        C3(s0Var, this.f125643z, false);
        Rect rect = new Rect();
        c75.s0 s0VarJ3 = J3();
        if (s0VarJ3 != null && (viewN = s0VarJ3.n(R.id.tmu)) != null) {
            viewN.getGlobalVisibleRect(rect);
        }
        if (rect.height() == 0) {
            rect.set(0, getContext().getResources().getDisplayMetrics().heightPixels - ((int) getContext().getResources().getDimension(R.dimen.by)), getContext().getResources().getDisplayMetrics().widthPixels, getContext().getResources().getDisplayMetrics().heightPixels);
        }
        float f16 = this.f125643z;
        jn2.a aVar = this.f125641x;
        aVar.f281413c = f16;
        aVar.f281411a = motionEvent != null ? motionEvent.getX(0) : 0.0f;
        aVar.f281412b = motionEvent != null ? motionEvent.getY(0) : 0.0f;
        aVar.f281414d = rect;
        aVar.f281416f = false;
        aVar.f281415e = false;
        com.tencent.mm.sdk.platformtools.m2.j("FinderSpeedGestureDetector", "onTriggerSpeedPlay " + aVar.f281411a + ' ' + aVar.f281412b + " rect:" + aVar.f281414d, null);
        if (!(this.f125643z == 1.0f)) {
            aVar.f281417g = new d50(lVar);
        }
        aVar.f281418h = new e50(this, s0Var);
        aVar.f281419i = new f50(this, s0Var);
        aVar.f281420j = new g50(this, s0Var);
        if (finderFeedBubbleTipsLayout != null) {
            finderFeedBubbleTipsLayout.setOnSpeedChangeDetector(new h50(this, finderFeedBubbleTipsLayout));
        }
    }

    public final void C3(c75.s0 s0Var, float f16, boolean z16) {
        View viewN;
        View viewN2;
        com.tencent.mm.sdk.platformtools.m2.j("FinderSpeedControlUIC", "changeLockAreaState " + z16, null);
        View viewN3 = s0Var.n(R.id.tmu);
        if (viewN3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "changeLockAreaState", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;FZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "changeLockAreaState", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;FZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.getLayoutParams().height = (int) (s0Var.n(R.id.gbz).getHeight() + getContext().getResources().getDimension(R.dimen.d1));
            viewN3.requestLayout();
        }
        WeImageView weImageView = (WeImageView) s0Var.n(R.id.t30);
        if (weImageView != null) {
            weImageView.setVisibility(0);
        }
        TextView textView = (TextView) s0Var.n(R.id.t32);
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (z16) {
            View viewN4 = s0Var.n(R.id.mhc);
            if (viewN4 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(viewN4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "changeLockAreaState", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;FZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewN4.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "changeLockAreaState", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;FZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            WeImageView weImageView2 = (WeImageView) s0Var.n(R.id.t30);
            if (weImageView2 != null) {
                weImageView2.setIconColor(getContext().getColor(R.color.an));
            }
            TextView textView2 = (TextView) s0Var.n(R.id.t32);
            if (textView2 != null) {
                textView2.setText(f16 == 1.0f ? getContext().getString(R.string.nsn) : getContext().getString(R.string.nso, Q3(f16)));
            }
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.s0().p()).booleanValue() && (viewN2 = s0Var.n(R.id.t9p)) != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "changeLockAreaState", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;FZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "changeLockAreaState", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;FZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView3 = (TextView) s0Var.n(R.id.t32);
            if (textView3 != null) {
                textView3.setTextColor(getContext().getColor(R.color.an));
            }
            View viewN5 = s0Var.n(R.id.tmu);
            if (viewN5 != null) {
                viewN5.setBackground(getContext().getDrawable(R.color.Brand_100));
            }
            j42.a1.v(s0Var.itemView);
            return;
        }
        View viewN6 = s0Var.n(R.id.mhc);
        if (viewN6 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList4);
            ie0.a.d(viewN6, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "changeLockAreaState", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;FZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewN6.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "changeLockAreaState", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;FZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        WeImageView weImageView3 = (WeImageView) s0Var.n(R.id.t30);
        if (weImageView3 != null) {
            weImageView3.setIconColor(getContext().getColor(R.color.adi));
        }
        TextView textView4 = (TextView) s0Var.n(R.id.t32);
        if (textView4 != null) {
            textView4.setText(f16 == 1.0f ? getContext().getString(R.string.nsi) : getContext().getString(R.string.nsj, Q3(f16)));
        }
        bv4.m mVarC2 = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.s0().p()).booleanValue() && (viewN = s0Var.n(R.id.t9p)) != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN, arrayList5.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "changeLockAreaState", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;FZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "changeLockAreaState", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;FZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView5 = (TextView) s0Var.n(R.id.t32);
        if (textView5 != null) {
            textView5.setTextColor(getContext().getColor(R.color.adi));
        }
        View viewN7 = s0Var.n(R.id.tmu);
        if (viewN7 == null) {
            return;
        }
        viewN7.setBackground(getContext().getDrawable(R.color.rk));
    }

    public final void D3(FinderThumbPlayerProxy targetVideoView) {
        float fFloatValue;
        kotlin.jvm.internal.o.g(targetVideoView, "targetVideoView");
        float playSpeedRatio = targetVideoView.getPlaySpeedRatio();
        oh5.g gVar = this.f125626f;
        int iIndexOf = ((ArrayList) ((oh5.n) gVar).getValue()).indexOf(Float.valueOf(playSpeedRatio));
        if (iIndexOf == -1) {
            fFloatValue = 1.0f;
        } else {
            int i16 = iIndexOf + 1;
            if (i16 >= ((ArrayList) ((oh5.n) gVar).getValue()).size()) {
                i16 = 0;
            }
            Object obj = ((ArrayList) ((oh5.n) gVar).getValue()).get(i16);
            kotlin.jvm.internal.o.d(obj);
            fFloatValue = ((Number) obj).floatValue();
        }
        targetVideoView.setPlaySpeed(fFloatValue);
        int iC = B.c(fFloatValue);
        WeImageView weImageView = (WeImageView) getActivity().findViewById(R.id.iqj);
        if (weImageView != null) {
            weImageView.setImageResource(iC);
        }
        WeImageView weImageView2 = (WeImageView) getActivity().findViewById(R.id.kx3);
        if (weImageView2 != null) {
            weImageView2.setImageResource(iC);
        }
        tw4.u7.makeText(getActivity(), getContext().getString(R.string.gix, Float.valueOf(fFloatValue)), 0).show();
    }

    public final void E3(c75.s0 holder) throws JSONException {
        String string;
        String string2;
        String string3;
        String string4;
        RecyclerView recyclerViewL;
        ViewParent parent;
        c75.s0 s0VarJ3;
        FinderVideoLayout finderVideoLayout;
        gn2.m videoScaleCleanHelper;
        FinderMediaLayout finderMediaLayout;
        FinderImageBanner imageBanner;
        FinderViewPager finderViewPager;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (this.f125635r == null) {
            return;
        }
        if ((getContext() instanceof FinderHomeUI) && (finderViewPager = (FinderViewPager) getContext().findViewById(R.id.p16)) != null) {
            finderViewPager.setEnableViewPagerScroll(((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.e0().p()).intValue() == 1);
        }
        String str = "";
        if (!this.A && this.f125638u != null) {
            sf2.j5 j5Var = (sf2.j5) holder.f20435i;
            if ((j5Var != null && j5Var.h() == 2) && (finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6)) != null && (imageBanner = finderMediaLayout.getImageBanner()) != null) {
                imageBanner.setLoopSpeed(this.f125636s);
            }
            FinderVideoLayout finderVideoLayout2 = (FinderVideoLayout) holder.n(R.id.e_k);
            xm2.o9 videoView = finderVideoLayout2 != null ? finderVideoLayout2.getVideoView() : null;
            FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
            if (finderThumbPlayerProxy != null) {
                finderThumbPlayerProxy.setPlaySpeed(this.f125636s);
            }
            j42.a1.v(holder.itemView);
            boolean zBooleanValue = ((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.j0().p()).booleanValue();
            jn2.j jVar = this.f125640w;
            if (zBooleanValue) {
                if (this.f125636s == 1.0f) {
                    jVar.e(false, holder, "");
                } else {
                    String string5 = getContext().getString(R.string.ntk, Q3(this.f125636s));
                    kotlin.jvm.internal.o.f(string5, "getString(...)");
                    jVar.getClass();
                    View view = jVar.f281434b;
                    View viewFindViewById = view.findViewById(R.id.g3a);
                    View viewFindViewById2 = view.findViewById(R.id.g3b);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "resetSpeedAnimate", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "resetSpeedAnimate", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "resetSpeedAnimate", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper", "resetSpeedAnimate", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    jVar.c().setText(string5);
                }
            } else {
                jVar.e(false, holder, "");
            }
        }
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        if (((Boolean) a20Var.s0().p()).booleanValue()) {
            View viewN = holder.n(R.id.t9p);
            if (viewN != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "finishSpeedPlay", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "finishSpeedPlay", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN2 = holder.n(R.id.h6o);
            if (viewN2 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewN2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "finishSpeedPlay", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "finishSpeedPlay", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        sf2.j5 j5Var2 = (sf2.j5) holder.f20435i;
        long itemId = j5Var2 != null ? j5Var2.getItemId() : 0L;
        FinderVideoLayout finderVideoLayout3 = (FinderVideoLayout) holder.n(R.id.e_k);
        if (!(finderVideoLayout3 != null && finderVideoLayout3.G())) {
            View viewF3 = F3();
            if (viewF3 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewF3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "finishSpeedPlay", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewF3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewF3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "finishSpeedPlay", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (((Boolean) a20Var.j0().p()).booleanValue() && (s0VarJ3 = J3()) != null && (finderVideoLayout = (FinderVideoLayout) s0VarJ3.n(R.id.e_k)) != null && (videoScaleCleanHelper = finderVideoLayout.getVideoScaleCleanHelper()) != null) {
                videoScaleCleanHelper.i();
            }
        }
        this.f125635r = null;
        this.f125636s = 1.0f;
        this.f125642y = false;
        FinderMediaLayout finderMediaLayout2 = (FinderMediaLayout) holder.n(R.id.fs6);
        ViewParent parent2 = (finderMediaLayout2 == null || (parent = finderMediaLayout2.getParent()) == null) ? null : parent.getParent();
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayout = parent2 instanceof FinderFeedBubbleTipsLayout ? (FinderFeedBubbleTipsLayout) parent2 : null;
        if (((Boolean) a20Var.j0().p()).booleanValue()) {
            L3(holder);
            jn2.a aVar = this.f125641x;
            aVar.f281411a = 0.0f;
            aVar.f281413c = 1.0f;
            aVar.f281415e = false;
            aVar.f281416f = false;
            if (finderFeedBubbleTipsLayout != null) {
                finderFeedBubbleTipsLayout.setOnSpeedChangeDetector(null);
            }
        } else {
            c75.s0 s0Var = this.f125635r;
            RecyclerView.LayoutManager layoutManager = (s0Var == null || (recyclerViewL = s0Var.l()) == null) ? null : recyclerViewL.getLayoutManager();
            FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
            if (finderLinearLayoutManager != null) {
                finderLinearLayoutManager.C = true;
            }
        }
        if (itemId == 0 || this.f125638u == null) {
            return;
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        MotionEvent motionEvent = this.f125638u;
        Number numberValueOf = motionEvent != null ? Float.valueOf(motionEvent.getX()) : 0;
        MotionEvent motionEvent2 = this.f125638u;
        Number numberValueOf2 = motionEvent2 != null ? Float.valueOf(motionEvent2.getY()) : 0;
        float f16 = 100;
        int iFloatValue = (int) ((numberValueOf.floatValue() / getContext().getResources().getDisplayMetrics().widthPixels) * f16);
        int iFloatValue2 = (int) ((numberValueOf2.floatValue() / getContext().getResources().getDisplayMetrics().heightPixels) * f16);
        fk2.p5 p5Var = fk2.p5.f230556a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedid", ah0.v.t(itemId));
        jSONObject.put("push_time", System.currentTimeMillis() - this.f125637t);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(iFloatValue);
        sb6.append('_');
        sb6.append(iFloatValue2);
        jSONObject.put("push_area", sb6.toString());
        fk2.p5.e(p5Var, al2VarJ3, "video_card", 4, jSONObject, false, 16, null);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        HashMap map = new HashMap();
        if (al2VarJ3 == null || (string = al2VarJ3.getString(2)) == null) {
            string = "";
        }
        map.put("finder_tab_context_id", string);
        if (al2VarJ3 == null || (string2 = al2VarJ3.getString(1)) == null) {
            string2 = "";
        }
        map.put("finder_context_id", string2);
        map.put("comment_scene", Integer.valueOf(al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
        map.put("feed_id", ah0.v.t(itemId));
        map.put("session_buffer", ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(itemId, al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
        map.put("long_press_duration", Long.valueOf(System.currentTimeMillis() - this.f125637t));
        map.put("accelerate_type", Float.valueOf(this.f125643z));
        ((kq1.a) vVar).Qb("long_press_accelerate_play", null, map, 1, false);
        lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
        HashMap map2 = new HashMap();
        if (al2VarJ3 == null || (string3 = al2VarJ3.getString(2)) == null) {
            string3 = "";
        }
        map2.put("finder_tab_context_id", string3);
        if (al2VarJ3 != null && (string4 = al2VarJ3.getString(1)) != null) {
            str = string4;
        }
        map2.put("finder_context_id", str);
        map2.put("comment_scene", Integer.valueOf(al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
        map2.put("accelerate_type", Float.valueOf(this.f125643z));
        map2.put("feed_id", ah0.v.t(itemId));
        map2.put("accelerate_duration", Long.valueOf(System.currentTimeMillis() - this.f125637t));
        map2.put("accelerate_leave_type", Integer.valueOf(this.A ? 1 : 2));
        ((kq1.a) vVar2).Qb("long_press_temporary_accelerate_play", null, map2, 1, false);
    }

    public final View F3() {
        View viewM3;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        fl flVar = (fl) d05.z.f207384a.a(activity).e(fl.class);
        return (flVar == null || (viewM3 = flVar.M3()) == null) ? getActivity().findViewById(R.id.ggn) : viewM3;
    }

    public final int G3() {
        return ((Number) ((oh5.n) this.f125631n).getValue()).intValue();
    }

    public final int I3() {
        return ((Number) ((oh5.n) this.f125630m).getValue()).intValue();
    }

    public final c75.s0 J3() {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        RecyclerView recyclerView;
        if (getActivity() instanceof FinderHomeUI) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            View view = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).getActiveFragment().getView();
            refreshLoadMoreLayout = view != null ? (RefreshLoadMoreLayout) view.findViewById(R.id.m6e) : null;
        } else {
            refreshLoadMoreLayout = (RefreshLoadMoreLayout) findViewById(R.id.m6e);
        }
        if (refreshLoadMoreLayout == null || (recyclerView = refreshLoadMoreLayout.getRecyclerView()) == null) {
            return null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
        if (finderLinearLayoutManager == null) {
            return null;
        }
        androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(finderLinearLayoutManager.w());
        c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
        boolean z16 = false;
        if (s0Var != null && s0Var.getItemViewType() == 4) {
            z16 = true;
        }
        if (z16) {
            return s0Var;
        }
        return null;
    }

    public final View K3() {
        return (View) ((oh5.n) this.f125625e).getValue();
    }

    public final void L3(c75.s0 s0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderSpeedControlUIC", "hideLockSpeedArea", null);
        View viewN = s0Var.n(R.id.tmu);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "hideLockSpeedArea", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "hideLockSpeedArea", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        WeImageView weImageView = (WeImageView) s0Var.n(R.id.t30);
        if (weImageView != null) {
            weImageView.setVisibility(8);
        }
        TextView textView = (TextView) s0Var.n(R.id.t32);
        if (textView != null) {
            textView.setVisibility(8);
        }
        View viewN2 = s0Var.n(R.id.tmu);
        if (viewN2 == null) {
            return;
        }
        viewN2.setBackground(getContext().getDrawable(R.color.rk));
    }

    public final void N3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.j0().p()).booleanValue()) {
            this.f125640w.e(false, holder, "");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O3(c75.s0 r5) {
        /*
            r4 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.o.g(r5, r0)
            com.tencent.mm.plugin.finder.storage.a20 r0 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            o32.g r0 = r0.j0()
            java.lang.Object r0 = r0.p()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L18
            return
        L18:
            java.lang.Object r0 = r5.f20435i
            sf2.j5 r0 = (sf2.j5) r0
            if (r0 == 0) goto L85
            int r0 = r0.h()
            r1 = 2
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 != r1) goto L3f
            r0 = 2131307058(0x7f092a32, float:1.8232333E38)
            android.view.View r0 = r5.n(r0)
            com.tencent.mm.plugin.finder.view.FinderMediaLayout r0 = (com.tencent.mm.plugin.finder.view.FinderMediaLayout) r0
            if (r0 == 0) goto L3d
            com.tencent.mm.plugin.finder.view.image.FinderImageBanner r0 = r0.getImageBanner()
            if (r0 == 0) goto L3d
            float r0 = r0.getCurLoopSpeed()
            goto L5e
        L3d:
            r0 = r2
            goto L5e
        L3f:
            r0 = 2131304498(0x7f092032, float:1.822714E38)
            android.view.View r0 = r5.n(r0)
            com.tencent.mm.plugin.finder.video.FinderVideoLayout r0 = (com.tencent.mm.plugin.finder.video.FinderVideoLayout) r0
            r1 = 0
            if (r0 == 0) goto L50
            xm2.o9 r0 = r0.getVideoView()
            goto L51
        L50:
            r0 = r1
        L51:
            boolean r3 = r0 instanceof com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy
            if (r3 == 0) goto L58
            r1 = r0
            com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy r1 = (com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy) r1
        L58:
            if (r1 == 0) goto L3d
            float r0 = r1.getPlaySpeedRatio()
        L5e:
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r2 = 1
            if (r1 != 0) goto L65
            r1 = r2
            goto L66
        L65:
            r1 = 0
        L66:
            if (r1 != 0) goto L85
            android.app.Activity r1 = r4.getContext()
            java.lang.String r0 = r4.Q3(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r3 = 2131768264(0x7f1033c8, float:1.916777E38)
            java.lang.String r0 = r1.getString(r3, r0)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            jn2.j r1 = r4.f125640w
            r1.e(r2, r5, r0)
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC.O3(c75.s0):void");
    }

    public final String Q3(float f16) {
        return f16 % ((float) 1) == 0.0f ? String.valueOf((int) f16) : String.valueOf(f16);
    }

    public final void R3(c75.s0 holder, MotionEvent motionEvent, int i16) {
        ViewParent parent;
        FinderImageBanner imageBanner;
        String string;
        View viewN;
        c75.s0 s0VarJ3;
        FinderVideoLayout finderVideoLayout;
        gn2.m videoScaleCleanHelper;
        ViewParent parent2;
        FinderViewPager finderViewPager;
        kotlin.jvm.internal.o.g(holder, "holder");
        sf2.j5 j5Var = (sf2.j5) holder.f20435i;
        if (j5Var != null) {
            int iH = j5Var.h();
            FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
            if (finderFullSeekBarLayout != null && finderFullSeekBarLayout.isSeekMode && !finderFullSeekBarLayout.isPendingExitMode) {
                FinderFullSeekBarLayout.M(finderFullSeekBarLayout, "LongPress", false, 2, null);
            }
            this.f125635r = holder;
            this.f125637t = System.currentTimeMillis();
            this.f125638u = motionEvent;
            if ((getContext() instanceof FinderHomeUI) && (finderViewPager = (FinderViewPager) getContext().findViewById(R.id.p16)) != null) {
                finderViewPager.setEnableViewPagerScroll(false);
            }
            if (iH != 2) {
                if (iH == 4) {
                    FinderVideoLayout finderVideoLayout2 = (FinderVideoLayout) holder.n(R.id.e_k);
                    xm2.o9 videoView = finderVideoLayout2 != null ? finderVideoLayout2.getVideoView() : null;
                    FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
                    if (finderThumbPlayerProxy == null) {
                        return;
                    }
                    this.f125636s = finderThumbPlayerProxy.getPlaySpeedRatio();
                    if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.j0().p()).booleanValue()) {
                        if (!(this.f125636s == 1.0f)) {
                            f = 1.0f;
                        }
                    } else {
                        float f16 = this.f125636s;
                        if (f16 == 2.0f) {
                            f = 3.0f;
                        } else {
                            if (f16 == 3.0f) {
                                f = 4.0f;
                            }
                        }
                    }
                    this.f125643z = f;
                    finderThumbPlayerProxy.setPlaySpeed(f);
                    FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
                    Object parent3 = (finderMediaLayout == null || (parent2 = finderMediaLayout.getParent()) == null) ? null : parent2.getParent();
                    B3(holder, motionEvent, parent3 instanceof FinderFeedBubbleTipsLayout ? (FinderFeedBubbleTipsLayout) parent3 : null, new w50(this, finderThumbPlayerProxy));
                }
            } else if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.j0().p()).booleanValue()) {
                View viewN2 = holder.n(R.id.mhc);
                if (viewN2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "triggerSpeedPlay", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/MotionEvent;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "triggerSpeedPlay", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/MotionEvent;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                FinderMediaLayout finderMediaLayout2 = (FinderMediaLayout) holder.n(R.id.fs6);
                if (finderMediaLayout2 != null && (imageBanner = finderMediaLayout2.getImageBanner()) != null) {
                    float curLoopSpeed = imageBanner.getCurLoopSpeed();
                    this.f125636s = curLoopSpeed;
                    f = (curLoopSpeed > 1.0f ? 1 : (curLoopSpeed == 1.0f ? 0 : -1)) == 0 ? 2.0f : 1.0f;
                    this.f125643z = f;
                    imageBanner.setLoopSpeed(f);
                    imageBanner.k();
                }
                FinderMediaLayout finderMediaLayout3 = (FinderMediaLayout) holder.n(R.id.fs6);
                Object parent4 = (finderMediaLayout3 == null || (parent = finderMediaLayout3.getParent()) == null) ? null : parent.getParent();
                B3(holder, motionEvent, parent4 instanceof FinderFeedBubbleTipsLayout ? (FinderFeedBubbleTipsLayout) parent4 : null, new v50(this, holder));
            }
            View viewF3 = F3();
            if (viewF3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewF3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "triggerSpeedPlay", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/MotionEvent;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewF3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewF3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "triggerSpeedPlay", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/MotionEvent;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
            if (((Boolean) a20Var.j0().p()).booleanValue()) {
                string = (this.f125643z > 1.0f ? 1 : (this.f125643z == 1.0f ? 0 : -1)) == 0 ? getContext().getString(R.string.nsk) : getContext().getString(R.string.ntk, Q3(this.f125643z));
            } else {
                string = "";
            }
            kotlin.jvm.internal.o.d(string);
            this.f125640w.e(true, holder, string);
            j42.a1.v(holder.itemView);
            if (((Boolean) a20Var.j0().p()).booleanValue() && (s0VarJ3 = J3()) != null && (finderVideoLayout = (FinderVideoLayout) s0VarJ3.n(R.id.e_k)) != null && (videoScaleCleanHelper = finderVideoLayout.getVideoScaleCleanHelper()) != null) {
                videoScaleCleanHelper.a(false, true);
            }
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            if (((Boolean) a20Var.s0().p()).booleanValue() && (viewN = holder.n(R.id.h6o)) != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "triggerSpeedPlay", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/MotionEvent;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC", "triggerSpeedPlay", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/MotionEvent;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            this.f125642y = true;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() throws JSONException {
        FinderVideoLayout finderVideoLayout;
        gn2.m videoScaleCleanHelper;
        FinderVideoLayout finderVideoLayout2;
        if (this.f125624d != null) {
            M3(this, false, false, 0.0f, 7, null);
            return true;
        }
        c75.s0 s0VarJ3 = J3();
        if (!((s0VarJ3 == null || (finderVideoLayout2 = (FinderVideoLayout) s0VarJ3.n(R.id.e_k)) == null || !finderVideoLayout2.G()) ? false : true)) {
            return super.onBackPressed();
        }
        c75.s0 s0VarJ32 = J3();
        if (s0VarJ32 != null && (finderVideoLayout = (FinderVideoLayout) s0VarJ32.n(R.id.e_k)) != null && (videoScaleCleanHelper = finderVideoLayout.getVideoScaleCleanHelper()) != null) {
            videoScaleCleanHelper.i();
            videoScaleCleanHelper.h(64, true);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        dead();
    }
}
