package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class wh implements gj2.c, s65.l1 {

    /* renamed from: d, reason: collision with root package name */
    public final kh f105122d;

    /* renamed from: e, reason: collision with root package name */
    public final lh f105123e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f105124f;

    /* renamed from: g, reason: collision with root package name */
    public final MMActivity f105125g;

    /* renamed from: h, reason: collision with root package name */
    public final View f105126h;

    /* renamed from: i, reason: collision with root package name */
    public WxRecyclerAdapter f105127i;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f105128m;

    /* renamed from: n, reason: collision with root package name */
    public RefreshLoadMoreLayout f105129n;

    /* renamed from: o, reason: collision with root package name */
    public MMProcessBar f105130o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f105131p;

    public wh(MMActivity activity, View notifyView, kh presenter, lh lhVar) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(notifyView, "notifyView");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f105122d = presenter;
        this.f105123e = lhVar;
        this.f105124f = true;
        this.f105125g = activity;
        this.f105126h = notifyView;
    }

    public static final String g(wh whVar) {
        String string;
        MMActivity mMActivity = whVar.f105125g;
        MMFinderUI mMFinderUI = mMActivity instanceof MMFinderUI ? (MMFinderUI) mMActivity : null;
        return (mMFinderUI == null || (string = Integer.valueOf(mMFinderUI.N6()).toString()) == null) ? "" : string;
    }

    @Override // s65.l1
    public boolean a(int i16, int i17, int i18, boolean z16, boolean z17) {
        MMProcessBar mMProcessBar = this.f105130o;
        if (mMProcessBar == null) {
            return false;
        }
        mMProcessBar.b(i17 / ((int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36502cj)));
        return false;
    }

    @Override // s65.l1
    public void e(int i16) {
        MMProcessBar mMProcessBar = this.f105130o;
        if (mMProcessBar != null) {
            mMProcessBar.d();
        }
    }

    @Override // s65.l1
    public boolean f(int i16, int i17, int i18, boolean z16, boolean z17) {
        return false;
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f105125g;
    }
}
