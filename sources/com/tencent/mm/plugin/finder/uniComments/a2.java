package com.tencent.mm.plugin.finder.uniComments;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderCommentEditText;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes2.dex */
public class a2 implements w65.r {

    /* renamed from: d */
    public final d f122389d;

    /* renamed from: e */
    public final androidx.recyclerview.widget.v2 f122390e;

    /* renamed from: f */
    public final androidx.recyclerview.widget.v2 f122391f;

    /* renamed from: g */
    public ViewGroup f122392g;

    /* renamed from: h */
    public TextView f122393h;

    /* renamed from: i */
    public TextView f122394i;

    /* renamed from: m */
    public RefreshLoadMoreLayout f122395m;

    /* renamed from: n */
    public TextStatusCommentFooter f122396n;

    /* renamed from: o */
    public TextStatusCommentDrawer f122397o;

    /* renamed from: p */
    public FrameLayout f122398p;

    /* renamed from: q */
    public FrameLayout f122399q;

    /* renamed from: r */
    public View f122400r;

    /* renamed from: s */
    public View f122401s;

    /* renamed from: t */
    public View f122402t;

    /* renamed from: u */
    public Context f122403u;

    /* renamed from: v */
    public View f122404v;

    /* renamed from: w */
    public final di5.l f122405w;

    /* renamed from: x */
    public final di5.a f122406x;

