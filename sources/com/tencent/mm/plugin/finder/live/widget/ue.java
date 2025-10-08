package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.pe0;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.oj1;

/* loaded from: classes3.dex */
public final class ue extends n0 implements View.OnClickListener {
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final TextView E;
    public final TextView F;
    public final TextView G;
    public final TextView H;
    public final TextView I;

    /* renamed from: J */
    public final TextView f113303J;
    public final TextView K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final TextView P;
    public final WeImageView Q;
    public final WeImageView R;
    public final ImageView S;
    public final WeImageView T;
    public final WeImageView U;
    public final WeImageView V;
    public int W;

    /* renamed from: z */
    public final View f113304z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dit, (ViewGroup) this, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f113304z = viewInflate;
        View viewFindViewById = getRoot().findViewById(R.id.qld);
        this.A = viewFindViewById;
        View viewFindViewById2 = getRoot().findViewById(R.id.qlf);
        this.B = viewFindViewById2;
        View viewFindViewById3 = getRoot().findViewById(R.id.drg);
        this.C = viewFindViewById3;
        View viewFindViewById4 = getRoot().findViewById(R.id.dre);
        this.D = viewFindViewById4;
        this.E = (TextView) getRoot().findViewById(R.id.dri);
        this.F = (TextView) getRoot().findViewById(R.id.ds6);
        TextView joinBtn = (TextView) getRoot().findViewById(R.id.hp5);
        this.G = joinBtn;
        TextView textView = (TextView) getRoot().findViewById(R.id.dqw);
        textView.setTextSize(1, 17.0f);
        this.H = textView;
        TextView textView2 = (TextView) getRoot().findViewById(R.id.qir);
        textView2.setTextSize(1, 32.0f);
        this.I = textView2;
        TextView textView3 = (TextView) getRoot().findViewById(R.id.qil);
        textView3.setTextSize(1, 17.0f);
        this.f113303J = textView3;
        TextView textView4 = (TextView) getRoot().findViewById(R.id.qis);
        textView4.setTextSize(1, 12.0f);
        this.K = textView4;
        TextView textView5 = (TextView) getRoot().findViewById(R.id.qq3);
        textView5.setTextSize(1, 17.0f);
        this.L = textView5;
        TextView textView6 = (TextView) getRoot().findViewById(R.id.qq7);
        textView6.setTextSize(1, 32.0f);
        this.M = textView6;
        TextView textView7 = (TextView) getRoot().findViewById(R.id.qpy);
        textView7.setTextSize(1, 17.0f);
        this.N = textView7;
        TextView textView8 = (TextView) getRoot().findViewById(R.id.qq8);
        textView8.setTextSize(1, 12.0f);
        this.P = textView8;
        this.Q = (WeImageView) getRoot().findViewById(R.id.qq6);
        this.R = (WeImageView) getRoot().findViewById(R.id.qiq);
        this.S = (ImageView) getRoot().findViewById(R.id.qq1);
        this.T = (WeImageView) getRoot().findViewById(R.id.qim);
        this.U = (WeImageView) getRoot().findViewById(R.id.qin);
        this.V = (WeImageView) getRoot().findViewById(R.id.qq2);
        viewFindViewById3.setOnClickListener(this);
        viewFindViewById4.setOnClickListener(this);
        joinBtn.setOnClickListener(this);
        viewFindViewById.setOnClickListener(this);
        viewFindViewById2.setOnClickListener(this);
        kotlin.jvm.internal.o.f(joinBtn, "joinBtn");
        setTextBold(joinBtn);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.n0
    public void c() {
        n82.b bVar;
        if (this.W == 1) {
            d();
            tb2.e buContext = getBuContext();
            if (buContext == null || (bVar = buContext.f363005i) == null) {
                return;
            }
            kotlinx.coroutines.l.d(bVar, null, null, new te(this, null), 3, null);
            return;
        }
        if (!getNeedPurcahse()) {
            kotlinx.coroutines.l.d(this.f112556i, null, null, new j0(this, null), 3, null);
            return;
        }
        d();
        di5.l joinClickListener = getJoinClickListener();
        if (joinClickListener != null) {
            joinClickListener.invoke(getFromScene());
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.n0
    public void e(tb2.e business, boolean z16, pe0 fromScene) throws JSONException {
        kotlin.jvm.internal.o.g(business, "business");
        kotlin.jvm.internal.o.g(fromScene, "fromScene");
        this.f112562r = business;
        this.f112563s = z16;
        this.f112564t = fromScene == pe0.f107837g;
        this.f112565u = fromScene;
        h(business, z16);
        fm fmVar = new fm(getContext());
        md2.k4.f304092a.Q2(getRoot());
        fmVar.k(getRoot());
        fmVar.B.setBackgroundResource(R.drawable.b8l);
        fmVar.q();
        this.f112557m = fmVar;
        f(0);
    }

    public final void f(int i16) throws JSONException {
        this.W = i16;
        TextView superFansNameTv = this.L;
        TextView fansClubPrivilegeTv = this.K;
        TextView fansClubDurationTv = this.f113303J;
        TextView fansClubPriceTv = this.I;
        TextView fansClubNameTv = this.H;
        WeImageView weImageView = this.V;
        WeImageView weImageView2 = this.U;
        WeImageView weImageView3 = this.T;
        ImageView imageView = this.S;
        WeImageView weImageView4 = this.R;
        WeImageView weImageView5 = this.Q;
        View view = this.A;
        View view2 = this.B;
        if (i16 == 0) {
            view.setSelected(true);
            view2.setSelected(false);
            weImageView5.setIconColor(getContext().getColor(R.color.BW_100_Alpha_0_5));
            weImageView4.setIconColor(getContext().getColor(R.color.BW_100_Alpha_0_8));
            imageView.setImageResource(R.raw.finder_super_fans_icon_unselected);
            weImageView3.setIconColor(Color.parseColor("#FFC300"));
            weImageView2.setIconColor(Color.parseColor("#0D7A7A7A"));
            weImageView.setIconColor(Color.parseColor("#0D000000"));
            kotlin.jvm.internal.o.f(fansClubNameTv, "fansClubNameTv");
            i(fansClubNameTv, true);
            kotlin.jvm.internal.o.f(fansClubPriceTv, "fansClubPriceTv");
            i(fansClubPriceTv, true);
            kotlin.jvm.internal.o.f(fansClubDurationTv, "fansClubDurationTv");
            i(fansClubDurationTv, true);
            kotlin.jvm.internal.o.f(fansClubPrivilegeTv, "fansClubPrivilegeTv");
            i(fansClubPrivilegeTv, true);
            kotlin.jvm.internal.o.f(superFansNameTv, "superFansNameTv");
            j(superFansNameTv, false);
            TextView superFansPriceTv = this.M;
            kotlin.jvm.internal.o.f(superFansPriceTv, "superFansPriceTv");
            j(superFansPriceTv, false);
            TextView superFansDurationTv = this.N;
            kotlin.jvm.internal.o.f(superFansDurationTv, "superFansDurationTv");
            j(superFansDurationTv, false);
            TextView superFansPrivilegeTv = this.P;
            kotlin.jvm.internal.o.f(superFansPrivilegeTv, "superFansPrivilegeTv");
            j(superFansPrivilegeTv, false);
        } else {
            view2.setSelected(true);
            view.setSelected(false);
            weImageView5.setIconColor(Color.parseColor("#E4D18E"));
            weImageView4.setIconColor(getContext().getColor(R.color.BW_100_Alpha_0_5));
            imageView.setImageResource(R.raw.finder_super_fans_icon_selected);
            weImageView3.setIconColor(getContext().getColor(R.color.BW_100_Alpha_0_5));
            weImageView2.setIconColor(Color.parseColor("#0D000000"));
            weImageView.setIconColor(Color.parseColor("#0D8E7036"));
            kotlin.jvm.internal.o.f(fansClubNameTv, "fansClubNameTv");
            i(fansClubNameTv, false);
            kotlin.jvm.internal.o.f(fansClubPriceTv, "fansClubPriceTv");
            i(fansClubPriceTv, false);
            kotlin.jvm.internal.o.f(fansClubDurationTv, "fansClubDurationTv");
            i(fansClubDurationTv, false);
            kotlin.jvm.internal.o.f(fansClubPrivilegeTv, "fansClubPrivilegeTv");
            i(fansClubPrivilegeTv, false);
            kotlin.jvm.internal.o.f(superFansNameTv, "superFansNameTv");
            j(superFansNameTv, true);
            TextView superFansPriceTv2 = this.M;
            kotlin.jvm.internal.o.f(superFansPriceTv2, "superFansPriceTv");
            j(superFansPriceTv2, true);
            TextView superFansDurationTv2 = this.N;
            kotlin.jvm.internal.o.f(superFansDurationTv2, "superFansDurationTv");
            j(superFansDurationTv2, true);
            TextView superFansPrivilegeTv2 = this.P;
            kotlin.jvm.internal.o.f(superFansPrivilegeTv2, "superFansPrivilegeTv");
            j(superFansPrivilegeTv2, true);
        }
        g();
    }

    public final void g() throws JSONException {
        boolean follow = getFollow();
        TextView textView = this.G;
        if (!follow) {
            textView.setText(getContext().getString(R.string.del));
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Jc((yc2.p0) mVarC, yc2.y3.f434707g, null, getFromScene(), 2, null);
            return;
        }
        if (this.W != 0) {
            textView.setText(getContext().getString(R.string.lvf));
            return;
        }
        if (getNeedPurcahse()) {
            textView.setText(getContext().getString(R.string.dem));
        } else {
            textView.setText(getContext().getString(R.string.lu4));
        }
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).yc(yc2.y3.f434709i, Boolean.valueOf(getNeedPurcahse()), getFromScene());
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.n0
    public View getRoot() {
        return this.f113304z;
    }

    public final int getSelectedMode() {
        return this.W;
    }

    public void h(tb2.e business, boolean z16) throws JSONException {
        String string;
        kotlin.jvm.internal.o.g(business, "business");
        b32.s1 s1VarB = b32.h.f11556a.b(((zd2.v0) business.a(zd2.v0.class)).f444185n);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = getRoot().getContext();
        Context context2 = getRoot().getContext();
        Object[] objArr = new Object[2];
        String str = "";
        objArr[0] = s1VarB != null ? s1VarB.G0() : "";
        oj1 oj1Var = ((zd2.f2) business.a(zd2.f2.class)).f443767g;
        if (oj1Var != null && (string = oj1Var.getString(0)) != null) {
            str = string;
        }
        objArr[1] = str;
        String string2 = context2.getString(R.string.ddy, objArr);
        TextView textView = this.E;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string2, textSize));
        Context context3 = getRoot().getContext();
        Object[] objArr2 = new Object[1];
        oj1 oj1Var2 = ((zd2.f2) business.a(zd2.f2.class)).f443767g;
        objArr2[0] = Integer.valueOf(oj1Var2 != null ? oj1Var2.getInteger(2) : 0);
        this.F.setText(context3.getString(R.string.de4, objArr2));
        setFollow(md2.k4.f304092a.u1(business));
        g();
        TextView textView2 = this.f113303J;
        TextView textView3 = this.I;
        if (z16) {
            textView3.setText("1");
            textView2.setVisibility(0);
        } else {
            textView3.setText(getContext().getString(R.string.lui));
            textView2.setVisibility(8);
        }
    }

