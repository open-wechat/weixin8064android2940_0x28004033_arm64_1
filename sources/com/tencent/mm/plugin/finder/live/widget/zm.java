package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import wq4.a02;
import wq4.al2;
import wq4.e14;
import wq4.th1;

/* loaded from: classes3.dex */
public final class zm extends d0 implements View.OnClickListener {
    public FinderLiveVisitorActiveDetailWidget A1;
    public FinderLiveVisitorFinderDetailWidget B1;
    public View C1;
    public Button D1;
    public ProgressBar E1;
    public View F1;
    public WeImageView G1;
    public final com.tencent.mm.plugin.finder.live.plugin.i H;
    public TextView H1;
    public final String I;
    public ProgressBar I1;

    /* renamed from: J */
    public di5.a f113805J;
    public TextView J1;
    public di5.a K;
    public IListener K1;
    public di5.l L;
    public boolean L1;
    public di5.l M;
    public com.tencent.mm.ui.widget.dialog.i1 M1;
    public di5.l N;
    public View N1;
    public boolean O1;
    public th1 P;
    public boolean P1;
    public int Q;
    public String Q1;
    public al2 R;
    public boolean S;
    public boolean T;
    public long U;
    public String V;
    public View W;
    public TextView X;
    public ImageView Y;
    public TextView Z;

    /* renamed from: l1 */
    public TextView f113806l1;

    /* renamed from: p0 */
    public ViewGroup f113807p0;

    /* renamed from: p1 */
    public ImageView f113808p1;

    /* renamed from: q1 */
    public RelativeLayout f113809q1;

    /* renamed from: r1 */
    public TextView f113810r1;

    /* renamed from: s1 */
    public RecyclerView f113811s1;

    /* renamed from: t1 */
    public View f113812t1;

    /* renamed from: u1 */
    public TextView f113813u1;

    /* renamed from: v1 */
    public TextView f113814v1;

    /* renamed from: w1 */
    public ViewGroup f113815w1;

    /* renamed from: x0 */
    public WeImageView f113816x0;

    /* renamed from: x1 */
    public LinearLayout f113817x1;

    /* renamed from: y0 */
    public View f113818y0;

    /* renamed from: y1 */
    public TextView f113819y1;

    /* renamed from: z1 */
    public View f113820z1;

    /* JADX WARN: Illegal instructions before constructor call */
    public zm(Context context, com.tencent.mm.plugin.finder.live.plugin.i iVar, md2.n4 n4Var, int i16, kotlin.jvm.internal.i iVar2) {
        iVar = (i16 & 2) != 0 ? null : iVar;
        md2.n4 uiMode = (i16 & 4) != 0 ? md2.n4.f304134d : n4Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        super(context, false, uiMode, 0.0f, 8, null);
        this.H = iVar;
        this.I = "FinderLiveMemebrProfileWidget";
        this.V = "";
    }

