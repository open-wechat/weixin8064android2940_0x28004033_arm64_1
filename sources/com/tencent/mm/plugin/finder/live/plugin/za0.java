package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveFansClubTagWidget;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.f14;
import wq4.o15;
import wq4.sa1;
import wq4.tx3;
import wq4.u12;
import wq4.xi2;
import wq4.yo1;
import wq4.yw3;
import wq4.zo1;

/* loaded from: classes3.dex */
public final class za0 extends i implements View.OnClickListener {
    public final WeImageView A;
    public final FrameLayout B;
    public final View C;
    public final oh5.g D;
    public String E;
    public String F;
    public kotlinx.coroutines.q2 G;
    public final FinderLiveTitlePlugin$followListener$1 H;
    public int I;

    /* renamed from: J */
    public final int f109244J;
    public final int K;
    public final int L;
    public final long M;
    public final String N;
    public final oh5.g P;
    public MMPAGView Q;
    public com.tencent.mm.plugin.finder.live.widget.f2 R;
    public int S;
    public pp2.xa T;

    /* renamed from: p */
    public final aj0.c f109245p;

    /* renamed from: q */
    public final String f109246q;

    /* renamed from: r */
    public final Context f109247r;

    /* renamed from: s */
    public final ImageView f109248s;

    /* renamed from: t */
    public final MMPAGView f109249t;

    /* renamed from: u */
    public final TextView f109250u;

    /* renamed from: v */
    public final View f109251v;

    /* renamed from: w */
    public final TextView f109252w;

    /* renamed from: x */
    public final ImageView f109253x;

    /* renamed from: y */
    public final ImageView f109254y;

