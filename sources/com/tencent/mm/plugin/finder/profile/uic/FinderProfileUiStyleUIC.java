package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderFeedUiActionEvent;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public final class FinderProfileUiStyleUIC extends a6 {

    /* renamed from: v */
    public static final zj f116566v = new zj(null);

    /* renamed from: e */
    public int f116567e;

    /* renamed from: f */
    public int f116568f;

    /* renamed from: g */
    public final jj2.c f116569g;

    /* renamed from: h */
    public b32.s1 f116570h;

    /* renamed from: i */
    public View f116571i;

    /* renamed from: m */
    public View f116572m;

    /* renamed from: n */
    public View f116573n;

    /* renamed from: o */
    public View f116574o;

    /* renamed from: p */
    public ImageView f116575p;

    /* renamed from: q */
    public View f116576q;

    /* renamed from: r */
    public View f116577r;

    /* renamed from: s */
    public View f116578s;

    /* renamed from: t */
    public final boolean f116579t;

    /* renamed from: u */
    public final FinderProfileUiStyleUIC$coverSetEvent$1 f116580u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.tencent.mm.plugin.finder.profile.uic.FinderProfileUiStyleUIC$coverSetEvent$1] */
    public FinderProfileUiStyleUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f116568f = -1;
        this.f116569g = new jj2.c(getActivity(), getFragment());
        a20 a20Var = a20.f118939a;
        this.f116579t = ((Number) ((o32.g) ((oh5.n) a20.f118963b8).getValue()).p()).intValue() == 1 && !getFragmentMode();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f116580u = new IListener<FinderFeedUiActionEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileUiStyleUIC$coverSetEvent$1
            {
                this.__eventId = 2090220060;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderFeedUiActionEvent event = (FinderFeedUiActionEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.hb hbVar = event.f51623g;
                if (hbVar == null) {
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileUiStyleUIC", "callback actionType:" + hbVar.f213017b, null);
                int i16 = hbVar.f213017b;
                FinderProfileUiStyleUIC finderProfileUiStyleUIC = this.f116581d;
                if (i16 != 50000) {
                    if (i16 != 50001) {
                        return true;
                    }
                    finderProfileUiStyleUIC.setNormalStyle();
                    return true;
                }
                String url = hbVar.f213021f;
                kotlin.jvm.internal.o.f(url, "url");
                int i17 = hbVar.f213020e;
                int i18 = (int) (255 * 1.0f);
                if (i18 <= 0) {
                    i18 = 0;
                }
                FinderProfileUiStyleUIC.B3(finderProfileUiStyleUIC, url, ((255 > i18 ? i18 : 255) << 24) + (i17 & 16777215));
                return true;
            }
        };
    }

    public static final void B3(FinderProfileUiStyleUIC finderProfileUiStyleUIC, String str, int i16) {
        boolean z16 = finderProfileUiStyleUIC.f116579t;
        if (z16) {
            AppCompatActivity activity = finderProfileUiStyleUIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar = d05.z.f207384a;
            if (((lb) zVar.a(activity).a(lb.class)).T3().f429071a.getVisibility() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileUiStyleUIC", "setCoveredStyle return for LogOutVisible", null);
                return;
            }
            if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileUiStyleUIC", "setCoveredStyle return for isTeenMode", null);
                finderProfileUiStyleUIC.setNormalStyle();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileUiStyleUIC", "setCoveredStyle curStyle:" + finderProfileUiStyleUIC.f116567e + " coverPath:" + str + ", coverColor:" + i16, null);
            zj zjVar = f116566v;
            int iA = zjVar.a(0.4f, i16);
            int iA2 = zjVar.a(1.0f, i16);
            jj2.c cVar = finderProfileUiStyleUIC.f116569g;
            oj2.d dVar = cVar.f280419z;
            if (dVar == null) {
                kotlin.jvm.internal.o.o("extractColorTextStyle");
                throw null;
            }
            dVar.f320246d = iA;
            oj2.g gVar = cVar.A;
            if (gVar == null) {
                kotlin.jvm.internal.o.o("extractColorIconStyle");
                throw null;
            }
            gVar.f320251d = Integer.valueOf(iA);
            AppCompatActivity activity2 = finderProfileUiStyleUIC.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((i0) zVar.a(activity2).a(i0.class)).P3(true, iA2);
            AppCompatActivity activity3 = finderProfileUiStyleUIC.getActivity();
            kotlin.jvm.internal.o.g(activity3, "activity");
            bf bfVar = (bf) zVar.a(activity3).a(bf.class);
            bfVar.f116641p = true;
            WxRecyclerAdapter wxRecyclerAdapter = bfVar.f116639n;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
            AppCompatActivity activity4 = finderProfileUiStyleUIC.getActivity();
            kotlin.jvm.internal.o.g(activity4, "activity");
            ((FinderProfileTabUIC) zVar.a(activity4).a(FinderProfileTabUIC.class)).v4(true);
            cVar.b(200);
            finderProfileUiStyleUIC.f116567e = 200;
            if (z16) {
                View view = finderProfileUiStyleUIC.f116571i;
                if (view == null) {
                    kotlin.jvm.internal.o.o("appBarLayout");
                    throw null;
                }
                view.setBackground(null);
                View view2 = finderProfileUiStyleUIC.f116573n;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("descHeaderContainer");
                    throw null;
                }
                view2.setBackground(null);
                View view3 = finderProfileUiStyleUIC.f116572m;
                if (view3 == null) {
                    kotlin.jvm.internal.o.o("bgContainer");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileUiStyleUIC", "setCoveredBg", "(Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileUiStyleUIC", "setCoveredBg", "(Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = finderProfileUiStyleUIC.f116574o;
                if (view4 == null) {
                    kotlin.jvm.internal.o.o("bgLevel1");
                    throw null;
                }
                view4.setBackgroundColor(iA2);
                ImageView imageView = finderProfileUiStyleUIC.f116575p;
                if (imageView == null) {
                    kotlin.jvm.internal.o.o("bgLevel2");
                    throw null;
                }
                if (z16) {
                    oe2.s0 s0Var = new oe2.s0(str == null ? "" : str);
                    oe2.p1 p1Var = oe2.p1.f319052a;
                    gj0.c cVarA = p1Var.e().a(s0Var);
                    cVarA.h(p1Var.h(oe2.o1.f319039u));
                    cVarA.f247285d = new ck(str, imageView);
                    cVarA.c(imageView);
                }
                View view5 = finderProfileUiStyleUIC.f116576q;
                if (view5 == null) {
                    kotlin.jvm.internal.o.o("bgLevel3");
                    throw null;
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setGradientType(0);
                gradientDrawable.setColors(new int[]{zjVar.a(0.0f, iA2), iA2});
                view5.setBackground(gradientDrawable);
                View view6 = finderProfileUiStyleUIC.f116578s;
                if (view6 == null) {
                    kotlin.jvm.internal.o.o("tabLayoutContainer");
                    throw null;
                }
                view6.setBackground(null);
                View view7 = finderProfileUiStyleUIC.f116577r;
                if (view7 == null) {
                    kotlin.jvm.internal.o.o("friendFollowArrow");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view7, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileUiStyleUIC", "setCoveredBg", "(Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileUiStyleUIC", "setCoveredBg", "(Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    public final void C3(String username, boolean z16) {
        kotlin.jvm.internal.o.g(username, "username");
        if (this.f116579t) {
            ah0.v.V(new ak(z16, this, username));
        }
    }

    public final boolean o1() {
        return this.f116579t && this.f116567e == 200;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        String username;
        super.onCreateAfter(bundle);
        boolean z16 = this.f116579t;
        if (z16) {
            if (z16) {
                View viewFindViewById = findViewById(R.id.a24);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                this.f116571i = viewFindViewById;
                View viewFindViewById2 = findViewById(R.id.fxo);
                kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                this.f116572m = viewFindViewById2;
                View viewFindViewById3 = findViewById(R.id.fxp);
                kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
                this.f116574o = viewFindViewById3;
                View viewFindViewById4 = findViewById(R.id.fxq);
                kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
                this.f116575p = (ImageView) viewFindViewById4;
                View viewFindViewById5 = findViewById(R.id.fxr);
                kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
                this.f116576q = viewFindViewById5;
                View viewFindViewById6 = findViewById(R.id.fyp);
                kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
                this.f116577r = viewFindViewById6;
                View viewFindViewById7 = findViewById(R.id.gyg);
                kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
                this.f116573n = viewFindViewById7;
                View viewFindViewById8 = findViewById(R.id.nuq);
                kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
                this.f116578s = viewFindViewById8;
                View viewFindViewById9 = findViewById(R.id.nup);
                kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
            }
            alive();
            jj2.c cVar = this.f116569g;
            ArrayList arrayList = cVar.f280396i0;
            arrayList.add(Integer.valueOf(R.id.kfn));
            arrayList.add(Integer.valueOf(R.id.kff));
            arrayList.add(Integer.valueOf(R.id.kfb));
            ArrayList arrayList2 = cVar.f280398j0;
            arrayList2.add(Integer.valueOf(R.id.l85));
            ArrayList arrayList3 = cVar.f280390f0;
            arrayList3.add(Integer.valueOf(R.id.i22));
            ArrayList arrayList4 = cVar.f280392g0;
            arrayList4.add(Integer.valueOf(R.id.fzv));
            ArrayList arrayList5 = cVar.T;
            arrayList5.add(Integer.valueOf(R.id.fx5));
            arrayList5.add(Integer.valueOf(R.id.d9l));
            arrayList5.add(Integer.valueOf(R.id.fx_));
            arrayList5.add(Integer.valueOf(R.id.fxc));
            arrayList5.add(Integer.valueOf(R.id.fy8));
            arrayList5.add(Integer.valueOf(R.id.feo));
            arrayList5.add(Integer.valueOf(R.id.fdt));
            arrayList5.add(Integer.valueOf(R.id.fe7));
            arrayList5.add(Integer.valueOf(R.id.l84));
            arrayList5.add(Integer.valueOf(R.id.l81));
            ArrayList arrayList6 = cVar.S;
            arrayList6.add(Integer.valueOf(R.id.ov9));
            arrayList6.add(Integer.valueOf(R.id.fxn));
            boolean zA = cVar.a();
            Integer numValueOf = Integer.valueOf(R.id.fzr);
            if (!zA) {
                arrayList6.add(numValueOf);
            }
            ArrayList arrayList7 = cVar.U;
            arrayList7.add(Integer.valueOf(R.id.fzw));
            ArrayList arrayList8 = cVar.R;
            arrayList8.add(Integer.valueOf(R.id.fzn));
            arrayList8.add(Integer.valueOf(R.id.h0));
            ArrayList arrayList9 = cVar.V;
            arrayList9.add(Integer.valueOf(R.id.fzk));
            arrayList9.add(Integer.valueOf(R.id.c19));
            arrayList9.add(Integer.valueOf(R.id.fzw));
            arrayList9.add(Integer.valueOf(R.id.jdq));
            arrayList9.add(Integer.valueOf(R.id.fyi));
            if (cVar.a()) {
                arrayList9.add(numValueOf);
            }
            cVar.X.add(Integer.valueOf(R.id.jkr));
            ArrayList arrayList10 = cVar.f280384c0;
            arrayList10.add(Integer.valueOf(R.id.fyn));
            arrayList10.add(Integer.valueOf(R.id.gs));
            ArrayList arrayList11 = cVar.W;
            arrayList11.add(Integer.valueOf(R.id.fzs));
            arrayList11.add(Integer.valueOf(R.id.fzu));
            arrayList11.add(Integer.valueOf(R.id.jdp));
            arrayList11.add(Integer.valueOf(R.id.fzu));
            cVar.Y.add(Integer.valueOf(R.id.fe3));
            ArrayList arrayList12 = cVar.f280380a0;
            arrayList12.add(Integer.valueOf(R.id.fy_));
            arrayList12.add(Integer.valueOf(R.id.jqi));
            arrayList12.add(Integer.valueOf(R.id.aa4));
            arrayList12.add(Integer.valueOf(R.id.fzl));
            arrayList12.add(Integer.valueOf(R.id.gz));
            arrayList12.add(Integer.valueOf(R.id.t4a));
            ArrayList arrayList13 = cVar.f280388e0;
            arrayList13.add(Integer.valueOf(R.id.fwz));
            arrayList13.add(Integer.valueOf(R.id.fy6));
            arrayList13.add(Integer.valueOf(R.id.ffe));
            cVar.f280394h0.add(Integer.valueOf(R.id.fx4));
            ArrayList arrayList14 = cVar.f280402l0;
            arrayList14.add(new oh5.l(Integer.valueOf(R.id.fyg), Integer.valueOf(R.raw.icons_outlined_followed)));
            arrayList14.add(new oh5.l(Integer.valueOf(R.id.jkr), Integer.valueOf(R.raw.icons_outlined_mini_program2)));
            arrayList14.add(new oh5.l(Integer.valueOf(R.id.fzs), Integer.valueOf(R.raw.icons_outlined_location)));
            arrayList14.add(new oh5.l(Integer.valueOf(R.id.jdp), Integer.valueOf(R.raw.icons_outlined_person_tie)));
            ArrayList arrayList15 = cVar.M;
            arrayList15.add(Integer.valueOf(R.id.kfn));
            arrayList15.add(Integer.valueOf(R.id.kfh));
            arrayList15.add(Integer.valueOf(R.id.kff));
            arrayList15.add(Integer.valueOf(R.id.kfb));
            arrayList15.add(Integer.valueOf(R.id.l85));
            ArrayList arrayList16 = cVar.N;
            arrayList16.add(Integer.valueOf(R.id.i22));
            arrayList16.add(Integer.valueOf(R.id.fzv));
            cVar.H.add(Integer.valueOf(R.id.h0));
            arrayList9.add(Integer.valueOf(R.id.fzk));
            arrayList9.add(Integer.valueOf(R.id.c19));
            arrayList9.add(Integer.valueOf(R.id.fzw));
            arrayList9.add(Integer.valueOf(R.id.jdq));
            arrayList9.add(Integer.valueOf(R.id.fyi));
            boolean zA2 = cVar.a();
            Integer numValueOf2 = Integer.valueOf(R.id.fzr);
            if (zA2) {
                arrayList9.add(numValueOf2);
            }
            ArrayList arrayList17 = cVar.I;
            arrayList17.add(Integer.valueOf(R.id.fx_));
            arrayList17.add(Integer.valueOf(R.id.fxc));
            arrayList17.add(Integer.valueOf(R.id.fy8));
            arrayList17.add(Integer.valueOf(R.id.d9l));
            arrayList17.add(Integer.valueOf(R.id.fx5));
            arrayList17.add(Integer.valueOf(R.id.feo));
            arrayList17.add(Integer.valueOf(R.id.l86));
            arrayList17.add(Integer.valueOf(R.id.fe7));
            arrayList17.add(Integer.valueOf(R.id.fdt));
            arrayList17.add(Integer.valueOf(R.id.l84));
            arrayList17.add(Integer.valueOf(R.id.l81));
            ArrayList arrayList18 = cVar.f280378J;
            arrayList18.add(Integer.valueOf(R.id.ov9));
            arrayList18.add(Integer.valueOf(R.id.fxn));
            if (!cVar.a()) {
                arrayList18.add(numValueOf2);
            }
            ArrayList arrayList19 = cVar.B;
            arrayList19.add(Integer.valueOf(R.id.fxt));
            arrayList19.add(Integer.valueOf(R.id.fyg));
            arrayList19.add(Integer.valueOf(R.id.fzs));
            arrayList19.add(Integer.valueOf(R.id.jdp));
            arrayList19.add(Integer.valueOf(R.id.fzu));
            arrayList19.add(Integer.valueOf(R.id.jkr));
            arrayList19.add(Integer.valueOf(R.id.fxt));
            arrayList19.add(Integer.valueOf(R.id.fe3));
            arrayList19.add(Integer.valueOf(R.id.ffe));
            arrayList19.add(Integer.valueOf(R.id.fx4));
            arrayList19.add(Integer.valueOf(R.id.fzu));
            cVar.C.add(Integer.valueOf(R.id.fy6));
            ArrayList arrayList20 = cVar.D;
            arrayList20.add(Integer.valueOf(R.id.fwz));
            arrayList20.add(Integer.valueOf(R.id.fbi));
            ArrayList arrayList21 = cVar.E;
            arrayList21.add(Integer.valueOf(R.id.aa4));
            arrayList21.add(Integer.valueOf(R.id.jqi));
            arrayList21.add(Integer.valueOf(R.id.fy_));
            arrayList21.add(Integer.valueOf(R.id.fzl));
            arrayList21.add(Integer.valueOf(R.id.gz));
            arrayList21.add(Integer.valueOf(R.id.fyn));
            arrayList21.add(Integer.valueOf(R.id.gs));
            arrayList21.add(Integer.valueOf(R.id.t4a));
            cVar.G.add(Integer.valueOf(R.id.fzn));
            ArrayList arrayList22 = cVar.f280404m0;
            arrayList22.add(new oh5.l(Integer.valueOf(R.id.fyg), Integer.valueOf(R.raw.icons_filled_follow)));
            arrayList22.add(new oh5.l(Integer.valueOf(R.id.jkr), Integer.valueOf(R.raw.icons_filled_mini_program2)));
            arrayList22.add(new oh5.l(Integer.valueOf(R.id.fzs), Integer.valueOf(R.raw.icons_filled_location)));
            arrayList22.add(new oh5.l(Integer.valueOf(R.id.jdp), Integer.valueOf(R.raw.icons_filled_official_accounts)));
            int i16 = cVar.f280416w;
            AppCompatActivity appCompatActivity = cVar.f280379a;
            Fragment fragment = cVar.f280381b;
            int i17 = cVar.f280410q;
            int i18 = cVar.f280409p;
            ArrayList arrayList23 = cVar.f280400k0;
            ArrayList arrayList24 = cVar.Q;
            int i19 = cVar.f280405n;
            int i26 = cVar.f280411r;
            cVar.f280418y.a(100, ph5.p1.b(new oj2.h(cVar.f280379a, cVar.f280381b, cVar.f280402l0, null, 8, null), new oj2.f(appCompatActivity, fragment, i16, arrayList), new oj2.f(appCompatActivity, fragment, i17, arrayList2), new oj2.f(appCompatActivity, fragment, i18, arrayList3), new oj2.f(appCompatActivity, fragment, cVar.f280417x, arrayList4), new oj2.d(appCompatActivity, fragment, cVar.f280385d, arrayList23), new oj2.d(appCompatActivity, fragment, cVar.f280399k, arrayList24), new oj2.d(appCompatActivity, fragment, i19, arrayList5), new oj2.d(appCompatActivity, fragment, i18, arrayList6), new oj2.d(appCompatActivity, fragment, cVar.f280403m, arrayList7), new oj2.d(appCompatActivity, fragment, cVar.f280401l, arrayList8), new oj2.d(appCompatActivity, fragment, i26, arrayList9), new oj2.g(cVar.f280379a, cVar.f280381b, Integer.valueOf(cVar.f280414u), cVar.X, null, 16, null), new oj2.g(cVar.f280379a, cVar.f280381b, Integer.valueOf(i26), cVar.W, null, 16, null), new oj2.g(cVar.f280379a, cVar.f280381b, Integer.valueOf(cVar.f280413t), cVar.Y, null, 16, null), new oj2.g(cVar.f280379a, cVar.f280381b, Integer.valueOf(i19), cVar.f280380a0, null, 16, null), new oj2.g(cVar.f280379a, cVar.f280381b, Integer.valueOf(cVar.f280407o), cVar.f280382b0, null, 16, null), new oj2.g(cVar.f280379a, cVar.f280381b, Integer.valueOf(i18), cVar.f280386d0, null, 16, null), new oj2.g(cVar.f280379a, cVar.f280381b, Integer.valueOf(i17), cVar.f280388e0, null, 16, null), new oj2.g(cVar.f280379a, cVar.f280381b, Integer.valueOf(cVar.f280415v), cVar.f280394h0, null, 16, null), new oj2.g(cVar.f280379a, cVar.f280381b, null, cVar.Z, null, 16, null), new oj2.c(cVar.f280379a, cVar.f280381b, false, "ProfileStyle", null, 16, null)));
            cVar.f280419z = new oj2.d(cVar.f280379a, cVar.f280381b, 0, cVar.O);
            cVar.A = new oj2.g(cVar.f280379a, cVar.f280381b, null, cVar.P, "extractColorIcon", 4, null);
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            n2 n2Var = (n2) zVar.a((AppCompatActivity) context).e(n2.class);
            if (n2Var == null || (username = n2Var.getUsername()) == null) {
                username = "";
            }
            C3(username, false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        if (this.f116579t) {
            dead();
        }
    }

    public final void setNormalStyle() {
        boolean z16 = this.f116579t;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileUiStyleUIC", "setCoveredStyle curStyle:" + this.f116567e + ' ', null);
            if (this.f116567e == 100) {
                return;
            }
            this.f116568f = -1;
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar = d05.z.f207384a;
            ((i0) zVar.a(activity).a(i0.class)).P3(false, this.f116568f);
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            bf bfVar = (bf) zVar.a(activity2).a(bf.class);
            bfVar.f116641p = false;
            WxRecyclerAdapter wxRecyclerAdapter = bfVar.f116639n;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
            AppCompatActivity activity3 = getActivity();
            kotlin.jvm.internal.o.g(activity3, "activity");
            ((FinderProfileTabUIC) zVar.a(activity3).a(FinderProfileTabUIC.class)).v4(false);
            this.f116567e = 100;
            this.f116569g.b(100);
            if (z16) {
                View view = this.f116572m;
                if (view == null) {
                    kotlin.jvm.internal.o.o("bgContainer");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileUiStyleUIC", "setNormalBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileUiStyleUIC", "setNormalBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = this.f116574o;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("bgLevel1");
                    throw null;
                }
                view2.setBackgroundResource(R.color.f);
                ImageView imageView = this.f116575p;
                if (imageView == null) {
                    kotlin.jvm.internal.o.o("bgLevel2");
                    throw null;
                }
                imageView.setImageDrawable(null);
                ImageView imageView2 = this.f116575p;
                if (imageView2 == null) {
                    kotlin.jvm.internal.o.o("bgLevel2");
                    throw null;
                }
                imageView2.setVisibility(4);
                View view3 = this.f116577r;
                if (view3 == null) {
                    kotlin.jvm.internal.o.o("friendFollowArrow");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileUiStyleUIC", "setNormalBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileUiStyleUIC", "setNormalBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = this.f116576q;
                if (view4 == null) {
                    kotlin.jvm.internal.o.o("bgLevel3");
                    throw null;
                }
                view4.setBackground(null);
                View view5 = this.f116571i;
                if (view5 != null) {
                    view5.setBackgroundColor(getActivity().getResources().getColor(R.color.f));
                } else {
                    kotlin.jvm.internal.o.o("appBarLayout");
                    throw null;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.tencent.mm.plugin.finder.profile.uic.FinderProfileUiStyleUIC$coverSetEvent$1] */
    public FinderProfileUiStyleUIC(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116568f = -1;
        this.f116569g = new jj2.c(getActivity(), getFragment());
        a20 a20Var = a20.f118939a;
        this.f116579t = ((Number) ((o32.g) ((oh5.n) a20.f118963b8).getValue()).p()).intValue() == 1 && !getFragmentMode();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f116580u = new IListener<FinderFeedUiActionEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileUiStyleUIC$coverSetEvent$1
            {
                this.__eventId = 2090220060;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderFeedUiActionEvent event = (FinderFeedUiActionEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.hb hbVar = event.f51623g;
                if (hbVar == null) {
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileUiStyleUIC", "callback actionType:" + hbVar.f213017b, null);
                int i16 = hbVar.f213017b;
                FinderProfileUiStyleUIC finderProfileUiStyleUIC = this.f116581d;
                if (i16 != 50000) {
                    if (i16 != 50001) {
                        return true;
                    }
                    finderProfileUiStyleUIC.setNormalStyle();
                    return true;
                }
                String url = hbVar.f213021f;
                kotlin.jvm.internal.o.f(url, "url");
                int i17 = hbVar.f213020e;
                int i18 = (int) (255 * 1.0f);
                if (i18 <= 0) {
                    i18 = 0;
                }
                FinderProfileUiStyleUIC.B3(finderProfileUiStyleUIC, url, ((255 > i18 ? i18 : 255) << 24) + (i17 & 16777215));
                return true;
            }
        };
    }
}