    public static final void Q(zm zmVar, int i16, int i17, Integer num) {
        zmVar.getClass();
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        gVar.o(oa.b.SOURCE, i17);
        gVar.h("identity", num);
        tb2.e eVar = qb2.nc.E;
        gVar.o("display_type", ((eVar == null || !((zd2.v0) eVar.a(zd2.v0.class)).E3()) ? 0 : 1) ^ 1);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        if (md2.k4.f304092a.A1()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.Z1, string, null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.p0.Ma((yc2.p0) mVarC2, yc2.q3.C2, string, 0L, null, null, null, null, null, 252, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        RelativeLayout relativeLayout;
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.N1 = rootView;
        this.W = rootView.findViewById(R.id.f_7);
        this.X = (TextView) rootView.findViewById(R.id.jg2);
        this.Y = (ImageView) rootView.findViewById(R.id.a88);
        this.Z = (TextView) rootView.findViewById(R.id.f9z);
        this.f113807p0 = (ViewGroup) rootView.findViewById(R.id.f_0);
        this.f113816x0 = (WeImageView) rootView.findViewById(R.id.g4m);
        this.f113818y0 = rootView.findViewById(R.id.l8j);
        this.f113806l1 = (TextView) rootView.findViewById(R.id.ov2);
        this.f113808p1 = (ImageView) rootView.findViewById(R.id.f_8);
        this.f113809q1 = (RelativeLayout) rootView.findViewById(R.id.f_1);
        this.f113810r1 = (TextView) rootView.findViewById(R.id.f_5);
        this.f113815w1 = (ViewGroup) rootView.findViewById(R.id.oun);
        this.f113820z1 = rootView.findViewById(R.id.srl);
        this.A1 = (FinderLiveVisitorActiveDetailWidget) rootView.findViewById(R.id.r9k);
        this.B1 = (FinderLiveVisitorFinderDetailWidget) rootView.findViewById(R.id.u6e);
        this.f113811s1 = (RecyclerView) rootView.findViewById(R.id.l_e);
        this.C1 = rootView.findViewById(R.id.f9y);
        this.D1 = (Button) rootView.findViewById(R.id.f_9);
        this.f113812t1 = rootView.findViewById(R.id.rvx);
        this.f113814v1 = (TextView) rootView.findViewById(R.id.rvz);
        this.f113813u1 = (TextView) rootView.findViewById(R.id.s5j);
        this.E1 = (ProgressBar) rootView.findViewById(R.id.imc);
        this.F1 = rootView.findViewById(R.id.f_3);
        this.G1 = (WeImageView) rootView.findViewById(R.id.f_2);
        this.H1 = (TextView) rootView.findViewById(R.id.f_4);
        this.f113817x1 = (LinearLayout) rootView.findViewById(R.id.t2e);
        this.f113819y1 = (TextView) rootView.findViewById(R.id.t2c);
        View viewT = t();
        this.I1 = viewT != null ? (ProgressBar) viewT.findViewById(R.id.szz) : null;
        View viewT2 = t();
        this.J1 = viewT2 != null ? (TextView) viewT2.findViewById(R.id.t00) : null;
        View view = this.F1;
        if (view != null) {
            view.setOnClickListener(this);
        }
        LinearLayout linearLayout = this.f113817x1;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(this);
        }
        di5.l lVar = this.M;
        if (lVar != null) {
            lVar.invoke(rootView);
        }
        Context context = this.f111497e;
        kotlin.jvm.internal.o.g(context, "context");
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        float f16 = (17.0f * displayMetrics.density) / context.getResources().getDisplayMetrics().density;
        Button button = this.D1;
        if (button != null) {
            button.setTextSize(1, f16);
        }
        Button button2 = this.D1;
        com.tencent.mm.ui.oj.o0(button2 != null ? button2.getPaint() : null, 0.8f);
        TextView textView = this.H1;
        com.tencent.mm.ui.oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
        RelativeLayout relativeLayout2 = this.f113809q1;
        if (relativeLayout2 != null && (relativeLayout2.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            if (!(context.getResources().getConfiguration().orientation == 2) && (relativeLayout = this.f113809q1) != null) {
                int paddingLeft = relativeLayout != null ? relativeLayout.getPaddingLeft() : 0;
                RelativeLayout relativeLayout3 = this.f113809q1;
                int paddingTop = relativeLayout3 != null ? relativeLayout3.getPaddingTop() : 0;
                RelativeLayout relativeLayout4 = this.f113809q1;
                relativeLayout.setPadding(paddingLeft, paddingTop, relativeLayout4 != null ? relativeLayout4.getPaddingRight() : 0, com.tencent.mm.ui.nk.c(relativeLayout2.getContext()));
            }
        }
        com.tencent.mm.ui.nk.c(context);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.K1 = new IListener<FollowUserEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.widget.FinderLiveMemebrProfileWidget$initContentView$2
            {
                this.__eventId = 398763182;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderContact finderContact;
                FollowUserEvent event = (FollowUserEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                zm zmVar = this.f111158d;
                th1 th1Var = zmVar.P;
                String username = (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getUsername();
                if (!(username == null || username.length() == 0)) {
                    dl.yd ydVar = event.f51691g;
                    if (kotlin.jvm.internal.o.b(ydVar != null ? ydVar.f214635a : null, username)) {
                        ah0.v.V(new mm(event, zmVar));
                    }
                }
                return false;
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean D() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        super.F();
        this.L1 = false;
        this.O1 = false;
        di5.a aVar = this.K;
        if (aVar != null) {
            aVar.invoke();
        }
        T();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void H() {
        Object username;
        FinderContact finderContact;
        ProgressBar progressBar = this.I1;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        TextView textView = this.J1;
        if (textView != null) {
            textView.setVisibility(8);
        }
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.H;
        if (iVar != null) {
            List list = ((zd2.d4) iVar.P0(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    username = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String str = ((xd2.p) next).f422721c;
                    th1 th1Var = this.P;
                    if (th1Var != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null) {
                        username = finderContact.getUsername();
                    }
                    if (kotlin.jvm.internal.o.b(str, username)) {
                        username = next;
                        break;
                    }
                }
            }
            xd2.p pVar = (xd2.p) username;
            if (pVar != null) {
                Bundle bundle = new Bundle();
                bundle.putString("PARAM_FINDER_LIVE_MIC_ID", pVar.f422724f);
                this.H.f106920g.statusChange(aj0.b.f3843y3, bundle);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void I(d0 d0Var, boolean z16, int i16) throws Resources.NotFoundException {
        super.I(d0Var, z16, i16);
        this.L1 = true;
        di5.a aVar = this.f113805J;
        if (aVar != null) {
            aVar.invoke();
        }
        R();
    }

    public final void R() {
        com.tencent.mm.sdk.platformtools.m2.j(this.I, "activate", null);
        IListener iListener = this.K1;
        if (iListener != null) {
            iListener.alive();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.zm.S():void");
    }

    public final void T() {
        com.tencent.mm.sdk.platformtools.m2.j(this.I, "deActivate", null);
        IListener iListener = this.K1;
        if (iListener != null) {
            iListener.dead();
        }
    }

    public final void U(int i16) {
        qb2.dd ddVarV0;
        FinderContact finderContact;
        th1 th1Var = this.P;
        a02 a02VarH = null;
        String username = (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getUsername();
        if (username != null) {
            al2 al2VarJ3 = this.R;
            if (al2VarJ3 == null) {
                Context context = this.f111497e;
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3();
            }
            al2 al2Var = al2VarJ3;
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.pa paVar = (dz0.pa) mVarC;
            com.tencent.mm.plugin.finder.live.plugin.i iVar = this.H;
            if (iVar != null && (ddVarV0 = iVar.V0()) != null) {
                a02VarH = ((qb2.e4) ddVarV0).H(((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0));
            }
            dz0.pa.O8(paVar, al2Var, username, i16, 0L, false, null, a02VarH, null, null, null, null, 1960, null);
        }
    }

    public final String V(th1 th1Var) {
        FinderAuthInfo authInfo;
        StringBuilder sb6 = new StringBuilder("headUrl is empty:");
        FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
        String headUrl = finderContact != null ? finderContact.getHeadUrl() : null;
        sb6.append(headUrl == null || headUrl.length() == 0);
        sb6.append(", nickName:");
        FinderContact finderContact2 = (FinderContact) th1Var.getCustom(0);
        sb6.append(finderContact2 != null ? finderContact2.getNickname() : null);
        sb6.append(",authIconType:");
        FinderContact finderContact3 = (FinderContact) th1Var.getCustom(0);
        sb6.append((finderContact3 == null || (authInfo = finderContact3.getAuthInfo()) == null) ? null : Integer.valueOf(authInfo.getAuthIconType()));
        sb6.append(",roleType:");
        sb6.append(th1Var.getInteger(7));
        sb6.append(",disableComment:");
        sb6.append(th1Var.getInteger(2));
        sb6.append(", extInfo is empty:");
        FinderContact finderContact4 = (FinderContact) th1Var.getCustom(0);
        sb6.append((finderContact4 != null ? finderContact4.getExtInfo() : null) == null);
        sb6.append(",signature is empty:");
        FinderContact finderContact5 = (FinderContact) th1Var.getCustom(0);
        sb6.append((finderContact5 != null ? finderContact5.getSignature() : null) == null);
        sb6.append(",reward:");
        sb6.append(th1Var.getInteger(3));
        return sb6.toString();
    }

    public final int W(int i16) {
        int i17 = 1;
        if (i16 == 1) {
            return 2;
        }
        if (i16 != 2) {
            i17 = 3;
            if (i16 != 3) {
                return (i16 == 10 || i16 == 11) ? 2 : 0;
            }
        }
        return i17;
    }

    public final void X() {
        FinderContact finderContact;
        if (a0()) {
            yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
            yc2.e2[] e2VarArr = yc2.e2.f433844d;
            int i16 = this.Q;
            th1 th1Var = this.P;
            int integer = th1Var != null ? th1Var.getInteger(7) : 0;
            String str = this.Q1;
            h0Var.ld(2, i16, integer, str != null ? str : "");
        } else {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            yc2.h2[] h2VarArr = yc2.h2.f433931d;
            int i17 = this.Q;
            th1 th1Var2 = this.P;
            int integer2 = th1Var2 != null ? th1Var2.getInteger(7) : 0;
            String str2 = this.Q1;
            p0Var.xf(2, i17, integer2, str2 != null ? str2 : "");
        }
        if (a0()) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ad(yc2.i3.f433993o);
        }
        Z();
        di5.l lVar = this.L;
        if (lVar != null) {
            th1 th1Var3 = this.P;
            lVar.invoke((th1Var3 == null || (finderContact = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact.getUsername());
        }
    }

    public final void Y(th1 th1Var) throws Resources.NotFoundException {
        boolean zA0 = a0();
        String str = this.I;
        if (!zA0 && !b0()) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "handleFollowBtn: not anchor", null);
            View view = this.F1;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget", "handleFollowBtn", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveContact;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget", "handleFollowBtn", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveContact;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        Integer numValueOf = th1Var != null ? Integer.valueOf(th1Var.getInteger(7)) : null;
        if (numValueOf == null || numValueOf.intValue() != 3) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "handleFollowBtn: roleType not finder:" + numValueOf, null);
            View view2 = this.F1;
            if (view2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget", "handleFollowBtn", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveContact;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget", "handleFollowBtn", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveContact;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
        String username = finderContact != null ? finderContact.getUsername() : null;
        if (username == null || username.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "handleFollowBtn: finderUsername is null or empty", null);
            View view3 = this.F1;
            if (view3 == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget", "handleFollowBtn", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveContact;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget", "handleFollowBtn", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveContact;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view4 = this.F1;
        if (view4 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget", "handleFollowBtn", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveContact;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget", "handleFollowBtn", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveContact;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).lb(username)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "handleFollowBtn have follow user:" + username, null);
            WeImageView weImageView = this.G1;
            if (weImageView != null) {
                weImageView.setImageResource(R.raw.icons_filled_done);
            }
            WeImageView weImageView2 = this.G1;
            if (weImageView2 != null) {
                weImageView2.setVisibility(0);
            }
            TextView textView = this.H1;
            if (textView == null) {
                return;
            }
            textView.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e7d));
            return;
        }
        ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
        if (jm2.d0.f281076e.d(username)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "handleFollowBtn waiting user:" + username + " to allow", null);
            WeImageView weImageView3 = this.G1;
            if (weImageView3 != null) {
                weImageView3.setImageResource(R.raw.icons_filled_done);
            }
            WeImageView weImageView4 = this.G1;
            if (weImageView4 != null) {
                weImageView4.setVisibility(0);
            }
            TextView textView2 = this.H1;
            if (textView2 == null) {
                return;
            }
            textView2.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e7e));
            return;
        }
        WeImageView weImageView5 = this.G1;
        if (weImageView5 != null) {
            weImageView5.setImageResource(R.raw.icons_filled_add);
        }
        WeImageView weImageView6 = this.G1;
        if (weImageView6 != null) {
            weImageView6.setVisibility(0);
        }
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e7c);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        if (this.S) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e7x);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            WeImageView weImageView7 = this.G1;
            if (weImageView7 != null) {
                weImageView7.setVisibility(8);
            }
        }
        TextView textView3 = this.H1;
        if (textView3 == null) {
            return;
        }
        textView3.setText(string);
    }

    public final void Z() {
        d0.h(this, false, 1, null);
    }

    public final boolean a0() {
        if (this.Q != 5) {
            return md2.k4.f304092a.A1();
        }
        String str = this.Q1;
        return str != null && str.equals(np2.c.e(this.f111497e));
    }

    public final boolean b0() {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.H;
        if (iVar != null) {
            return ((zd2.v0) iVar.P0(zd2.v0.class)).Q;
        }
        return false;
    }

    public final boolean c0(th1 contact) {
        kotlin.jvm.internal.o.g(contact, "contact");
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.H;
        if (!kotlin.jvm.internal.o.b(iVar != null ? ((zd2.v0) iVar.P0(zd2.v0.class)).k5() : null, this.V)) {
            md2.k4 k4Var = md2.k4.f304092a;
            FinderContact finderContact = (FinderContact) contact.getCustom(0);
            if (!k4Var.k2(finderContact != null ? finderContact.getUsername() : null)) {
                return false;
            }
        }
        return true;
    }

    public final void d0(int i16, Integer num, int i17) {
        lf0.g gVar = new lf0.g();
        gVar.o(oa.b.SOURCE, i16);
        gVar.h("identity", num);
        qb2.nc ncVar = qb2.nc.f334681a;
        tb2.e eVar = qb2.nc.E;
        int i18 = 0;
        if (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).E3()) {
            i18 = 1;
        }
        gVar.o("display_type", i18 ^ 1);
        gVar.o("show_finder_profile", i17);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        if (md2.k4.f304092a.A1()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.Y1, string, null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.p0.Ma((yc2.p0) mVarC2, yc2.q3.B2, string, 0L, null, null, null, null, null, 252, null);
        }
    }

    public final void e0() {
        qb2.h4 h4Var;
        Object objInvoke;
        String username;
        String nickname;
        String headUrl;
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        if (!a0()) {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            yc2.h2[] h2VarArr = yc2.h2.f433931d;
            int i16 = this.Q;
            th1 th1Var = this.P;
            int integer = th1Var != null ? th1Var.getInteger(7) : 0;
            String str = this.Q1;
            if (str == null) {
                str = "";
            }
            p0Var.xf(3, i16, integer, str);
        }
        Z();
        nm nmVar = new nm(this);
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.H;
        if (iVar != null && (h4Var = ((zd2.d4) iVar.P0(zd2.d4.class)).Y) != null) {
            z52.h hVarE = qb2.w6.f335063a.e(h4Var.f334442i);
            if (h4Var.f() && h4Var.f334441h == 1 && hVarE != null) {
                e14 e14Var = new e14();
                e14Var.set(1, Boolean.TRUE);
                th1 th1Var2 = this.P;
                if (th1Var2 == null || (finderContact3 = (FinderContact) th1Var2.getCustom(0)) == null || (username = finderContact3.getUsername()) == null) {
                    username = "";
                }
                e14Var.set(6, username);
                th1 th1Var3 = this.P;
                if (th1Var3 == null || (finderContact2 = (FinderContact) th1Var3.getCustom(0)) == null || (nickname = finderContact2.getNickname()) == null) {
                    nickname = "";
                }
                e14Var.set(7, nickname);
                th1 th1Var4 = this.P;
                if (th1Var4 == null || (finderContact = (FinderContact) th1Var4.getCustom(0)) == null || (headUrl = finderContact.getHeadUrl()) == null) {
                    headUrl = "";
                }
                e14Var.set(8, headUrl);
                e14Var.set(0, h4Var.f334442i);
                Resources resources = this.f111497e.getResources();
                Object[] objArr = new Object[1];
                String str2 = hVarE.field_name;
                objArr[0] = str2 != null ? str2 : "";
                e14Var.set(5, resources.getString(R.string.lid, objArr));
                LiveMutableData liveMutableData = ((zd2.k2) iVar.P0(zd2.k2.class)).f443873p;
                if (liveMutableData != null) {
                    liveMutableData.postValue(e14Var);
                    objInvoke = oh5.f0.f319900a;
                } else {
                    objInvoke = null;
                }
            } else {
                objInvoke = nmVar.invoke();
            }
            if (objInvoke != null) {
                return;
            }
        }
        nmVar.invoke();
    }

    public final void f0() throws JSONException {
        oh5.f0 f0Var;
        if (a0()) {
            yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
            yc2.e2[] e2VarArr = yc2.e2.f433844d;
            int i16 = this.Q;
            th1 th1Var = this.P;
            int integer = th1Var != null ? th1Var.getInteger(7) : 0;
            String str = this.Q1;
            if (str == null) {
                str = "";
            }
            h0Var.ld(3, i16, integer, str);
        }
        int iIntValue = ((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.v().p()).intValue();
        Context context = this.f111497e;
        if (iIntValue <= 0) {
            tw4.u7.makeText(context, context.getResources().getString(R.string.cn9), 0).show();
        } else if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.I, "sendPrivacyMsg skip is teen mode", null);
            tw4.u7.makeText(context, context.getResources().getString(R.string.ega), 0).show();
        } else {
            th1 th1Var2 = this.P;
            if (th1Var2 != null) {
                if (a0()) {
                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ad(yc2.i3.f433988g);
                }
                String str2 = this.Q1;
                if (str2 != null) {
                    ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).Ba(this.f111497e, str2, th1Var2, 1, 2, new om(this));
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    Z();
                    bv4.m mVarC = bv4.n0.c(dz0.na.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) mVarC)).Ba(context, np2.c.e(context), th1Var2, 1, 2, null);
                }
            }
        }
        if (this.Q == 7) {
            if (a0()) {
                yc2.m2 m2Var = yc2.m2.G;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "report21054 op: 34 ", null);
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(m2Var, "", -1, -1);
            } else {
                yc2.a4 a4Var = yc2.a4.H;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "reportLink21084 action: 31", null);
                bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                yc2.p0.Xd((yc2.p0) mVarC2, a4Var, null, 0, 6, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:342:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0497  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g0(wq4.th1 r33, java.lang.String r34, int r35, wq4.al2 r36, boolean r37, java.lang.String r38) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.zm.g0(wq4.th1, java.lang.String, int, wq4.al2, boolean, java.lang.String):void");
    }

    public final void i0(Button button, boolean z16) {
        button.setVisibility(0);
        Object tag = button.getTag();
        boolean zB = kotlin.jvm.internal.o.b(tag, 1);
        Context context = this.f111497e;
        if (zB) {
            button.setText(context.getString(R.string.dn9));
            if (z16) {
                button.setBackground(context.getDrawable(R.drawable.a5p));
                button.setTextColor(context.getResources().getColor(R.color.BW_100_Alpha_0_9));
            }
            button.setOnClickListener(sm.f113142d);
            return;
        }
        if (kotlin.jvm.internal.o.b(tag, 2)) {
            button.setText(context.getString(R.string.cqv));
            if (z16) {
                button.setBackground(context.getDrawable(R.drawable.a0u));
                button.setTextColor(context.getResources().getColor(R.color.an));
            }
            button.setOnClickListener(new tm(this));
            return;
        }
        if (kotlin.jvm.internal.o.b(tag, 3)) {
            button.setText(context.getString(R.string.dn_));
            if (z16) {
                button.setBackground(context.getDrawable(R.drawable.a0u));
                button.setTextColor(context.getResources().getColor(R.color.an));
            }
            button.setOnClickListener(new um(this));
            return;
        }
        if (!kotlin.jvm.internal.o.b(tag, 4)) {
            if (kotlin.jvm.internal.o.b(tag, 0)) {
                button.setVisibility(8);
                return;
            } else {
                button.setVisibility(8);
                return;
            }
        }
        button.setText(context.getString(R.string.dni));
        if (z16) {
            button.setBackground(context.getDrawable(R.drawable.a0u));
            button.setTextColor(context.getResources().getColor(R.color.an));
        }
        button.setOnClickListener(new vm(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View j() {
        return LayoutInflater.from(this.f111497e).inflate(R.layout.e4o, (ViewGroup) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1017:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:1105:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:1132:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:1242:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:1288:0x090b  */
    /* JADX WARN: Removed duplicated region for block: B:1290:0x0911  */
    /* JADX WARN: Removed duplicated region for block: B:1294:0x091a  */
    /* JADX WARN: Removed duplicated region for block: B:1322:0x0961  */
    /* JADX WARN: Removed duplicated region for block: B:1374:0x09ec  */
    /* JADX WARN: Removed duplicated region for block: B:1375:0x09ee  */
    /* JADX WARN: Removed duplicated region for block: B:1381:0x09fd  */
    /* JADX WARN: Removed duplicated region for block: B:1389:0x0a30  */
    /* JADX WARN: Removed duplicated region for block: B:1390:0x0a39  */
    /* JADX WARN: Removed duplicated region for block: B:857:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:916:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:945:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:986:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:987:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:990:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:994:0x0452  */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j0(wq4.th1 r38, int r39) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.zm.j0(wq4.th1, int):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.aud;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        String str;
        aj0.c cVar;
        FinderContact finderContact;
        String username;
        FinderContact finderContact2;
        String username2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.H;
        if (numValueOf != null && numValueOf.intValue() == R.id.f_8) {
            if (!(iVar != null && ((zd2.v0) iVar.P0(zd2.v0.class)).E3())) {
                X();
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.oun) {
            if (!(iVar != null && ((zd2.v0) iVar.P0(zd2.v0.class)).E3())) {
                X();
            }
        } else {
            str = "";
            if (numValueOf != null && numValueOf.intValue() == R.id.f_3) {
                TextView textView = this.H1;
                CharSequence text = textView != null ? textView.getText() : null;
                if (kotlin.jvm.internal.o.b(text, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e7c)) || kotlin.jvm.internal.o.b(text, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e7x))) {
                    if (a0()) {
                        ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ad(yc2.i3.f433989h);
                        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
                        yc2.e2[] e2VarArr = yc2.e2.f433844d;
                        int i16 = this.Q;
                        th1 th1Var = this.P;
                        int integer = th1Var != null ? th1Var.getInteger(7) : 0;
                        String str2 = this.Q1;
                        h0Var.ld(4, i16, integer, str2 != null ? str2 : "");
                    }
                    U(1);
                } else if (kotlin.jvm.internal.o.b(text, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e7d))) {
                    if (this.M1 == null) {
                        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(this.f111497e, 1, true);
                        this.M1 = i1Var;
                        i1Var.L1 = true;
                    }
                    com.tencent.mm.ui.widget.dialog.i1 i1Var2 = this.M1;
                    if (i1Var2 != null) {
                        i1Var2.s(true);
                    }
                    com.tencent.mm.ui.widget.dialog.i1 i1Var3 = this.M1;
                    if (i1Var3 != null) {
                        i1Var3.U1 = false;
                    }
                    if (i1Var3 != null) {
                        i1Var3.f198461i = new jm(this);
                    }
                    if (i1Var3 != null) {
                        i1Var3.f198469q = new km(this);
                    }
                    if (i1Var3 != null) {
                        i1Var3.p(new lm(this));
                    }
                    com.tencent.mm.ui.widget.dialog.i1 i1Var4 = this.M1;
                    if (i1Var4 != null) {
                        i1Var4.u();
                    }
                } else if (kotlin.jvm.internal.o.b(text, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e7e))) {
                    U(3);
                }
            } else if (numValueOf != null && numValueOf.intValue() == R.id.t2e) {
                if (this.Q == 8) {
                    qa2.s sVar = qa2.s.f334078a;
                    yc2.f4 f4Var = yc2.f4.f433871o;
                    th1 th1Var2 = this.P;
                    qa2.s.g(sVar, f4Var, (th1Var2 == null || (finderContact2 = (FinderContact) th1Var2.getCustom(0)) == null || (username2 = finderContact2.getUsername()) == null) ? "" : username2, 0, 0, 12, null);
                }
                Bundle bundle = new Bundle();
                th1 th1Var3 = this.P;
                if (th1Var3 != null && (finderContact = (FinderContact) th1Var3.getCustom(0)) != null && (username = finderContact.getUsername()) != null) {
                    str = username;
                }
                bundle.putString("PARAM_FINDER_LIVE_LINK_USERNAME", str);
                if (iVar != null && (cVar = iVar.f106920g) != null) {
                    cVar.statusChange(aj0.b.O3, bundle);
                }
                d0.h(this, false, 1, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