    public final void i(TextView textView, boolean z16) {
        if (z16) {
            ld2.t2.e(ld2.t2.f297801a, textView, new LinkedList(ph5.c0.i("#FFFFFF", "#DCDCDC")), ld2.n2.f297721d, null, 4, null);
        } else {
            textView.getPaint().setShader(null);
        }
    }

    public final void j(TextView textView, boolean z16) {
        if (z16) {
            ld2.t2.e(ld2.t2.f297801a, textView, new LinkedList(ph5.c0.i("#FFF1C1", "#E4D18E")), ld2.n2.f297721d, null, 4, null);
        } else {
            textView.getPaint().setShader(null);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubOptionWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.drg) {
            d();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.dre) {
            di5.a helpClickListener = getHelpClickListener();
            if (helpClickListener != null) {
                helpClickListener.invoke();
            }
        } else {
            boolean z16 = false;
            if (numValueOf != null && numValueOf.intValue() == R.id.hp5) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - q52.i.f333220a < 500) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
                    z16 = true;
                }
                q52.i.f333220a = jCurrentTimeMillis;
                if (z16) {
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubOptionWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                } else if (getFollow()) {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).yc(yc2.y3.f434710m, Boolean.valueOf(getNeedPurcahse()), getFromScene());
                    c();
                } else {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).yc(yc2.y3.f434708h, Boolean.valueOf(getNeedPurcahse()), getFromScene());
                    b();
                }
            } else if (numValueOf != null && numValueOf.intValue() == R.id.qld) {
                f(0);
            } else if (numValueOf != null && numValueOf.intValue() == R.id.qlf) {
                f(1);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubOptionWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void setSelectedMode(int i16) {
        this.W = i16;
    }
}
