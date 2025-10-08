package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import java.util.LinkedList;
import java.util.List;
import kotlin.coroutines.Continuation;
import wq4.cu2;
import wq4.jp1;
import wq4.un3;

/* loaded from: classes3.dex */
public final class v4 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f115038e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget.b f115039f;

    /* renamed from: g, reason: collision with root package name */
    public final float f115040g;

    public v4(int i16, com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget.b service) {
        kotlin.jvm.internal.o.g(service, "service");
        this.f115038e = i16;
        this.f115039f = service;
        this.f115040g = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36550dv);
    }

    public static final Object n(v4 v4Var, ViewPropertyAnimator viewPropertyAnimator, Continuation continuation) {
        v4Var.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        viewPropertyAnimator.setListener(new s4(new us4.n(rVar))).start();
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public static void o(v4 v4Var, c75.s0 s0Var, boolean z16, boolean z17, di5.a aVar, int i16, Object obj) {
        kotlinx.coroutines.x0 x0Var;
        kotlinx.coroutines.x0 x0Var2;
        di5.a aVar2 = (i16 & 8) != 0 ? null : aVar;
        v4Var.getClass();
        ViewGroup viewGroup = (ViewGroup) s0Var.itemView.findViewById(R.id.lcd);
        v4Var.p("excutePromotingViewVisible visible: " + z16 + " anim: " + z17 + " tag: " + viewGroup.getTag());
        if (!z17) {
            viewGroup.animate().cancel();
            viewGroup.setAlpha(1.0f);
            viewGroup.setTranslationY(0.0f);
            if (z16) {
                viewGroup.setVisibility(0);
            } else {
                viewGroup.setVisibility(8);
            }
            if (aVar2 != null) {
                aVar2.invoke();
                return;
            }
            return;
        }
        if (!z16) {
            if (kotlin.jvm.internal.o.b(viewGroup.getTag(), 2) || (x0Var = s0Var.f20430d) == null) {
                return;
            }
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new r4(viewGroup, v4Var, s0Var, aVar2, null), 2, null);
            return;
        }
        viewGroup.setVisibility(0);
        if (kotlin.jvm.internal.o.b(viewGroup.getTag(), 1) || (x0Var2 = s0Var.f20430d) == null) {
            return;
        }
        kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(x0Var2, kotlinx.coroutines.internal.b0.f293133a, null, new q4(viewGroup, v4Var, s0Var, aVar2, null), 2, null);
    }

    @Override // c75.r
    public int e() {
        return R.layout.az5;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        FinderItem feedObject;
        jp1 liveInfo;
        ViewGroup.LayoutParams layoutParams;
        ug2.i0 item = (ug2.i0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        FinderLiveShopHotSellView finderLiveShopHotSellView = (FinderLiveShopHotSellView) holder.itemView.findViewById(R.id.h1r);
        boolean z17 = finderLiveShopHotSellView.f118872s != 0;
        cu2 cu2Var = item.f372853e;
        if (z17 && (finderLiveShopHotSellView.getTag() instanceof Long) && kotlin.jvm.internal.o.b(finderLiveShopHotSellView.getTag(), Long.valueOf(cu2Var.getLong(0)))) {
            p("hotSellView is showing");
            return;
        }
        int i18 = this.f115038e;
        if (i18 > 0 && (layoutParams = holder.itemView.getLayoutParams()) != null) {
            layoutParams.width = i18;
            layoutParams.height = i18;
        }
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.f42748l74);
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarF = p1Var.f();
        LinkedList list2 = cu2Var.getList(2);
        kotlin.jvm.internal.o.f(list2, "getImg_urls(...)");
        oe2.z3 z3Var = new oe2.z3((String) ph5.n0.X(list2), f40.f119622f);
        kotlin.jvm.internal.o.d(imageView);
        dVarF.c(z3Var, imageView, p1Var.h(oe2.o1.f319040v));
        FinderLiveOnliveWidget finderLiveOnliveWidget = (FinderLiveOnliveWidget) holder.itemView.findViewById(R.id.lcc);
        ViewGroup viewGroup = (ViewGroup) holder.itemView.findViewById(R.id.lcd);
        p("productId: " + item.f372852d + " is_promoting: " + cu2Var.getInteger(10) + " isLiving: " + item.f372854f + ", hotSellView.tag: " + finderLiveShopHotSellView.getTag());
        if (cu2Var.getInteger(10) == 1 && item.f372854f) {
            viewGroup.setVisibility(0);
            viewGroup.setAlpha(1.0f);
            viewGroup.setTranslationY(0.0f);
            if (finderLiveOnliveWidget != null) {
                finderLiveOnliveWidget.c();
            }
        } else {
            viewGroup.setVisibility(8);
            if (finderLiveOnliveWidget != null) {
                finderLiveOnliveWidget.e();
            }
        }
        finderLiveShopHotSellView.setVisibility(8);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShopHotSellView", "reset animCallback: " + finderLiveShopHotSellView.f118870q, null);
        finderLiveShopHotSellView.f118870q = null;
        finderLiveShopHotSellView.setTag(null);
        FinderLiveShopHotSellView.n(finderLiveShopHotSellView, 3, false, 2, null);
        if (item.f372854f) {
            t4 t4Var = new t4(this, holder, item);
            com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget.l lVar = (com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget.l) this.f115039f;
            lVar.getClass();
            vg2.b bVar = lVar.f115133c;
            un3 un3Var = (un3) com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget.l.f115129n.get(Long.valueOf((bVar == null || (feedObject = bVar.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) ? -1L : liveInfo.getLong(0)));
            if (un3Var != null) {
                t4Var.a(un3Var);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("LiveSquareShoppingWidget", "requestHotSellingOptions add callback", null);
                lVar.f115137g.add(t4Var);
            }
        }
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderLiveOnliveWidget finderLiveOnliveWidget = (FinderLiveOnliveWidget) holder.itemView.findViewById(R.id.lcc);
        if (finderLiveOnliveWidget != null) {
            finderLiveOnliveWidget.e();
        }
    }

    public final void p(String str) {
        oh5.f0 f0Var;
        vg2.b bVar = ((com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget.l) this.f115039f).f115133c;
        if (bVar != null) {
            StringBuilder sb6 = new StringBuilder("liveId: ");
            jp1 liveInfo = bVar.getFeedObject().getLiveInfo();
            sb6.append(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
            sb6.append(" nickName: ");
            sb6.append(bVar.getFeedObject().getNickName());
            sb6.append(", ");
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("ShopProductItemConvert", sb6.toString(), null);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("ShopProductItemConvert", str, null);
        }
    }
}
