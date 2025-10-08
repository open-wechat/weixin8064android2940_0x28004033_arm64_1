package se2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.lottery.card.FinderLiveLotteryCardGiftWidget;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.LinkedList;
import qb2.dd;
import qe2.b3;
import qe2.l3;
import qe2.z2;
import wq4.as1;
import wq4.mm1;
import wq4.tr1;
import yc2.c4;
import yc2.e4;

/* loaded from: classes3.dex */
public final class i0 extends z {
    public final aj0.c A;
    public volatile int B;
    public ViewGroup C;
    public l1 D;
    public ViewGroup E;
    public u1 F;
    public ViewGroup G;
    public v0 H;
    public final di5.l I;

    /* renamed from: J */
    public final di5.l f355034J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.A = statusMonitor;
        this.B = -1;
        this.I = new e0(this);
        this.f355034J = new g0(this);
    }

    @Override // aj0.a
    public void A0(int i16, int i17, Intent intent) {
        q01.b bVar;
        byte[] byteArrayExtra;
        v0 v0Var = this.H;
        if (v0Var != null && i16 == 1001 && i17 == -1) {
            if (intent == null || (byteArrayExtra = intent.getByteArrayExtra("launch_from_select_addr")) == null) {
                bVar = null;
            } else {
                bVar = new q01.b();
                bVar.parseFrom(byteArrayExtra);
            }
            if (bVar == null) {
                m2.e("VisitorLotteryCardDoneWidget", "request addr but result is empty!", null);
                return;
            }
            Context context = v0Var.f355133b.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
            r1Var.g(context.getResources().getString(R.string.dpc));
            r1Var.n(context.getResources().getString(R.string.dpb));
            r1Var.j(context.getResources().getString(R.string.dpa));
            r1Var.i(new b3(r1Var));
            r1Var.l(new r0(v0Var, bVar));
            r1Var.o();
            v0Var.f355157z = r1Var.f198589c;
        }
    }

    @Override // se2.z, com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (!((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            super.K0(i16);
        } else {
            this.f3734d.setVisibility(8);
            m2.s("FinderLiveLotteryVisitorCardPlugin", "setVisible return for isTeenMode", null);
        }
    }

    @Override // se2.z, com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        v0 v0Var = this.H;
        if (v0Var != null) {
            com.tencent.mm.plugin.finder.view.u0 u0Var = v0Var.f355156y;
            if (u0Var != null) {
                u0Var.o();
            }
            com.tencent.mm.ui.widget.dialog.g0 g0Var = v0Var.f355157z;
            if (g0Var != null) {
                g0Var.dismiss();
            }
        }
    }

    @Override // se2.z
    public void s1() {
        super.s1();
        this.B = -1;
    }

    @Override // se2.z
    public void u1() {
        super.u1();
        ViewGroup viewGroup = this.f3734d;
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.m8k);
        this.C = viewGroup2;
        View view = this.f355181u;
        View view2 = this.f355182v;
        if (viewGroup2 != null && view != null && view2 != null) {
            l1 l1Var = new l1(this, viewGroup2, view, view2);
            this.D = l1Var;
            ViewGroup viewGroup3 = l1Var.f355048b;
            l1Var.f355057k = (TextView) viewGroup3.findViewById(R.id.cu2);
            l1Var.f355058l = (TextView) viewGroup3.findViewById(R.id.cwn);
            TextView textView = l1Var.f355057k;
            oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
            l1Var.f355059m = (TextView) viewGroup3.findViewById(R.id.cw1);
            l1Var.f355060n = (TextView) viewGroup3.findViewById(R.id.cwa);
            l1Var.f355061o = viewGroup3.findViewById(R.id.nf3);
            l1Var.f355063q = (TextView) viewGroup3.findViewById(R.id.gx_);
            l1Var.f355062p = (TextView) viewGroup3.findViewById(R.id.a6b);
            l1Var.f355064r = (TextView) viewGroup3.findViewById(R.id.obc);
            l1Var.f355065s = viewGroup3.findViewById(R.id.q89);
            l1Var.f355066t = (ImageView) viewGroup3.findViewById(R.id.l74);
            l1Var.f355067u = viewGroup3.findViewById(R.id.l6s);
            l1Var.f355068v = (FinderLiveLotteryCardGiftWidget) viewGroup3.findViewById(R.id.q6w);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(l1Var.f355062p, "finder_live_participate_lucky");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(l1Var.f355062p, 40, 25561);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(l1Var.f355062p, new w0(l1Var));
            TextView textView2 = l1Var.f355062p;
            if (textView2 != null) {
                textView2.setOnClickListener(new x0(l1Var));
            }
            View view3 = l1Var.f355050d;
            TextView textView3 = (TextView) view3.findViewById(R.id.au7);
            l3 l3Var = l3.f336213a;
            kotlin.jvm.internal.o.d(textView3);
            l3Var.f(textView3);
            TextView textView4 = (TextView) viewGroup3.findViewById(R.id.au7);
            view3.setTag(R.id.e6f, textView4 != null ? textView4.getText() : null);
        }
        ViewGroup viewGroup4 = (ViewGroup) viewGroup.findViewById(R.id.pmt);
        this.E = viewGroup4;
        View view4 = this.f355181u;
        View view5 = this.f355182v;
        if (viewGroup4 != null && view4 != null && view5 != null) {
            u1 u1Var = new u1(this, viewGroup4, view4, view5);
            this.F = u1Var;
            ViewGroup viewGroup5 = u1Var.f355119b;
            WeImageView weImageView = (WeImageView) viewGroup5.findViewById(R.id.ir0);
            u1Var.f355123f = weImageView;
            if (weImageView != null) {
                weImageView.setVisibility(0);
            }
            WeImageView weImageView2 = u1Var.f355123f;
            if (weImageView2 != null) {
                weImageView2.post(new n1(u1Var));
            }
            WeImageView weImageView3 = u1Var.f355123f;
            if (weImageView3 != null) {
                weImageView3.setOnClickListener(new o1(u1Var));
            }
            TextView textView5 = (TextView) viewGroup5.findViewById(R.id.pms);
            u1Var.f355124g = textView5;
            oj.o0(textView5 != null ? textView5.getPaint() : null, 0.8f);
            u1Var.f355125h = (TextView) viewGroup5.findViewById(R.id.oho);
            u1Var.f355126i = (RecyclerView) viewGroup5.findViewById(R.id.pmx);
            u1Var.f355129l = new c0(u1Var.f355118a.S0());
            RecyclerView recyclerView = u1Var.f355126i;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup5.getContext(), 1, false));
                recyclerView.setAdapter(u1Var.f355129l);
                recyclerView.f(new p1(u1Var));
            }
            u1Var.f355127j = viewGroup5.findViewById(R.id.pmu);
            u1Var.f355128k = (TextView) viewGroup5.findViewById(R.id.ili);
        }
        ViewGroup viewGroup6 = (ViewGroup) viewGroup.findViewById(R.id.ish);
        this.G = viewGroup6;
        View view6 = this.f355181u;
        View view7 = this.f355182v;
        if (viewGroup6 == null || view6 == null || view7 == null) {
            return;
        }
        v0 v0Var = new v0(this, viewGroup6, view6, view7);
        this.H = v0Var;
        ViewGroup viewGroup7 = v0Var.f355133b;
        TextView textView6 = (TextView) viewGroup7.findViewById(R.id.kcv);
        v0Var.f355136e = textView6;
        oj.o0(textView6 != null ? textView6.getPaint() : null, 0.8f);
        TextView textView7 = (TextView) viewGroup7.findViewById(R.id.pmy);
        v0Var.f355137f = textView7;
        oj.o0(textView7 != null ? textView7.getPaint() : null, 0.8f);
        v0Var.f355138g = (ImageView) viewGroup7.findViewById(R.id.pmp);
        v0Var.f355139h = (TextView) viewGroup7.findViewById(R.id.pmv);
        v0Var.f355140i = (TextView) viewGroup7.findViewById(R.id.l62);
        v0Var.f355141j = (ImageView) viewGroup7.findViewById(R.id.i0e);
        v0Var.f355142k = (ImageView) viewGroup7.findViewById(R.id.m48);
        v0Var.f355143l = (TextView) viewGroup7.findViewById(R.id.dkh);
        v0Var.f355155x = (TextView) viewGroup7.findViewById(R.id.bx3);
        v0Var.f355144m = (TextView) viewGroup7.findViewById(R.id.q71);
        v0Var.f355145n = (FinderLiveLotteryCardGiftWidget) viewGroup7.findViewById(R.id.q70);
        v0Var.f355146o = viewGroup7.findViewById(R.id.q40);
        v0Var.f355147p = viewGroup7.findViewById(R.id.q6_);
        v0Var.f355148q = (ImageView) viewGroup7.findViewById(R.id.q7a);
        v0Var.f355149r = (TextView) viewGroup7.findViewById(R.id.q7b);
        v0Var.f355153v = viewGroup7.findViewById(R.id.q7c);
        v0Var.f355154w = viewGroup7.findViewById(R.id.q3_);
        TextView textView8 = v0Var.f355155x;
        if (textView8 != null) {
            textView8.setOnClickListener(new m0(v0Var));
        }
        View viewFindViewById = viewGroup7.findViewById(R.id.ira);
        v0Var.f355150s = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.post(new n0(v0Var));
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(v0Var.f355150s, "finder_live_win_result_list");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(v0Var.f355150s, 8, 25561);
        View view8 = v0Var.f355150s;
        if (view8 != null) {
            view8.setOnClickListener(new o0(v0Var));
        }
        v0Var.f355151t = (TextView) viewGroup7.findViewById(R.id.ir_);
        v0Var.f355152u = viewGroup7.findViewById(R.id.iqz);
    }

    @Override // se2.z
    public void v1(boolean z16, xd2.x lotteryInfoWrapper) {
        kotlin.jvm.internal.o.g(lotteryInfoWrapper, "lotteryInfoWrapper");
        super.v1(z16, lotteryInfoWrapper);
        ah0.v.V(new h0(lotteryInfoWrapper, z16, this));
    }

    public final void x1(int i16) {
        m2.j("FinderLiveLotteryVisitorCardPlugin", "chooseContainer ui mode:" + i16, null);
        this.B = i16;
        if (i16 == 0) {
            ViewGroup viewGroup = this.C;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            ViewGroup viewGroup2 = this.E;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            ViewGroup viewGroup3 = this.G;
            if (viewGroup3 == null) {
                return;
            }
            viewGroup3.setVisibility(8);
            return;
        }
        if (i16 == 1) {
            ViewGroup viewGroup4 = this.C;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(8);
            }
            ViewGroup viewGroup5 = this.E;
            if (viewGroup5 != null) {
                viewGroup5.setVisibility(0);
            }
            ViewGroup viewGroup6 = this.G;
            if (viewGroup6 == null) {
                return;
            }
            viewGroup6.setVisibility(8);
            return;
        }
        if (i16 == 2) {
            ViewGroup viewGroup7 = this.C;
            if (viewGroup7 != null) {
                viewGroup7.setVisibility(8);
            }
            ViewGroup viewGroup8 = this.E;
            if (viewGroup8 != null) {
                viewGroup8.setVisibility(8);
            }
            ViewGroup viewGroup9 = this.G;
            if (viewGroup9 != null) {
                viewGroup9.setVisibility(0);
            }
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            c4 c4Var = c4.f433785m;
            e4[] e4VarArr = e4.f433846d;
            yc2.p0.Md(p0Var, c4Var, String.valueOf(2), null, 0, null, 28, null);
            return;
        }
        if (i16 != 3) {
            return;
        }
        ViewGroup viewGroup10 = this.C;
        if (viewGroup10 != null) {
            viewGroup10.setVisibility(8);
        }
        ViewGroup viewGroup11 = this.E;
        if (viewGroup11 != null) {
            viewGroup11.setVisibility(8);
        }
        ViewGroup viewGroup12 = this.G;
        if (viewGroup12 != null) {
            viewGroup12.setVisibility(0);
        }
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var2 = (yc2.p0) mVarC2;
        c4 c4Var2 = c4.f433785m;
        e4[] e4VarArr2 = e4.f433846d;
        yc2.p0.Md(p0Var2, c4Var2, String.valueOf(1), null, 0, null, 28, null);
    }

    public final void y1(boolean z16) {
        tr1 tr1Var;
        as1 as1Var;
        LinkedList list;
        tr1 tr1Var2;
        tr1 tr1Var3;
        u1 u1Var = this.F;
        if (u1Var != null) {
            i0 i0Var = u1Var.f355118a;
            z2 z2Var = (z2) i0Var.P0(z2.class);
            xd2.x xVar = z2Var.f336339m;
            int integer = (xVar == null || (tr1Var3 = xVar.f422778d) == null) ? 0 : tr1Var3.getInteger(10);
            xd2.x xVar2 = z2Var.f336339m;
            String str = "visitorLotteryDoneWinnerList realWinnerCnt:" + integer + ",participateCount:" + ((xVar2 == null || (tr1Var2 = xVar2.f422778d) == null) ? 0 : tr1Var2.getInteger(7));
            String str2 = u1Var.f355122e;
            m2.j(str2, str, null);
            c0 c0Var = u1Var.f355129l;
            if (c0Var != null) {
                m2.j("Finder.LiveLotteryWinnerListAdapter", "clear", null);
                c0Var.f355004e.clear();
                c0Var.notifyDataSetChanged();
            }
            TextView textView = u1Var.f355124g;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = u1Var.f355125h;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            RecyclerView recyclerView = u1Var.f355126i;
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            mm1 mm1Var = z2Var.f336341o;
            int size = (mm1Var == null || (as1Var = (as1) mm1Var.getCustom(4)) == null || (list = as1Var.getList(0)) == null) ? 0 : list.size();
            m2.j(str2, "parseWinnerList winnerListSize:" + size, null);
            if (size > 0) {
                u1Var.a(mm1Var);
            } else {
                xd2.x xVar3 = ((z2) i0Var.P0(z2.class)).f336339m;
                String string = (xVar3 == null || (tr1Var = xVar3.f422778d) == null) ? null : tr1Var.getString(0);
                m2.j(str2, "parseWinnerList record is empty!lotteryId:" + string, null);
                dd ddVarV0 = i0Var.V0();
                if (ddVarV0 != null) {
                    if (string == null) {
                        string = "";
                    }
                    mm1 mm1Var2 = ((z2) i0Var.P0(z2.class)).f336341o;
                    ((qb2.e4) ddVarV0).K(string, mm1Var2 != null ? mm1Var2.getByteString(2) : null, new s1(u1Var));
                }
            }
            if (z16) {
                WeImageView weImageView = u1Var.f355123f;
                if (weImageView != null) {
                    weImageView.setVisibility(0);
                }
            } else {
                WeImageView weImageView2 = u1Var.f355123f;
                if (weImageView2 != null) {
                    weImageView2.setVisibility(8);
                }
            }
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Md((yc2.p0) mVarC, c4.f433786n, "", null, 0, null, 28, null);
        }
    }
}
