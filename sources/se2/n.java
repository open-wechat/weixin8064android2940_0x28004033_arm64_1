package se2;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.lottery.card.FinderLiveLotteryCardGiftWidget;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import qb2.dd;
import qb2.e4;
import qe2.l3;
import qe2.z2;
import wq4.as1;
import wq4.mm1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class n extends z {
    public final aj0.c A;
    public final String B;
    public final int C;
    public final int D;
    public final int E;
    public View F;
    public TextView G;
    public TextView H;
    public TextView I;

    /* renamed from: J, reason: collision with root package name */
    public TextView f355073J;
    public TextView K;
    public View L;
    public View M;
    public TextView N;
    public TextView P;
    public TextView Q;
    public TextView R;
    public RecyclerView S;
    public View T;
    public TextView U;
    public FinderLiveLotteryCardGiftWidget V;
    public View W;
    public TextView X;
    public c0 Y;
    public boolean Z;

    /* renamed from: p0, reason: collision with root package name */
    public final di5.l f355074p0;

    /* renamed from: x0, reason: collision with root package name */
    public final di5.l f355075x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.A = statusMonitor;
        this.B = "FinderLiveLotteryAnchorCardPlugin";
        this.C = 1;
        this.D = 2;
        this.E = 10;
        this.f355074p0 = new d(this);
        this.f355075x0 = new f(this);
    }

    public static final void x1(n nVar, tr1 tr1Var) {
        tr1 tr1Var2;
        as1 as1Var;
        LinkedList list;
        tr1 tr1Var3;
        boolean zW4 = ((zd2.v0) nVar.P0(zd2.v0.class)).W4();
        String str = nVar.B;
        if (!zW4) {
            nVar.K0(8);
            m2.j(str, "anchorDoneAction liveStatus:" + ((zd2.v0) nVar.P0(zd2.v0.class)).X1, null);
            return;
        }
        mm1 mm1Var = ((z2) nVar.P0(z2.class)).f336341o;
        if (mm1Var != null && (tr1Var3 = (tr1) mm1Var.getCustom(1)) != null) {
            tr1Var = tr1Var3;
        }
        kotlin.jvm.internal.o.d(tr1Var);
        int integer = tr1Var.getInteger(7);
        ViewGroup viewGroup = nVar.f3734d;
        if (integer > 0) {
            nVar.z1(nVar.C);
            c0 c0Var = nVar.Y;
            if (c0Var != null) {
                m2.j("Finder.LiveLotteryWinnerListAdapter", "clear", null);
                c0Var.f355004e.clear();
                c0Var.notifyDataSetChanged();
            }
            mm1 mm1Var2 = ((z2) nVar.P0(z2.class)).f336341o;
            int size = (mm1Var2 == null || (as1Var = (as1) mm1Var2.getCustom(4)) == null || (list = as1Var.getList(0)) == null) ? 0 : list.size();
            m2.j(str, "parseWinnerList winnerListSize:" + size, null);
            if (size > 0) {
                nVar.B1(mm1Var2);
            } else {
                xd2.x xVar = ((z2) nVar.P0(z2.class)).f336339m;
                String string = (xVar == null || (tr1Var2 = xVar.f422778d) == null) ? null : tr1Var2.getString(0);
                m2.j(str, "parseWinnerList record is empty!lotteryId:" + string, null);
                dd ddVarV0 = nVar.V0();
                if (ddVarV0 != null) {
                    if (string == null) {
                        string = "";
                    }
                    mm1 mm1Var3 = ((z2) nVar.P0(z2.class)).f336341o;
                    ((e4) ddVarV0).K(string, mm1Var3 != null ? mm1Var3.getByteString(2) : null, new l(nVar));
                }
            }
            TextView textView = nVar.K;
            if (textView != null) {
                textView.setText(viewGroup.getContext().getResources().getString(R.string.dre));
            }
        } else {
            nVar.z1(nVar.D);
            nVar.A1(nVar.P, tr1Var);
            TextView textView2 = nVar.N;
            if (textView2 != null) {
                textView2.setText(viewGroup.getContext().getResources().getString(R.string.f47532dr2));
            }
            TextView textView3 = nVar.K;
            if (textView3 != null) {
                l3.f336213a.f(textView3);
            }
        }
        View view = nVar.f355181u;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "anchorDoneAction", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "anchorDoneAction", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        nVar.K0(0);
    }

    public static final void y1(n nVar, tr1 tr1Var) {
        nVar.z1(0);
        nVar.A1(nVar.G, tr1Var);
        TextView textView = nVar.H;
        ViewGroup viewGroup = nVar.f3734d;
        if (textView != null) {
            textView.setText(viewGroup.getContext().getResources().getString(R.string.dok));
        }
        if (tr1Var.getInteger(7) > 0) {
            TextView textView2 = nVar.I;
            if (textView2 != null) {
                String string = viewGroup.getContext().getResources().getString(R.string.dop);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(tr1Var.getInteger(7))}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
                textView2.setText(str);
            }
        } else {
            TextView textView3 = nVar.I;
            if (textView3 != null) {
                textView3.setText(viewGroup.getContext().getResources().getString(R.string.f47531dr1));
            }
        }
        TextView textView4 = nVar.f355073J;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        nVar.K0(0);
        View view = nVar.f355181u;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "anchorLotteryComputing", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "anchorLotteryComputing", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void A1(TextView textView, tr1 tr1Var) {
        ViewGroup viewGroup = this.f3734d;
        String string = viewGroup.getContext().getResources().getString(R.string.f47525dq2);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        Object[] objArr = new Object[1];
        String string2 = tr1Var.getString(4);
        if (string2 == null) {
            string2 = "";
        }
        objArr[0] = string2;
        String str = String.format(string, Arrays.copyOf(objArr, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        int integer = tr1Var.getInteger(6);
        if (textView == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append('\n');
        String string3 = viewGroup.getContext().getResources().getString(R.string.f47527dq4);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        String str2 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(integer)}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        sb6.append(str2);
        textView.setText(sb6.toString());
    }

    public final void B1(mm1 mm1Var) throws Resources.NotFoundException {
        oh5.f0 f0Var;
        as1 as1Var;
        tr1 tr1Var = mm1Var != null ? (tr1) mm1Var.getCustom(1) : null;
        String str = this.B;
        if (tr1Var != null) {
            TextView textView = this.Q;
            ViewGroup viewGroup = this.f3734d;
            if (textView != null) {
                String string = viewGroup.getContext().getResources().getString(R.string.dsc);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                String str2 = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(tr1Var.getInteger(10))}, 1));
                kotlin.jvm.internal.o.f(str2, "format(...)");
                textView.setText(str2);
            }
            TextView textView2 = this.R;
            if (textView2 != null) {
                String string2 = viewGroup.getContext().getResources().getString(R.string.f47535dr4);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                String str3 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(tr1Var.getInteger(7))}, 1));
                kotlin.jvm.internal.o.f(str3, "format(...)");
                textView2.setText(str3);
            }
        } else {
            m2.e(str, "updateWinnerList error lotteryInfo is empty!", null);
        }
        c0 c0Var = this.Y;
        if (c0Var != null) {
            c0Var.w((mm1Var == null || (as1Var = (as1) mm1Var.getCustom(4)) == null) ? null : as1Var.getList(0), tr1Var);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e(str, "updateWinnerList but winnderAdapter is null!", null);
        }
        c0 c0Var2 = this.Y;
        if (c0Var2 != null) {
            c0Var2.notifyDataSetChanged();
        }
    }

    @Override // se2.z
    public void u1() {
        super.u1();
        ViewGroup viewGroup = this.f3734d;
        View viewFindViewById = viewGroup.findViewById(R.id.m8k);
        this.F = viewFindViewById;
        this.G = viewFindViewById != null ? (TextView) viewFindViewById.findViewById(R.id.f40666cu2) : null;
        View view = this.F;
        this.H = view != null ? (TextView) view.findViewById(R.id.f40679cw1) : null;
        View view2 = this.F;
        TextView textView = view2 != null ? (TextView) view2.findViewById(R.id.cwa) : null;
        this.I = textView;
        oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
        View view3 = this.F;
        this.f355073J = view3 != null ? (TextView) view3.findViewById(R.id.f39725tn) : null;
        View view4 = this.F;
        this.V = view4 != null ? (FinderLiveLotteryCardGiftWidget) view4.findViewById(R.id.f41644q70) : null;
        View view5 = this.F;
        this.W = view5 != null ? view5.findViewById(R.id.q6w) : null;
        View view6 = this.F;
        this.X = view6 != null ? (TextView) view6.findViewById(R.id.q6j) : null;
        TextView textView2 = this.f355073J;
        oj.o0(textView2 != null ? textView2.getPaint() : null, 0.8f);
        TextView textView3 = this.f355073J;
        if (textView3 != null) {
            textView3.setOnClickListener(new h(this));
        }
        TextView textView4 = (TextView) viewGroup.findViewById(R.id.au7);
        this.K = textView4;
        if (textView4 != null) {
            l3.f336213a.f(textView4);
        }
        this.L = viewGroup.findViewById(R.id.pmt);
        View viewFindViewById2 = viewGroup.findViewById(R.id.kcz);
        this.M = viewFindViewById2;
        this.P = viewFindViewById2 != null ? (TextView) viewFindViewById2.findViewById(R.id.f42494kd0) : null;
        View view7 = this.M;
        TextView textView5 = view7 != null ? (TextView) view7.findViewById(R.id.kcy) : null;
        this.N = textView5;
        oj.o0(textView5 != null ? textView5.getPaint() : null, 0.8f);
        TextView textView6 = (TextView) viewGroup.findViewById(R.id.pms);
        this.Q = textView6;
        oj.o0(textView6 != null ? textView6.getPaint() : null, 0.8f);
        this.R = (TextView) viewGroup.findViewById(R.id.oho);
        View view8 = this.L;
        this.S = view8 != null ? (RecyclerView) view8.findViewById(R.id.pmx) : null;
        this.Y = new c0(S0());
        RecyclerView recyclerView = this.S;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext(), 1, false));
            recyclerView.setAdapter(this.Y);
            recyclerView.f(new g(this));
        }
        View view9 = this.L;
        this.T = view9 != null ? view9.findViewById(R.id.pmu) : null;
        View view10 = this.L;
        this.U = view10 != null ? (TextView) view10.findViewById(R.id.ili) : null;
    }

    @Override // se2.z
    public void v1(boolean z16, xd2.x lotteryInfoWrapper) {
        kotlin.jvm.internal.o.g(lotteryInfoWrapper, "lotteryInfoWrapper");
        super.v1(z16, lotteryInfoWrapper);
        ah0.v.V(new a(lotteryInfoWrapper, this, z16));
    }

    public final void z1(int i16) {
        m2.j(this.B, "chooseContainer ui mode:" + i16, null);
        if (i16 == this.C) {
            View view = this.F;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = this.M;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = this.L;
            if (view3 == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 == this.D) {
            View view4 = this.F;
            if (view4 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view5 = this.M;
            if (view5 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view6 = this.L;
            if (view6 == null) {
                return;
            }
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view7 = this.F;
        if (view7 != null) {
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view8 = this.M;
        if (view8 != null) {
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal8 = je0.c.f279565a;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view9 = this.L;
        if (view9 == null) {
            return;
        }
        ArrayList arrayList9 = new ArrayList();
        ThreadLocal threadLocal9 = je0.c.f279565a;
        arrayList9.add(8);
        Collections.reverse(arrayList9);
        ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
        ie0.a.f(view9, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin", "chooseContainer", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