    public a2(d presenter) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f122389d = presenter;
        androidx.recyclerview.widget.v2 v2Var = new androidx.recyclerview.widget.v2();
        v2Var.e(1, 10);
        v2Var.e(2, 10);
        this.f122390e = v2Var;
        androidx.recyclerview.widget.v2 v2Var2 = new androidx.recyclerview.widget.v2();
        v2Var2.e(1, 10);
        v2Var2.e(2, 10);
        this.f122391f = v2Var2;
        this.f122405w = new y1(this);
        this.f122406x = new s1(this);
    }

    @Override // w65.r
    public void a(float f16) {
    }

    @Override // w65.r
    public void b() {
        ((o0) this.f122389d).j();
        e().f200218s.remove(this);
    }

    @Override // w65.r
    public void c(boolean z16, boolean z17, int i16) throws JSONException {
        boolean z18;
        Resources resources;
        Resources resources2;
        a2 a2Var;
        a2 a2Var2;
        if (!z16 || !z17) {
            if (z16 || !z17) {
                return;
            }
            ((o0) this.f122389d).j();
            return;
        }
        if (e().getShowFooter()) {
            f().setVisibility(0);
            View viewFindViewById = g().findViewById(R.id.eal);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "onDrawerOpen", "(ZZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "onDrawerOpen", "(ZZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            f().setVisibility(8);
            if (e().getCloseComment()) {
                View viewFindViewById2 = g().findViewById(R.id.eal);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "showCommentClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "showCommentClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewI = i();
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewI, arrayList3.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "showCommentClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewI.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewI, "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "showCommentClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewJ = j();
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewJ, arrayList4.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "showCommentClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewJ.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewJ, "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "showCommentClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ViewGroup viewGroup = this.f122392g;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                h().setVisibility(0);
            } else {
                View viewFindViewById3 = g().findViewById(R.id.eal);
                if (viewFindViewById3 != null) {
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList5.add(8);
                    Collections.reverse(arrayList5);
                    ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "onDrawerOpen", "(ZZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "onDrawerOpen", "(ZZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        d dVar = this.f122389d;
        TextStatusCommentDrawer textStatusCommentDrawerE = e();
        em2.a feedObj = e().getFeedObj();
        kotlin.jvm.internal.o.d(feedObj);
        c onCloseDrawerCallback = e().getOnCloseDrawerCallback();
        int i17 = e().getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String();
        boolean z19 = e().isSingleMode;
        long refCommentId = e().getRefCommentId();
        fm2.a replyCommentObj = e().getReplyCommentObj();
        boolean useCache = e().getUseCache();
        boolean blinkRefComment = e().getBlinkRefComment();
        e().getCloseComment();
        e().getOldVersion();
        boolean z26 = e().isOnlyShowDesc;
        o0 o0Var = (o0) dVar;
        o0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "onAttach: userName=" + feedObj.f222074b + ", statusId=" + feedObj.f222073a, null);
        o0Var.f122565z = false;
        System.currentTimeMillis();
        o0Var.f122554o = this;
        o0Var.C = textStatusCommentDrawerE;
        o0Var.f122552m = feedObj;
        o0Var.f122560u = z19;
        o0Var.f122553n = i17;
        o0Var.f122556q = onCloseDrawerCallback;
        o0Var.f122562w = refCommentId;
        o0Var.f122561v = useCache;
        o0Var.f122563x = blinkRefComment;
        pj0.t tVar = new pj0.t("TextStatusCommentExecutor");
        o0Var.A = tVar;
        tVar.e();
        o1 o1Var = o0Var.f122550h;
        Context context = o0Var.f122546d;
        int i18 = ((o0) this.f122389d).f122553n;
        o1Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        ArrayList arrayList6 = o1Var.f122566a;
        if (arrayList6.size() > 0) {
            arrayList6.clear();
        }
        boolean z27 = refCommentId != 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentLoader", "miss cache, upContinue:" + z27 + ", downContinue:true", null);
        o0Var.f122557r = null;
        o0Var.m(z27);
        o0Var.l(true);
        o0Var.B = true;
        if (o0Var.f122558s) {
            d(true);
        } else {
            d(false);
            a2 a2Var3 = o0Var.f122554o;
            if (a2Var3 != null) {
                a2Var3.e().f200210h.setCanCloseDrawerWhenStop(true);
            }
        }
        f().setFooterMode(0);
        if (refCommentId == 0) {
            a2 a2Var4 = o0Var.f122554o;
            if (a2Var4 != null) {
                a2Var4.f().h(j42.s.c(o0Var.f122546d, o0Var.f122553n), feedObj.f222077e, null);
            }
        } else {
            Iterator it = o0Var.f122550h.f122566a.iterator();
            int i19 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i19 = -1;
                    break;
                } else {
                    if (((fm2.d) it.next()).getItemId() == refCommentId) {
                        break;
                    } else {
                        i19++;
                    }
                }
            }
            if (i19 >= 0) {
                fm2.d dVar2 = (fm2.d) o0Var.f122550h.f122566a.get(i19);
                dVar2.f231778i = true;
                a2 a2Var5 = o0Var.f122554o;
                if (a2Var5 != null) {
                    TextStatusCommentFooter textStatusCommentFooterF = a2Var5.f();
                    String strC = j42.s.c(o0Var.f122546d, o0Var.f122553n);
                    bv4.m mVarC = bv4.n0.c(pa.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    textStatusCommentFooterF.g(strC, pa.q4((pa) mVarC, dVar2.f231773d.K0(), dVar2.f231773d.G0(), false, 4, null), dVar2.f231773d);
                }
            }
        }
        if (z26) {
            z18 = false;
            k().setEnableLoadMore(false);
            k().setEnableRefresh(false);
        } else {
            z18 = false;
            k().setEnableLoadMore(true);
            k().setEnableRefresh(true);
        }
        k().getRecyclerView().setLayoutFrozen(z18);
        o0Var.f122555p = new g(o0Var, k().getRecyclerView());
        o0Var.E.alive();
        try {
            androidx.recyclerview.widget.c2 adapter = k().getRecyclerView().getAdapter();
            if (adapter != null) {
                adapter.registerAdapterDataObserver(o0Var.G);
            }
        } catch (IllegalStateException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", e16, "", new Object[0]);
        }
        k().setActionCallback(new c0(o0Var));
        f().setModeChangeCallback(o0Var);
        f().getEditText().feedId = feedObj.f222078f;
        TextStatusCommentFooter textStatusCommentFooterF2 = f();
        String feedUserName = feedObj.f222074b;
        kotlin.jvm.internal.o.g(feedUserName, "feedUserName");
        textStatusCommentFooterF2.mFeedUserName = feedUserName;
        FinderCommentEditText editText = f().getEditText();
        if (editText != null) {
            gl2.a aVar = gl2.a.f254263a;
            String key = feedObj.f222073a;
            kotlin.jvm.internal.o.g(key, "key");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDraftCache", "getDraft() called with: key = ".concat(key), null);
            String str = (String) gl2.a.f254264b.get(key);
            if (str != null) {
                editText.setText(str);
                editText.setSelection(editText.getText().length());
                if (!x8.K0(str)) {
                    f().setUseDraft(true);
                    ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ma(editText.getContext(), 19L, "", feedObj.f222074b);
                }
            }
        }
        TextView textView = this.f122393h;
        if (textView == null) {
            kotlin.jvm.internal.o.o("headerTitleTv");
            throw null;
        }
        a2 a2Var6 = o0Var.f122554o;
        if (a2Var6 != null) {
            Context context2 = a2Var6.f122403u;
            if (context2 == null) {
                kotlin.jvm.internal.o.o("context");
                throw null;
            }
            resources = context2.getResources();
        } else {
            resources = null;
        }
        textView.setText(resources != null ? resources.getString(R.string.jus) : null);
        TextView textView2 = this.f122394i;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("headerSubTitleTv");
            throw null;
        }
        a2 a2Var7 = o0Var.f122554o;
        if (a2Var7 != null) {
            Context context3 = a2Var7.f122403u;
            if (context3 == null) {
                kotlin.jvm.internal.o.o("context");
                throw null;
            }
            resources2 = context3.getResources();
        } else {
            resources2 = null;
        }
        textView2.setText(resources2 != null ? resources2.getString(R.string.jur) : null);
        f().getReplyBtn().setOnClickListener(new d0(o0Var, this, feedObj));
        if (replyCommentObj != null) {
            TextStatusCommentFooter textStatusCommentFooterF3 = f();
            String strC2 = j42.s.c(o0Var.f122546d, o0Var.f122553n);
            bv4.m mVarC2 = bv4.n0.c(pa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            textStatusCommentFooterF3.g(strC2, pa.q4((pa) mVarC2, replyCommentObj.K0(), replyCommentObj.G0(), false, 4, null), replyCommentObj);
        }
        a2 a2Var8 = o0Var.f122554o;
        if ((a2Var8 != null ? a2Var8.f().getAvatarView() : null) != null && i17 == 2) {
            a2 a2Var9 = o0Var.f122554o;
            x05.a.a(a2Var9 != null ? a2Var9.f().getAvatarView() : null, nt0.w1.s());
        }
        if (z26) {
            g().setVisibility(0);
            k().setVisibility(0);
            a2 a2Var10 = o0Var.f122554o;
            TextStatusCommentFooter textStatusCommentFooterF4 = a2Var10 != null ? a2Var10.f() : null;
            if (textStatusCommentFooterF4 != null) {
                textStatusCommentFooterF4.setVisibility(8);
            }
            e().setSquaresBackgroundResource(R.drawable.w3);
        } else if (z19) {
            e().setSquaresBackgroundResource(R.color.a9e);
            e().setBackgroundColorRes(R.color.a9e);
            g().setVisibility(8);
            k().setVisibility(8);
            FinderCommentEditText finderCommentEditTextG = o0Var.g();
            if (finderCommentEditTextG != null) {
                finderCommentEditTextG.requestFocus();
            }
            if (!o0Var.f122564y && (a2Var = o0Var.f122554o) != null) {
                a2Var.f().m(true);
            }
        } else {
            o0Var.k(true);
            a2 a2Var11 = o0Var.f122554o;
            if (a2Var11 != null) {
                a2Var11.l();
            }
            if (((Number) a20.f118939a.m().p()).intValue() == 1) {
                e().setBackgroundColorRes(R.color.a9e);
            } else {
                e().setBackgroundColorRes(R.color.UN_BW_0_Alpha_0_5);
            }
            e().setSquaresBackgroundResource(R.drawable.w3);
            k().setVisibility(0);
            g().setVisibility(0);
        }
        if (o0Var.f122559t || (a2Var2 = o0Var.f122554o) == null) {
            return;
        }
        RefreshLoadMoreLayout.I(a2Var2.k(), null, 1, null);
    }

    public final void d(boolean z16) {
        if (e().isOnlyShowDesc) {
            k().setEnableRefresh(false);
            return;
        }
        if (!z16) {
            k().setEnableRefresh(false);
            return;
        }
        k().setEnableRefresh(true);
        if (k().getRefreshHeader() == null) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutK = k();
            Context context = this.f122403u;
            if (context == null) {
                kotlin.jvm.internal.o.o("context");
                throw null;
            }
            View viewInflate = ad.b(context).inflate(R.layout.d05, (ViewGroup) null);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            refreshLoadMoreLayoutK.setRefreshHeaderView(viewInflate);
        }
    }

    public final TextStatusCommentDrawer e() {
        TextStatusCommentDrawer textStatusCommentDrawer = this.f122397o;
        if (textStatusCommentDrawer != null) {
            return textStatusCommentDrawer;
        }
        kotlin.jvm.internal.o.o("commentDrawer");
        throw null;
    }

    public final TextStatusCommentFooter f() {
        TextStatusCommentFooter textStatusCommentFooter = this.f122396n;
        if (textStatusCommentFooter != null) {
            return textStatusCommentFooter;
        }
        kotlin.jvm.internal.o.o("drawerFooter");
        throw null;
    }

    public final FrameLayout g() {
        FrameLayout frameLayout = this.f122398p;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("headerLayout");
        throw null;
    }

    public final FrameLayout h() {
        FrameLayout frameLayout = this.f122399q;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("loadingLayout");
        throw null;
    }

    public final View i() {
        View view = this.f122401s;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("nothingView");
        throw null;
    }

    public final View j() {
        View view = this.f122402t;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("retryView");
        throw null;
    }

    public final RefreshLoadMoreLayout k() {
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f122395m;
        if (refreshLoadMoreLayout != null) {
            return refreshLoadMoreLayout;
        }
        kotlin.jvm.internal.o.o("rlLayout");
        throw null;
    }

    public final void l() {
        h().setVisibility(0);
        View view = this.f122400r;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewI = i();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewI, arrayList2.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewI.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewI, "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewJ = j();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewJ, arrayList3.toArray(), "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewJ.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewJ, "com/tencent/mm/plugin/finder/uniComments/TextStatusTimelineDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
