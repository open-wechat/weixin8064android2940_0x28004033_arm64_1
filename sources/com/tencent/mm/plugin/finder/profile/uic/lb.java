package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.Scopes;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.plugin.finder.profile.FinderProfilePoiDrawer;
import com.tencent.mm.plugin.finder.profile.view.FinderFollowMoreView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.ui.FinderCropAvatarUI;
import com.tencent.mm.plugin.finder.view.CollapsibleTextView;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import gf5.vy;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a02;
import wq4.al2;
import wq4.au0;
import wq4.d41;
import wq4.e41;
import wq4.ft2;
import wq4.ic2;
import wq4.kt2;
import wq4.l92;
import wq4.mo4;
import wq4.ok5;
import wq4.pk5;
import wq4.rv1;
import wq4.w26;
import wq4.wh4;
import wq4.ws2;
import wq4.yi2;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class lb extends a6 implements com.tencent.mm.modelbase.u0 {
    public final oh5.g A;
    public com.tencent.mm.plugin.finder.profile.w A1;
    public final oh5.g B;
    public boolean B1;
    public final oh5.g C;
    public String C1;
    public final oh5.g D;
    public String D1;
    public final oh5.g E;
    public f6 E1;
    public final oh5.g F;
    public f6 F1;
    public final oh5.g G;
    public long G1;
    public final oh5.g H;
    public com.tencent.mm.ui.widget.dialog.i1 H1;
    public final oh5.g I;
    public final oh5.g I1;

    /* renamed from: J */
    public final oh5.g f117053J;
    public final boolean J1;
    public final oh5.g K;
    public final ij2.b K1;
    public final oh5.g L;
    public final oh5.g L1;
    public final oh5.g M;
    public IListener M1;
    public final oh5.g N;
    public final oh5.g N1;
    public j2 O1;
    public final oh5.g P;
    public zo.p P1;
    public final oh5.g Q;
    public boolean Q1;
    public final oh5.g R;
    public boolean R1;
    public final oh5.g S;
    public final oh5.g S1;
    public final oh5.g T;
    public String T1;
    public final oh5.g U;
    public final int U1;
    public final oh5.g V;
    public kotlinx.coroutines.q2 V1;
    public final oh5.g W;
    public final w6 W1;
    public final oh5.g X;
    public pp2.xa X1;
    public final oh5.g Y;
    public final oh5.g Z;

    /* renamed from: e */
    public final oh5.g f117054e;

    /* renamed from: f */
    public final oh5.g f117055f;

    /* renamed from: g */
    public final oh5.g f117056g;

    /* renamed from: h */
    public final View f117057h;

    /* renamed from: i */
    public final oh5.g f117058i;

    /* renamed from: l1 */
    public final oh5.g f117059l1;

    /* renamed from: m */
    public final oh5.g f117060m;

    /* renamed from: n */
    public final oh5.g f117061n;

    /* renamed from: o */
    public final oh5.g f117062o;

    /* renamed from: p */
    public final oh5.g f117063p;

    /* renamed from: p0 */
    public final oh5.g f117064p0;

    /* renamed from: p1 */
    public final oh5.g f117065p1;

    /* renamed from: q */
    public final oh5.g f117066q;

    /* renamed from: q1 */
    public com.tencent.mm.plugin.finder.profile.widget.d0 f117067q1;

    /* renamed from: r */
    public final oh5.g f117068r;

    /* renamed from: r1 */
    public com.tencent.mm.plugin.finder.profile.widget.z1 f117069r1;

    /* renamed from: s */
    public final oh5.g f117070s;

    /* renamed from: s1 */
    public com.tencent.mm.plugin.finder.profile.widget.i2 f117071s1;

    /* renamed from: t */
    public final oh5.g f117072t;

    /* renamed from: t1 */
    public com.tencent.mm.plugin.finder.profile.widget.q f117073t1;

    /* renamed from: u */
    public final oh5.g f117074u;

    /* renamed from: u1 */
    public com.tencent.mm.plugin.finder.profile.widget.s1 f117075u1;

    /* renamed from: v */
    public final oh5.g f117076v;

    /* renamed from: v1 */
    public com.tencent.mm.plugin.finder.profile.widget.b4 f117077v1;

    /* renamed from: w */
    public final oh5.g f117078w;

    /* renamed from: w1 */
    public com.tencent.mm.plugin.finder.profile.widget.o2 f117079w1;

    /* renamed from: x */
    public final oh5.g f117080x;

    /* renamed from: x0 */
    public final oh5.g f117081x0;

    /* renamed from: x1 */
    public com.tencent.mm.plugin.finder.profile.widget.u f117082x1;

    /* renamed from: y */
    public final oh5.g f117083y;

    /* renamed from: y0 */
    public final oh5.g f117084y0;

    /* renamed from: y1 */
    public com.tencent.mm.plugin.finder.profile.widget.k0 f117085y1;

    /* renamed from: z */
    public final oh5.g f117086z;

    /* renamed from: z1 */
    public com.tencent.mm.plugin.finder.profile.widget.d2 f117087z1;

    static {
        new e6(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f117054e = oh5.h.a(new j6(this));
        this.f117055f = oh5.h.a(new pa(this));
        this.f117056g = oh5.h.a(new na(this));
        View viewInflate = com.tencent.mm.ui.ad.b(getActivity()).inflate(R.layout.b7r, (ViewGroup) null);
        this.f117057h = viewInflate;
        this.f117058i = oh5.h.a(new i9(this));
        this.f117060m = oh5.h.a(new h9(this));
        this.f117061n = oh5.h.a(new q7(this));
        this.f117062o = oh5.h.a(new j9(this));
        this.f117063p = oh5.h.a(new v9(this));
        this.f117066q = oh5.h.a(new u9(this));
        this.f117068r = oh5.h.a(new o6(this));
        this.f117070s = oh5.h.a(new jb(this));
        this.f117072t = oh5.h.a(new kb(this));
        this.f117074u = oh5.h.a(new s7(this));
        this.f117076v = oh5.h.a(new t7(this));
        this.f117078w = oh5.h.a(new j7(this));
        this.f117080x = oh5.h.a(new p9(this));
        this.f117083y = oh5.h.a(new la(this));
        this.f117086z = oh5.h.a(new k7(this));
        this.A = oh5.h.a(new z6(this));
        this.B = oh5.h.a(new a7(this));
        this.C = oh5.h.a(new b7(this));
        this.D = oh5.h.a(new c7(this));
        this.E = oh5.h.a(new x9(this));
        this.F = oh5.h.a(new y9(this));
        this.G = oh5.h.a(new w9(this));
        this.H = oh5.h.a(new l6(this));
        this.I = oh5.h.a(new m6(this));
        this.f117053J = oh5.h.a(new n6(this));
        this.K = oh5.h.a(new k6(this));
        this.L = oh5.h.a(new t9(this));
        this.M = oh5.h.a(new i7(this));
        this.N = oh5.h.a(new wa(this));
        this.P = oh5.h.a(new ra(this));
        this.Q = oh5.h.a(new qa(this));
        this.R = oh5.h.a(new p7(this));
        this.S = oh5.h.a(new o7(this));
        this.T = oh5.h.a(new n7(this));
        this.U = oh5.h.a(new m7(this));
        this.V = oh5.h.a(new q9(this));
        this.W = oh5.h.a(new g6(this));
        this.X = oh5.h.a(new i6(this));
        this.Y = oh5.h.a(new h6(this));
        this.Z = oh5.h.a(new l7(this));
        this.f117064p0 = oh5.h.a(new z9(this));
        this.f117081x0 = oh5.h.a(new r9(this));
        this.f117084y0 = oh5.h.a(new s9(this));
        this.f117059l1 = oh5.h.a(new ma(this));
        this.f117065p1 = oh5.h.a(new hb(this));
        this.C1 = "";
        this.D1 = "";
        this.I1 = oh5.h.a(new v6(this));
        this.J1 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.K1 = new ij2.b((ViewGroup) viewInflate);
        this.L1 = oh5.h.a(new oa(this));
        this.N1 = oh5.h.a(r7.f117277d);
        this.Q1 = true;
        this.R1 = true;
        this.S1 = oh5.h.a(new x6(this));
        this.T1 = "";
        this.U1 = 1;
        this.W1 = new w6(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void B3(com.tencent.mm.plugin.finder.profile.uic.lb r11, b32.s1 r12) throws org.json.JSONException {
        /*
            r11.getClass()
            java.lang.Class<fk2.f3> r0 = fk2.f3.class
            bv4.m r0 = bv4.n0.c(r0)
            r1 = r0
            fk2.f3 r1 = (fk2.f3) r1
            java.lang.String r2 = r11.getUsername()
            r3 = 3
            int r4 = nt0.kc.e()
            boolean r5 = j42.r.f(r12)
            com.tencent.mm.plugin.finder.profile.uic.j2 r0 = r11.O1
            if (r0 == 0) goto L23
            boolean r0 = r0.f116980w
            r6 = 1
            if (r0 != r6) goto L23
            goto L25
        L23:
            r0 = 0
            r6 = r0
        L25:
            r1.Ie(r2, r3, r4, r5, r6)
            wq4.al2 r1 = r11.getContextObj()
            java.lang.String r2 = r11.getUsername()
            int r0 = g32.g0.f235462v
            r3 = 2
            long r4 = r11.G1
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 112(0x70, float:1.57E-43)
            r10 = 0
            r0 = r11
            G3(r0, r1, r2, r3, r4, r6, r7, r8, r9, r10)
            r11.j4()
            java.lang.String r0 = "setFollowed"
            r11.d4(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.lb.B3(com.tencent.mm.plugin.finder.profile.uic.lb, b32.s1):void");
    }

    public static final JSONObject C3(lb lbVar, FinderJumpInfo finderJumpInfo, boolean z16, long j16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("link_word", finderJumpInfo.getWording());
        jSONObject.put("finderusername", lbVar.getUsername());
        jSONObject.put("is_brand_label", z16 ? 1 : 0);
        jSONObject.put("feedid", j16);
        return jSONObject;
    }

    public static void G3(lb lbVar, al2 al2Var, String str, int i16, long j16, boolean z16, String str2, a02 a02Var, int i17, Object obj) throws JSONException {
        JSONObject jSONObject;
        long j17 = (i17 & 8) != 0 ? 0L : j16;
        boolean z17 = (i17 & 16) != 0 ? false : z16;
        String strR = "";
        String str3 = (i17 & 32) != 0 ? "" : str2;
        a02 a02Var2 = (i17 & 64) != 0 ? null : a02Var;
        int intExtra = lbVar.getIntent().getIntExtra("key_enter_profile_type", -1);
        boolean z18 = true;
        boolean z19 = intExtra == 11;
        if (intExtra != 45 && intExtra != 46 && intExtra != 56 && intExtra != 55 && intExtra != 57) {
            z18 = false;
        }
        int intExtra2 = lbVar.getActivity().getIntent().getIntExtra("key_from_follow_scene", 0);
        if (z19) {
            intExtra2 = 2;
        } else if (z18) {
            intExtra2 = 8;
        }
        int i18 = intExtra2;
        int intExtra3 = lbVar.getIntent().getIntExtra("key_enter_profile_type", 0);
        Activity context = lbVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        try {
            String string = al2VarJ3.getString(11);
            if (string == null) {
                string = "{}";
            }
            jSONObject = new JSONObject(string);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderProfileHeaderUIC", e16, "json exception", new Object[0]);
            jSONObject = new JSONObject();
        }
        if (lbVar.getActivity().getIntent().hasExtra("emFinderWxMsgFromIsThank")) {
            jSONObject.put("if_thank", lbVar.getActivity().getIntent().getBooleanExtra("emFinderWxMsgFromIsThank", false));
        }
        try {
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            strR = wk5.i0.r(string2, ",", ";", false);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderProfileHeaderUIC", e17, "json exception", new Object[0]);
        }
        al2VarJ3.set(11, strR);
        sf2.x1.d(sf2.x1.f355650a, al2VarJ3, str, i16, j17, z17, str3, a02Var2, Integer.valueOf(i18), intExtra3, null, null, 0, null, 7680, null);
    }

    public static final void g4(lb lbVar) {
        lbVar.T3().f429071a.setVisibility(8);
        ((CoordinatorLayout) ((oh5.n) lbVar.f117064p0).getValue()).setVisibility(0);
        Activity context = lbVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        i0 i0Var = (i0) zVar.a((AppCompatActivity) context).e(i0.class);
        ((FrameLayout) ((oh5.n) lbVar.f117084y0).getValue()).setVisibility(i0Var != null ? i0Var.N : false ? 0 : 8);
    }

    public static void k4(lb lbVar, zw5 zw5Var, int i16, Object obj) throws JSONException {
        if ((i16 & 1) != 0) {
            zw5Var = null;
        }
        if (lbVar.A1 == null) {
            Activity context = lbVar.getContext();
            View header = lbVar.f117057h;
            kotlin.jvm.internal.o.f(header, "header");
            com.tencent.mm.plugin.finder.profile.w wVar = new com.tencent.mm.plugin.finder.profile.w(context, header, null, 4, null);
            lbVar.A1 = wVar;
            String userName = lbVar.getUsername();
            kotlin.jvm.internal.o.g(userName, "userName");
            wVar.f117591j = userName;
        }
        com.tencent.mm.plugin.finder.profile.w wVar2 = lbVar.A1;
        if (wVar2 != null) {
            wVar2.i(zw5Var);
        }
    }

    public final void A4() {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.oaj);
        if (viewGroup == null) {
            return;
        }
        if (viewGroup.getVisibility() == 8) {
            viewGroup.setVisibility(0);
        }
        View viewFindViewById = viewGroup.findViewById(R.id.oao);
        View viewFindViewById2 = viewGroup.findViewById(R.id.gcg);
        View viewFindViewById3 = viewGroup.findViewById(R.id.oav);
        View viewFindViewById4 = viewGroup.findViewById(R.id.oai);
        View viewFindViewById5 = viewGroup.findViewById(R.id.oaq);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "showPrivateLock", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "showPrivateLock", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "showPrivateLock", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "showPrivateLock", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "showPrivateLock", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "showPrivateLock", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "showPrivateLock", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "showPrivateLock", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "showPrivateLock", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "showPrivateLock", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void B4() {
        b32.s1 profileContact = getProfileContact();
        if (profileContact == null) {
            return;
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        oe2.w wVar = new oe2.w(profileContact.I0(), null, 2, null);
        ImageView imageView = (ImageView) ((oh5.n) this.f117068r).getValue();
        kotlin.jvm.internal.o.f(imageView, "<get-avatarIv>(...)");
        dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.finder.profile.uic.j2 D3(wq4.ws2 r38) {
        /*
            Method dump skipped, instructions count: 603
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.lb.D3(wq4.ws2):com.tencent.mm.plugin.finder.profile.uic.j2");
    }

    public final void E3(ws2 ws2Var) {
        lb lbVar;
        LinkedList linkedList;
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.oaj);
        if (viewGroup == null) {
            return;
        }
        View viewFindViewById = viewGroup.findViewById(R.id.oao);
        View viewFindViewById2 = viewGroup.findViewById(R.id.gcg);
        TextView textView = (TextView) viewGroup.findViewById(R.id.gci);
        View viewFindViewById3 = viewGroup.findViewById(R.id.oav);
        View viewFindViewById4 = viewGroup.findViewById(R.id.oai);
        View viewFindViewById5 = viewGroup.findViewById(R.id.oaq);
        if (ws2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "checkHeaderUIState errNetWork", null);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            lbVar = this;
            viewFindViewById3.setOnClickListener(new p6(lbVar));
        } else {
            lbVar = this;
            if (ws2Var.f413685i != 1) {
                b32.s1 s1VarB = b32.h.f11556a.b(getUsername());
                if (((s1VarB != null ? s1VarB.field_extFlag : 0) & 32768) != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "checkHeaderUIState isUserBlocked", null);
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList6.add(8);
                    Collections.reverse(arrayList6);
                    ie0.a.d(viewFindViewById, arrayList6.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(0);
                    Collections.reverse(arrayList7);
                    ie0.a.d(viewFindViewById2, arrayList7.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    textView.setText(getActivity().getString(R.string.eya));
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(8);
                    Collections.reverse(arrayList8);
                    ie0.a.d(viewFindViewById3, arrayList8.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList8.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(8);
                    Collections.reverse(arrayList9);
                    ie0.a.d(viewFindViewById4, arrayList9.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById4.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.add(8);
                    Collections.reverse(arrayList10);
                    ie0.a.d(viewFindViewById5, arrayList10.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById5.setVisibility(((Integer) arrayList10.get(0)).intValue());
                    ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                ft2 ft2Var = ws2Var.f413699z;
                if (!((ft2Var == null || (linkedList = ft2Var.f399360d) == null || linkedList.size() != 0) ? false : true)) {
                    lbVar.f4(false);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "checkHeaderUIState empty", null);
                ArrayList arrayList11 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList11.add(0);
                Collections.reverse(arrayList11);
                ie0.a.d(viewFindViewById, arrayList11.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList11.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList12 = new ArrayList();
                arrayList12.add(8);
                Collections.reverse(arrayList12);
                ie0.a.d(viewFindViewById2, arrayList12.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList12.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add(8);
                Collections.reverse(arrayList13);
                ie0.a.d(viewFindViewById3, arrayList13.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList13.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList14 = new ArrayList();
                arrayList14.add(8);
                Collections.reverse(arrayList14);
                ie0.a.d(viewFindViewById4, arrayList14.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList14.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(8);
                Collections.reverse(arrayList15);
                ie0.a.d(viewFindViewById5, arrayList15.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById5.setVisibility(((Integer) arrayList15.get(0)).intValue());
                ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "checkHeaderUIState", "(Lcom/tencent/mm/protocal/protobuf/FinderUserPageHeaderResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "checkHeaderUIState private", null);
            A4();
        }
    }

    public final void F3(boolean z16, boolean z17) {
        this.X1 = new d7(this, z17);
        long longExtra = getIntent().getLongExtra("finder_from_feed_id", 0L);
        String stringExtra = getIntent().hasExtra("finder_from_session_buffer") ? getIntent().getStringExtra("finder_from_session_buffer") : ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(longExtra, getContextObj().getInteger(7));
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        String finderUserName = getUsername();
        Long lValueOf = Long.valueOf(longExtra);
        pp2.xa xaVar = this.X1;
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        k32.d dVar = k32.d.f285992e;
        dVar.getClass();
        l92 l92Var = new l92();
        l92Var.set(1, Integer.valueOf(z16 ? 1 : 0));
        l92Var.set(0, finderUserName);
        if (lValueOf != null) {
            l92Var.set(2, Long.valueOf(lValueOf.longValue()));
        }
        k32.u0.r(dVar, l92Var, xaVar, false, false, lValueOf, stringExtra, 12, null);
    }

    public final void I3() {
        this.V1 = kotlinx.coroutines.l.d(getMainScope(), null, null, new f7(this, null), 3, null);
    }

    public final void J3() {
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.X9).getValue()).p()).intValue() == 1) {
            zo.p pVar = this.P1;
            if (pVar != null) {
                pVar.e();
            }
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ComponentCallbacks2 context = getContext();
            c65.b bVar = context instanceof c65.b ? (c65.b) context : null;
            String finderUsername = getUsername();
            al2 contextObj = getContextObj();
            g7 g7Var = new g7(this);
            h7 h7Var = h7.f116858d;
            kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
            zo.p pVar2 = new zo.p(finderUsername, contextObj);
            ma5.g gVarJ = pVar2.j();
            if (bVar != null) {
                gVarJ.m(bVar);
            }
            ah0.v.S(gVarJ, new ap.s(g7Var, h7Var));
            this.P1 = pVar2;
        }
    }

    public final LinearLayout K3() {
        return (LinearLayout) this.W.getValue();
    }

    public final TextView L3() {
        return (TextView) this.Y.getValue();
    }

    public final WeImageView M3() {
        return (WeImageView) this.X.getValue();
    }

    public final TextView N3() {
        return (TextView) this.K.getValue();
    }

    public final LinearLayout O3() {
        return (LinearLayout) this.H.getValue();
    }

    public final LinearLayout P3() {
        return (LinearLayout) this.I.getValue();
    }

    public final CollapsibleTextView Q3() {
        return (CollapsibleTextView) this.A.getValue();
    }

    public final RoundCornerRelativeLayout R3() {
        return (RoundCornerRelativeLayout) this.M.getValue();
    }

    public final WeImageView S3() {
        return (WeImageView) this.f117061n.getValue();
    }

    public final y32.a T3() {
        return (y32.a) this.f117081x0.getValue();
    }

    public final TextView U3() {
        return (TextView) this.f117063p.getValue();
    }

    public final TextView V3() {
        return (TextView) this.f117059l1.getValue();
    }

    public final y32.k0 W3() {
        return (y32.k0) this.f117056g.getValue();
    }

    public final RoundCornerRelativeLayout X3() {
        return (RoundCornerRelativeLayout) this.Q.getValue();
    }

    public final String Y3(vy vyVar) {
        if (vyVar == null) {
            return "";
        }
        LinkedList linkedList = vyVar.f245634e;
        kotlin.jvm.internal.o.f(linkedList, "getCategoryItems(...)");
        return ph5.n0.e0(linkedList, "#", null, null, 0, null, u7.f117379d, 30, null);
    }

    public final void a4() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelf()) {
            return;
        }
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((n2) zVar2.a((AppCompatActivity) context2).a(n2.class)).isSelfFlag()) {
            return;
        }
        LinearLayout finderProfileFollowArea = W3().D;
        kotlin.jvm.internal.o.f(finderProfileFollowArea, "finderProfileFollowArea");
        finderProfileFollowArea.post(new v7(finderProfileFollowArea, this));
    }

    public final void b4() {
        j2 j2Var = (j2) n2.f117144s.get(getUsername());
        if (j2Var == null) {
            j2Var = new j2(0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, Integer.MAX_VALUE, null);
        }
        int i16 = j2Var.f116959b;
        oh5.g gVar = this.f117078w;
        if (i16 <= 0 || !n4()) {
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(8);
            return;
        }
        boolean zO4 = o4();
        ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(0);
        oh5.g gVar2 = this.f117086z;
        if (!zO4) {
            ((TextView) ((oh5.n) gVar2).getValue()).setText(getContext().getResources().getString(R.string.cuh, com.tencent.mm.plugin.finder.assist.w2.h(j2Var.f116959b)));
        } else {
            ((TextView) ((oh5.n) gVar2).getValue()).setText(getContext().getResources().getString(R.string.cue, com.tencent.mm.plugin.finder.assist.w2.h(j2Var.f116959b)));
            ((LinearLayout) ((oh5.n) gVar).getValue()).setOnClickListener(new b8(this));
        }
    }

    public final void c4() {
        LinearLayout finderProfileFollowArea = W3().D;
        kotlin.jvm.internal.o.f(finderProfileFollowArea, "finderProfileFollowArea");
        FrameLayout finderProfileFollowBtn = W3().E;
        kotlin.jvm.internal.o.f(finderProfileFollowBtn, "finderProfileFollowBtn");
        FrameLayout sendMsgBtn = W3().M0;
        kotlin.jvm.internal.o.f(sendMsgBtn, "sendMsgBtn");
        FrameLayout finderProfileMemberBtn = W3().N.f429250b;
        kotlin.jvm.internal.o.f(finderProfileMemberBtn, "finderProfileMemberBtn");
        if (finderProfileFollowBtn.getVisibility() == 8 && sendMsgBtn.getVisibility() == 8 && finderProfileMemberBtn.getVisibility() == 8) {
            com.tencent.mm.plugin.finder.profile.widget.d0 d0Var = this.f117067q1;
            if (d0Var == null) {
                kotlin.jvm.internal.o.o("enterpriseAdd");
                throw null;
            }
            if (!(d0Var.b().getVisibility() == 0)) {
                AppCompatActivity activity = getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                if (!((zc) d05.z.f207384a.a(activity).a(zc.class)).f117560i) {
                    finderProfileFollowArea.setVisibility(8);
                    return;
                }
            }
        }
        finderProfileFollowArea.setVisibility(0);
    }

    public final void d4(String str) {
        FrameLayout finderProfileFollowBtn = W3().E;
        kotlin.jvm.internal.o.f(finderProfileFollowBtn, "finderProfileFollowBtn");
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f118987d2).getValue()).p()).intValue() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "handleFollowBtn return for FINDER_PROFILE_COVER_TEST_ENABLE", null);
            finderProfileFollowBtn.setVisibility(8);
            return;
        }
        d05.u uVar = d05.u.f207372a;
        if (((n2) uVar.b(getContext()).a(n2.class)).isSelf() || ((n2) uVar.b(getContext()).a(n2.class)).isSelfFlag() || !this.J1) {
            finderProfileFollowBtn.setVisibility(8);
            c4();
            return;
        }
        com.tencent.mm.plugin.finder.profile.widget.k0 k0Var = this.f117085y1;
        if (k0Var == null) {
            kotlin.jvm.internal.o.o("followMore");
            throw null;
        }
        String username = getUsername();
        boolean zIsSelf = ((n2) uVar.b(getContext()).a(n2.class)).isSelf();
        kotlin.jvm.internal.o.g(username, "username");
        FinderFollowMoreView finderFollowMoreViewA = k0Var.a();
        boolean zBooleanValue = ((Boolean) ((oh5.n) k0Var.f117744d).getValue()).booleanValue();
        finderFollowMoreViewA.getClass();
        finderFollowMoreViewA.f117581i = username;
        Context context = finderFollowMoreViewA.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        TextView textView = finderFollowMoreViewA.f117577e;
        if (textView == null) {
            kotlin.jvm.internal.o.o("moreTv");
            throw null;
        }
        oh5.l[] lVarArr = new oh5.l[8];
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(activity);
        lVarArr[0] = new oh5.l("finder_tab_context_id", jzVarF != null ? jzVarF.f126836q : null);
        jz jzVarF2 = fzVar.f(activity);
        lVarArr[1] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
        jz jzVarF3 = fzVar.f(activity);
        lVarArr[2] = new oh5.l("behaviour_session_id", jzVarF3 != null ? jzVarF3.f126833p : null);
        jz jzVarF4 = fzVar.f(activity);
        lVarArr[3] = new oh5.l("comment_scene", jzVarF4 != null ? Integer.valueOf(jzVarF4.f126830m) : null);
        Context context2 = finderFollowMoreViewA.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        lVarArr[4] = new oh5.l("finder_username", np2.c.e(context2));
        lVarArr[5] = new oh5.l("profile_state_type", Integer.valueOf(zIsSelf ? 1 : 2));
        lVarArr[6] = new oh5.l("profile_screen_type", Integer.valueOf(zBooleanValue ? 2 : 1));
        lVarArr[7] = new oh5.l("recommend_source_finder_username", username);
        Map mapJ = ph5.c1.j(lVarArr);
        kq1.a aVar = (kq1.a) vVar;
        aVar.pe(textView, "more_recommend_account");
        aVar.Xd(textView, mapJ);
        aVar.ae(textView, 40, 25496);
        TextView finderProfileFollowBtnTv = W3().F;
        kotlin.jvm.internal.o.f(finderProfileFollowBtnTv, "finderProfileFollowBtnTv");
        com.tencent.mm.ui.oj.o0(finderProfileFollowBtnTv.getPaint(), 0.8f);
        if (!kotlin.jvm.internal.o.b(str, "onCreate")) {
            finderProfileFollowBtn.setVisibility(0);
        }
        jm2.d0 d0Var = jm2.d0.f281076e;
        if (jm2.d0.c(d0Var, getUsername(), true, false, 4, null)) {
            FrameLayout finderProfileFollowBtn2 = W3().E;
            kotlin.jvm.internal.o.f(finderProfileFollowBtn2, "finderProfileFollowBtn");
            M3().setImageDrawable(fv4.a.e(getContext().getResources(), R.raw.finder_filled_correct, 0.0f));
            M3().setIconColor(getResources().getColor(R.color.mc));
            S3().setImageDrawable(fv4.a.e(getContext().getResources(), R.raw.finder_filled_correct, 0.0f));
            int iB = is4.a.b(getContext(), 12);
            WeImageView weImageViewS3 = S3();
            ViewGroup.LayoutParams layoutParams = S3().getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            layoutParams.width = iB;
            layoutParams.height = iB;
            weImageViewS3.setLayoutParams(layoutParams);
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            d05.z zVar = d05.z.f207384a;
            if (((FinderProfileUiStyleUIC) zVar.a(activity2).a(FinderProfileUiStyleUIC.class)).o1()) {
                finderProfileFollowBtn2.setBackgroundResource(R.drawable.av4);
                K3().setBackgroundResource(R.drawable.av4);
                S3().setIconColor(getResources().getColor(R.color.an));
            } else {
                finderProfileFollowBtn2.setBackgroundResource(R.drawable.abh);
                K3().setBackgroundResource(R.drawable.abh);
                S3().setIconColor(getResources().getColor(R.color.mc));
            }
            TextView finderProfileFollowBtnTv2 = W3().F;
            kotlin.jvm.internal.o.f(finderProfileFollowBtnTv2, "finderProfileFollowBtnTv");
            S3().setVisibility(0);
            AppCompatActivity activity3 = getActivity();
            kotlin.jvm.internal.o.g(activity3, "activity");
            if (((FinderProfileUiStyleUIC) zVar.a(activity3).a(FinderProfileUiStyleUIC.class)).o1()) {
                L3().setTextColor(getResources().getColor(R.color.an));
                finderProfileFollowBtnTv2.setTextColor(getResources().getColor(R.color.an));
                S3().setIconColor(getResources().getColor(R.color.an));
            } else {
                L3().setTextColor(getResources().getColor(R.color.mc));
                finderProfileFollowBtnTv2.setTextColor(getResources().getColor(R.color.mc));
                S3().setIconColor(getResources().getColor(R.color.mc));
            }
            L3().setText(R.string.cy3);
            finderProfileFollowBtnTv2.setText(R.string.cy3);
            M3().setVisibility(0);
            b32.s1 profileContact = getProfileContact();
            if (profileContact != null) {
                final ab abVar = new ab(this, profileContact);
                finderProfileFollowBtn2.setOnClickListener(new View.OnClickListener(abVar) { // from class: com.tencent.mm.plugin.finder.profile.uic.va

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ di5.l f117412d;

                    {
                        kotlin.jvm.internal.o.g(abVar, "function");
                        this.f117412d = abVar;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$sam$android_view_View_OnClickListener$0", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        this.f117412d.invoke(view);
                        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$sam$android_view_View_OnClickListener$0", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
                K3().setOnClickListener(new View.OnClickListener(abVar) { // from class: com.tencent.mm.plugin.finder.profile.uic.va

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ di5.l f117412d;

                    {
                        kotlin.jvm.internal.o.g(abVar, "function");
                        this.f117412d = abVar;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$sam$android_view_View_OnClickListener$0", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        this.f117412d.invoke(view);
                        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$sam$android_view_View_OnClickListener$0", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
                finderProfileFollowBtn2.setTag(R.id.e7d, getContext().getString(R.string.eyb));
                finderProfileFollowBtn2.post(new za(this));
            }
        } else if (d0Var.d(getUsername())) {
            FrameLayout finderProfileFollowBtn3 = W3().E;
            kotlin.jvm.internal.o.f(finderProfileFollowBtn3, "finderProfileFollowBtn");
            S3().setVisibility(8);
            M3().setVisibility(8);
            x4();
            TextView finderProfileFollowBtnTv3 = W3().F;
            kotlin.jvm.internal.o.f(finderProfileFollowBtnTv3, "finderProfileFollowBtnTv");
            L3().setText(R.string.cy1);
            L3().setTextColor(getResources().getColor(R.color.mc));
            L3().setBackgroundResource(R.drawable.abh);
            finderProfileFollowBtnTv3.setText(R.string.cy1);
            finderProfileFollowBtnTv3.setTextColor(getResources().getColor(R.color.mc));
            finderProfileFollowBtn3.setBackgroundResource(R.drawable.abh);
            b32.s1 profileContact2 = getProfileContact();
            if (profileContact2 != null) {
                final fb fbVar = new fb(this, profileContact2);
                finderProfileFollowBtn3.setOnClickListener(new View.OnClickListener(fbVar) { // from class: com.tencent.mm.plugin.finder.profile.uic.va

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ di5.l f117412d;

                    {
                        kotlin.jvm.internal.o.g(fbVar, "function");
                        this.f117412d = fbVar;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$sam$android_view_View_OnClickListener$0", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        this.f117412d.invoke(view);
                        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$sam$android_view_View_OnClickListener$0", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
                K3().setOnClickListener(null);
                finderProfileFollowBtn3.setTag(R.id.e7d, finderProfileFollowBtnTv3.getText());
                finderProfileFollowBtn3.post(new eb(this));
            }
        } else {
            b32.s1 profileContact3 = getProfileContact();
            if (profileContact3 != null) {
                FrameLayout finderProfileFollowBtn4 = W3().E;
                kotlin.jvm.internal.o.f(finderProfileFollowBtn4, "finderProfileFollowBtn");
                TextView finderProfileFollowBtnTv4 = W3().F;
                kotlin.jvm.internal.o.f(finderProfileFollowBtnTv4, "finderProfileFollowBtnTv");
                M3().setVisibility(8);
                M3().setImageDrawable(fv4.a.e(getContext().getResources(), R.raw.icon_filled_add, 0.0f));
                S3().setVisibility(8);
                S3().setImageDrawable(fv4.a.e(getContext().getResources(), R.raw.icon_filled_add, 0.0f));
                oh5.g gVar = a20.Y7;
                if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 1) {
                    M3().setIconColor(getResources().getColor(R.color.an));
                    S3().setIconColor(getResources().getColor(R.color.an));
                } else {
                    M3().setIconColor(getResources().getColor(R.color.FG_0_5));
                    S3().setIconColor(getResources().getColor(R.color.FG_0_5));
                }
                int iB2 = is4.a.b(getContext(), 16);
                WeImageView weImageViewS32 = S3();
                ViewGroup.LayoutParams layoutParams2 = S3().getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                layoutParams2.width = iB2;
                layoutParams2.height = iB2;
                weImageViewS32.setLayoutParams(layoutParams2);
                x4();
                boolean zF = j42.r.f(profileContact3);
                if (kotlin.jvm.internal.o.b(str, "onSceneEnd")) {
                    fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                    String username2 = getUsername();
                    int iE = nt0.kc.e();
                    AppCompatActivity activity4 = getActivity();
                    kotlin.jvm.internal.o.g(activity4, "activity");
                    j2 j2Var = ((lb) d05.z.f207384a.a(activity4).a(lb.class)).O1;
                    f3Var.Ie(username2, 4, iE, zF ? 1 : 0, (j2Var == null || !j2Var.f116980w) ? 0 : 1);
                }
                if (zF) {
                    L3().setText(R.string.cxe);
                    finderProfileFollowBtnTv4.setText(R.string.cxe);
                    A4();
                } else {
                    L3().setText(R.string.cxd);
                    finderProfileFollowBtnTv4.setText(R.string.cxd);
                }
                if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 1) {
                    K3().setBackgroundResource(R.drawable.abg);
                    finderProfileFollowBtn4.setBackgroundResource(R.drawable.abg);
                } else {
                    K3().setBackgroundResource(R.drawable.abh);
                    finderProfileFollowBtn4.setBackgroundResource(R.drawable.abh);
                }
                boolean[] zArr = {false};
                finderProfileFollowBtn4.setOnTouchListener(new bb(zArr));
                final db dbVar = new db(zArr, this, zF);
                finderProfileFollowBtn4.setOnClickListener(new View.OnClickListener(dbVar) { // from class: com.tencent.mm.plugin.finder.profile.uic.va

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ di5.l f117412d;

                    {
                        kotlin.jvm.internal.o.g(dbVar, "function");
                        this.f117412d = dbVar;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$sam$android_view_View_OnClickListener$0", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        this.f117412d.invoke(view);
                        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$sam$android_view_View_OnClickListener$0", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
                K3().setOnClickListener(new View.OnClickListener(dbVar) { // from class: com.tencent.mm.plugin.finder.profile.uic.va

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ di5.l f117412d;

                    {
                        kotlin.jvm.internal.o.g(dbVar, "function");
                        this.f117412d = dbVar;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$sam$android_view_View_OnClickListener$0", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        this.f117412d.invoke(view);
                        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$sam$android_view_View_OnClickListener$0", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
                finderProfileFollowBtn4.setTag(R.id.e7d, finderProfileFollowBtnTv4.getText());
                finderProfileFollowBtn4.post(new cb(this));
            }
        }
        new Handler(Looper.getMainLooper()).postDelayed(new c8(this), 300L);
        c4();
    }

    public final void e4() {
        j2 j2Var = (j2) n2.f117144s.get(getUsername());
        if (j2Var == null) {
            j2Var = new j2(0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, Integer.MAX_VALUE, null);
        }
        int i16 = j2Var.f116959b;
        oh5.g gVar = this.f117080x;
        if (i16 > 0 && n4()) {
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(0);
        } else if (o4() || j2Var.f116958a <= 0 || !this.J1) {
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(8);
        } else {
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(0);
        }
    }

    public final void f4(boolean z16) {
        View viewFindViewById = findViewById(R.id.nup);
        View viewFindViewById2 = findViewById(R.id.p16);
        View viewFindViewById3 = findViewById(R.id.oaj);
        if (z16) {
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLoadState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLoadState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLoadState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLoadState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewFindViewById3 == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLoadState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLoadState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (viewFindViewById != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLoadState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLoadState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById2 != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLoadState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLoadState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById3 == null) {
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal6 = je0.c.f279565a;
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(viewFindViewById3, arrayList6.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLoadState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLoadState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final al2 getContextObj() {
        return (al2) this.I1.getValue();
    }

    public final n2 getDataUic() {
        return (n2) this.S1.getValue();
    }

    public final b32.s1 getProfileContact() {
        return b32.h.f11556a.b(getUsername());
    }

    public final String getUsername() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((n2) zVar.a((AppCompatActivity) context).a(n2.class)).getUsername();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final void h4() throws JSONException {
        JSONObject jSONObject;
        View viewFindViewById = this.f117057h.findViewById(R.id.l9k);
        String stringExtra = getIntent().getStringExtra("key_same_receive_link");
        boolean z16 = (stringExtra == null || stringExtra.length() == 0) && ((Number) ((o32.g) ((oh5.n) a20.f119168p4).getValue()).p()).intValue() == 0;
        boolean booleanExtra = getIntent().getBooleanExtra("key_enter_from_story", false);
        String stringExtra2 = getIntent().getStringExtra("key_packet_id");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = getIntent().getStringExtra("key_extra_info");
        String str = stringExtra3 != null ? stringExtra3 : "";
        StringBuilder sb6 = new StringBuilder("[handleLuckMoneyCoverLayout] forbid:");
        oh5.g gVar = this.N1;
        sb6.append(((Boolean) ((oh5.n) gVar).getValue()).booleanValue());
        sb6.append(" redPackId:");
        sb6.append(stringExtra2);
        sb6.append(" url:");
        sb6.append(stringExtra);
        sb6.append(" extraInfo:");
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", sb6.toString(), null);
        if (z16 || ((Boolean) ((oh5.n) gVar).getValue()).booleanValue()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLuckMoneyCoverLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLuckMoneyCoverLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        TextView textView = (TextView) viewFindViewById.findViewById(R.id.l9l);
        if (textView != null) {
            com.tencent.mm.ui.oj.p0(textView.getPaint());
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObject;
        jSONObject2.put("red_cover_id", stringExtra2);
        jSONObject2.put("finderusername", getUsername());
        jSONObject2.put("red_cover_type", 1);
        jSONObject2.put("red_entrance_type", booleanExtra ? 2 : 1);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLuckMoneyCoverLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "handleLuckMoneyCoverLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setOnClickListener(new f8(stringExtra, this, jSONObject2));
        s65.a1.h(viewFindViewById, new g8(this, jSONObject2));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i4(java.lang.String r8) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.lb.i4(java.lang.String):void");
    }

    public final void j4() {
        b32.s1 profileContact = getProfileContact();
        if (profileContact == null) {
            return;
        }
        com.tencent.mm.ui.oj.o0(U3().getPaint(), 0.8f);
        B4();
        oh5.g gVar = this.L;
        ((TableLayout) ((oh5.n) gVar).getValue()).setOnClickListener(new m8(this, profileContact));
        ((TableLayout) ((oh5.n) gVar).getValue()).setOnLongClickListener(new q8(this, profileContact));
        ((ImageView) ((oh5.n) this.f117068r).getValue()).setOnClickListener(new r8(profileContact, this));
        TextView textViewU3 = U3();
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = this.f117057h.getContext();
        String strJ0 = profileContact.J0();
        ((w90.e) xVar).getClass();
        textViewU3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strJ0));
        ((WeImageView) ((oh5.n) this.f117066q).getValue()).setVisibility(8);
    }

    public final void l4() {
        ((WeImageView) ((oh5.n) this.N).getValue()).post(new w8(this));
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        i0 i0Var = (i0) zVar.a((AppCompatActivity) context).e(i0.class);
        if (i0Var != null) {
            i0Var.N3().post(new c0(i0Var));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4(java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.lb.m4(java.lang.String):void");
    }

    public final boolean n4() {
        return o4() || ((Boolean) a20.f118939a.q0().p()).booleanValue();
    }

    public final boolean o4() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelf()) {
            Activity context2 = getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (((n2) zVar2.a((AppCompatActivity) context2).a(n2.class)).isSelfFlag()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException, Resources.NotFoundException, NoSuchAlgorithmException {
        String path;
        int i18;
        super.onActivityResult(i16, i17, intent);
        if (intent == null) {
            return;
        }
        String strB = "";
        if (i16 == 100) {
            rj.l lVar = n2.f117144s;
            j2 j2Var = (j2) lVar.get(getUsername());
            if (j2Var == null) {
                j2Var = new j2(0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, Integer.MAX_VALUE, null);
            }
            byte[] byteArrayExtra = intent.getByteArrayExtra("KEY_FINDER_LIVE_NOTICE_INFO");
            if (byteArrayExtra != null) {
                rv1 rv1Var = new rv1();
                rv1Var.parseFrom(byteArrayExtra);
                if (ah0.v.y((int) rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L), 8192) || rv1Var.getInteger(14) == 0) {
                    rv1 rv1Var2 = j2Var.f116962e;
                    if ((rv1Var2 != null ? rv1Var2.getInteger(0) : Integer.MAX_VALUE) > rv1Var.getInteger(0)) {
                        j2Var.f116962e = rv1Var;
                    }
                }
            }
            lVar.put(getUsername(), j2Var);
            t4("onSceneEnd:[NetSceneCreateLiveNotice]", "");
            return;
        }
        oh5.f0 f0Var = null;
        switch (i16) {
            case 10006:
                Uri data = intent.getData();
                if (data != null && (path = data.getPath()) != null) {
                    strB = path;
                }
                if (strB.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderProfileHeaderUIC", "filePath is null.try to getResultPhotoPath.", null);
                    j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                    Context applicationContext = getActivity().getApplicationContext();
                    String str = com.tencent.mm.plugin.finder.assist.j9.f96809j;
                    ((i70.e) oVar).getClass();
                    strB = com.tencent.mm.pluginsdk.ui.tools.g7.b(applicationContext, intent, str);
                    kotlin.jvm.internal.o.f(strB, "getResultPhotoPath(...)");
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "filePath[" + strB + "] " + intent, null);
                if (strB.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderProfileHeaderUIC", "filePath is null.", null);
                    return;
                }
                AppCompatActivity context = getActivity();
                byte[] bytes = (strB + System.currentTimeMillis()).getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                String strG = rj.k.g(bytes);
                kotlin.jvm.internal.o.f(strG, "getMessageDigest(...)");
                ((w00.e) bv4.n0.c(w00.e.class)).getClass();
                kotlin.jvm.internal.o.g(context, "context");
                intent.setClass(context, FinderCropAvatarUI.class);
                intent.putExtra("key_crop_style", 1);
                intent.putExtra("key_crop_source", 2);
                intent.putExtra("key_source_img_path", strB);
                intent.putExtra("key_result_file_name", strG);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(10008);
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterCropAvatarUIFromProfile", "(Landroid/app/Activity;Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                return;
            case CdnLogic.kMediaTypeFavoriteBigFile /* 10007 */:
                j70.o oVar2 = (j70.o) bv4.n0.c(j70.o.class);
                Context applicationContext2 = getActivity().getApplicationContext();
                String str2 = com.tencent.mm.plugin.finder.assist.j9.f96809j;
                ((i70.e) oVar2).getClass();
                String strB2 = com.tencent.mm.pluginsdk.ui.tools.g7.b(applicationContext2, intent, str2);
                if (strB2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderProfileHeaderUIC", "filePath is null.", null);
                    return;
                }
                Intent intent2 = new Intent();
                intent2.putExtra("CropImageMode", 1);
                intent2.putExtra("CropImage_ImgPath", strB2);
                byte[] bytes2 = (strB2 + System.currentTimeMillis()).getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
                String strG2 = rj.k.g(bytes2);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str2);
                kotlin.jvm.internal.o.d(strG2);
                sb6.append(strG2);
                intent2.putExtra("CropImage_OutputPath", sb6.toString());
                intent2.setClassName(getActivity(), "com.tencent.mm.ui.tools.CropImageNewUI");
                Activity context2 = getContext();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(10008);
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.k(context2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "onActivityResult", "(IILandroid/content/Intent;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                return;
            case 10008:
                String stringExtra = intent.getStringExtra("key_result_img_path");
                if (stringExtra == null || !com.tencent.mm.vfs.w6.k(stringExtra)) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderProfileHeaderUIC", "ERROR! filePath=" + stringExtra, null);
                    return;
                }
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MY_FINDER_LOCAL_COVER_IMG_STRING_SYNC, stringExtra);
                ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
                im2.e0 e0Var = im2.e0.f270956a;
                String userName = getUsername();
                aa aaVar = new aa(this);
                kotlin.jvm.internal.o.g(userName, "userName");
                im2.e0.f270957b.b(new im2.j0(stringExtra, userName), aaVar);
                return;
            case 10009:
                b32.g gVar = b32.h.f11556a;
                b32.s1 s1VarB = gVar.b(np2.c.e(getContext()));
                String stringExtra2 = intent.getStringExtra("Country");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                String stringExtra3 = intent.getStringExtra("Contact_Province");
                if (stringExtra3 == null) {
                    stringExtra3 = "";
                }
                String stringExtra4 = intent.getStringExtra("Contact_City");
                if (stringExtra4 == null) {
                    stringExtra4 = "";
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "countryCode " + stringExtra2 + " provinceCode" + stringExtra3 + " cityCode" + stringExtra4, null);
                if (kotlin.jvm.internal.o.b(stringExtra2, "unshow")) {
                    k12.b bVar = k12.b.f285577e;
                    String str3 = s1VarB != null ? s1VarB.field_username : null;
                    if (str3 == null) {
                        str3 = "";
                    }
                    q12.b bVarT = k12.a.T(bVar, str3, false, 2, null);
                    int i19 = (bVarT != null ? bVarT.field_extFlag : 0) & (-5);
                    String str4 = s1VarB != null ? s1VarB.field_username : null;
                    if (str4 == null) {
                        str4 = "";
                    }
                    q12.c cVar = new q12.c(str4);
                    cVar.field_extFlag = i19;
                    bVar.P2(cVar, q12.j.f332234p);
                    i18 = 1;
                } else {
                    i18 = 0;
                    strB = stringExtra2;
                }
                if (s1VarB != null) {
                    au0 au0Var = s1VarB.field_extInfo;
                    if (au0Var != null) {
                        au0Var.set(0, strB);
                        au0Var.set(1, stringExtra3);
                        au0Var.set(2, stringExtra4);
                        f0Var = oh5.f0.f319900a;
                    }
                    if (f0Var == null) {
                        au0 au0Var2 = new au0();
                        s1VarB.field_extInfo = au0Var2;
                        au0Var2.set(0, strB);
                        s1VarB.field_extInfo.set(1, stringExtra3);
                        s1VarB.field_extInfo.set(2, stringExtra4);
                    }
                    gVar.o(s1VarB);
                }
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                k32.q0.f286042e.v(strB, stringExtra3, stringExtra4, i18, null, getUsername());
                return;
            case 10010:
                if (intent.getBooleanExtra("NEED_REFRESH_CONTACT", false)) {
                    I3();
                }
                if (intent.getBooleanExtra("NEED_REFRESH_AVATAR", false)) {
                    B4();
                    return;
                }
                return;
            case CdnLogic.kMediaTypeBeatificFile /* 10011 */:
                if (i17 != 1000) {
                    if (i17 != 1001) {
                        return;
                    }
                    this.B1 = true;
                    I3();
                    return;
                }
                String stringExtra5 = intent.getStringExtra("ACTIVITY_RESULT_REMOVE_NOTICE_KEY");
                if (stringExtra5 != null) {
                    if (!(stringExtra5.length() > 0)) {
                        stringExtra5 = null;
                    }
                    if (stringExtra5 != null) {
                        com.tencent.mm.plugin.finder.profile.widget.b4 b4Var = this.f117077v1;
                        if (b4Var == null) {
                            kotlin.jvm.internal.o.o("moreLiveListWidget");
                            throw null;
                        }
                        b4Var.f(stringExtra5);
                        I3();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        boolean z16;
        com.tencent.mm.plugin.finder.profile.w wVar = this.A1;
        boolean z17 = false;
        if (wVar != null) {
            FinderProfilePoiDrawer finderProfilePoiDrawer = wVar.f117588g;
            if (finderProfilePoiDrawer != null && finderProfilePoiDrawer.q()) {
                FinderProfilePoiDrawer finderProfilePoiDrawer2 = wVar.f117588g;
                if (finderProfilePoiDrawer2 != null) {
                    RecyclerViewDrawer.o(finderProfilePoiDrawer2, false, 1, null);
                }
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                z17 = true;
            }
        }
        if (z17) {
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws JSONException, Resources.NotFoundException {
        rg0.j1.d().a(3736, this);
        rg0.j1.d().a(6653, this);
        rg0.j1.d().a(7289, this);
        rg0.j1.d().a(r41.e.CTRL_INDEX, this);
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).N.b(106, this.W1);
        this.G1 = getIntent().getLongExtra("finder_read_feed_id", 0L);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_FINDER_LIVE_NOTICE_INFO");
        if (byteArrayExtra != null) {
            rj.l lVar = n2.f117144s;
            j2 j2Var = (j2) lVar.get(getUsername());
            if (j2Var == null) {
                j2 j2Var2 = new j2(0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, Integer.MAX_VALUE, null);
                rv1 rv1Var = new rv1();
                j2Var2.f116962e = rv1Var;
                rv1Var.parseFrom(byteArrayExtra);
                lVar.put(getUsername(), j2Var2);
            } else {
                rv1 rv1Var2 = new rv1();
                rv1Var2.parseFrom(byteArrayExtra);
                rv1 rv1Var3 = j2Var.f116962e;
                if ((rv1Var3 != null ? rv1Var3.getInteger(0) : Integer.MAX_VALUE) > rv1Var2.getInteger(0)) {
                    j2Var.f116962e = rv1Var2;
                } else {
                    StringBuilder sb6 = new StringBuilder("use existInfo.finderLiveNoticInfo. [");
                    rv1 rv1Var4 = j2Var.f116962e;
                    sb6.append(rv1Var4 != null ? Integer.valueOf(rv1Var4.getInteger(0)) : null);
                    sb6.append(", ");
                    sb6.append(rv1Var2.getInteger(0));
                    sb6.append(']');
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", sb6.toString(), null);
                }
            }
        }
        if (getIntent().hasExtra("key_extra_info") && !getIntent().hasExtra("key_enter_source_info")) {
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            if (jzVar != null) {
                jzVar.f4(0L, getUsername());
            }
        }
        this.B1 = getIntent().getBooleanExtra("KEY_FINDER_PROFILE_UI_AFTER_SHOW_NOTICE_LIST", false);
        String stringExtra = getIntent().getStringExtra("KEY_FINDER_PROFILE_UI_REF_PAGE_TYPE");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.C1 = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KEY_FINDER_PROFILE_UI_REQUEST_LIST_POSITION");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.D1 = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("key_enter_qrcode");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        View header = this.f117057h;
        kotlin.jvm.internal.o.f(header, "header");
        this.f117067q1 = new com.tencent.mm.plugin.finder.profile.widget.d0(header, getActivity(), getContextObj());
        this.f117069r1 = new com.tencent.mm.plugin.finder.profile.widget.z1(header, getActivity());
        this.f117071s1 = new com.tencent.mm.plugin.finder.profile.widget.i2(header, getActivity());
        this.f117073t1 = new com.tencent.mm.plugin.finder.profile.widget.q(header, getActivity());
        String username = getUsername();
        AppCompatActivity activity = getActivity();
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean zIsSelf = ((n2) zVar.a((AppCompatActivity) context2).a(n2.class)).isSelf();
        al2 contextObj = getContextObj();
        rj.l lVar2 = n2.f117144s;
        yc2.m1 m1Var = yc2.m1.f434097d;
        com.tencent.mm.plugin.finder.profile.widget.b4 b4Var = new com.tencent.mm.plugin.finder.profile.widget.b4(username, activity, zIsSelf, contextObj, 101, false, false, lVar2, "temp_5", stringExtra3);
        b4Var.f117651x = new n9(b4Var, this);
        this.f117077v1 = b4Var;
        com.tencent.mm.plugin.finder.profile.widget.s1 s1Var = new com.tencent.mm.plugin.finder.profile.widget.s1(header, getActivity(), getContextObj(), false, lVar2, "temp_5", stringExtra3);
        s1Var.f117855h = new o9(this);
        s1Var.D = getFragmentMode();
        this.f117075u1 = s1Var;
        this.f117079w1 = new com.tencent.mm.plugin.finder.profile.widget.o2(header, getActivity(), getContextObj());
        this.f117082x1 = new com.tencent.mm.plugin.finder.profile.widget.u(header, getActivity());
        this.f117085y1 = new com.tencent.mm.plugin.finder.profile.widget.k0(header, getActivity());
        this.f117087z1 = new com.tencent.mm.plugin.finder.profile.widget.d2(header, getActivity(), o4());
        if (!getIntent().getBooleanExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", false)) {
            com.tencent.mm.plugin.finder.profile.widget.z1 z1Var = this.f117069r1;
            if (z1Var == null) {
                kotlin.jvm.internal.o.o("mediaEntrance");
                throw null;
            }
            getProfileContact();
            AppCompatActivity appCompatActivity = z1Var.f117959a;
            String stringExtra4 = appCompatActivity.getIntent().getStringExtra("key_biz_username");
            if (stringExtra4 != null) {
                if (!((stringExtra4.length() > 0) && !kotlin.jvm.internal.o.b("null", stringExtra4))) {
                    stringExtra4 = null;
                }
                if (stringExtra4 != null) {
                    Intent intent = new Intent();
                    fz.e(jz.f126821y1, z1Var.f117959a, intent, 0L, null, 0, 0, false, 0, 252, null);
                    intent.putExtra("Contact_User", stringExtra4);
                    intent.putExtra("Contact_Scene", 213);
                    intent.putExtra("force_get_contact", true);
                    intent.putExtra("key_use_new_contact_profile", true);
                    intent.putExtra("biz_profile_tab_type", 1);
                    oq4.l.j(appCompatActivity, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
                    ah0.v.T(0L, new com.tencent.mm.plugin.finder.profile.widget.t1(z1Var));
                }
            }
        }
        oh5.g gVar = this.f117058i;
        ((FrameLayout) ((oh5.n) gVar).getValue()).addView(header);
        oh5.g gVar2 = this.f117060m;
        ViewGroup.LayoutParams layoutParams = ((FrameLayout) ((oh5.n) gVar2).getValue()).getLayoutParams();
        int iB = !getFragmentMode() ? fi5.d.b(getActivity().getResources().getDimension(R.dimen.ay)) : 0;
        layoutParams.height = is4.a.b(getContext(), 8) + iB;
        ((FrameLayout) ((oh5.n) gVar2).getValue()).setLayoutParams(layoutParams);
        ((FrameLayout) ((oh5.n) gVar).getValue()).setMinimumHeight(iB);
        t4("onCreate", "");
        ImageView imageView = (ImageView) ((oh5.n) this.f117068r).getValue();
        kotlin.jvm.internal.o.f(imageView, "<get-avatarIv>(...)");
        s65.a1.h(imageView, new da(this));
        TableLayout tableLayout = (TableLayout) ((oh5.n) this.L).getValue();
        kotlin.jvm.internal.o.f(tableLayout, "<get-nickNameContainer>(...)");
        s65.a1.h(tableLayout, new ea(this));
        TextView textView = (TextView) ((oh5.n) this.f117076v).getValue();
        kotlin.jvm.internal.o.f(textView, "<get-friendFollowTv>(...)");
        s65.a1.h(textView, new fa(this));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<FollowUserEvent> iListener = new IListener<FollowUserEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileHeaderUIC$onCreate$4
            {
                this.__eventId = 398763182;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FollowUserEvent event = (FollowUserEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.yd ydVar = event.f51691g;
                String str = ydVar != null ? ydVar.f214635a : null;
                lb lbVar = this.f116528d;
                if (!kotlin.jvm.internal.o.b(str, lbVar.getUsername())) {
                    return false;
                }
                ah0.v.V(new ga(lbVar));
                return false;
            }
        };
        this.M1 = iListener;
        iListener.alive();
        com.tencent.mm.plugin.finder.profile.widget.s1 s1Var2 = this.f117075u1;
        if (s1Var2 == null) {
            kotlin.jvm.internal.o.o("liveWidget");
            throw null;
        }
        s1Var2.k(getUsername());
        W3().B0.setVisibility(8);
        d05.u uVar = d05.u.f207372a;
        ((wd2.p4) ((pp2.n7) uVar.c(getActivity()).c(pp2.n7.class))).f391031p = new ha(this);
        ((wd2.p4) ((pp2.n7) uVar.c(getActivity()).c(pp2.n7.class))).f391032q = new ia();
        ((wd2.p4) ((pp2.n7) uVar.c(getActivity()).c(pp2.n7.class))).f391030o = new ja(this);
        boolean zIsSelf2 = ((n2) uVar.b(getContext()).a(n2.class)).isSelf();
        boolean zIsSelfFlag = ((n2) uVar.b(getContext()).a(n2.class)).isSelfFlag();
        com.tencent.mm.plugin.finder.profile.widget.q qVar = this.f117073t1;
        if (qVar == null) {
            kotlin.jvm.internal.o.o("activityWidget");
            throw null;
        }
        String username2 = getUsername();
        kotlin.jvm.internal.o.g(username2, "username");
        com.tencent.mm.ui.oj.o0(((TextView) ((oh5.n) qVar.f117813d).getValue()).getPaint(), 0.8f);
        qVar.b().setOnClickListener(new com.tencent.mm.plugin.finder.profile.widget.o(username2, qVar));
        com.tencent.mm.plugin.finder.profile.widget.o2 o2Var = this.f117079w1;
        if (o2Var == null) {
            kotlin.jvm.internal.o.o("redPackWidget");
            throw null;
        }
        ah0.v.x(com.tencent.mm.plugin.finder.extension.reddot.k9.E, o2Var.f117788a, new com.tencent.mm.plugin.finder.profile.widget.n2(o2Var, zIsSelf2, zIsSelfFlag));
        if (!o4() || getFragmentMode()) {
            return;
        }
        Activity context3 = getContext();
        kotlin.jvm.internal.o.g(context3, "context");
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        kc kcVar = (kc) zVar.a((AppCompatActivity) context3).a(kc.class);
        kcVar.getClass();
        bv4.m mVarC = bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        if (!w00.e.tb((w00.e) mVarC, false, 1, null)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderProfilePostBannerUIC", "[handlePostBanner] not show, can't show post entrance", null);
            return;
        }
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderProfilePostBannerUIC", "[handlePostBanner] not show, teen mode", null);
            return;
        }
        Activity context4 = kcVar.getContext();
        bv4.m mVarC2 = bv4.n0.c(l00.e.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        int iW4 = l00.e.W4((l00.e) mVarC2, context4, null, 2, null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfilePostBannerUIC", "[checkAccountState] userState:" + iW4, null);
        if (!((iW4 == 1 || iW4 == 4 || iW4 == 6) ? false : true)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderProfilePostBannerUIC", "[handlePostBanner] not show, account state not ok", null);
            return;
        }
        j2 j2Var3 = (j2) lVar2.get(kcVar.getUsername());
        oh5.l lVar3 = j2Var3 != null ? j2Var3.f116982y : null;
        if (lVar3 != null) {
            if (!(nt0.kc.c() - ((Number) lVar3.f319908e).longValue() <= 300000)) {
                lVar3 = null;
            }
            if (lVar3 != null) {
                StringBuilder sb7 = new StringBuilder("[handlePostBanner] valid cache, scene:");
                e41 e41Var = (e41) lVar3.f319907d;
                sb7.append(e41Var.getInteger(1));
                com.tencent.mm.sdk.platformtools.m2.j("FinderProfilePostBannerUIC", sb7.toString(), null);
                kcVar.C3(e41Var);
            }
        }
        Activity context5 = kcVar.getContext();
        kotlin.jvm.internal.o.g(context5, "context");
        if (!(context5 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context5).a(jz.class)).J3();
        d41 d41Var = new d41();
        d41Var.set(1, g32.i4.f235504a.b(21903, al2VarJ3));
        d41Var.set(4, np2.c.e(context5));
        com.tencent.mm.modelbase.l lVar4 = new com.tencent.mm.modelbase.l();
        lVar4.f66577d = 21903;
        lVar4.f66576c = "/cgi-bin/micromsg-bin/findergetposttips";
        lVar4.f66574a = d41Var;
        lVar4.f66575b = new e41();
        com.tencent.mm.modelbase.o oVarA = lVar4.a();
        com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((pp2.b5) bv4.n0.c(pp2.b5.class))).aa();
        iVarAa.k(oVarA);
        ma5.g gVarJ = iVarAa.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        ah0.v.S(gVarJ, new gc(kcVar));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        IListener iListener = this.M1;
        if (iListener != null) {
            iListener.dead();
        }
        com.tencent.mm.plugin.finder.profile.widget.s1 s1Var = this.f117075u1;
        if (s1Var == null) {
            kotlin.jvm.internal.o.o("liveWidget");
            throw null;
        }
        rg0.j1.d().s(6276, s1Var.f117847J);
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).N.i(106, this.W1);
        rg0.j1.d().s(3736, this);
        rg0.j1.d().s(6653, this);
        rg0.j1.d().s(7289, this);
        rg0.j1.d().s(r41.e.CTRL_INDEX, this);
        kotlinx.coroutines.q2 q2Var = this.V1;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        zo.p pVar = this.P1;
        if (pVar != null) {
            pVar.e();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        this.D1 = "";
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws Resources.NotFoundException {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelf();
        com.tencent.mm.plugin.finder.profile.widget.k0 k0Var = this.f117085y1;
        if (k0Var == null) {
            kotlin.jvm.internal.o.o("followMore");
            throw null;
        }
        String username = getUsername();
        kotlin.jvm.internal.o.g(username, "username");
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f118949a9).getValue()).p()).intValue() != 0 || ((Number) ((o32.g) ((oh5.n) a20.Z8).getValue()).p()).intValue() != 0) {
            e52.d dVar = new e52.d();
            dVar.f218664b = new g32.j(username, null, 2);
            dVar.f218665c = new e52.b(com.tencent.mm.plugin.finder.profile.widget.g0.f117701d);
            dVar.f218674a = new com.tencent.mm.plugin.finder.profile.widget.i0(k0Var, null);
            k0Var.f117745e.a(dVar);
        }
        J3();
        pp2.c9.X(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), "FinderProfileBanner", null, 2, null);
        com.tencent.mm.plugin.finder.profile.widget.q qVar = this.f117073t1;
        if (qVar == null) {
            kotlin.jvm.internal.o.o("activityWidget");
            throw null;
        }
        qVar.c("onResume", getUsername(), this.R1);
        if (o4()) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            if (((wd2.p4) ((pp2.n7) zVar.a(activity).c(pp2.n7.class))).f391028m == null) {
                d05.e.launch$default(this, null, null, new ka(null), 3, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 sceneBase) {
        mo4 mo4Var;
        kotlin.jvm.internal.o.g(sceneBase, "sceneBase");
        Fragment fragment = getFragment();
        if ((fragment != null && fragment.isDetached()) || getActivity().isFinishing()) {
            return;
        }
        if (i16 != 0 || i17 != 0) {
            int type = sceneBase.getType();
            if (type != 372) {
                if (type != 7289) {
                    return;
                }
                AppCompatActivity activity = getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                ((vi2.p4) d05.z.f207384a.a(activity).a(vi2.p4.class)).onSceneEnd(i16, i17, str, sceneBase);
                return;
            }
            com.tencent.mm.plugin.finder.profile.widget.d0 d0Var = this.f117067q1;
            if (d0Var == null) {
                kotlin.jvm.internal.o.o("enterpriseAdd");
                throw null;
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var = d0Var.f117667d;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            d0Var.f117671h = false;
            tw4.u7.m(getActivity().getApplicationContext(), getActivity().getResources().getString(R.string.cnc));
            return;
        }
        int type2 = sceneBase.getType();
        if (type2 != 372) {
            if (type2 != 7289) {
                return;
            }
            com.tencent.mm.network.v0 reqResp = sceneBase.getReqResp();
            com.tencent.mm.modelbase.o oVar = reqResp instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp : null;
            Object obj = oVar != null ? oVar.f66621b.f66604a : null;
            ic2 ic2Var = obj instanceof ic2 ? (ic2) obj : null;
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((wd2.p4) ((pp2.n7) d05.z.f207384a.a(activity2).c(pp2.n7.class))).D3(ic2Var);
            AppCompatActivity activity3 = getActivity();
            kotlin.jvm.internal.o.g(activity3, "activity");
            ((FinderProfileUiStyleUIC) d05.z.f207384a.a(activity3).a(FinderProfileUiStyleUIC.class)).C3(getUsername(), true);
            AppCompatActivity activity4 = getActivity();
            kotlin.jvm.internal.o.g(activity4, "activity");
            ((vi2.p4) d05.z.f207384a.a(activity4).a(vi2.p4.class)).onSceneEnd(i16, i17, str, sceneBase);
            return;
        }
        o60.v vVar = sceneBase instanceof o60.v ? (o60.v) sceneBase : null;
        if (vVar == null) {
            return;
        }
        com.tencent.mm.plugin.finder.profile.widget.d0 d0Var2 = this.f117067q1;
        if (d0Var2 == null) {
            kotlin.jvm.internal.o.o("enterpriseAdd");
            throw null;
        }
        ox0.e0 e0Var = (ox0.e0) vVar;
        com.tencent.mm.modelbase.o oVar2 = e0Var.f322860e;
        if (!(oVar2 instanceof com.tencent.mm.modelbase.o)) {
            oVar2 = null;
        }
        com.tencent.mm.protobuf.f fVar = oVar2 != null ? oVar2.f66620a.f66594a : null;
        pk5 pk5Var = fVar instanceof pk5 ? (pk5) fVar : null;
        if ((pk5Var == null || (mo4Var = pk5Var.f407420h) == null || mo4Var.f405053d != 1) ? false : true) {
            ok5 ok5Var = e0Var.f322862g;
            if (ok5Var != null) {
                String str2 = ok5Var.f406625d;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                boolean z17 = (str2 == null ? "" : str2).length() > 0;
                AppCompatActivity appCompatActivity = d0Var2.f117664a;
                if (z17) {
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
                    Intent intent = new Intent();
                    vj.p.b(intent, ok5Var, 161);
                    if (d3VarN != null && !d3VarN.u2()) {
                        intent.putExtra("Contact_IsLBSFriend", true);
                    }
                    oq4.l.j(appCompatActivity, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
                } else {
                    co.a.makeText(appCompatActivity.getApplicationContext(), R.string.f0l, 0).show();
                }
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = d0Var2.f117667d;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            d0Var2.f117671h = false;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        ws2 ws2Var;
        super.onStart();
        if (this.Q1) {
            this.V1 = kotlinx.coroutines.l.d(getMainScope(), null, null, new e7(this, null), 3, null);
            cl2.f0 f0VarA = cl2.g0.f24678a.a(getUsername());
            if (f0VarA != null && (ws2Var = f0VarA.f24675c) != null) {
                Activity context = getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                TabLayout tabLayout = ((FinderProfileTabUIC) zVar.a((AppCompatActivity) context).a(FinderProfileTabUIC.class)).f125649g;
                if (tabLayout != null) {
                    tabLayout.postDelayed(new y6(this, ws2Var), 200L);
                }
            }
        } else {
            I3();
            J3();
        }
        this.Q1 = false;
    }

    public final boolean p4() {
        return ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
    }

    public final void q4() {
        yi2 yi2Var;
        FinderJumpInfo finderJumpInfo;
        Object next;
        rj.l lVar = n2.f117144s;
        j2 j2Var = (j2) lVar.get(getUsername());
        wq4.uc ucVar = null;
        kt2 kt2Var = j2Var != null ? j2Var.D : null;
        a20 a20Var = a20.f118939a;
        int i16 = 8;
        if (((Boolean) ((o32.g) ((oh5.n) a20.K0).getValue()).p()).booleanValue()) {
            if ((kt2Var != null && kt2Var.getInteger(1) == 1) && kotlin.jvm.internal.o.b(np2.c.e(getContext()), getUsername())) {
                Activity context = getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelfFlag()) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "protect mode time " + kt2Var.getLong(0), null);
                    W3().f429191a0.setVisibility(0);
                    W3().f429216n.setVisibility(8);
                    W3().f429195c0.setText(getContext().getString(R.string.nr4, DateFormat.format(getContext().getString(R.string.fcl), kt2Var.getLong(0) * 1000)));
                    W3().f429193b0.setOnClickListener(new sa(this));
                    return;
                }
            }
        }
        W3().f429191a0.setVisibility(8);
        j2 j2Var2 = (j2) lVar.get(getUsername());
        if (j2Var2 == null || (yi2Var = j2Var2.f116976s) == null || (finderJumpInfo = (FinderJumpInfo) yi2Var.getCustom(0)) == null) {
            return;
        }
        LinkedList<w26> style = finderJumpInfo.getStyle();
        if (style != null) {
            Iterator<T> it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((w26) next).getInteger(2) == 25) {
                        break;
                    }
                }
            }
            w26 w26Var = (w26) next;
            if (w26Var != null) {
                ucVar = (wq4.uc) w26Var.getCustom(33);
            }
        }
        if (ucVar != null) {
            String string = ucVar.getString(1);
            if (!(string == null || string.length() == 0)) {
                WeImageView weImageView = W3().f429218o;
                if (finderJumpInfo.getJumpinfo_type() != 0 && finderJumpInfo.getJumpinfo_type() != 8) {
                    i16 = 0;
                }
                weImageView.setVisibility(i16);
                W3().f429222q.setText(ucVar.getString(1));
                int integer = ucVar.getInteger(3);
                int i17 = (integer == 1 || integer != 2) ? R.raw.icons_outlined_error : R.raw.icons_outlined_info;
                if (i17 > 0) {
                    W3().f429220p.setImageResource(i17);
                    WeImageView weImageView2 = W3().f429220p;
                    int integer2 = ucVar.getInteger(3);
                    weImageView2.setIconColor(getColor((integer2 == 1 || integer2 != 2) ? R.color.Red_100 : R.color.FG_1));
                }
                RoundCornerRelativeLayout roundCornerRelativeLayout = W3().f429216n;
                fk2.x1 x1Var = fk2.x1.f230685a;
                kotlin.jvm.internal.o.d(roundCornerRelativeLayout);
                oh5.l lVar2 = new oh5.l("author_finder_username", getUsername());
                JSONObject json = finderJumpInfo.toJSON();
                json.remove("ext_info");
                json.remove("style");
                fk2.x1.l(x1Var, roundCornerRelativeLayout, "dispute_banner", 0, 0, ph5.c1.j(lVar2, new oh5.l("jump_info", json.toString())), null, 44, null);
                int integer3 = ucVar.getInteger(3);
                roundCornerRelativeLayout.setBackgroundColor(getColor((integer3 == 1 || integer3 != 2) ? R.color.Red_Alpha_0_1 : com.tencent.mm.ui.oj.C() ? R.color.v : R.color.BW_97));
                roundCornerRelativeLayout.setRadius(getDimension(R.dimen.dv));
                roundCornerRelativeLayout.setVisibility(0);
                roundCornerRelativeLayout.setOnClickListener(new ta(this, finderJumpInfo));
                return;
            }
        }
        W3().f429216n.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r4(boolean r36, int r37) {
        /*
            r35 = this;
            rj.l r0 = com.tencent.mm.plugin.finder.profile.uic.n2.f117144s
            rj.l r0 = com.tencent.mm.plugin.finder.profile.uic.n2.f117144s
            java.lang.String r1 = r35.getUsername()
            java.lang.Object r0 = r0.get(r1)
            com.tencent.mm.plugin.finder.profile.uic.j2 r0 = (com.tencent.mm.plugin.finder.profile.uic.j2) r0
            if (r0 != 0) goto L4b
            com.tencent.mm.plugin.finder.profile.uic.j2 r0 = new com.tencent.mm.plugin.finder.profile.uic.j2
            r1 = r0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 2147483647(0x7fffffff, float:NaN)
            r34 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
        L4b:
            wq4.dt2 r1 = r0.A
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L57
            boolean r1 = r1.f397619d
            if (r1 != r2) goto L57
            r1 = r2
            goto L58
        L57:
            r1 = r3
        L58:
            if (r1 == 0) goto L78
            com.tencent.mm.plugin.finder.view.CollapsibleTextView r1 = r35.Q3()
            r1.setExpand(r3)
            com.tencent.mm.plugin.finder.view.CollapsibleTextView r1 = r35.Q3()
            r1.setBtnVisible(r2)
            com.tencent.mm.plugin.finder.view.CollapsibleTextView r1 = r35.Q3()
            wq4.dt2 r0 = r0.A
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.f397620e
            goto L74
        L73:
            r0 = 0
        L74:
            r1.setText(r0)
            goto La2
        L78:
            b32.s1 r0 = r35.getProfileContact()
            if (r0 == 0) goto L8e
            java.lang.String r0 = r0.field_signature
            if (r0 == 0) goto L8e
            int r0 = r0.length()
            if (r0 != 0) goto L8a
            r0 = r2
            goto L8b
        L8a:
            r0 = r3
        L8b:
            if (r0 != 0) goto L8e
            goto L8f
        L8e:
            r2 = r3
        L8f:
            if (r2 == 0) goto La2
            b32.s1 r0 = r35.getProfileContact()
            kotlin.jvm.internal.o.d(r0)
            r1 = r35
            r2 = r36
            r3 = r37
            r1.w4(r0, r3, r2)
            goto La4
        La2:
            r1 = r35
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.lb.r4(boolean, int):void");
    }

    public final void s4() {
        View view = this.f117057h;
        View viewFindViewById = view.findViewById(R.id.l9k);
        View viewFindViewById2 = view.findViewById(R.id.kfn);
        View viewFindViewById3 = view.findViewById(R.id.kfh);
        View viewFindViewById4 = view.findViewById(R.id.kff);
        com.tencent.mm.plugin.finder.profile.widget.o2 o2Var = this.f117079w1;
        if (o2Var == null) {
            kotlin.jvm.internal.o.o("redPackWidget");
            throw null;
        }
        if ((o2Var.f117791d.getVisibility() == 0) || viewFindViewById.getVisibility() == 0) {
            if (viewFindViewById2.getVisibility() == 0 || viewFindViewById3.getVisibility() == 0 || viewFindViewById4.getVisibility() == 0) {
                View viewFindViewById5 = view.findViewById(R.id.la4);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById5, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "refreshDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById5.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "refreshDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById6 = view.findViewById(R.id.l9j);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById6, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "refreshDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById6.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "refreshDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById7 = view.findViewById(R.id.l9j);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById7, arrayList3.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "refreshDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById7.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC", "refreshDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (view.findViewById(R.id.l_a).getVisibility() == 8) {
                view.setPadding(0, 0, 0, ((View) ((oh5.n) this.f117065p1).getValue()).getVisibility() == 0 ? getActivity().getResources().getDimensionPixelSize(R.dimen.c9) : getActivity().getResources().getDimensionPixelSize(R.dimen.cz));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:418:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x0779  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x08fb  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x09c0  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x09d3  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0a38  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x0a3c  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x0a3f  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x0a69  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x0a71  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x0af0  */
    /* JADX WARN: Removed duplicated region for block: B:756:0x0f5c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t4(java.lang.String r61, java.lang.String r62) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3966
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.lb.t4(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:244:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x02bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u4(wq4.ws2 r20, boolean r21) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 903
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.lb.u4(wq4.ws2, boolean):void");
    }

    public final void v4(String str, String str2) {
        if (kotlin.jvm.internal.o.b(str, this.T1)) {
            return;
        }
        this.T1 = str;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        StringBuilder sb6 = new StringBuilder("0,1,");
        sb6.append(str);
        sb6.append(",0,");
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        g0Var.kvStat(21172, sb6.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.StringBuilder w4(b32.s1 r12, int r13, boolean r14) throws android.content.res.Resources.NotFoundException {
        /*
            r11 = this;
            java.lang.String r0 = r12.field_signature
            java.lang.String r1 = ""
            if (r0 != 0) goto L7
            r0 = r1
        L7:
            r2 = 0
            if (r14 == 0) goto L1b
            com.tencent.mm.plugin.finder.profile.uic.f6 r3 = r11.F1
            if (r3 == 0) goto L11
            java.lang.String r3 = r3.f116751a
            goto L12
        L11:
            r3 = r2
        L12:
            boolean r3 = kotlin.jvm.internal.o.b(r3, r0)
            if (r3 == 0) goto L1b
            com.tencent.mm.plugin.finder.profile.uic.f6 r0 = r11.F1
            goto L2f
        L1b:
            if (r14 != 0) goto L2e
            com.tencent.mm.plugin.finder.profile.uic.f6 r3 = r11.E1
            if (r3 == 0) goto L24
            java.lang.String r3 = r3.f116751a
            goto L25
        L24:
            r3 = r2
        L25:
            boolean r0 = kotlin.jvm.internal.o.b(r3, r0)
            if (r0 == 0) goto L2e
            com.tencent.mm.plugin.finder.profile.uic.f6 r0 = r11.E1
            goto L2f
        L2e:
            r0 = r2
        L2f:
            if (r0 == 0) goto L57
            android.text.SpannableString r12 = r0.f116752b
            if (r12 == 0) goto L4b
            com.tencent.mm.plugin.finder.view.CollapsibleTextView r13 = r11.Q3()
            r13.setText(r12)
            com.tencent.mm.plugin.finder.view.w r12 = com.tencent.mm.plugin.finder.view.CollapsibleTextView.f123041x
            com.tencent.mm.plugin.finder.view.CollapsibleTextView r13 = r11.Q3()
            com.tencent.mm.plugin.finder.view.EllipsizedTextView r13 = r13.getF123043p()
            r12.a(r13)
            oh5.f0 r2 = oh5.f0.f319900a
        L4b:
            if (r2 != 0) goto L54
            com.tencent.mm.plugin.finder.view.CollapsibleTextView r12 = r11.Q3()
            r12.setText(r1)
        L54:
            java.lang.StringBuilder r12 = r0.f116753c
            return r12
        L57:
            android.app.Activity r0 = r11.getContext()
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r1 = r12.field_signature
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2131762043(0x7f101b7b, float:1.9155152E38)
            java.lang.String r0 = r0.getString(r2, r1)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            java.lang.Class<x90.x> r1 = x90.x.class
            bv4.m r1 = bv4.n0.c(r1)
            x90.x r1 = (x90.x) r1
            android.app.Activity r2 = r11.getContext()
            w90.e r1 = (w90.e) r1
            r1.getClass()
            r1 = 0
            android.text.SpannableString r1 = com.tencent.mm.pluginsdk.ui.span.a0.n(r2, r0, r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            boolean r3 = r11.p4()
            if (r3 == 0) goto La0
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131102423(0x7f060ad7, float:1.7817284E38)
            int r3 = r3.getColor(r4)
            goto Lad
        La0:
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131099680(0x7f060020, float:1.781172E38)
            int r3 = r3.getColor(r4)
        Lad:
            r6 = r3
            com.tencent.mm.plugin.finder.profile.uic.ya r10 = new com.tencent.mm.plugin.finder.profile.uic.ya
            r3 = r10
            r4 = r1
            r5 = r13
            r7 = r2
            r8 = r11
            r9 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r13 = 1
            j42.q0.f(r0, r13, r10)
            com.tencent.mm.plugin.finder.view.CollapsibleTextView r13 = r11.Q3()
            r13.setText(r1)
            com.tencent.mm.plugin.finder.view.w r13 = com.tencent.mm.plugin.finder.view.CollapsibleTextView.f123041x
            com.tencent.mm.plugin.finder.view.CollapsibleTextView r0 = r11.Q3()
            com.tencent.mm.plugin.finder.view.EllipsizedTextView r0 = r0.getF123043p()
            r13.a(r0)
            com.tencent.mm.plugin.finder.profile.uic.f6 r13 = new com.tencent.mm.plugin.finder.profile.uic.f6
            java.lang.String r12 = r12.field_signature
            java.lang.String r0 = "field_signature"
            kotlin.jvm.internal.o.f(r12, r0)
            r13.<init>(r12, r1, r2)
            if (r14 == 0) goto Le2
            r11.F1 = r13
            goto Le4
        Le2:
            r11.E1 = r13
        Le4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.lb.w4(b32.s1, int, boolean):java.lang.StringBuilder");
    }

    public final void x4() {
        S3().setVisibility(8);
        M3().setVisibility(8);
        TextView finderProfileFollowBtnTv = W3().F;
        kotlin.jvm.internal.o.f(finderProfileFollowBtnTv, "finderProfileFollowBtnTv");
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.Y7).getValue()).p()).intValue() == 1) {
            L3().setTextColor(getResources().getColor(R.color.an));
            finderProfileFollowBtnTv.setTextColor(getResources().getColor(R.color.an));
        } else {
            L3().setTextColor(getResources().getColor(R.color.FG_0_5));
            finderProfileFollowBtnTv.setTextColor(getResources().getColor(R.color.FG_0_5));
        }
    }

    public final void z4() {
        if (getFragmentMode()) {
            return;
        }
        boolean z16 = true;
        wh4 wh4VarMa = ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).ma(getUsername(), 1);
        String string = wh4VarMa != null ? wh4VarMa.getString(4) : null;
        boolean z17 = !(string == null || string.length() == 0);
        fk2.x1 x1Var = fk2.x1.f230685a;
        TextView textViewV3 = V3();
        kotlin.jvm.internal.o.f(textViewV3, "<get-playCountTv>(...)");
        oh5.l[] lVarArr = new oh5.l[4];
        AppCompatActivity context = getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        lVarArr[0] = new oh5.l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
        AppCompatActivity context2 = getActivity();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
        lVarArr[1] = new oh5.l("finder_context_id", jzVar2 != null ? jzVar2.f126832o : null);
        lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(getContextObj().getInteger(7)));
        lVarArr[3] = new oh5.l("yesterday_play_type", Integer.valueOf(z17 ? 2 : 1));
        fk2.x1.l(x1Var, textViewV3, "yesterday_play", 0, 0, ph5.c1.j(lVarArr), null, 44, null);
        String string2 = wh4VarMa != null ? wh4VarMa.getString(1) : null;
        if (string2 == null || string2.length() == 0) {
            V3().setVisibility(8);
        } else {
            V3().setText(wh4VarMa != null ? wh4VarMa.getString(1) : null);
            V3().setVisibility(0);
        }
        V3().setOnClickListener(new gb(this, wh4VarMa));
        if (z17) {
            String string3 = wh4VarMa != null ? wh4VarMa.getString(4) : null;
            if (string3 != null && string3.length() != 0) {
                z16 = false;
            }
            if (z16) {
                return;
            }
            V3().setTextColor(getContext().getColor(R.color.abw));
            V3().setPadding(getContext().getResources().getDimensionPixelOffset(R.dimen.c9), getContext().getResources().getDimensionPixelOffset(R.dimen.bl), getContext().getResources().getDimensionPixelOffset(R.dimen.c9), getContext().getResources().getDimensionPixelOffset(R.dimen.bl));
            V3().setBackgroundResource(R.drawable.au8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f117054e = oh5.h.a(new j6(this));
        this.f117055f = oh5.h.a(new pa(this));
        this.f117056g = oh5.h.a(new na(this));
        View viewInflate = com.tencent.mm.ui.ad.b(getActivity()).inflate(R.layout.b7r, (ViewGroup) null);
        this.f117057h = viewInflate;
        this.f117058i = oh5.h.a(new i9(this));
        this.f117060m = oh5.h.a(new h9(this));
        this.f117061n = oh5.h.a(new q7(this));
        this.f117062o = oh5.h.a(new j9(this));
        this.f117063p = oh5.h.a(new v9(this));
        this.f117066q = oh5.h.a(new u9(this));
        this.f117068r = oh5.h.a(new o6(this));
        this.f117070s = oh5.h.a(new jb(this));
        this.f117072t = oh5.h.a(new kb(this));
        this.f117074u = oh5.h.a(new s7(this));
        this.f117076v = oh5.h.a(new t7(this));
        this.f117078w = oh5.h.a(new j7(this));
        this.f117080x = oh5.h.a(new p9(this));
        this.f117083y = oh5.h.a(new la(this));
        this.f117086z = oh5.h.a(new k7(this));
        this.A = oh5.h.a(new z6(this));
        this.B = oh5.h.a(new a7(this));
        this.C = oh5.h.a(new b7(this));
        this.D = oh5.h.a(new c7(this));
        this.E = oh5.h.a(new x9(this));
        this.F = oh5.h.a(new y9(this));
        this.G = oh5.h.a(new w9(this));
        this.H = oh5.h.a(new l6(this));
        this.I = oh5.h.a(new m6(this));
        this.f117053J = oh5.h.a(new n6(this));
        this.K = oh5.h.a(new k6(this));
        this.L = oh5.h.a(new t9(this));
        this.M = oh5.h.a(new i7(this));
        this.N = oh5.h.a(new wa(this));
        this.P = oh5.h.a(new ra(this));
        this.Q = oh5.h.a(new qa(this));
        this.R = oh5.h.a(new p7(this));
        this.S = oh5.h.a(new o7(this));
        this.T = oh5.h.a(new n7(this));
        this.U = oh5.h.a(new m7(this));
        this.V = oh5.h.a(new q9(this));
        this.W = oh5.h.a(new g6(this));
        this.X = oh5.h.a(new i6(this));
        this.Y = oh5.h.a(new h6(this));
        this.Z = oh5.h.a(new l7(this));
        this.f117064p0 = oh5.h.a(new z9(this));
        this.f117081x0 = oh5.h.a(new r9(this));
        this.f117084y0 = oh5.h.a(new s9(this));
        this.f117059l1 = oh5.h.a(new ma(this));
        this.f117065p1 = oh5.h.a(new hb(this));
        this.C1 = "";
        this.D1 = "";
        this.I1 = oh5.h.a(new v6(this));
        this.J1 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.K1 = new ij2.b((ViewGroup) viewInflate);
        this.L1 = oh5.h.a(new oa(this));
        this.N1 = oh5.h.a(r7.f117277d);
        this.Q1 = true;
        this.R1 = true;
        this.S1 = oh5.h.a(new x6(this));
        this.T1 = "";
        this.U1 = 1;
        this.W1 = new w6(this);
    }
}
