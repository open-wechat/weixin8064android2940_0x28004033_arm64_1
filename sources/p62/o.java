package p62;

import android.content.Context;
import android.content.res.AssetManager;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.MMPAGView;
import org.json.JSONException;
import x52.nl;

/* loaded from: classes3.dex */
public final class o implements b {

    /* renamed from: d, reason: collision with root package name */
    public final View f324995d;

    /* renamed from: e, reason: collision with root package name */
    public final MMActivity f324996e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f324997f;

    /* renamed from: g, reason: collision with root package name */
    public MMPAGView f324998g;

    /* renamed from: h, reason: collision with root package name */
    public di5.a f324999h;

    public o(View root, MMActivity activity, a aVar, di5.l setRootVisibleFunction) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(setRootVisibleFunction, "setRootVisibleFunction");
        this.f324995d = root;
        this.f324996e = activity;
        this.f324997f = setRootVisibleFunction;
        root.setOnClickListener(new m(this));
        FrameLayout frameLayout = (FrameLayout) root.findViewById(R.id.f39685sh);
        if (this.f324998g == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftBubbleViewCallback", "#initSmallAnim create smallAnim!", null);
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            Context context = root.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            MMPAGView mMPAGView = new MMPAGView(context);
            this.f324998g = mMPAGView;
            s65.k2 k2Var = s65.k2.f352543a;
            s65.i2[] i2VarArr = s65.i2.f352507d;
            mMPAGView.o(nl.f420402a.a(s65.x5.f352695r1));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(wi0.h.a(activity, 72.0f), wi0.h.a(activity, 172.0f));
            MMPAGView mMPAGView2 = this.f324998g;
            if (mMPAGView2 != null) {
                mMPAGView2.setLayoutParams(layoutParams);
            }
            MMPAGView mMPAGView3 = this.f324998g;
            if (mMPAGView3 != null) {
                mMPAGView3.setScaleMode(1);
            }
            if (frameLayout != null) {
                frameLayout.addView(this.f324998g);
            }
        }
        setRootVisibleFunction.invoke(8);
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftBubbleViewCallback", "#hideBubbleView", null);
        this.f324997f.invoke(8);
    }

    public void e() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftBubbleViewCallback", "#showBubbleView", null);
        if (this.f324995d.isShown()) {
            return;
        }
        if (md2.k4.f304092a.A1()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.R;
            yc2.b2[] b2VarArr = yc2.b2.f433759d;
            pp2.qa.L6(qaVar, i4Var, String.valueOf(1), null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            ((yc2.p0) mVarC2).Ed(yc2.c2.f433769e, "");
        }
        this.f324997f.invoke(0);
        MMPAGView mMPAGView = this.f324998g;
        if (mMPAGView != null) {
            mMPAGView.n();
        }
        MMPAGView mMPAGView2 = this.f324998g;
        if (mMPAGView2 != null) {
            AssetManager assets = this.f324996e.getAssets();
            kotlin.jvm.internal.o.f(assets, "getAssets(...)");
            mMPAGView2.k(assets, "finder_live_allowance_gift_bubble_icon.pag");
        }
        MMPAGView mMPAGView3 = this.f324998g;
        if (mMPAGView3 != null) {
            mMPAGView3.setRepeatCount(1);
        }
        MMPAGView mMPAGView4 = this.f324998g;
        if (mMPAGView4 != null) {
            mMPAGView4.setProgress(0.0d);
        }
        MMPAGView mMPAGView5 = this.f324998g;
        if (mMPAGView5 != null) {
            mMPAGView5.g();
        }
        MMPAGView mMPAGView6 = this.f324998g;
        if (mMPAGView6 != null) {
            mMPAGView6.d();
        }
        MMPAGView mMPAGView7 = this.f324998g;
        if (mMPAGView7 != null) {
            mMPAGView7.a(new n(this));
        }
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f324996e;
    }
}
