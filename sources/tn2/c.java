package tn2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.e8;
import com.tencent.mm.plugin.finder.feed.i10;
import com.tencent.mm.plugin.finder.feed.t7;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderFavDrawer;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.plugin.finder.view.pb;
import com.tencent.mm.plugin.finder.view.r8;
import com.tencent.mm.plugin.finder.viewmodel.component.dr;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import d05.z;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import pj0.t;

/* loaded from: classes2.dex */
public final class c implements w65.d {

    /* renamed from: d */
    public final i10 f365982d;

    /* renamed from: e */
    public TextView f365983e;

    /* renamed from: f */
    public TextView f365984f;

    /* renamed from: g */
    public RefreshLoadMoreLayout f365985g;

    /* renamed from: h */
    public FinderFavDrawer f365986h;

    /* renamed from: i */
    public FrameLayout f365987i;

    /* renamed from: m */
    public View f365988m;

    /* renamed from: n */
    public TextView f365989n;

    /* renamed from: o */
    public View f365990o;

    /* renamed from: p */
    public Context f365991p;

    public c(i10 presenter) {
        o.g(presenter, "presenter");
        this.f365982d = presenter;
    }

    @Override // w65.d
    public void a(float f16) {
    }

    @Override // w65.d
    public void b() {
        ((e8) this.f365982d).b();
        h().t(this);
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        c cVar;
        i10 i10Var = this.f365982d;
        if (z16 && z17) {
            FinderItem feedObj = h().getFeedObj();
            o.d(feedObj);
            e8 e8Var = (e8) i10Var;
            e8Var.getClass();
            e8Var.f100776n = feedObj;
            t tVar = new t("FinderLikeExecutor");
            e8Var.f100777o = tVar;
            e8Var.f100779q = this;
            tVar.e();
            e8Var.g();
            e8Var.f100778p.clear();
            e8Var.f100784v.alive();
            try {
                c2 adapter = n().getRecyclerView().getAdapter();
                if (adapter != null) {
                    adapter.registerAdapterDataObserver(e8Var.f100785w);
                }
            } catch (IllegalStateException e16) {
                m2.n("Finder.FavListDrawerPresenter", e16, "", new Object[0]);
            }
            g(false);
            c cVar2 = e8Var.f100779q;
            if (cVar2 != null) {
                cVar2.h().l(true);
            }
            n().getRecyclerView().setLayoutFrozen(false);
            n().setActionCallback(new t7(e8Var));
            c cVar3 = e8Var.f100779q;
            if (cVar3 != null) {
                FrameLayout frameLayout = cVar3.f365987i;
                if (frameLayout == null) {
                    o.o("loadingLayout");
                    throw null;
                }
                frameLayout.setVisibility(8);
                cVar3.l().setOnClickListener(null);
            }
            c cVar4 = e8Var.f100779q;
            if (cVar4 != null) {
                cVar4.o();
            }
            e8.c(e8Var, false, null, 3, null);
            if (!e8Var.f100783u && (cVar = e8Var.f100779q) != null) {
                RefreshLoadMoreLayout.I(cVar.n(), null, 1, null);
            }
            e8Var.f100781s = true;
            Context context = e8Var.f100769d;
            o.g(context, "context");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((dr) zVar.a((AppCompatActivity) context).a(dr.class)).B3();
        } else if (!z16 && z17) {
            ((e8) i10Var).b();
        }
        if (!z16) {
            ((e8) i10Var).getClass();
            r8 r8Var = FinderFavDrawer.B;
            pb pbVar = FinderLikeDrawer.D;
        }
        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
        Context context2 = this.f365991p;
        if (context2 != null) {
            finderMsgContract.a(context2, 4);
        } else {
            o.o("context");
            throw null;
        }
    }

    public final void g(boolean z16) {
        if (!z16) {
            n().setEnableRefresh(false);
            return;
        }
        n().setEnableRefresh(true);
        if (n().getRefreshHeader() == null) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutN = n();
            Context context = this.f365991p;
            if (context == null) {
                o.o("context");
                throw null;
            }
            View viewInflate = ad.b(context).inflate(R.layout.cdl, (ViewGroup) null);
            o.f(viewInflate, "inflate(...)");
            refreshLoadMoreLayoutN.setRefreshHeaderView(viewInflate);
        }
    }

    public final FinderFavDrawer h() {
        FinderFavDrawer finderFavDrawer = this.f365986h;
        if (finderFavDrawer != null) {
            return finderFavDrawer;
        }
        o.o("favDrawer");
        throw null;
    }

    public final TextView k() {
        TextView textView = this.f365989n;
        if (textView != null) {
            return textView;
        }
        o.o("nothingView");
        throw null;
    }

    public final View l() {
        View view = this.f365990o;
        if (view != null) {
            return view;
        }
        o.o("retryView");
        throw null;
    }

    public final RefreshLoadMoreLayout n() {
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f365985g;
        if (refreshLoadMoreLayout != null) {
            return refreshLoadMoreLayout;
        }
        o.o("rlLayout");
        throw null;
    }

    public final void o() {
        FrameLayout frameLayout = this.f365987i;
        if (frameLayout == null) {
            o.o("loadingLayout");
            throw null;
        }
        frameLayout.setVisibility(0);
        View view = this.f365988m;
        if (view == null) {
            o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        k().setVisibility(8);
        View viewL = l();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewL, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewL.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewL, "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
