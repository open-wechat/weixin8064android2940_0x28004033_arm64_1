package com.tencent.mm.plugin.finder.drama.detail;

import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import wq4.tb2;

/* loaded from: classes2.dex */
public final class h extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public tb2 f99466d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f99467e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f99468f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f99469g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f99470h;

    /* renamed from: i, reason: collision with root package name */
    public FinderCollapsibleTextView f99471i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f99472m;

    /* renamed from: n, reason: collision with root package name */
    public View f99473n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f99474o;

    /* renamed from: p, reason: collision with root package name */
    public AppBarLayout f99475p;

    /* renamed from: q, reason: collision with root package name */
    public FrameLayout f99476q;

    /* renamed from: r, reason: collision with root package name */
    public View f99477r;

    /* renamed from: s, reason: collision with root package name */
    public View f99478s;

    /* renamed from: t, reason: collision with root package name */
    public View f99479t;

    /* renamed from: u, reason: collision with root package name */
    public long f99480u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3(tb2 tb2Var) {
        if (tb2Var == null) {
            return;
        }
        this.f99466d = tb2Var;
        p1 p1Var = p1.f319052a;
        fj0.d dVarE = p1Var.e();
        z3 z3Var = new z3(tb2Var.getString(6), f40.f119622f);
        ImageView imageView = this.f99468f;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("coverIv");
            throw null;
        }
        dVarE.c(z3Var, imageView, p1Var.h(o1.f319035q));
        TextView textView = this.f99474o;
        if (textView == null) {
            kotlin.jvm.internal.o.o("barTitle");
            throw null;
        }
        boolean z16 = true;
        textView.setText(tb2Var.getString(1));
        TextView textView2 = this.f99469g;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("titleTv");
            throw null;
        }
        textView2.setText(tb2Var.getString(1));
        FinderCollapsibleTextView finderCollapsibleTextView = this.f99471i;
        if (finderCollapsibleTextView != null) {
            finderCollapsibleTextView.setText(tb2Var.getString(2));
        }
        TextView textView3 = this.f99472m;
        if (textView3 != null) {
            textView3.setText(tb2Var.getString(2));
        }
        String string = tb2Var.getString(2);
        if (string != null && string.length() != 0) {
            z16 = false;
        }
        if (z16) {
            FinderCollapsibleTextView finderCollapsibleTextView2 = this.f99471i;
            if (finderCollapsibleTextView2 != null) {
                finderCollapsibleTextView2.setVisibility(8);
            }
            TextView textView4 = this.f99470h;
            if (textView4 == null) {
                return;
            }
            textView4.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f99467e = getContext().getIntent().getBooleanExtra("native_drama_drawer_mode", false);
        com.tencent.mm.protobuf.f from = new tb2().parseFrom(getIntent().getByteArrayExtra("native_drama_info"));
        kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderNativeDramaInfo");
        this.f99466d = (tb2) from;
        this.f99480u = getContext().getIntent().getLongExtra("native_drama_object_id", 0L);
        if (this.f99467e) {
            ((ViewStub) findViewById(R.id.t3_)).inflate();
            this.f99472m = (TextView) getRootView().findViewById(R.id.tir);
            View viewFindViewById = getRootView().findViewById(R.id.tis);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            this.f99478s = viewFindViewById;
        } else {
            ((ViewStub) findViewById(R.id.t3a)).inflate();
            this.f99476q = (FrameLayout) getRootView().findViewById(R.id.tit);
            this.f99470h = (TextView) getRootView().findViewById(R.id.tiq);
            this.f99471i = (FinderCollapsibleTextView) getRootView().findViewById(R.id.tio);
            View viewFindViewById2 = getRootView().findViewById(R.id.tiy);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            this.f99478s = viewFindViewById2;
        }
        View viewFindViewById3 = getRootView().findViewById(R.id.f39287hd);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f99474o = (TextView) viewFindViewById3;
        View viewFindViewById4 = getRootView().findViewById(R.id.f42441tj2);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f99473n = viewFindViewById4;
        View viewFindViewById5 = getRootView().findViewById(R.id.f39970a25);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f99475p = (AppBarLayout) viewFindViewById5;
        View viewFindViewById6 = getRootView().findViewById(R.id.f42440tj1);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f99477r = viewFindViewById6;
        View viewFindViewById7 = getRootView().findViewById(R.id.tig);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f99479t = viewFindViewById7;
        viewFindViewById7.setOnClickListener(new d(this));
        View viewFindViewById8 = getRootView().findViewById(R.id.tin);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f99468f = (ImageView) viewFindViewById8;
        View viewFindViewById9 = getRootView().findViewById(R.id.f42439tj0);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById9;
        this.f99469g = textView;
        oj.p0(textView.getPaint());
        FinderCollapsibleTextView finderCollapsibleTextView = this.f99471i;
        if (finderCollapsibleTextView != null) {
            finderCollapsibleTextView.setLocalExpanText(R.string.f8u);
            finderCollapsibleTextView.setExpanText(R.string.f8u);
            finderCollapsibleTextView.setLimitLine(4);
            finderCollapsibleTextView.setTextSize(14.0f);
            finderCollapsibleTextView.setVisibility(0);
        }
        TextView textView2 = this.f99470h;
        if (textView2 != null) {
            oj.o0(textView2.getPaint(), 0.8f);
        }
        AppCompatActivity activity = getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            j42.h.d(mMActivity, this.f99467e);
        }
        if (this.f99467e) {
            View view = this.f99477r;
            if (view == null) {
                kotlin.jvm.internal.o.o("titleContainer");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            FrameLayout frameLayout = this.f99476q;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        } else {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity2 = (MMActivity) activity2;
            View view2 = this.f99477r;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("titleContainer");
                throw null;
            }
            j42.s.b(mMActivity2, view2, this.f99476q);
            View view3 = this.f99477r;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("titleContainer");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailHeaderUIC", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            FrameLayout frameLayout2 = this.f99476q;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            AppBarLayout appBarLayout = this.f99475p;
            if (appBarLayout == null) {
                kotlin.jvm.internal.o.o("appBarLayout");
                throw null;
            }
            c cVar = new c(this);
            AppBarLayout appBarLayout2 = this.f99475p;
            if (appBarLayout2 == null) {
                kotlin.jvm.internal.o.o("appBarLayout");
                throw null;
            }
            cVar.a(appBarLayout2, 0);
            appBarLayout.a(cVar);
        }
        B3(this.f99466d);
        View view4 = this.f99478s;
        if (view4 != null) {
            view4.setOnClickListener(new g(this));
        } else {
            kotlin.jvm.internal.o.o("moreBtn");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
