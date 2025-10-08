package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.rg2;

/* loaded from: classes2.dex */
public final class g4 extends a6 {
    public boolean A;
    public di5.a B;
    public di5.l C;
    public boolean D;

    /* renamed from: e */
    public final oh5.g f116790e;

    /* renamed from: f */
    public final oh5.g f116791f;

    /* renamed from: g */
    public final oh5.g f116792g;

    /* renamed from: h */
    public qp2.f f116793h;

    /* renamed from: i */
    public boolean f116794i;

    /* renamed from: m */
    public boolean f116795m;

    /* renamed from: n */
    public final oh5.g f116796n;

    /* renamed from: o */
    public final oh5.g f116797o;

    /* renamed from: p */
    public final oh5.g f116798p;

    /* renamed from: q */
    public final oh5.g f116799q;

    /* renamed from: r */
    public final oh5.g f116800r;

    /* renamed from: s */
    public boolean f116801s;

    /* renamed from: t */
    public int f116802t;

    /* renamed from: u */
    public int f116803u;

    /* renamed from: v */
    public boolean f116804v;

    /* renamed from: w */
    public final oh5.g f116805w;

    /* renamed from: x */
    public final oh5.g f116806x;

    /* renamed from: y */
    public final oh5.g f116807y;

    /* renamed from: z */
    public final y3 f116808z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f116790e = oh5.h.a(new e4(this));
        this.f116791f = oh5.h.a(new j3(this));
        this.f116792g = oh5.h.a(new f4(this));
        this.f116796n = oh5.h.a(new n3(this));
        this.f116797o = oh5.h.a(new p3(this));
        this.f116798p = oh5.h.a(new o3(this));
        this.f116799q = oh5.h.a(new q3(this));
        this.f116800r = oh5.h.a(new a4(this));
        this.f116802t = -1;
        this.f116803u = -1;
        this.f116805w = oh5.h.a(new z3(this));
        this.f116806x = oh5.h.a(new x3(this));
        this.f116807y = oh5.h.a(new i3(this));
        this.f116808z = new y3(this);
    }

    public static final void B3(g4 g4Var) {
        g4Var.getClass();
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3.Mc((fk2.f3) mVarC, g4Var.getActivity(), 13L, 1L, false, 0, 0, null, 120, null);
        boolean zIsChecked = g4Var.K3().isChecked();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        Activity context = g4Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
        if (zIsChecked != (((bVarT != null ? bVarT.field_extFlag : 0) & 262144) != 0)) {
            g4Var.I3(zIsChecked);
        }
    }

    public static /* synthetic */ void P3(g4 g4Var, String str, int i16, String str2, int i17, String str3, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            i16 = 0;
        }
        int i19 = i16;
        String str4 = (i18 & 4) != 0 ? "" : str2;
        if ((i18 & 8) != 0) {
            i17 = 78;
        }
        g4Var.O3(str, i19, str4, i17, (i18 & 16) != 0 ? "" : str3);
    }

    public final void C3(int i16, int i17) throws JSONException {
        this.f116803u = i16;
        if (!this.D) {
            E3(i17);
            return;
        }
        this.D = false;
        F3(i17);
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfileEduUIC", "canNoLongerShowBtn: " + J3() + ", jumpToJustWatchedFeed", null);
        if (J3()) {
            return;
        }
        S3();
        D3();
        int dimension = (int) N3().getContext().getResources().getDimension(R.dimen.bo);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        AppBarLayout appBarLayoutK3 = ((i0) d05.z.f207384a.a(activity).a(i0.class)).K3();
        kotlin.jvm.internal.o.f(appBarLayoutK3, "<get-appBarLayout>(...)");
        ViewGroup.LayoutParams layoutParams = appBarLayoutK3.getLayoutParams();
        androidx.coordinatorlayout.widget.c cVar = layoutParams instanceof androidx.coordinatorlayout.widget.c ? (androidx.coordinatorlayout.widget.c) layoutParams : null;
        Object obj = cVar != null ? cVar.f6681a : null;
        AppBarLayout.Behavior behavior = obj instanceof AppBarLayout.Behavior ? (AppBarLayout.Behavior) obj : null;
        if (behavior != null) {
            behavior.z(appBarLayoutK3.getHeight() * (-1));
        }
        N3().postDelayed(new l3(this, dimension), 200L);
        Q3("channel_profile_recentviewed", 1, 1);
    }

    public final void D3() {
        View viewL3 = L3();
        if (viewL3 != null && viewL3.getVisibility() == 0) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, viewL3.getWidth(), 0.0f, 0.0f);
            translateAnimation.setDuration(300L);
            translateAnimation.setInterpolator(AnimationUtils.loadInterpolator(getContext(), android.R.anim.accelerate_interpolator));
            viewL3.startAnimation(translateAnimation);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewL3, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC", "btnGone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewL3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewL3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC", "btnGone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void E3(int i16) throws JSONException {
        boolean z16;
        if (this.f116803u == -2) {
            S3();
            oh5.g gVar = this.f116797o;
            View view = (View) ((oh5.n) gVar).getValue();
            if (view != null && view.getVisibility() == 0) {
                View view2 = (View) ((oh5.n) gVar).getValue();
                if (view2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC", "endLoad", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC", "endLoad", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view3 = (View) ((oh5.n) this.f116798p).getValue();
                if (view3 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC", "endLoad", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC", "endLoad", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            D3();
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16) {
            F3(i16);
            View viewL3 = L3();
            if (viewL3 == null) {
                return;
            }
            rg2 rg2VarM3 = M3();
            Long lValueOf = rg2VarM3 != null ? Long.valueOf(rg2VarM3.getLong(1)) : null;
            if (this.f116803u != -1) {
                viewL3.setClickable(true);
                viewL3.setTag(i16, new c4(this, lValueOf));
            } else if (!this.f116804v) {
                D3();
            } else {
                viewL3.setClickable(true);
                viewL3.setTag(i16, new d4(viewL3, this, lValueOf));
            }
        }
    }

    public final void F3(int i16) throws JSONException {
        int i17;
        int iIntValue;
        View viewL3 = L3();
        if (viewL3 == null) {
            return;
        }
        Object tag = viewL3.getTag(R.id.rld);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null) {
            iIntValue = num.intValue();
            i17 = i16;
        } else {
            i17 = i16;
            iIntValue = 0;
        }
        if (i17 != iIntValue) {
            return;
        }
        rg2 rg2VarM3 = M3();
        Long lValueOf = rg2VarM3 != null ? Long.valueOf(rg2VarM3.getLong(1)) : null;
        int i18 = this.f116803u;
        if ((i18 != -1) || this.f116804v) {
            if (!(i18 >= 0 && i18 < 3)) {
                if (i18 != -1) {
                    if (6 >= i18) {
                        i18 = 6;
                    }
                    if (this.f116802t >= i18) {
                        S3();
                    }
                } else if (this.f116804v) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderProfileEduUIC", "is clickToLoad no index", null);
                }
                if (J3()) {
                    D3();
                    return;
                }
                if (viewL3.getVisibility() == 4) {
                    this.f116801s = true;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewL3, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC", "checkNowPosition", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewL3.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewL3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC", "checkNowPosition", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    TranslateAnimation translateAnimation = new TranslateAnimation(viewL3.getWidth(), 0.0f, 0.0f, 0.0f);
                    translateAnimation.setDuration(300L);
                    translateAnimation.setInterpolator(AnimationUtils.loadInterpolator(getContext(), android.R.anim.accelerate_interpolator));
                    viewL3.startAnimation(translateAnimation);
                    if (lValueOf == null) {
                        Q3("channel_profile_recentviewed", 0, 1);
                    } else {
                        R3("view_exp");
                    }
                    long longExtra = getIntent().getLongExtra("finder_from_feed_id", 0L);
                    String strMd = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(longExtra, getIntent().getIntExtra("finder_from_feed_comment_scene", 0));
                    oh5.l[] lVarArr = new oh5.l[5];
                    lVarArr[0] = new oh5.l("source_feedid", ah0.v.t(longExtra));
                    lVarArr[1] = new oh5.l("source_feed_sessionbuffer", strMd);
                    ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                    lVarArr[2] = new oh5.l("finder_tab_context_id", fx1.b.d());
                    ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                    lVarArr[3] = new oh5.l("finder_context_id", fx1.b.c());
                    AppCompatActivity context = getActivity();
                    kotlin.jvm.internal.o.g(context, "context");
                    jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
                    lVarArr[4] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
                    j42.o0.e(viewL3, "watching", 0, 0, false, false, ph5.c1.j(lVarArr), null, 94, null);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(viewL3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC", "checkNowPosition", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewL3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewL3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC", "checkNowPosition", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void G3(RecyclerView recyclerView, boolean z16, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        View viewL3 = L3();
        Object tag = viewL3 != null ? viewL3.getTag(R.id.rld) : null;
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (i16 != (num != null ? num.intValue() : 0)) {
            return;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ViewPager viewPager = ((FinderProfileTabUIC) d05.z.f207384a.a(activity).a(FinderProfileTabUIC.class)).f125650h;
        if (viewPager != null && viewPager.getVisibility() == 0) {
            this.f116802t = z16 ? 0 : ((Number) j42.a1.r(recyclerView, false).f319908e).intValue();
            F3(i16);
        }
    }

    public final void I3(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderProfileEduUIC", "change isShowAtWxProfile, now:" + z16, null);
        qp2.f fVar = this.f116793h;
        if (fVar != null) {
            fVar.b();
        }
        qp2.f fVarA = qp2.c.a(qp2.f.f338740d, getContext(), getContext().getString(R.string.zq), 500L, null, 8, null);
        this.f116793h = fVarA;
        fVarA.a();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        k32.q0.f286042e.y(z16, this.f116808z, getUsername());
    }

    public final boolean J3() {
        View viewL3 = L3();
        Object tag = viewL3 != null ? viewL3.getTag(R.id.rla) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final CheckBox K3() {
        return (CheckBox) this.f116791f.getValue();
    }

    public final View L3() {
        return (View) this.f116796n.getValue();
    }

    public final rg2 M3() {
        return (rg2) this.f116806x.getValue();
    }

    public final RecyclerView N3() {
        Object value = this.f116800r.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0060 A[Catch: all -> 0x008b, TryCatch #0 {all -> 0x008b, blocks: (B:41:0x003d, B:42:0x0041, B:44:0x0045, B:63:0x0081, B:47:0x004e, B:53:0x0060, B:50:0x0057, B:54:0x0066, B:57:0x006f, B:60:0x0078), top: B:68:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0081 A[Catch: all -> 0x008b, TRY_LEAVE, TryCatch #0 {all -> 0x008b, blocks: (B:41:0x003d, B:42:0x0041, B:44:0x0045, B:63:0x0081, B:47:0x004e, B:53:0x0060, B:50:0x0057, B:54:0x0066, B:57:0x006f, B:60:0x0078), top: B:68:0x003d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O3(java.lang.String r9, int r10, java.lang.String r11, int r12, java.lang.String r13) {
        /*
            r8 = this;
            java.lang.String r0 = "eid"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "feedId"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "songId"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.Class<iw1.f0> r0 = iw1.f0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.f0 r0 = (iw1.f0) r0
            by1.g r0 = (by1.g) r0
            java.lang.String r1 = r0.ya()
            androidx.appcompat.app.AppCompatActivity r0 = r8.getActivity()
            android.content.Intent r0 = r0.getIntent()
            java.lang.String r2 = "key_context_id"
            java.lang.String r0 = r0.getStringExtra(r2)
            if (r0 != 0) goto L2f
            java.lang.String r0 = ""
        L2f:
            r2 = r0
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.String r5 = java.lang.String.valueOf(r3)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            int r3 = r9.hashCode()     // Catch: java.lang.Throwable -> L8b
            switch(r3) {
                case -780512022: goto L78;
                case -780114674: goto L6f;
                case 3497: goto L66;
                case 95844769: goto L57;
                case 745112204: goto L4e;
                case 1298526356: goto L45;
                default: goto L44;
            }     // Catch: java.lang.Throwable -> L8b
        L44:
            goto L8b
        L45:
            java.lang.String r3 = "mvdelete"
            boolean r3 = r9.equals(r3)     // Catch: java.lang.Throwable -> L8b
            if (r3 != 0) goto L81
            goto L8b
        L4e:
            java.lang.String r13 = "draftdelete"
            boolean r13 = r9.equals(r13)     // Catch: java.lang.Throwable -> L8b
            if (r13 != 0) goto L60
            goto L8b
        L57:
            java.lang.String r13 = "draft"
            boolean r13 = r9.equals(r13)     // Catch: java.lang.Throwable -> L8b
            if (r13 != 0) goto L60
            goto L8b
        L60:
            java.lang.String r13 = "draftid"
            r0.put(r13, r11)     // Catch: java.lang.Throwable -> L8b
            goto L8b
        L66:
            java.lang.String r3 = "mv"
            boolean r3 = r9.equals(r3)     // Catch: java.lang.Throwable -> L8b
            if (r3 != 0) goto L81
            goto L8b
        L6f:
            java.lang.String r3 = "music_play"
            boolean r3 = r9.equals(r3)     // Catch: java.lang.Throwable -> L8b
            if (r3 == 0) goto L8b
            goto L81
        L78:
            java.lang.String r3 = "music_card"
            boolean r3 = r9.equals(r3)     // Catch: java.lang.Throwable -> L8b
            if (r3 != 0) goto L81
            goto L8b
        L81:
            java.lang.String r3 = "feedid"
            r0.put(r3, r11)     // Catch: java.lang.Throwable -> L8b
            java.lang.String r11 = "songid"
            r0.put(r11, r13)     // Catch: java.lang.Throwable -> L8b
        L8b:
            com.tencent.mm.plugin.report.service.g0 r11 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            java.lang.Integer r3 = java.lang.Integer.valueOf(r12)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)
            java.lang.String r7 = r0.toString()
            r6 = r9
            java.lang.Object[] r9 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7}
            r10 = 21875(0x5573, float:3.0653E-41)
            r11.c(r10, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.g4.O3(java.lang.String, int, java.lang.String, int, java.lang.String):void");
    }

    public final void Q3(String eid, int i16, int i17) throws JSONException {
        kotlin.jvm.internal.o.g(eid, "eid");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(oa.b.SOURCE, i17);
        jSONObject.put("watching_feedid", ((Number) ((oh5.n) this.f116805w).getValue()).longValue());
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        String stringExtra = getActivity().getIntent().getStringExtra("key_context_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String str = stringExtra;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21875, strYa, str, Integer.valueOf(((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelf() ? 33 : 32), Integer.valueOf(i16), String.valueOf(System.currentTimeMillis()), eid, strR);
    }

    public final void R3(String str) {
        rg2 rg2VarM3 = M3();
        if (rg2VarM3 == null) {
            return;
        }
        if (str.equals("view_exp")) {
            if (this.A) {
                return;
            } else {
                this.A = true;
            }
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[6];
        lVarArr[0] = new oh5.l("view_id", "profile_poi_locator");
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        lVarArr[1] = new oh5.l("finder_tab_context_id", fx1.b.d());
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        lVarArr[2] = new oh5.l("finder_context_id", fx1.b.c());
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        lVarArr[3] = new oh5.l("comment_scene", Integer.valueOf(((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelf() ? 33 : 32));
        lVarArr[4] = new oh5.l("author_finder_username", getUsername());
        lVarArr[5] = new oh5.l("poiid", rg2VarM3.getString(3));
        ((kq1.a) vVar).lc(str, ph5.c1.j(lVarArr), 25496);
    }

    public final void S3() {
        View viewL3 = L3();
        if (viewL3 != null) {
            viewL3.setTag(R.id.rla, Boolean.TRUE);
        }
    }

    public final String getUsername() {
        String username;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n2 n2Var = (n2) zVar.a((AppCompatActivity) context).e(n2.class);
        return (n2Var == null || (username = n2Var.getUsername()) == null) ? "" : username;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x013f  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreateAfter(android.os.Bundle r24) {
        /*
            Method dump skipped, instructions count: 836
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.g4.onCreateAfter(android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() {
        /*
            Method dump skipped, instructions count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.g4.onResume():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116790e = oh5.h.a(new e4(this));
        this.f116791f = oh5.h.a(new j3(this));
        this.f116792g = oh5.h.a(new f4(this));
        this.f116796n = oh5.h.a(new n3(this));
        this.f116797o = oh5.h.a(new p3(this));
        this.f116798p = oh5.h.a(new o3(this));
        this.f116799q = oh5.h.a(new q3(this));
        this.f116800r = oh5.h.a(new a4(this));
        this.f116802t = -1;
        this.f116803u = -1;
        this.f116805w = oh5.h.a(new z3(this));
        this.f116806x = oh5.h.a(new x3(this));
        this.f116807y = oh5.h.a(new i3(this));
        this.f116808z = new y3(this);
    }
}
