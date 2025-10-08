package j72;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import md2.j4;
import y62.wk;

/* loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final View f278165d;

    /* renamed from: e, reason: collision with root package name */
    public final wk f278166e;

    /* renamed from: f, reason: collision with root package name */
    public final String f278167f;

    /* renamed from: g, reason: collision with root package name */
    public View f278168g;

    /* renamed from: h, reason: collision with root package name */
    public View f278169h;

    /* renamed from: i, reason: collision with root package name */
    public View f278170i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f278171m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f278172n;

    /* renamed from: o, reason: collision with root package name */
    public WxRecyclerView f278173o;

    /* renamed from: p, reason: collision with root package name */
    public View f278174p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f278175q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f278176r;

    /* renamed from: s, reason: collision with root package name */
    public View f278177s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f278178t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f278179u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f278180v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f278181w;

    public f(View root, wk controller) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f278165d = root;
        this.f278166e = controller;
        this.f278167f = controller.f432076m;
        this.f278181w = oh5.h.a(b.f278110d);
    }

    public final ArrayList a() {
        return (ArrayList) ((oh5.n) this.f278181w).getValue();
    }

    public final void b() {
        View view = this.f278169h;
        TextView textView = null;
        if (view == null) {
            view = (ViewGroup) this.f278165d.findViewById(R.id.iso);
            if (view != null) {
                view.setOnClickListener(this);
            } else {
                view = null;
            }
        }
        this.f278169h = view;
        View viewFindViewById = this.f278170i;
        if (viewFindViewById == null) {
            if (view == null || (viewFindViewById = view.findViewById(R.id.p8z)) == null) {
                viewFindViewById = null;
            } else {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.f278170i = viewFindViewById;
        TextView textView2 = this.f278171m;
        if (textView2 == null) {
            View view2 = this.f278169h;
            if (view2 == null || (textView2 = (TextView) view2.findViewById(R.id.f43760p92)) == null) {
                textView2 = null;
            } else {
                h12.f fVar = h12.f.f257991a;
                Context context = textView2.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                h12.f.a(fVar, context, textView2, 17.0f, 0.0f, 8, null);
            }
        }
        this.f278171m = textView2;
        TextView textView3 = this.f278172n;
        if (textView3 == null) {
            View view3 = this.f278169h;
            textView3 = view3 != null ? (TextView) view3.findViewById(R.id.p_1) : null;
        }
        this.f278172n = textView3;
        WxRecyclerView wxRecyclerView = this.f278173o;
        if (wxRecyclerView == null) {
            View view4 = this.f278169h;
            if (view4 == null || (wxRecyclerView = (WxRecyclerView) view4.findViewById(R.id.f40391bu2)) == null) {
                wxRecyclerView = null;
            } else if (wxRecyclerView.getItemDecorationCount() <= 0) {
                wxRecyclerView.N(new c(this));
            }
        }
        this.f278173o = wxRecyclerView;
        View viewFindViewById2 = this.f278174p;
        if (viewFindViewById2 == null) {
            View view5 = this.f278169h;
            viewFindViewById2 = view5 != null ? view5.findViewById(R.id.p_5) : null;
        }
        this.f278174p = viewFindViewById2;
        TextView textView4 = this.f278175q;
        if (textView4 == null) {
            View view6 = this.f278169h;
            textView4 = view6 != null ? (TextView) view6.findViewById(R.id.p_4) : null;
        }
        this.f278175q = textView4;
        TextView textView5 = this.f278176r;
        if (textView5 == null) {
            View view7 = this.f278169h;
            textView5 = view7 != null ? (TextView) view7.findViewById(R.id.f39806vr) : null;
        }
        this.f278176r = textView5;
        View viewFindViewById3 = this.f278177s;
        if (viewFindViewById3 == null) {
            View view8 = this.f278169h;
            viewFindViewById3 = view8 != null ? view8.findViewById(R.id.buc) : null;
        }
        this.f278177s = viewFindViewById3;
        TextView textView6 = this.f278178t;
        if (textView6 == null) {
            View view9 = this.f278169h;
            textView6 = view9 != null ? (TextView) view9.findViewById(R.id.ouh) : null;
        }
        this.f278178t = textView6;
        TextView textView7 = this.f278180v;
        if (textView7 == null) {
            View view10 = this.f278169h;
            textView7 = view10 != null ? (TextView) view10.findViewById(R.id.f43758p90) : null;
        }
        this.f278180v = textView7;
        TextView textView8 = this.f278179u;
        if (textView8 == null) {
            View view11 = this.f278169h;
            if (view11 != null) {
                textView = (TextView) view11.findViewById(R.id.f43759p91);
            }
        } else {
            textView = textView8;
        }
        this.f278179u = textView;
    }

    public final void c(int i16) {
        boolean zE = j4.f304079a.E();
        String str = this.f278167f;
        if (zE) {
            StringBuilder sb6 = new StringBuilder("setVisible:");
            sb6.append(i16);
            sb6.append(",voteDescContainer visibility:");
            View view = this.f278169h;
            sb6.append(view != null ? Integer.valueOf(view.getVisibility()) : null);
            m2.o(str, sb6.toString(), new Object[0]);
        } else {
            StringBuilder sb7 = new StringBuilder("setVisible:");
            sb7.append(i16);
            sb7.append(",voteDescContainer visibility:");
            View view2 = this.f278169h;
            sb7.append(view2 != null ? Integer.valueOf(view2.getVisibility()) : null);
            m2.j(str, sb7.toString(), null);
        }
        if (this.f278169h == null) {
            b();
        }
        View view3 = this.f278169h;
        if (view3 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/LiveMileStoneLotteryResultVoteDescPage", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/LiveMileStoneLotteryResultVoteDescPage", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/LiveMileStoneLotteryResultVoteDescPage", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.p8z) {
            ld2.u.p(this.f278166e, null, null, new e(this, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/LiveMileStoneLotteryResultVoteDescPage", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
