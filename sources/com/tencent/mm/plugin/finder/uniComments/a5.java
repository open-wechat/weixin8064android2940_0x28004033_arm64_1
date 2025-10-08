package com.tencent.mm.plugin.finder.uniComments;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.view.FinderCommentEditText;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.y9;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import pp2.ia;

/* loaded from: classes2.dex */
public class a5 implements d2, w65.d {

    /* renamed from: d */
    public final g2 f122410d;

    /* renamed from: e */
    public TextView f122411e;

    /* renamed from: f */
    public RefreshLoadMoreLayout f122412f;

    /* renamed from: g */
    public UniCommentFooter f122413g;

    /* renamed from: h */
    public UniCommentDrawer f122414h;

    /* renamed from: i */
    public FrameLayout f122415i;

    /* renamed from: m */
    public FrameLayout f122416m;

    /* renamed from: n */
    public View f122417n;

    /* renamed from: o */
    public TextView f122418o;

    /* renamed from: p */
    public View f122419p;

    /* renamed from: q */
    public Context f122420q;

    /* renamed from: r */
    public View f122421r;

    /* renamed from: s */
    public final di5.a f122422s;

    public a5(g2 presenter) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f122410d = presenter;
        this.f122422s = new u4(this);
    }

    @Override // w65.d
    public void a(float f16) {
        if (h().isSingleMode && l().getFooterMode() == 2) {
            y9.M((Activity) k());
        }
    }

    @Override // w65.d
    public void b() {
        ((q3) this.f122410d).onDetach();
        h().t(this);
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) throws Resources.NotFoundException {
        int i17;
        a5 a5Var;
        int i18;
        a5 a5Var2;
        if (!z16 || !z17) {
            if (z16 || !z17) {
                return;
            }
            ((q3) this.f122410d).onDetach();
            return;
        }
        if (h().getShowFooter()) {
            l().setVisibility(0);
            View viewFindViewById = n().findViewById(R.id.eal);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "onDrawerOpen", "(ZZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "onDrawerOpen", "(ZZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            l().setVisibility(8);
            if (h().getCloseComment()) {
                View viewFindViewById2 = n().findViewById(R.id.eal);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "showCommentClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "showCommentClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                q().setVisibility(8);
                View viewR = r();
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewR, arrayList3.toArray(), "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "showCommentClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewR.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewR, "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "showCommentClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                p().setVisibility(0);
            } else {
                View viewFindViewById3 = n().findViewById(R.id.eal);
                if (viewFindViewById3 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "onDrawerOpen", "(ZZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "onDrawerOpen", "(ZZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        g2 g2Var = this.f122410d;
        UniCommentDrawer uniCommentDrawerH = h();
        em2.b feedObj = h().getFeedObj();
        kotlin.jvm.internal.o.d(feedObj);
        h().getOnCloseDrawerCallback();
        int i19 = h().getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String();
        boolean z18 = h().isSingleMode;
        long refCommentId = h().getRefCommentId();
        fm2.c replyCommentObj = h().getReplyCommentObj();
        boolean useCache = h().getUseCache();
        boolean blinkRefComment = h().getBlinkRefComment();
        boolean closeComment = h().getCloseComment();
        h().getOldVersion();
        boolean z19 = h().isOnlyShowDesc;
        q3 q3Var = (q3) g2Var;
        q3Var.getClass();
        q3Var.f122607w = false;
        System.currentTimeMillis();
        q3Var.f122597m = this;
        q3Var.A = uniCommentDrawerH;
        q3Var.f122595h = feedObj;
        q3Var.f122602r = z18;
        q3Var.f122596i = i19;
        q3Var.f122604t = refCommentId;
        q3Var.f122603s = useCache;
        q3Var.f122605u = blinkRefComment;
        pj0.t tVar = new pj0.t("UniCommentExecutor");
        q3Var.f122608x = tVar;
        tVar.e();
        p4 p4Var = q3Var.f122593f;
        Context context = q3Var.f122591d;
        int i26 = ((q3) this.f122410d).f122596i;
        p4Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        ArrayList arrayList5 = p4Var.f122584a;
        if (arrayList5.size() > 0) {
            arrayList5.clear();
        }
        boolean z26 = refCommentId != 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.FinderCommentLoader", "miss cache, upContinue:" + z26 + ", downContinue:true", null);
        q3Var.f122599o = null;
        q3Var.L(z26);
        q3Var.J(true);
        q3Var.f122609y = true;
        q3Var.f122610z = closeComment;
        q3Var.B = z19;
        if (!q3Var.f122600p || ((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode()) {
            i17 = 0;
            g(false);
            a5 a5Var3 = q3Var.f122597m;
            if (a5Var3 != null) {
                a5Var3.h().l(true);
            }
        } else {
            g(true);
            i17 = 0;
        }
        l().setFooterMode(i17);
        if (refCommentId == 0) {
            a5 a5Var4 = q3Var.f122597m;
            if (a5Var4 != null) {
                a5Var4.l().h(j42.s.c(q3Var.f122591d, q3Var.f122596i), feedObj.f222083d, null);
            }
        } else {
            Iterator it = q3Var.f122593f.f122584a.iterator();
            int i27 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i27 = -1;
                    break;
                } else {
                    if (((fm2.i) it.next()).getItemId() == refCommentId) {
                        break;
                    } else {
                        i27++;
                    }
                }
            }
            if (i27 >= 0) {
                fm2.i iVar = (fm2.i) q3Var.f122593f.f122584a.get(i27);
                iVar.f231793h = true;
                a5 a5Var5 = q3Var.f122597m;
                if (a5Var5 != null) {
                    UniCommentFooter uniCommentFooterL = a5Var5.l();
                    String strC = j42.s.c(q3Var.f122591d, q3Var.f122596i);
                    bv4.m mVarC = bv4.n0.c(pa.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    uniCommentFooterL.g(strC, pa.q4((pa) mVarC, iVar.f231789d.R0(), iVar.f231789d.K0(), false, 4, null), iVar.f231789d);
                }
            }
        }
        if (z19) {
            s().setEnableLoadMore(false);
            s().setEnableRefresh(false);
        } else {
            s().setEnableLoadMore(!((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode());
            s().setEnableRefresh(!((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode());
        }
        s().getRecyclerView().setLayoutFrozen(false);
        q3Var.f122598n = new j2(q3Var, s().getRecyclerView());
        q3Var.C.alive();
        try {
            androidx.recyclerview.widget.c2 adapter = s().getRecyclerView().getAdapter();
            if (adapter != null) {
                adapter.registerAdapterDataObserver(q3Var.E);
            }
        } catch (IllegalStateException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MusicUni.DrawerPresenter", e16, "", new Object[0]);
        }
        s().setActionCallback(new f3(q3Var));
        l().setModeChangeCallback(q3Var);
        l().getEditText().feedId = feedObj.f222085f;
        if (z19) {
            a5 a5Var6 = q3Var.f122597m;
            TextView textViewO = a5Var6 != null ? a5Var6.o() : null;
            if (textViewO != null) {
                Resources resourcesR = q3Var.r();
                textViewO.setText(resourcesR != null ? resourcesR.getString(R.string.cyd) : null);
            }
        } else if (q3Var.k() <= 0) {
            o().setText(k().getResources().getString(R.string.cox));
        } else {
            o().setText(k().getResources().getString(R.string.cpc, com.tencent.mm.plugin.finder.assist.w2.g(q3Var.f122596i, q3Var.k())));
        }
        l().getReplyBtn().setOnClickListener(new g3(q3Var, this));
        if (replyCommentObj != null) {
            UniCommentFooter uniCommentFooterL2 = l();
            String strC2 = j42.s.c(q3Var.f122591d, q3Var.f122596i);
            bv4.m mVarC2 = bv4.n0.c(pa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            uniCommentFooterL2.g(strC2, pa.q4((pa) mVarC2, replyCommentObj.R0(), replyCommentObj.K0(), false, 4, null), replyCommentObj);
        }
        a5 a5Var7 = q3Var.f122597m;
        if ((a5Var7 != null ? a5Var7.l().getAvatarView() : null) != null) {
            if (i19 == 2) {
                a5 a5Var8 = q3Var.f122597m;
                x05.a.a(a5Var8 != null ? a5Var8.l().getAvatarView() : null, nt0.w1.s());
            } else {
                b32.s1 s1VarB = b32.h.f11556a.b(np2.c.e(q3Var.f122591d));
                String avatarUrl = s1VarB != null ? s1VarB.getAvatarUrl() : "";
                oe2.p1 p1Var = oe2.p1.f319052a;
                fj0.d dVarA = p1Var.a();
                oe2.w wVar = new oe2.w(avatarUrl, null, 2, null);
                a5 a5Var9 = q3Var.f122597m;
                ImageView avatarView = a5Var9 != null ? a5Var9.l().getAvatarView() : null;
                kotlin.jvm.internal.o.d(avatarView);
                dVarA.c(wVar, avatarView, p1Var.h(oe2.o1.f319029h));
            }
        }
        a5 a5Var10 = q3Var.f122597m;
        if (a5Var10 != null) {
            a5Var10.p().setVisibility(8);
            a5Var10.r().setOnClickListener(null);
        }
        if (z19) {
            n().setVisibility(0);
            s().setVisibility(0);
            a5 a5Var11 = q3Var.f122597m;
            UniCommentFooter uniCommentFooterL3 = a5Var11 != null ? a5Var11.l() : null;
            if (uniCommentFooterL3 != null) {
                uniCommentFooterL3.setVisibility(8);
            }
            h().setSquaresBackgroundResource(R.drawable.w3);
        } else {
            if (z18) {
                h().setSquaresBackgroundResource(R.color.a9e);
                h().setBackgroundColorRes(R.color.a9e);
                n().setVisibility(8);
                s().setVisibility(8);
                FinderCommentEditText finderCommentEditTextO = q3Var.o();
                if (finderCommentEditTextO != null) {
                    finderCommentEditTextO.requestFocus();
                }
                if (!q3Var.f122606v && (a5Var = q3Var.f122597m) != null) {
                    i18 = 1;
                    a5Var.l().m(true);
                }
                if (!q3Var.f122601q || (a5Var2 = q3Var.f122597m) == null) {
                }
                RefreshLoadMoreLayout.I(a5Var2.s(), null, i18, null);
                return;
            }
            q3Var.v(true);
            a5 a5Var12 = q3Var.f122597m;
            if (a5Var12 != null) {
                a5Var12.t();
            }
            if (((Number) a20.f118939a.m().p()).intValue() == 1) {
                h().setBackgroundColorRes(R.color.a9e);
            } else {
                h().setBackgroundColorRes(R.color.UN_BW_0_Alpha_0_5);
            }
            h().setSquaresBackgroundResource(R.drawable.w3);
            s().setVisibility(0);
            n().setVisibility(0);
            if (((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode()) {
                a5 a5Var13 = q3Var.f122597m;
                UniCommentFooter uniCommentFooterL4 = a5Var13 != null ? a5Var13.l() : null;
                if (uniCommentFooterL4 != null) {
                    uniCommentFooterL4.setVisibility(8);
                }
            }
        }
        i18 = 1;
        if (q3Var.f122601q) {
        }
    }

    public final void g(boolean z16) {
        if (h().isOnlyShowDesc) {
            s().setEnableRefresh(false);
            return;
        }
        if (!z16) {
            s().setEnableRefresh(false);
            return;
        }
        s().setEnableRefresh(true);
        if (s().getRefreshHeader() == null) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutS = s();
            View viewInflate = ad.b(k()).inflate(R.layout.d2s, (ViewGroup) null);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            refreshLoadMoreLayoutS.setRefreshHeaderView(viewInflate);
        }
    }

    public final UniCommentDrawer h() {
        UniCommentDrawer uniCommentDrawer = this.f122414h;
        if (uniCommentDrawer != null) {
            return uniCommentDrawer;
        }
        kotlin.jvm.internal.o.o("commentDrawer");
        throw null;
    }

    public final Context k() {
        Context context = this.f122420q;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.o.o("context");
        throw null;
    }

    public final UniCommentFooter l() {
        UniCommentFooter uniCommentFooter = this.f122413g;
        if (uniCommentFooter != null) {
            return uniCommentFooter;
        }
        kotlin.jvm.internal.o.o("drawerFooter");
        throw null;
    }

    public final FrameLayout n() {
        FrameLayout frameLayout = this.f122415i;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("headerLayout");
        throw null;
    }

    public final TextView o() {
        TextView textView = this.f122411e;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("headerTitleTv");
        throw null;
    }

    public final FrameLayout p() {
        FrameLayout frameLayout = this.f122416m;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("loadingLayout");
        throw null;
    }

    public final TextView q() {
        TextView textView = this.f122418o;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("nothingView");
        throw null;
    }

    public final View r() {
        View view = this.f122419p;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("retryView");
        throw null;
    }

    public final RefreshLoadMoreLayout s() {
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f122412f;
        if (refreshLoadMoreLayout != null) {
            return refreshLoadMoreLayout;
        }
        kotlin.jvm.internal.o.o("rlLayout");
        throw null;
    }

    public final void t() {
        if (((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.TimelineDrawerBuilder", "showLoading return for teen mode.", null);
            return;
        }
        p().setVisibility(0);
        View view = this.f122417n;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        q().setVisibility(8);
        View viewR = r();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewR, arrayList2.toArray(), "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewR.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewR, "com/tencent/mm/plugin/finder/uniComments/UniTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
