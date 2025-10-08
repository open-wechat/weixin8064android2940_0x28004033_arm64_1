package com.tencent.mm.plugin.finder.profile.widget;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.view.notice.NoticeCouponMiniInfoView;
import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.qa;
import java.util.ArrayList;
import java.util.Collections;
import pp2.h7;
import wq4.al2;
import wq4.nv1;
import wq4.rk4;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class s1 {
    public int A;
    public boolean B;
    public String C;
    public boolean D;
    public final oh5.g E;
    public final oh5.g F;
    public String G;
    public String H;
    public di5.a I;

    /* renamed from: J */
    public final l1 f117847J;

    /* renamed from: a */
    public final View f117848a;

    /* renamed from: b */
    public final AppCompatActivity f117849b;

    /* renamed from: c */
    public final al2 f117850c;

    /* renamed from: d */
    public final boolean f117851d;

    /* renamed from: e */
    public final rj.l f117852e;

    /* renamed from: f */
    public final String f117853f;

    /* renamed from: g */
    public final String f117854g;

    /* renamed from: h */
    public di5.a f117855h;

    /* renamed from: i */
    public final ConstraintLayout f117856i;

    /* renamed from: j */
    public final FinderCollapsibleTextView f117857j;

    /* renamed from: k */
    public final TextView f117858k;

    /* renamed from: l */
    public final NoticeStatusView f117859l;

    /* renamed from: m */
    public final WeImageView f117860m;

    /* renamed from: n */
    public final TextView f117861n;

    /* renamed from: o */
    public final LinearLayout f117862o;

    /* renamed from: p */
    public final View f117863p;

    /* renamed from: q */
    public final View f117864q;

    /* renamed from: r */
    public final View f117865r;

    /* renamed from: s */
    public final View f117866s;

    /* renamed from: t */
    public final TextView f117867t;

    /* renamed from: u */
    public final TextView f117868u;

    /* renamed from: v */
    public final NoticeCouponMiniInfoView f117869v;

    /* renamed from: w */
    public final RelativeLayout f117870w;

    /* renamed from: x */
    public final View f117871x;

    /* renamed from: y */
    public final TextView f117872y;

    /* renamed from: z */
    public int f117873z;

    public s1(View header, AppCompatActivity activity, al2 contextObj, boolean z16, rj.l userExtInfoCache, String commentScene, String fromQrcode) {
        kotlin.jvm.internal.o.g(header, "header");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(userExtInfoCache, "userExtInfoCache");
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        kotlin.jvm.internal.o.g(fromQrcode, "fromQrcode");
        this.f117848a = header;
        this.f117849b = activity;
        this.f117850c = contextObj;
        this.f117851d = z16;
        this.f117852e = userExtInfoCache;
        this.f117853f = commentScene;
        this.f117854g = fromQrcode;
        View viewFindViewById = header.findViewById(R.id.fe4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f117856i = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = header.findViewById(R.id.p1j);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = header.findViewById(R.id.fe0);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f117857j = (FinderCollapsibleTextView) viewFindViewById3;
        View viewFindViewById4 = header.findViewById(R.id.feo);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f117858k = (TextView) viewFindViewById4;
        View viewFindViewById5 = header.findViewById(R.id.feg);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f117859l = (NoticeStatusView) viewFindViewById5;
        View viewFindViewById6 = header.findViewById(R.id.ffe);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f117860m = (WeImageView) viewFindViewById6;
        View viewFindViewById7 = header.findViewById(R.id.fdt);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f117861n = (TextView) viewFindViewById7;
        View viewFindViewById8 = header.findViewById(R.id.l_a);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f117862o = (LinearLayout) viewFindViewById8;
        View viewFindViewById9 = header.findViewById(R.id.kfn);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f117863p = viewFindViewById9;
        this.f117864q = header.findViewById(R.id.kfb);
        this.f117865r = header.findViewById(R.id.t1f);
        this.f117866s = header.findViewById(R.id.tjp);
        this.f117867t = (TextView) header.findViewById(R.id.tjo);
        this.f117868u = (TextView) header.findViewById(R.id.t2r);
        View viewFindViewById10 = header.findViewById(R.id.ew7);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f117869v = (NoticeCouponMiniInfoView) viewFindViewById10;
        View viewFindViewById11 = header.findViewById(R.id.fe6);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f117870w = (RelativeLayout) viewFindViewById11;
        View viewFindViewById12 = header.findViewById(R.id.kfh);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f117871x = viewFindViewById12;
        View viewFindViewById13 = header.findViewById(R.id.fe7);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f117872y = (TextView) viewFindViewById13;
        this.f117873z = -1;
        this.A = -1;
        this.C = "";
        this.E = oh5.h.a(new m0(this));
        this.F = oh5.h.a(new l0(this));
        this.G = "";
        this.H = "";
        this.f117847J = new l1(this);
    }

    public static final void f(s1 s1Var, String str, String str2, String str3, rv1 rv1Var, rv1 rv1Var2, int i16) throws Resources.NotFoundException {
        s1Var.f117873z = rv1Var2.getInteger(1);
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        String string = rv1Var2.getString(4);
        kotlin.jvm.internal.o.d(string);
        AppCompatActivity activity = s1Var.f117849b;
        kotlin.jvm.internal.o.g(activity, "activity");
        rg0.j1.d().g(qa.wg(qaVar, str, string, i16, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3(), activity.getIntent().getStringExtra("key_promotion_token"), Integer.valueOf(str2 == null || str2.length() == 0 ? 0 : 901), null, null, str3, s1Var.f117854g, null, null, 3264, null));
        qa qaVar2 = (qa) bv4.n0.c(qa.class);
        String string2 = rv1Var2.getString(4);
        if (string2 == null) {
            string2 = "";
        }
        if (((f12.a1) qaVar2).Ia(str, string2) == null) {
            qa qaVar3 = (qa) bv4.n0.c(qa.class);
            String string3 = rv1Var2.getString(4);
            ((f12.a1) qaVar3).da(str, string3 != null ? string3 : "", rv1Var2);
        } else {
            qa qaVar4 = (qa) bv4.n0.c(qa.class);
            String string4 = rv1Var2.getString(4);
            rv1 rv1VarIa = ((f12.a1) qaVar4).Ia(str, string4 != null ? string4 : "");
            if (rv1VarIa != null) {
                rv1VarIa.set(1, Integer.valueOf(rv1Var2.getInteger(1)));
            }
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        ((p62.b4) ((h7) d05.z.f207384a.a(activity).c(h7.class))).f324651d.v0(str);
        i(s1Var, str, rv1Var);
        g(s1Var, rv1Var2, i16);
    }

    public static final void g(s1 s1Var, rv1 rv1Var, int i16) {
        if (s1Var.d() != 0) {
            fk2.i0 i0Var = fk2.i0.f230361a;
            al2 al2Var = s1Var.f117850c;
            FinderItem finderItemH = cl2.k.f24702a.h(s1Var.d());
            int i17 = i16 == 1 ? 83 : 84;
            String string = rv1Var.getString(4);
            if (string == null) {
                string = "";
            }
            fk2.i0.e(i0Var, al2Var, finderItemH, i17, string, 0, 16, null);
        }
    }

    public static final void i(s1 s1Var, String str, rv1 rv1Var) throws Resources.NotFoundException {
        boolean z16 = s1Var.f117851d;
        NoticeStatusView noticeStatusView = s1Var.f117859l;
        if (z16) {
            noticeStatusView.setGoToMemberStyle(ko2.g0.f292627e);
            noticeStatusView.setSetInterceptGoToMemberAgent(new a1(s1Var, str, rv1Var));
        } else {
            noticeStatusView.setGoToMemberStyle(ko2.g0.f292626d);
            noticeStatusView.setSetInterceptGoToMemberAgent(null);
        }
        NoticeStatusView.g(s1Var.f117859l, str, false, new b1(rv1Var), 2, null);
    }

    public static final void m(kotlin.jvm.internal.c0 c0Var, String str, s1 s1Var, boolean z16, boolean z17) {
        int i16 = !c0Var.f292771d ? 1 : 2;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HeaderLiveWidget", "CgiFinderAudienceReserveLiveNotification do op=" + i16, null);
        qp2.j jVarMa = ((f12.a1) ((qa) bv4.n0.c(qa.class))).ma(str, 2, i16, null, 10, 0L);
        AppCompatActivity appCompatActivity = s1Var.f117849b;
        jVarMa.q(appCompatActivity, appCompatActivity.getResources().getString(R.string.f9y), 500L);
        jVarMa.j().K(new p1(s1Var, str, i16, z16, z17));
    }

    public final rv1 a(rv1 rv1Var) {
        if (this.A != -1 && this.f117873z != -1) {
            boolean z16 = false;
            if (rv1Var != null && rv1Var.getInteger(1) == this.A) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.HeaderLiveWidget", "[checkLiveNoticeInfo] notice action change before sceneEnd", null);
                rv1Var.set(1, Integer.valueOf(this.f117873z));
            }
        }
        return rv1Var;
    }

    public final void b() {
        di5.a aVar = this.I;
        if (aVar != null) {
            aVar.invoke();
        }
        this.I = null;
    }

    public final int c() {
        return ((Number) ((oh5.n) this.F).getValue()).intValue();
    }

    public final long d() {
        return ((Number) ((oh5.n) this.E).getValue()).longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:363:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x07da  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0967  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0969  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(java.lang.String r43, java.lang.String r44, boolean r45, boolean r46, boolean r47, b32.s1 r48, java.lang.String r49, java.lang.String r50) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.widget.s1.e(java.lang.String, java.lang.String, boolean, boolean, boolean, b32.s1, java.lang.String, java.lang.String):void");
    }

    public final void j(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) this.f117852e.get(userName);
        rv1 rv1Var = j2Var != null ? j2Var.f116962e : null;
        if (rv1Var != null) {
            String string = rv1Var.getString(4);
            if (string == null || string.length() == 0) {
                return;
            }
            this.f117856i.setVisibility(8);
            View view = this.f117863p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget", "hideNoticeView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget", "hideNoticeView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            RelativeLayout relativeLayout = this.f117870w;
            relativeLayout.setVisibility(0);
            View view2 = this.f117864q;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget", "hideNoticeView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget", "hideNoticeView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = this.f117863p;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget", "hideNoticeView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget", "hideNoticeView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f117865r;
            if (view4 != null) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget", "hideNoticeView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget", "hideNoticeView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view5 = this.f117866s;
            if (view5 != null) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget", "hideNoticeView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/finder/profile/widget/HeaderLiveWidget", "hideNoticeView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            relativeLayout.setOnClickListener(new d1(this));
            TextView textView = this.f117872y;
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setMargins(textView.getContext().getResources().getDimensionPixelSize(R.dimen.dn), layoutParams2.topMargin, layoutParams2.rightMargin, layoutParams2.bottomMargin);
                textView.setLayoutParams(layoutParams2);
            }
        }
    }

    public final void k(String username) {
        rv1 rv1Var;
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) this.f117852e.get(username);
        if (j2Var != null && (rv1Var = j2Var.f116962e) != null) {
            this.A = rv1Var.getInteger(1);
        }
        s65.a1.h(this.f117856i, new e1(this, username));
    }

    public final void l(String str, rv1 rv1Var, boolean z16) {
        NoticeCouponMiniInfoView.a(this.f117869v, md2.o.c(rv1Var), md2.o.a(rv1Var), z16, false, false, 24, null);
    }

    public final void n(String str, boolean z16, boolean z17) throws Resources.NotFoundException {
        rk4 rk4Var;
        rk4 rk4Var2;
        com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) this.f117852e.get(str);
        nv1 nv1Var = j2Var != null ? j2Var.C : null;
        String string = (nv1Var == null || (rk4Var2 = (rk4) nv1Var.getCustom(1)) == null) ? null : rk4Var2.getString(1);
        if (z16 && z17) {
            string = this.f117849b.getResources().getString(R.string.nre, nv1Var != null ? Integer.valueOf(nv1Var.getInteger(0)) : null);
        }
        TextView textView = this.f117867t;
        if (textView != null) {
            textView.setText(string);
        }
        oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
        TextView textView2 = this.f117868u;
        if (textView2 != null) {
            textView2.setVisibility((z16 && z17) ? 8 : 0);
        }
        if ((nv1Var == null || (rk4Var = (rk4) nv1Var.getCustom(1)) == null || !rk4Var.getBoolean(2)) ? false : true) {
            if (textView2 != null) {
                textView2.setText(R.string.nf0);
            }
        } else if (textView2 != null) {
            textView2.setText(R.string.ney);
        }
    }

    public /* synthetic */ s1(View view, AppCompatActivity appCompatActivity, al2 al2Var, boolean z16, rj.l lVar, String str, String str2, int i16, kotlin.jvm.internal.i iVar) {
        this(view, appCompatActivity, al2Var, z16, lVar, str, (i16 & 64) != 0 ? "" : str2);
    }
}