    /* renamed from: z */
    public final TextView f109255z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v16, types: [com.tencent.mm.plugin.finder.live.plugin.FinderLiveTitlePlugin$followListener$1] */
    public za0(ViewGroup root, aj0.c statusMonitor, al2 al2Var) throws Resources.NotFoundException {
        super(root, statusMonitor, al2Var);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f109245p = statusMonitor;
        this.f109246q = "PORTRAIT_ACTION_GOTO_PROFILE_TITLE";
        Context context = root.getContext();
        this.f109247r = context;
        View viewFindViewById = root.findViewById(R.id.ifw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.f109248s = imageView;
        View viewFindViewById2 = root.findViewById(R.id.ifv);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f109249t = (MMPAGView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.m6o);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f109250u = (TextView) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.m6p);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f109251v = viewFindViewById4;
        View viewFindViewById5 = root.findViewById(R.id.ify);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        this.f109252w = textView;
        View viewFindViewById6 = root.findViewById(R.id.ifz);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f109253x = (ImageView) viewFindViewById6;
        View viewFindViewById7 = root.findViewById(R.id.ax2);
        ((ImageView) viewFindViewById7).setOnClickListener(this);
        kotlin.jvm.internal.o.f(viewFindViewById7, "apply(...)");
        this.f109254y = (ImageView) viewFindViewById7;
        View viewFindViewById8 = root.findViewById(R.id.i_e);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById8;
        this.f109255z = textView2;
        View viewFindViewById9 = root.findViewById(R.id.i_g);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.A = (WeImageView) viewFindViewById9;
        View viewFindViewById10 = root.findViewById(R.id.i_h);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.B = (FrameLayout) viewFindViewById10;
        View viewFindViewById11 = root.findViewById(R.id.i_f);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.C = viewFindViewById11;
        this.D = oh5.h.a(new ca0(root));
        com.tencent.mm.ui.nk.c(root.getContext());
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.H = new IListener<FollowUserEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.plugin.FinderLiveTitlePlugin$followListener$1
            {
                this.__eventId = 398763182;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FollowUserEvent event = (FollowUserEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new fa0(event, this.f105887d));
                return false;
            }
        };
        this.I = 8;
        this.f109244J = 1;
        this.K = 2;
        this.L = 3;
        this.M = 500L;
        this.N = "finder_live_follow_anim.pag";
        this.P = oh5.h.a(new ka0(this));
        imageView.setOnClickListener(new x90(this));
        textView.setOnClickListener(new y90(this));
        imageView.setImageDrawable(context.getResources().getDrawable(R.drawable.bhp));
        h12.f fVar = h12.f.f257991a;
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        h12.f.a(fVar, context2, textView, 15.0f, 0.0f, 8, null);
        Context context3 = root.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        h12.f.a(fVar, context3, textView2, 10.0f, 0.0f, 8, null);
        if (v0()) {
            ViewGroup viewGroup = this.f3734d;
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(md2.k4.f304092a.B0(this) - ((int) viewGroup.getContext().getResources().getDimension(R.dimen.c8)));
        }
        md2.k4 k4Var = md2.k4.f304092a;
        if (!k4Var.B1()) {
            k4Var.e(this);
        }
        N1(this, null, false, 1, null);
        D1(imageView, "finder_live_room_avatar", 8);
        D1(textView, "finder_live_room_name", 8);
        D1(textView2, "finder_live_room_follow", 40);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(textView2, new z90(this));
        this.S = 8;
    }

    public static void A1(za0 za0Var, boolean z16, int i16, Object obj) throws JSONException, Resources.NotFoundException {
        qb2.pc pcVar;
        za0Var.getClass();
        b32.s1 s1VarB = b32.h.f11556a.b(((zd2.v0) za0Var.P0(zd2.v0.class)).f444185n);
        String strG0 = s1VarB != null ? s1VarB.G0() : "";
        boolean zB1 = za0Var.B1();
        qb2.rc rcVar = qb2.rc.f334874a;
        long j16 = ((zd2.x0) za0Var.P0(zd2.x0.class)).f444317q.getLong(0);
        rj.l lVar = qb2.rc.f334875b;
        boolean zK = lVar.k(Long.valueOf(j16));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveShowFollowBtnLogic", "hadTriggerShow " + zK, null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", strG0 + "  followStatus = " + zB1 + ", hadTriggerShow:" + zK, null);
        if (zB1) {
            za0Var.y1().removeMessages(za0Var.f109244J);
            za0Var.H1(8);
            return;
        }
        if (!zK) {
            za0Var.H1(8);
            za0Var.y1().sendEmptyMessageDelayed(za0Var.L, za0Var.M);
            return;
        }
        long j17 = ((zd2.x0) za0Var.P0(zd2.x0.class)).f444317q.getLong(0);
        if (lVar.k(Long.valueOf(j17)) && (pcVar = (qb2.pc) lVar.get(Long.valueOf(j17))) != null) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.r1 r1Var = yc2.r1.f434426f;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("follow_icon_expose_condition", String.valueOf(pcVar.f334801a.ordinal()));
            linkedHashMap.put("follow_icon_expose_condition_sessionid", pcVar.f334802b);
            pp2.qa.w4((pp2.qa) mVarC, r1Var, linkedHashMap, null, null, null, null, false, 124, null);
        }
        za0Var.F1(false, "#1", Boolean.FALSE, Boolean.TRUE);
    }

    public static final void G1(za0 za0Var, boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "[showOrDismissAnimView] in " + z17, null);
        if (za0Var.Q == null) {
            Context context = za0Var.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            za0Var.Q = new MMPAGView(context);
            s65.k2 k2Var = s65.k2.f352543a;
            s65.i2[] i2VarArr = s65.i2.f352507d;
            MMPAGView mMPAGView = za0Var.Q;
            if (mMPAGView != null) {
                mMPAGView.o(x52.nl.f420402a.a(s65.x5.H));
            }
        }
        MMPAGView mMPAGView2 = za0Var.Q;
        if (mMPAGView2 != null) {
            FrameLayout frameLayout = za0Var.B;
            if (!z17) {
                if (frameLayout.indexOfChild(mMPAGView2) != -1) {
                    mMPAGView2.n();
                    frameLayout.removeView(mMPAGView2);
                    return;
                }
                return;
            }
            if (frameLayout.indexOfChild(mMPAGView2) == -1) {
                View view = za0Var.C;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
                layoutParams.gravity = 17;
                MMPAGView mMPAGView3 = za0Var.Q;
                if (mMPAGView3 != null) {
                    mMPAGView3.setLayoutParams(layoutParams);
                }
                frameLayout.addView(za0Var.Q);
            }
            MMPAGView mMPAGView4 = za0Var.Q;
            if (mMPAGView4 != null) {
                AssetManager assets = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getAssets();
                kotlin.jvm.internal.o.f(assets, "getAssets(...)");
                mMPAGView4.k(assets, za0Var.N);
            }
            MMPAGView mMPAGView5 = za0Var.Q;
            if (mMPAGView5 != null) {
                mMPAGView5.a(new ua0(za0Var, z16));
            }
            MMPAGView mMPAGView6 = za0Var.Q;
            if (mMPAGView6 != null) {
                mMPAGView6.setProgress(0.0d);
            }
            MMPAGView mMPAGView7 = za0Var.Q;
            if (mMPAGView7 != null) {
                mMPAGView7.d();
            }
            MMPAGView mMPAGView8 = za0Var.Q;
            if (mMPAGView8 != null) {
                mMPAGView8.g();
            }
        }
    }

    public static void N1(za0 za0Var, String str, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = za0Var.U0().f422690d.f64545m;
            kotlin.jvm.internal.o.d(str);
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str == null) {
                str = ((zd2.v0) za0Var.P0(zd2.v0.class)).f444185n;
            }
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        za0Var.M1(str, z16);
    }

    public static final void s1(za0 za0Var) throws JSONException {
        za0Var.getClass();
        if (md2.k4.f304092a.A1()) {
            if (((Boolean) ((q32.a) ((oh5.n) x52.nl.E3).getValue()).p()).booleanValue()) {
                aj0.c.e(za0Var.f109245p, aj0.b.f3790o3, null, 2, null);
                return;
            }
            return;
        }
        boolean zV0 = za0Var.v0();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "goToAnchorFinderProfile isLandscape:" + zV0, null);
        if (zV0) {
            i.q1(za0Var, za0Var.f109246q, null, 0, 6, null);
        } else {
            za0Var.z1();
        }
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        p0Var.Y = true;
        yc2.p0.Ma(p0Var, yc2.q3.f434369p, null, 0L, null, null, null, null, null, 252, null);
        p0Var.C++;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void B(Bundle bundle, Object obj, long j16) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (kotlin.jvm.internal.o.b(string != null ? string : "", this.f109246q)) {
            oa0 oa0Var = new oa0(this, j16);
            Pattern pattern = ah0.v.f3296a;
            com.tencent.mm.sdk.platformtools.x3.i(oa0Var, j16);
        }
    }

    public final boolean B1() {
        return ((zd2.d) P0(zd2.d.class)).A3();
    }

    public final boolean C1() {
        return ((zd2.d) P0(zd2.d.class)).f443676f || U0().f422690d.f64553u == 4;
    }

    public final void D1(View view, String str, int i16) {
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(view, str);
        if (this.f109245p.getLiveRole() == 0) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(view, ph5.b1.d(new oh5.l("is_biz_live", Integer.valueOf(C1() ? 1 : 0))));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(view, i16, 25561);
        }
    }

    public final void E1(int i16) {
        this.S = i16;
        Context context = this.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14521e) {
            i16 = 8;
        }
        x1().setVisibility(i16);
    }

    public final void F1(boolean z16, String str, Boolean bool, Boolean bool2) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "[setFollowBtnState] source:" + str + ", isFollow:" + z16, null);
        H1(0);
        TextView textView = this.f109255z;
        textView.setVisibility(0);
        if (this.f109245p.getLiveRole() == 0) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Wc(yc2.x1.f434681e, C1());
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "[showOrDismissAnimView] call false", null);
        G1(this, z16, false);
        ViewGroup viewGroup = this.f3734d;
        Context context = this.f109247r;
        WeImageView weImageView = this.A;
        FrameLayout frameLayout = this.B;
        if (!z16) {
            y1().removeMessages(this.K);
            weImageView.setVisibility(0);
            textView.setTextColor(context.getResources().getColor(R.color.aaz));
            textView.setPadding(0, 0, viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.ib), 0);
            textView.setText(context.getString(R.string.dfd));
            J1(C1());
            textView.setTextSize(0, viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.yj));
            md2.k4.b3(md2.k4.f304092a, this.f109255z, 0, 0, 6, null);
            frameLayout.setOnClickListener(new qa0(this));
            textView.setOnClickListener(new ra0(this));
            if (kotlin.jvm.internal.o.b(str, "#1")) {
                return;
            }
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(200L);
            frameLayout.startAnimation(alphaAnimation);
            return;
        }
        boolean z17 = weImageView.getVisibility() == 0;
        weImageView.setVisibility(4);
        textView.setOnClickListener(null);
        if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE) && z17) {
            H1(0);
            textView.post(new sa0(this, z16));
            return;
        }
        MMPAGView mMPAGView = this.Q;
        if (mMPAGView != null && frameLayout.indexOfChild(mMPAGView) != -1) {
            mMPAGView.n();
            frameLayout.removeView(mMPAGView);
        }
        if (frameLayout.getWidth() > 0) {
            frameLayout.getLayoutParams().width = frameLayout.getWidth();
        }
        weImageView.setVisibility(8);
        this.C.setBackground(viewGroup.getContext().getDrawable(R.drawable.a34));
        textView.setText(context.getString(R.string.fw4));
        textView.setTextColor(context.getResources().getColor(R.color.u2));
        textView.setTextSize(0, viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.yk));
        textView.setPadding(0, 0, 0, 0);
        textView.setOnClickListener(ta0.f108400d);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    public final void H1(int i16) {
        boolean zBooleanValue = ((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.v0) P0(zd2.v0.class)).f444189n5).getValue()).booleanValue();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" setFollowLayoutVisible ");
        sb6.append(i16);
        sb6.append(" inSideBarStatus: ");
        ViewGroup viewGroup = this.f3734d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        sb6.append(((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14521e);
        sb6.append(", canShowFollowBtn:");
        sb6.append(zBooleanValue);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", sb6.toString(), null);
        this.I = i16;
        Context context2 = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((bd2.v) zVar2.a((AppCompatActivity) context2).a(bd2.v.class)).f14521e || !zBooleanValue) {
            i16 = 8;
        }
        this.B.setVisibility(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I1(boolean r7, java.lang.String r8) throws org.json.JSONException {
        /*
            r6 = this;
            md2.k4 r0 = md2.k4.f304092a
            boolean r1 = r0.A1()
            if (r7 == r1) goto L9
            return
        L9:
            tb2.e r1 = r6.S0()
            boolean r0 = r0.u1(r1)
            r1 = 0
            if (r0 == 0) goto L5b
            java.lang.Class<zd2.f2> r0 = zd2.f2.class
            androidx.lifecycle.c1 r2 = r6.P0(r0)
            zd2.f2 r2 = (zd2.f2) r2
            wq4.oj1 r2 = r2.f443767g
            r3 = 1
            if (r2 == 0) goto L2a
            r4 = 4
            boolean r2 = r2.getBoolean(r4)
            if (r2 != r3) goto L2a
            r2 = r3
            goto L2b
        L2a:
            r2 = r1
        L2b:
            if (r2 == 0) goto L5b
            androidx.lifecycle.c1 r2 = r6.P0(r0)
            zd2.f2 r2 = (zd2.f2) r2
            wq4.oj1 r2 = r2.f443767g
            if (r2 == 0) goto L3f
            boolean r2 = r2.getBoolean(r3)
            if (r2 != r3) goto L3f
            r2 = r3
            goto L40
        L3f:
            r2 = r1
        L40:
            if (r2 == 0) goto L5b
            androidx.lifecycle.c1 r0 = r6.P0(r0)
            zd2.f2 r0 = (zd2.f2) r0
            boolean r0 = r0.f443766f
            if (r0 == 0) goto L5b
            java.lang.Class<l44.a0> r0 = l44.a0.class
            bv4.m r0 = bv4.n0.c(r0)
            l44.a0 r0 = (l44.a0) r0
            boolean r0 = r0.isTeenMode()
            if (r0 != 0) goto L5b
            goto L5c
        L5b:
            r3 = r1
        L5c:
            com.tencent.mm.plugin.finder.live.widget.FinderLiveFansClubTagWidget r0 = r6.x1()
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L97
            r6.E1(r1)
            com.tencent.mm.plugin.finder.live.widget.FinderLiveFansClubTagWidget r0 = r6.x1()
            r0.a(r7, r8, r3)
            com.tencent.mm.plugin.finder.live.widget.FinderLiveFansClubTagWidget r8 = r6.x1()
            com.tencent.mm.plugin.finder.live.plugin.va0 r0 = new com.tencent.mm.plugin.finder.live.plugin.va0
            r0.<init>(r6)
            r8.setClickListener(r0)
            if (r7 != 0) goto L9e
            java.lang.Class<yc2.p0> r7 = yc2.p0.class
            bv4.m r7 = bv4.n0.c(r7)
            java.lang.String r8 = "getService(...)"
            kotlin.jvm.internal.o.f(r7, r8)
            r0 = r7
            yc2.p0 r0 = (yc2.p0) r0
            yc2.y3 r1 = yc2.y3.f434705e
            r2 = 0
            com.tencent.mm.plugin.finder.live.plugin.pe0 r3 = com.tencent.mm.plugin.finder.live.plugin.pe0.f107839i
            r4 = 2
            r5 = 0
            yc2.p0.Jc(r0, r1, r2, r3, r4, r5)
            goto L9e
        L97:
            com.tencent.mm.plugin.finder.live.widget.FinderLiveFansClubTagWidget r0 = r6.x1()
            r0.a(r7, r8, r3)
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.za0.I1(boolean, java.lang.String):void");
    }

    @Override // aj0.a
    public void J0() {
        ViewGroup viewGroup = this.f3734d;
        if (com.tencent.mm.ui.nk.c(viewGroup.getContext()) == 0) {
            com.tencent.mm.ui.lk.a(viewGroup.getContext(), 16);
        }
        this.f109255z.post(new pa0(this));
    }

    public final void J1(boolean z16) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "#switchUiStyle isBizMode=" + z16 + " isAnchorFollowed: " + B1(), null);
        TextView textView = this.f109255z;
        com.tencent.mm.ui.sj.a(textView);
        Context context = this.f109247r;
        this.A.setIconColor(context.getResources().getColor(R.color.an));
        L1(false);
        boolean zB1 = B1();
        ViewGroup viewGroup = this.f3734d;
        View view = this.C;
        if (zB1 || textView.getTextColors().getDefaultColor() != context.getResources().getColor(R.color.aaz)) {
            view.setBackground(viewGroup.getContext().getDrawable(R.drawable.a34));
            textView.setTextColor(context.getResources().getColor(R.color.u2));
        } else {
            view.setBackground(viewGroup.getContext().getDrawable(R.drawable.a33));
            textView.setTextColor(context.getResources().getColor(R.color.aaz));
        }
    }

    public final void K1(tx3 tx3Var) {
        vo2.d dVar = (vo2.d) P0(vo2.d.class);
        boolean z16 = true;
        String string = tx3Var != null ? tx3Var.getString(1) : null;
        if (string != null && string.length() != 0) {
            z16 = false;
        }
        MMPAGView mMPAGView = this.f109249t;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "updateAvatarDecoration url is null or empty.", null);
            dVar.f385275f = tx3Var;
            mMPAGView.n();
            mMPAGView.setVisibility(4);
            return;
        }
        if (com.tencent.mm.vfs.w6.k(dVar.A3(tx3Var))) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "updateAvatarDecoration local decorations exist.", null);
            s65.k2 k2Var = s65.k2.f352543a;
            s65.i2[] i2VarArr = s65.i2.f352507d;
            mMPAGView.o(x52.nl.f420402a.a(s65.x5.I));
            mMPAGView.setComposition(dVar.A3(tx3Var));
            mMPAGView.setRepeatCount(-1);
            mMPAGView.g();
            dVar.f385275f = tx3Var;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "updateAvatarDecoration download decorations.", null);
            dVar.B3(tx3Var, new xa0(tx3Var, this, dVar));
        }
        mMPAGView.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final void L1(boolean z16) throws JSONException {
        boolean z17 = true;
        if (!z16) {
            kotlinx.coroutines.q2 q2Var = this.G;
            if ((q2Var != null && q2Var.a()) != false) {
                return;
            }
        }
        ya0 ya0Var = ya0.f109118d;
        TextView textView = this.f109250u;
        textView.setOnClickListener(ya0Var);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wc(textView);
        yo1 yo1Var = (yo1) ((zd2.v0) P0(zd2.v0.class)).D5.getValue();
        FinderJumpInfo finderJumpInfo = ((zd2.v0) P0(zd2.v0.class)).X;
        Context context = this.f109247r;
        oh5.f0 f0Var = null;
        if (yo1Var != null) {
            String string = ((zo1) yo1Var.getList(0).getFirst()).getString(1);
            if (string != null) {
                String string2 = yo1Var.getString(1);
                if ((string2 == null || string2.length() == 0) == true) {
                    textView.setText(this.f3734d.getContext().getResources().getString(R.string.d2d, string));
                } else {
                    textView.setText(yo1Var.getString(1));
                }
                textView.setTextColor(context.getResources().getColor(R.color.BW_100_Alpha_0_6));
                textView.setVisibility(0);
                textView.setOnClickListener(new ga0(this));
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                textView.setVisibility(8);
                View view = this.f109251v;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin", "forceUpdateExpandToAdMode", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGuideFollowAdInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin", "forceUpdateExpandToAdMode", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGuideFollowAdInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        if (finderJumpInfo == null || finderJumpInfo.getJumpinfo_type() != 6) {
            if (C1()) {
                v1();
                return;
            }
            CharSequence charSequence = (CharSequence) ((zd2.v0) P0(zd2.v0.class)).H2.getValue();
            if (charSequence != null && charSequence.length() != 0) {
                z17 = false;
            }
            if (!z17) {
                String str = (String) ((zd2.v0) P0(zd2.v0.class)).H2.getValue();
                textView.setText(str != null ? str : "");
                textView.setTextColor(Color.parseColor("#CCFFE285"));
                textView.setVisibility(0);
                return;
            }
            textView.setVisibility(8);
            View view2 = this.f109251v;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin", "updateExpandDesc", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin", "updateExpandDesc", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = "";
        String report_info = finderJumpInfo.getReport_info();
        if (report_info != null) {
            String str2 = (report_info.length() > 0) == true ? report_info : null;
            if (str2 != null) {
                try {
                    String strOptString = new JSONObject(str2).optString("qualificat_id");
                    kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                    h0Var.f292782d = strOptString;
                } catch (Exception unused) {
                }
            }
        }
        if (!kotlin.jvm.internal.o.b(textView.getText(), finderJumpInfo.getWording())) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Qd(1, (String) h0Var.f292782d);
        }
        textView.setText(finderJumpInfo.getWording());
        textView.setTextColor(context.getResources().getColor(R.color.BW_80_GOLD));
        textView.setVisibility(0);
        textView.setOnClickListener(new ia0(this, finderJumpInfo, h0Var));
        View view3 = this.f109251v;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin", "forceUpdateExpandToEligibilityMode", "(Lcom/tencent/mm/protocal/protobuf/FinderJumpInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin", "forceUpdateExpandToEligibilityMode", "(Lcom/tencent/mm/protocal/protobuf/FinderJumpInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal != 5) {
            int i16 = this.f109244J;
            if (iOrdinal == 40) {
                y1().removeMessages(i16);
                if (!(bundle != null && bundle.getBoolean("PARAM_FINDER_LIVE_SHAKE_VIEW", false))) {
                    y1().sendEmptyMessageDelayed(i16, 0L);
                    return;
                } else {
                    if (this.B.getVisibility() != 0) {
                        y1().sendEmptyMessageDelayed(i16, 0L);
                        return;
                    }
                    return;
                }
            }
            if (iOrdinal == 7) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "#statusChange START_LIVE", null);
                if (bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_START_BY_MINI_WINDOW") : false) {
                    K1(((vo2.d) P0(vo2.d.class)).f385275f);
                    return;
                } else {
                    A1(this, false, 1, null);
                    return;
                }
            }
            if (iOrdinal == 8) {
                y1().removeMessages(i16);
                return;
            } else if (iOrdinal != 27 && iOrdinal != 28) {
                return;
            }
        }
        K0(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v80, types: [java.lang.String] */
    public final void M1(String anchorUsername, boolean z16) {
        String strJ;
        String string;
        kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
        b32.s1 s1VarB = ((zd2.v0) P0(zd2.v0.class)).O4 ? b32.h.f11556a.b(((zd2.v0) P0(zd2.v0.class)).f444185n) : b32.h.f11556a.b(anchorUsername);
        TextView textView = this.f109252w;
        if (s1VarB != null) {
            sa1 sa1Var = (sa1) ((zd2.x0) P0(zd2.x0.class)).f444317q.getCustom(57);
            this.E = (!(sa1Var != null && sa1Var.getBoolean(0)) || sa1Var.getString(1) == null) ? s1VarB.J0() : sa1Var.getString(1);
            this.F = C1() ? s1VarB.E0() : s1VarB.I0();
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.a().c(new oe2.w(this.F, null, 2, null), this.f109248s, p1Var.h(oe2.o1.f319029h));
            StringBuilder sb6 = new StringBuilder("updateLiveTitle load avatar anchorUsername:");
            sb6.append(anchorUsername);
            sb6.append(',');
            sb6.append(this.E);
            sb6.append(',');
            sb6.append(this.F);
            sb6.append(",uniqueId:");
            sb6.append(com.tencent.mm.sdk.platformtools.z2.a(this.F));
            sb6.append(",showContent:");
            sb6.append(z16);
            sb6.append(",anchor_shop_tag:");
            u12 u12Var = (u12) ((zd2.x0) P0(zd2.x0.class)).f444317q.getCustom(56);
            sb6.append(u12Var != null ? Integer.valueOf(u12Var.getInteger(0)) : null);
            sb6.append('(');
            u12 u12Var2 = (u12) ((zd2.x0) P0(zd2.x0.class)).f444317q.getCustom(56);
            sb6.append(u12Var2 != null ? u12Var2.getString(1) : null);
            sb6.append("),field_authInfo is null:");
            sb6.append(s1VarB.field_authInfo == null);
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", sb6.toString(), null);
            boolean zC1 = C1();
            String str = "";
            Context context = this.f109247r;
            if (zC1) {
                String str2 = U0().f422690d.f64555w;
                strJ = str2;
                if (str2 == null) {
                    strJ = "";
                }
                if (strJ.length() == 0) {
                    strJ = ((zd2.d) P0(zd2.d.class)).f443678h;
                }
                if (strJ.length() == 0) {
                    strJ = context.getString(R.string.e2_);
                    kotlin.jvm.internal.o.f(strJ, "getString(...)");
                }
            } else {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                String str3 = this.E;
                float textSize = textView.getTextSize();
                ((w90.e) xVar).getClass();
                strJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, str3, textSize);
            }
            textView.setText(strJ);
            u12 u12Var3 = (u12) ((zd2.x0) P0(zd2.x0.class)).f444317q.getCustom(56);
            boolean z17 = u12Var3 != null && u12Var3.getInteger(0) == 1;
            ViewGroup viewGroup = this.f3734d;
            if (z17) {
                u12 u12Var4 = (u12) ((zd2.x0) P0(zd2.x0.class)).f444317q.getCustom(56);
                if (u12Var4 != null && (string = u12Var4.getString(1)) != null) {
                    str = string;
                }
                ImageView imageView = this.f109254y;
                if (!kotlin.jvm.internal.o.b(imageView.getTag(), str)) {
                    imageView.setTag(str);
                    bv4.m mVarC = bv4.n0.c(s00.x0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    s00.x0 x0Var = (s00.x0) mVarC;
                    ImageView imageView2 = this.f109254y;
                    Context context2 = viewGroup.getContext();
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    float fQ = is4.a.q(context2);
                    float fS = is4.a.s(context2);
                    s00.x0.ee(x0Var, imageView2, str, fQ > fS ? fS : fQ, null, 8, null);
                }
                if (str.length() > 0) {
                    imageView.setVisibility(0);
                }
            }
            FinderAuthInfo finderAuthInfo = s1VarB.field_authInfo;
            ImageView imageView3 = this.f109253x;
            if (finderAuthInfo != null) {
                if (finderAuthInfo.getAuthIconType() > 0) {
                    textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), com.tencent.mm.ui.lk.a(viewGroup.getContext(), 20), textView.getPaddingBottom());
                    imageView3.setVisibility(0);
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    b32.g1.f11555a.b(imageView3, s1VarB.field_authInfo, 0);
                } else {
                    textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), 0, textView.getPaddingBottom());
                    imageView3.setVisibility(8);
                }
                textView.setTag(R.id.e62, Integer.valueOf(s1VarB.field_authInfo.getAuthIconType()));
            } else {
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), 0, textView.getPaddingBottom());
                imageView3.setVisibility(8);
            }
            if (z16 && u0() != 0) {
                K0(0);
            }
            J1(C1());
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "updateLiveTitle contact avatarUrl is null:true anchorUsername:" + anchorUsername + ",liveData username:" + ((zd2.v0) P0(zd2.v0.class)).f444185n + ",showContent:" + z16, null);
        }
        textView.requestLayout();
        t1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() throws JSONException, Resources.NotFoundException {
        super.O0();
        y1().removeMessages(this.L);
        y1().removeMessages(this.f109244J);
        y1().removeCallbacksAndMessages(null);
        LiveMutableData liveMutableData = ((zd2.v0) P0(zd2.v0.class)).D5;
        Context context = this.f3734d.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        liveMutableData.removeObservers((MMActivity) context);
        TextView textView = this.f109252w;
        textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), 0, textView.getPaddingBottom());
        this.f109254y.setVisibility(8);
        this.f109253x.setVisibility(8);
        this.f109250u.setVisibility(8);
        H1(8);
        J1(false);
        dead();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void b1(boolean z16) {
        if (!z16) {
            H1(this.I);
            E1(this.S);
            return;
        }
        this.f106923m = 65535;
        K0(0);
        FrameLayout frameLayout = this.B;
        if (frameLayout.getVisibility() != 8) {
            frameLayout.setVisibility(4);
        }
        if (x1().getVisibility() != 8) {
            x1().setVisibility(4);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void h1(com.tencent.mm.modelbase.n1 n1Var, boolean z16) throws JSONException, Resources.NotFoundException {
        t1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        u12 u12Var;
        yw3 yw3Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.ax2 && (u12Var = (u12) ((zd2.x0) P0(zd2.x0.class)).f444317q.getCustom(56)) != null && (yw3Var = (yw3) u12Var.getCustom(2)) != null) {
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.pa paVar = (dz0.pa) mVarC;
            Context context = this.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            f14 f14Var = new f14();
            FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
            finderJumpInfo.setLite_app_info(yw3Var);
            finderJumpInfo.setJumpinfo_type(6);
            f14Var.set(1, finderJumpInfo);
            Boolean bool = Boolean.TRUE;
            f14Var.set(2, bool);
            f14Var.set(3, bool);
            f14Var.set(4, 1);
            dz0.pa.Mf(paVar, context, f14Var, null, null, 8, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t1() throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            md2.k4 r0 = md2.k4.f304092a
            boolean r1 = r0.A1()
            android.content.Context r2 = r8.f109247r
            r3 = 8
            r4 = 4
            java.lang.Class<zd2.f2> r5 = zd2.f2.class
            r6 = 0
            r7 = 1
            if (r1 == 0) goto L72
            androidx.lifecycle.c1 r0 = r8.P0(r5)
            zd2.f2 r0 = (zd2.f2) r0
            wq4.oj1 r0 = r0.f443767g
            if (r0 == 0) goto L23
            boolean r0 = r0.getBoolean(r4)
            if (r0 != r7) goto L23
            r0 = r7
            goto L24
        L23:
            r0 = r6
        L24:
            if (r0 == 0) goto L6d
            androidx.lifecycle.c1 r0 = r8.P0(r5)
            zd2.f2 r0 = (zd2.f2) r0
            wq4.oj1 r0 = r0.f443767g
            if (r0 == 0) goto L38
            boolean r0 = r0.getBoolean(r7)
            if (r0 != r7) goto L38
            r0 = r7
            goto L39
        L38:
            r0 = r6
        L39:
            if (r0 == 0) goto L6d
            androidx.lifecycle.c1 r0 = r8.P0(r5)
            zd2.f2 r0 = (zd2.f2) r0
            wq4.oj1 r0 = r0.f443767g
            if (r0 == 0) goto L5a
            java.lang.String r0 = r0.getString(r6)
            if (r0 == 0) goto L5a
            int r1 = r0.length()
            if (r1 != 0) goto L52
            r6 = r7
        L52:
            r1 = r6 ^ 1
            if (r1 == 0) goto L57
            goto L58
        L57:
            r0 = 0
        L58:
            if (r0 != 0) goto L65
        L5a:
            android.content.res.Resources r0 = r2.getResources()
            r1 = 2131763584(0x7f102180, float:1.9158277E38)
            java.lang.String r0 = r0.getString(r1)
        L65:
            kotlin.jvm.internal.o.d(r0)
            r8.I1(r7, r0)
            goto Le5
        L6d:
            r8.E1(r3)
            goto Le5
        L72:
            tb2.e r1 = r8.S0()
            boolean r0 = r0.u1(r1)
            if (r0 == 0) goto Lcf
            androidx.lifecycle.c1 r0 = r8.P0(r5)
            zd2.f2 r0 = (zd2.f2) r0
            wq4.oj1 r0 = r0.f443767g
            if (r0 == 0) goto L8e
            boolean r0 = r0.getBoolean(r4)
            if (r0 != r7) goto L8e
            r0 = r7
            goto L8f
        L8e:
            r0 = r6
        L8f:
            if (r0 == 0) goto Lcf
            androidx.lifecycle.c1 r0 = r8.P0(r5)
            zd2.f2 r0 = (zd2.f2) r0
            wq4.oj1 r0 = r0.f443767g
            if (r0 == 0) goto La3
            boolean r0 = r0.getBoolean(r7)
            if (r0 != r7) goto La3
            r0 = r7
            goto La4
        La3:
            r0 = r6
        La4:
            if (r0 == 0) goto Lcf
            java.lang.Class<l44.a0> r0 = l44.a0.class
            bv4.m r0 = bv4.n0.c(r0)
            l44.a0 r0 = (l44.a0) r0
            boolean r0 = r0.isTeenMode()
            if (r0 != 0) goto Lcf
            java.lang.Class<zd2.v0> r0 = zd2.v0.class
            androidx.lifecycle.c1 r0 = r8.P0(r0)
            zd2.v0 r0 = (zd2.v0) r0
            int r0 = r0.V1
            if (r0 == r7) goto Lcf
            boolean r0 = r8.B1()
            if (r0 == 0) goto Lcf
            android.widget.FrameLayout r0 = r8.B
            int r0 = r0.getVisibility()
            if (r0 == 0) goto Lcf
            goto Ld0
        Lcf:
            r7 = r6
        Ld0:
            if (r7 == 0) goto Le2
            r0 = 2131764060(0x7f10235c, float:1.9159243E38)
            java.lang.String r0 = r2.getString(r0)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            r8.I1(r6, r0)
            goto Le5
        Le2:
            r8.E1(r3)
        Le5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.za0.t1():void");
    }

    public final void u1(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "[doBlockOpLog] ", null);
        this.T = new ba0();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        pp2.g8.a(b32.r.f11603a, username, false, null, null, this.T, 12, null);
    }

    public final void v1() {
        boolean zC1 = C1();
        TextView textView = this.f109250u;
        if (zC1) {
            textView.setOnClickListener(new ha0(this));
            D1(textView, "finder_live_room_bizname", 8);
            textView.setTextColor(this.f109247r.getResources().getColor(R.color.BW_100_Alpha_0_6));
            textView.setText(R.string.e2_);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        View view = this.f109251v;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin", "forceUpdateExpandToBizMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTitlePlugin", "forceUpdateExpandToBizMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final String w1() {
        String str = U0().f422690d.f64554v;
        if (str == null) {
            str = "";
        }
        return str.length() == 0 ? ((zd2.d) P0(zd2.d.class)).f443677g : str;
    }

    public final FinderLiveFansClubTagWidget x1() {
        return (FinderLiveFansClubTagWidget) this.D.getValue();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() throws JSONException, Resources.NotFoundException {
        super.y0();
        LiveMutableData liveMutableData = ((zd2.v0) P0(zd2.v0.class)).D5;
        Context context = this.f3734d.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        liveMutableData.observe((MMActivity) context, new la0(this));
        alive();
        ld2.u.n(this, null, null, new na0(this, null), 3, null);
        A1(this, false, 1, null);
        L1(false);
    }

    public final com.tencent.mm.sdk.platformtools.q3 y1() {
        return (com.tencent.mm.sdk.platformtools.q3) ((oh5.n) this.P).getValue();
    }

    public final void z1() throws JSONException {
        FinderAuthInfo finderAuthInfo;
        Object value = ((zd2.v0) P0(zd2.v0.class)).D5.getValue();
        ViewGroup viewGroup = this.f3734d;
        if (value == null) {
            if (C1()) {
                md2.j4 j4Var = md2.j4.f304079a;
                String strW1 = w1();
                String str = ((zd2.v0) P0(zd2.v0.class)).f444185n;
                Context context = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                j4Var.G(strW1, str, context, ((zd2.v0) P0(zd2.v0.class)).f444144f2, String.valueOf(((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0)), 2);
                return;
            }
            qb2.d4 d4Var = qb2.d4.f334257a;
            Context context2 = this.f109247r;
            tb2.e eVarS0 = S0();
            String str2 = ((zd2.v0) P0(zd2.v0.class)).f444185n;
            Context context3 = this.f109247r;
            kotlin.jvm.internal.o.f(context3, "context");
            d05.z zVar = d05.z.f207384a;
            boolean z16 = context3 instanceof AppCompatActivity;
            if (!z16) {
                throw new IllegalStateException("Check failed.".toString());
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) context3;
            al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar.a(appCompatActivity).c(pp2.k9.class))).J3();
            if (!z16) {
                throw new IllegalStateException("Check failed.".toString());
            }
            pp2.s8 s8Var = (pp2.s8) zVar.a(appCompatActivity).c(pp2.s8.class);
            long j16 = ((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0);
            Intent intent = new Intent();
            com.tencent.mm.plugin.finder.live.viewmodel.q9 q9Var = (com.tencent.mm.plugin.finder.live.viewmodel.q9) s8Var;
            o15 o15Var = q9Var.f110898e;
            if (o15Var != null && o15Var.getLong(1) == j16) {
                com.tencent.mm.plugin.finder.live.viewmodel.q9.f110896h.a(intent, q9Var.f110897d, q9Var.f110898e);
            }
            qb2.d4.k(d4Var, context2, eVarS0, true, str2, al2VarJ3, false, intent, 32, null);
            return;
        }
        if (this.R == null) {
            Context context4 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context4, "getContext(...)");
            com.tencent.mm.plugin.finder.live.widget.f2 f2Var = new com.tencent.mm.plugin.finder.live.widget.f2(context4, this);
            this.R = f2Var;
            yo1 yo1Var = (yo1) ((zd2.v0) P0(zd2.v0.class)).D5.getValue();
            if (yo1Var != null) {
                f2Var.b(yo1Var);
            }
        }
        com.tencent.mm.plugin.finder.live.widget.f2 f2Var2 = this.R;
        if (f2Var2 != null) {
            zo1 zo1Var = new zo1();
            i iVar = f2Var2.f111742b;
            b32.s1 s1VarB = ((zd2.v0) iVar.P0(zd2.v0.class)).O4 ? b32.h.f11556a.b(((zd2.v0) iVar.P0(zd2.v0.class)).f444185n) : b32.h.f11556a.b(iVar.U0().f422690d.f64545m);
            if (((zd2.d) iVar.P0(zd2.d.class)).f443676f || iVar.U0().f422690d.f64553u == 4) {
                String str3 = iVar.U0().f422690d.f64555w;
                if (str3 == null) {
                    str3 = "";
                }
                if (str3.length() == 0) {
                    str3 = ((zd2.d) iVar.P0(zd2.d.class)).f443678h;
                }
                zo1Var.set(1, str3);
                String str4 = iVar.U0().f422690d.f64554v;
                String str5 = str4 != null ? str4 : "";
                if (str5.length() == 0) {
                    str5 = ((zd2.d) iVar.P0(zd2.d.class)).f443677g;
                }
                zo1Var.set(0, str5);
                zo1Var.set(5, 2);
            } else {
                zo1Var.set(1, s1VarB != null ? s1VarB.G0() : null);
                zo1Var.set(0, s1VarB != null ? s1VarB.O0() : null);
                zo1Var.set(5, 1);
            }
            zo1Var.set(4, Boolean.valueOf(((zd2.d) iVar.P0(zd2.d.class)).A3()));
            zo1Var.set(3, s1VarB != null ? s1VarB.I0() : null);
            xi2 xi2Var = new xi2();
            if (s1VarB != null && (finderAuthInfo = s1VarB.field_authInfo) != null) {
                xi2Var.set(1, Integer.valueOf(finderAuthInfo.getAuthIconType()));
                xi2Var.set(2, finderAuthInfo.getAuthIconUrl());
                xi2Var.set(0, finderAuthInfo.getAuthProfession());
            }
            zo1Var.set(2, xi2Var);
            f2Var2.f111744d = zo1Var;
            ah0.v.V(new com.tencent.mm.plugin.finder.live.widget.e2(f2Var2.f111748h, f2Var2, zo1Var));
            zo1 zo1Var2 = f2Var2.f111744d;
            if (zo1Var2 != null) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ta(yc2.r3.f434484e, zo1Var2.getInteger(5), zo1Var2.getString(0));
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ta(yc2.r3.f434486g, zo1Var2.getInteger(5), zo1Var2.getString(0));
                StringBuilder sb6 = new StringBuilder("anchorInfo, nickname: ");
                sb6.append(zo1Var2.getString(1));
                sb6.append(", isFollow: ");
                sb6.append(zo1Var2.getBoolean(4));
                sb6.append(", type: ");
                sb6.append(zo1Var2.getInteger(5));
                sb6.append(", authDesc: ");
                xi2 xi2Var2 = (xi2) zo1Var2.getCustom(2);
                sb6.append(xi2Var2 != null ? xi2Var2.getString(0) : null);
                sb6.append(", authType: ");
                xi2 xi2Var3 = (xi2) zo1Var2.getCustom(2);
                sb6.append(xi2Var3 != null ? Integer.valueOf(xi2Var3.getInteger(1)) : null);
                sb6.append(", authUrl: ");
                xi2 xi2Var4 = (xi2) zo1Var2.getCustom(2);
                sb6.append(xi2Var4 != null ? xi2Var4.getString(2) : null);
                sb6.append(" avatarUrl: ");
                sb6.append(zo1Var2.getString(3));
                com.tencent.mm.sdk.platformtools.m2.j(f2Var2.f111743c, sb6.toString(), null);
            }
            f2Var2.f111751k.alive();
            ld2.u.n(f2Var2.f111742b, kotlinx.coroutines.p1.f293216c, null, new com.tencent.mm.plugin.finder.live.widget.a2(f2Var2, null), 2, null);
            f2Var2.f111747g.i();
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((yc2.p0) mVarC).Ta(yc2.r3.f434483d, 0, null);
        }
    }
}
