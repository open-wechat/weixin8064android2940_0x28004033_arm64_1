package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedMegaVideoAnimPlayEvent;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class FinderHorizontalVideoDrawerUIC extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public bo2.q f125550d;

    /* renamed from: e, reason: collision with root package name */
    public View f125551e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f125552f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f125553g;

    /* renamed from: h, reason: collision with root package name */
    public final FinderHorizontalVideoDrawerUIC$videoFinishListener$1 f125554h;

    /* renamed from: i, reason: collision with root package name */
    public c75.s0 f125555i;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f125556m;

    /* renamed from: n, reason: collision with root package name */
    public final Rect f125557n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f125558o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f125559p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f125560q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f125561r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderHorizontalVideoDrawerUIC$videoFinishListener$1] */
    public FinderHorizontalVideoDrawerUIC(final AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125552f = true;
        this.f125554h = new IListener<FeedMegaVideoAnimPlayEvent>(this) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderHorizontalVideoDrawerUIC$videoFinishListener$1

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ FinderHorizontalVideoDrawerUIC f125563e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.f125562d);
                this.f125563e = this;
                this.__eventId = -1291074182;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
                FeedMegaVideoAnimPlayEvent event = (FeedMegaVideoAnimPlayEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (event.f51596g.f212920d) {
                    AppCompatActivity activity2 = this.f125562d;
                    kotlin.jvm.internal.o.g(activity2, "activity");
                    d05.z zVar = d05.z.f207384a;
                    f4 f4Var = (f4) zVar.a(activity2).e(f4.class);
                    if (f4Var != null && f4Var.f126304x) {
                        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoDrawerUIC", "videoFinishListener: some drawer has been open", null);
                    } else if (activity2.getResources().getConfiguration().orientation != 1) {
                        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoDrawerUIC", "videoFinishListener: activity is not portrait", null);
                    } else {
                        StringBuilder sb6 = new StringBuilder("videoFinishListener: isPeek=");
                        FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC = this.f125563e;
                        sb6.append(finderHorizontalVideoDrawerUIC.f125552f);
                        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoDrawerUIC", sb6.toString(), null);
                        if (finderHorizontalVideoDrawerUIC.f125552f) {
                            finderHorizontalVideoDrawerUIC.f125552f = false;
                            FinderDraggableLayout.m(finderHorizontalVideoDrawerUIC.D3(), false, 1, null);
                            ((pn) zVar.a(activity2).a(pn.class)).f127428e = 1;
                        }
                    }
                }
                return true;
            }
        };
        this.f125556m = new Rect();
        this.f125557n = new Rect();
        this.f125558o = oh5.h.a(new om(this));
        this.f125559p = oh5.h.a(new qm(this));
        this.f125560q = oh5.h.a(new tm(this));
        this.f125561r = oh5.h.a(new pm(this));
    }

    public static final void B3(FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC, c75.s0 s0Var) {
        View viewN = s0Var.n(R.id.c79);
        if (viewN != null) {
            View viewFindViewById = finderHorizontalVideoDrawerUIC.E3().findViewById(R.id.c79);
            int visibility = viewN.getVisibility();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(visibility));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "applyShrinkOpLayout$refreshComment", "(Lcom/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "applyShrinkOpLayout$refreshComment", "(Lcom/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setEnabled(viewN.isEnabled());
            viewFindViewById.setOnClickListener(new fm(viewN, s0Var, finderHorizontalVideoDrawerUIC));
        }
        WeImageView weImageView = (WeImageView) s0Var.n(R.id.h6b);
        if (weImageView != null) {
            WeImageView weImageView2 = (WeImageView) finderHorizontalVideoDrawerUIC.E3().findViewById(R.id.h6b);
            weImageView2.setIconColor(weImageView.getIconColor());
            weImageView2.setAlpha(weImageView.getAlpha());
            weImageView2.setImageDrawable(weImageView.getDrawable());
            weImageView2.setVisibility(weImageView.getVisibility());
        }
        TextView textView = (TextView) s0Var.n(R.id.c6s);
        if (textView != null) {
            TextView textView2 = (TextView) finderHorizontalVideoDrawerUIC.E3().findViewById(R.id.c6s);
            textView2.setTextSize(0, textView.getTextSize());
            textView2.getPaint().setStyle(textView.getPaint().getStyle());
            textView2.getPaint().setStrokeWidth(textView.getPaint().getStrokeWidth());
            textView2.getPaint().setFakeBoldText(textView.getPaint().isFakeBoldText());
            textView2.setAlpha(textView.getAlpha());
            textView2.setTextColor(textView.getTextColors());
            textView2.setText(textView.getText());
            textView2.setVisibility(textView.getVisibility());
        }
    }

    public static final void C3(FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC, c75.s0 s0Var) {
        View viewN = s0Var.n(R.id.msw);
        if (viewN != null) {
            View viewFindViewById = finderHorizontalVideoDrawerUIC.E3().findViewById(R.id.msw);
            int visibility = viewN.getVisibility();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(visibility));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "applyShrinkOpLayout$refreshShare", "(Lcom/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "applyShrinkOpLayout$refreshShare", "(Lcom/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setEnabled(viewN.isEnabled());
            viewFindViewById.setOnClickListener(new hm(viewN, s0Var, finderHorizontalVideoDrawerUIC));
        }
        WeImageView weImageView = (WeImageView) s0Var.n(R.id.h6p);
        if (weImageView != null) {
            WeImageView weImageView2 = (WeImageView) finderHorizontalVideoDrawerUIC.E3().findViewById(R.id.h6p);
            weImageView2.setIconColor(weImageView.getIconColor());
            weImageView2.setAlpha(weImageView.getAlpha());
            weImageView2.setImageDrawable(weImageView.getDrawable());
            weImageView2.setVisibility(weImageView.getVisibility());
        }
        TextView textView = (TextView) s0Var.n(R.id.msm);
        if (textView != null) {
            TextView textView2 = (TextView) finderHorizontalVideoDrawerUIC.E3().findViewById(R.id.msm);
            textView2.setTextSize(0, textView.getTextSize());
            textView2.getPaint().setStyle(textView.getPaint().getStyle());
            textView2.getPaint().setStrokeWidth(textView.getPaint().getStrokeWidth());
            textView2.getPaint().setFakeBoldText(textView.getPaint().isFakeBoldText());
            textView2.setAlpha(textView.getAlpha());
            textView2.setTextColor(textView.getTextColors());
            textView2.setText(textView.getText());
            textView2.setVisibility(textView.getVisibility());
        }
    }

    public final bo2.q D3() {
        bo2.q qVar = this.f125550d;
        if (qVar != null) {
            return qVar;
        }
        kotlin.jvm.internal.o.o("recommendDrawer");
        throw null;
    }

    public final View E3() {
        return (View) ((oh5.n) this.f125561r).getValue();
    }

    public final FrameLayout F3() {
        return (FrameLayout) ((oh5.n) this.f125560q).getValue();
    }

    public final boolean G3(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        boolean z16 = true;
        boolean z17 = this.f125552f && motionEvent != null && motionEvent2 != null && D3().onScroll(motionEvent, motionEvent2, f16, f17);
        if (!this.f125553g && !z17) {
            z16 = false;
        }
        this.f125553g = z16;
        return z17;
    }

    public final void I3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.a_x);
        if (viewN != null) {
            View viewFindViewById = E3().findViewById(R.id.a_x);
            int visibility = viewN.getVisibility();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(visibility));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "refreshLike", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "refreshLike", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setEnabled(viewN.isEnabled());
            viewFindViewById.setOnClickListener(new mm(viewN));
        }
        WeImageView weImageView = (WeImageView) holder.n(R.id.h6i);
        if (weImageView != null) {
            WeImageView weImageView2 = (WeImageView) E3().findViewById(R.id.h6i);
            weImageView2.setAlpha(weImageView.getAlpha());
            weImageView2.setImageDrawable(weImageView.getDrawable());
            weImageView2.setIconColor(weImageView.getIconColor());
            weImageView2.setVisibility(weImageView.getVisibility());
        }
        TextView textView = (TextView) holder.n(R.id.i1g);
        if (textView != null) {
            TextView textView2 = (TextView) E3().findViewById(R.id.i1g);
            textView2.setTextSize(0, textView.getTextSize());
            textView2.getPaint().setStyle(textView.getPaint().getStyle());
            textView2.getPaint().setStrokeWidth(textView.getPaint().getStrokeWidth());
            textView2.getPaint().setFakeBoldText(textView.getPaint().isFakeBoldText());
            textView2.setAlpha(textView.getAlpha());
            textView2.setTextColor(textView.getTextColors());
            textView2.setText(textView.getText());
            textView2.setVisibility(textView.getVisibility());
        }
    }

    public final void J3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.f43303ng5);
        if (viewN != null) {
            View viewFindViewById = E3().findViewById(R.id.f43303ng5);
            int visibility = viewN.getVisibility();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(visibility));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "refreshStar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "refreshStar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setEnabled(viewN.isEnabled());
            viewFindViewById.setOnClickListener(new nm(viewN));
        }
        WeImageView weImageView = (WeImageView) holder.n(R.id.h6s);
        if (weImageView != null) {
            WeImageView weImageView2 = (WeImageView) E3().findViewById(R.id.h6s);
            weImageView2.setAlpha(weImageView.getAlpha());
            weImageView2.setImageDrawable(weImageView.getDrawable());
            weImageView2.setIconColor(weImageView.getIconColor());
            weImageView2.setVisibility(weImageView.getVisibility());
        }
        TextView textView = (TextView) holder.n(R.id.f43301ng3);
        if (textView != null) {
            TextView textView2 = (TextView) E3().findViewById(R.id.f43301ng3);
            textView2.setTextSize(0, textView.getTextSize());
            textView2.getPaint().setStyle(textView.getPaint().getStyle());
            textView2.getPaint().setStrokeWidth(textView.getPaint().getStrokeWidth());
            textView2.getPaint().setFakeBoldText(textView.getPaint().isFakeBoldText());
            textView2.setAlpha(textView.getAlpha());
            textView2.setTextColor(textView.getTextColors());
            textView2.setText(textView.getText());
            textView2.setVisibility(textView.getVisibility());
        }
    }

    public final void K3() {
        View view = (View) ((oh5.n) this.f125558o).getValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "resetAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoDrawerUIC", "resetAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        F3().setVisibility(8);
        this.f125555i = null;
    }
}
