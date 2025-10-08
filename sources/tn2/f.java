package tn2;

import ah0.v;
import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import bv4.n0;
import c75.x0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderRealLikeExposeStruct;
import com.tencent.mm.plugin.finder.feed.h10;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.plugin.finder.view.pb;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import d05.z;
import fk2.f3;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import sf2.e1;
import wq4.al2;

/* loaded from: classes2.dex */
public final class f implements w65.d {

    /* renamed from: d, reason: collision with root package name */
    public final h10 f365994d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f365995e;

    /* renamed from: f, reason: collision with root package name */
    public RefreshLoadMoreLayout f365996f;

    /* renamed from: g, reason: collision with root package name */
    public FinderLikeDrawer f365997g;

    /* renamed from: h, reason: collision with root package name */
    public FrameLayout f365998h;

    /* renamed from: i, reason: collision with root package name */
    public View f365999i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f366000m;

    /* renamed from: n, reason: collision with root package name */
    public View f366001n;

    /* renamed from: o, reason: collision with root package name */
    public Context f366002o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f366003p;

    public f(h10 presenter) {
        o.g(presenter, "presenter");
        this.f365994d = presenter;
    }

    @Override // w65.d
    public void a(float f16) {
    }

    @Override // w65.d
    public void b() {
        this.f365994d.onDetach();
        k().t(this);
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        h10 h10Var = this.f365994d;
        if (z16 && z17) {
            h10Var.c(this, k().getFeedObj(), k().getLikeBuffer(), k().getCommentFriendInfoList());
        } else if (!z16 && z17) {
            h10Var.onDetach();
        }
        if (z16) {
            this.f366003p = false;
        } else {
            int scene = h10Var.getScene();
            pb pbVar = FinderLikeDrawer.D;
            if (scene == 1 && !this.f366003p) {
                this.f366003p = true;
                c2 adapter = o().getRecyclerView().getAdapter();
                if (adapter != null && (adapter instanceof WxRecyclerAdapter)) {
                    String strJe = ((f3) n0.c(f3.class)).je();
                    int iF = h10Var.f();
                    LongSparseArray longSparseArray = ((WxRecyclerAdapter) adapter).B;
                    int size = longSparseArray.size();
                    String exposeItems = "";
                    for (int i17 = 0; i17 < size; i17++) {
                        x0 x0Var = (x0) longSparseArray.valueAt(i17);
                        c75.c cVar = x0Var.f20472a;
                        if (cVar instanceof e1) {
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(exposeItems);
                            e1 e1Var = (e1) cVar;
                            sb6.append(e1Var.f355321d.getString(5));
                            sb6.append(';');
                            sb6.append(x0Var.f20474c);
                            sb6.append(';');
                            sb6.append(e1Var.f355321d.getInteger(3));
                            sb6.append('#');
                            exposeItems = sb6.toString();
                        }
                    }
                    Context context = this.f366002o;
                    if (context == null) {
                        o.o("context");
                        throw null;
                    }
                    jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                    al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                    FinderItem feedObj = k().getFeedObj();
                    if (al2VarJ3 != null && feedObj != null) {
                        f3 f3Var = (f3) n0.c(f3.class);
                        long id6 = feedObj.getId();
                        f3Var.getClass();
                        o.g(exposeItems, "exposeItems");
                        if (f3Var.Ld(id6) != null) {
                            FinderRealLikeExposeStruct finderRealLikeExposeStruct = new FinderRealLikeExposeStruct();
                            finderRealLikeExposeStruct.f54828j = al2VarJ3.getInteger(5);
                            finderRealLikeExposeStruct.f54823e = finderRealLikeExposeStruct.b("ContextId", al2VarJ3.getString(1), true);
                            finderRealLikeExposeStruct.f54824f = finderRealLikeExposeStruct.b("ClickTabContextId", al2VarJ3.getString(2), true);
                            finderRealLikeExposeStruct.f54830l = finderRealLikeExposeStruct.b("EnterContextId", strJe, true);
                            finderRealLikeExposeStruct.f54822d = finderRealLikeExposeStruct.b("SessionId", al2VarJ3.getString(0), true);
                            finderRealLikeExposeStruct.f54827i = finderRealLikeExposeStruct.b("FeedId", v.t(id6), true);
                            finderRealLikeExposeStruct.f54826h = iF > 0 ? 1L : 0L;
                            finderRealLikeExposeStruct.f54825g = finderRealLikeExposeStruct.b("ExposeItems", exposeItems, true);
                            finderRealLikeExposeStruct.f54829k = iF;
                            finderRealLikeExposeStruct.k();
                            f3Var.Dg(finderRealLikeExposeStruct);
                        }
                    }
                }
            }
        }
        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
        Context context2 = this.f366002o;
        if (context2 == null) {
            o.o("context");
            throw null;
        }
        finderMsgContract.a(context2, 5);
    }

    public final void g(boolean z16) {
        if (!z16) {
            o().setEnableRefresh(false);
            return;
        }
        o().setEnableRefresh(true);
        if (o().getRefreshHeader() == null) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutO = o();
            Context context = this.f366002o;
            if (context == null) {
                o.o("context");
                throw null;
            }
            View viewInflate = ad.b(context).inflate(R.layout.cdl, (ViewGroup) null);
            o.f(viewInflate, "inflate(...)");
            refreshLoadMoreLayoutO.setRefreshHeaderView(viewInflate);
        }
    }

    public final TextView h() {
        TextView textView = this.f365995e;
        if (textView != null) {
            return textView;
        }
        o.o("headerTitleTv");
        throw null;
    }

    public final FinderLikeDrawer k() {
        FinderLikeDrawer finderLikeDrawer = this.f365997g;
        if (finderLikeDrawer != null) {
            return finderLikeDrawer;
        }
        o.o("likeDrawer");
        throw null;
    }

    public final TextView l() {
        TextView textView = this.f366000m;
        if (textView != null) {
            return textView;
        }
        o.o("nothingView");
        throw null;
    }

    public final View n() {
        View view = this.f366001n;
        if (view != null) {
            return view;
        }
        o.o("retryView");
        throw null;
    }

    public final RefreshLoadMoreLayout o() {
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f365996f;
        if (refreshLoadMoreLayout != null) {
            return refreshLoadMoreLayout;
        }
        o.o("rlLayout");
        throw null;
    }

    public final void p() {
        FrameLayout frameLayout = this.f365998h;
        if (frameLayout == null) {
            o.o("loadingLayout");
            throw null;
        }
        frameLayout.setVisibility(0);
        View view = this.f365999i;
        if (view == null) {
            o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderLikeDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/builder/FinderLikeDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        l().setVisibility(8);
        View viewN = n();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderLikeDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/view/builder/FinderLikeDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
