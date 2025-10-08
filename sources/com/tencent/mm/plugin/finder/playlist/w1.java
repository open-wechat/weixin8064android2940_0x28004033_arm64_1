package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes2.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f115582d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(x1 x1Var) {
        super(0);
        this.f115582d = x1Var;
    }

    @Override // di5.a
    public Object invoke() {
        x1 x1Var = this.f115582d;
        x1Var.f115585d = true;
        k kVar = FinderPlayListDrawer.G;
        AppCompatActivity context = x1Var.getActivity();
        View decorView = x1Var.getActivity().getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListDrawer", "createDrawerToAttachWindow", null);
        FinderPlayListDrawer finderPlayListDrawer = new FinderPlayListDrawer(context);
        if (((Number) ((o32.g) ((oh5.n) a20.Z7).getValue()).p()).intValue() == 1) {
            finderPlayListDrawer.setChangeBackgroundAlpha(false);
            finderPlayListDrawer.setBackgroundColorRes(R.color.a9e);
        }
        float fA = 1 - eo2.a.f222480a.a(context);
        Point pointB = nk.b(a3.f181960a);
        int i16 = pointB.x;
        int i17 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!z16) {
            if (i17 >= i16) {
                i16 = i17;
            }
            i17 = i16;
        }
        finderPlayListDrawer.setTopOffset((int) (i17 * fA));
        m0 m0Var = new m0(new t1(context));
        Context context2 = finderPlayListDrawer.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        m0Var.D = context2;
        finderPlayListDrawer.setId(R.id.f41064eg0);
        m0Var.f115442e = finderPlayListDrawer;
        finderPlayListDrawer.setSquaresBackgroundResource(R.drawable.f38398xo);
        finderPlayListDrawer.setEnableClickBackgroundToCloseDrawer(true);
        finderPlayListDrawer.h(m0Var);
        finderPlayListDrawer.setMPresenter(m0Var.f115441d);
        RecyclerView recyclerView = finderPlayListDrawer.getCenterLayout().getRecyclerView();
        recyclerView.f(new f(finderPlayListDrawer));
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(new g(finderPlayListDrawer));
        }
        t1 mPresenter = finderPlayListDrawer.getMPresenter();
        p0 p0Var = new p0(context, mPresenter != null && mPresenter.f115546w, null, 0, 12, null);
        p0Var.setClickListener(new i(finderPlayListDrawer));
        finderPlayListDrawer.C = p0Var;
        View realRootView = p0Var.getRealRootView();
        if (realRootView != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388693;
            layoutParams.bottomMargin = yq.h.a(context, 66);
            ((TouchableLayout) finderPlayListDrawer.getSquares().findViewById(R.id.u1t)).addView(realRootView, layoutParams);
        }
        final h hVar = new h(context, new FrameLayout.LayoutParams(-1, -1), decorView, finderPlayListDrawer, m0Var);
        if (((Boolean) a20.f118939a.V().p()).booleanValue()) {
            hVar.invoke();
        } else {
            decorView.post(new Runnable(hVar) { // from class: com.tencent.mm.plugin.finder.playlist.n

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f115469d;

                {
                    kotlin.jvm.internal.o.g(hVar, "function");
                    this.f115469d = hVar;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f115469d.invoke();
                }
            });
        }
        return finderPlayListDrawer;
    }
}
