package com.tencent.mm.plugin.finder.live.wish.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import d05.z;
import dz0.d2;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.p1;
import md2.j4;
import md2.k4;
import ph5.b1;
import pp2.k9;
import pp2.qa;
import qb2.d4;
import qb2.nc;
import qb2.w6;
import tw4.u7;
import wq4.jp1;
import wq4.wo1;
import y62.t7;
import yc2.h0;
import yc2.i4;
import yc2.p0;
import yc2.q3;
import zd2.v0;
import zd2.x0;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: r */
    public static FinderJumpInfo f113883r;

    /* renamed from: a */
    public MaxHeightWxRecyclerView f113884a;

    /* renamed from: b */
    public WxRecyclerAdapter f113885b;

    /* renamed from: d */
    public View f113887d;

    /* renamed from: e */
    public View f113888e;

    /* renamed from: f */
    public TextView f113889f;

    /* renamed from: g */
    public TextView f113890g;

    /* renamed from: h */
    public TextView f113891h;

    /* renamed from: i */
    public WeImageView f113892i;

    /* renamed from: j */
    public TextView f113893j;

    /* renamed from: k */
    public wo1 f113894k;

    /* renamed from: l */
    public View f113895l;

    /* renamed from: o */
    public o f113898o;

    /* renamed from: q */
    public final IListener f113900q;

    /* renamed from: c */
    public final ArrayList f113886c = new ArrayList();

    /* renamed from: m */
    public final oh5.g f113896m = oh5.h.a(l.f113859d);

    /* renamed from: n */
    public final oh5.g f113897n = oh5.h.a(new m(this));

    /* renamed from: p */
    public xb5.t f113899p = xb5.t.f422308d;

    public w() {
        final b0 b0Var = b0.f50648d;
        this.f113900q = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.wish.view.GiftWallViewHelper$liteAppDestroyListener$1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LiteAppLifeCycleEvent event = (LiteAppLifeCycleEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (event.f51815g.f214096a != 3) {
                    return false;
                }
                w wVar = this.f113841d;
                wVar.k(wVar.f113899p);
                dead();
                return false;
            }
        };
    }

    public static final boolean a(w wVar) {
        return ((Boolean) ((oh5.n) wVar.f113897n).getValue()).booleanValue();
    }

    public static final boolean b(w wVar, String str, String str2, String str3) {
        Context context;
        wVar.getClass();
        m2.j("GiftWallViewHelper", "[onLiteAppOpenProfileSheet] userName = " + str + ", nickName = " + str2 + ", iconUrl = " + str3, null);
        k0 k0Var = nc.f334687d;
        if (k0Var == null) {
            return false;
        }
        MaxHeightWxRecyclerView maxHeightWxRecyclerView = wVar.f113884a;
        if (maxHeightWxRecyclerView != null && (context = maxHeightWxRecyclerView.getContext()) != null) {
            if (k4.f304092a.C1(k0Var.getBuContext())) {
                if (j4.f304079a.E()) {
                    u7.m(context, "liteApp\u4f20\u8fc7\u6765\u7684username = " + str);
                }
                Bundle bundle = new Bundle();
                bundle.putString("PARAM_MEMBERS_PROFILE_USERNAME", str);
                bundle.putBoolean("PARAM_MEMBERS_PROFILE_NEED_NOTIFY_CLOSE", false);
                bundle.putInt("PARAM_MEMBERS_PROFILE_SOURCE_TYPE", 6);
                k0Var.statusChange(aj0.b.f3794p1, bundle);
            } else {
                if (!d3.L3(str)) {
                    m2.j("GiftWallViewHelper", "[onLiteAppOpenProfileSheet] visitor can not open profile which is not finder", null);
                    return false;
                }
                tb2.e eVar = nc.E;
                if (eVar != null) {
                    d4 d4Var = d4.f334257a;
                    z zVar = z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    d4.k(d4Var, context, eVar, false, str, ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3(), false, null, 96, null);
                }
            }
        }
        return true;
    }

    public static final boolean c(w wVar, String str, int i16, int i17) {
        wVar.getClass();
        k0 k0Var = nc.f334687d;
        if (k0Var == null) {
            return false;
        }
        if (k4.f304092a.C1(k0Var.getBuContext())) {
            m2.j("GiftWallViewHelper", "[onLiteAppSendRewardGift] anchor or Assistant, no reaction", null);
            return false;
        }
        if (!w6.f335066d.containsKey(str)) {
            m2.j("GiftWallViewHelper", "[onLiteAppSendRewardGift] local cache not contain gift:" + str, null);
            return false;
        }
        aj0.b bVar = aj0.b.T1;
        Bundle bundle = new Bundle();
        bundle.putString("PARAM_FINDER_LIVE_GIFT_ID", str);
        bundle.putInt("PARAM_FINDER_LIVE_GIFT_BATCH_SUM", i16);
        bundle.putBoolean("PARAM_FINDER_LIVE_SHOW_SEND_BTN", false);
        bundle.putInt("PARAM_FINDER_LIVE_SEND_GIFT_WALL_ACTION_TYPE", i17);
        k0Var.statusChange(bVar, bundle);
        return true;
    }

    public static final void d(w wVar, String str) {
        wVar.getClass();
        m2.j("GiftWallViewHelper", "[report21084ForLiteApp] actionResult:" + str, null);
        if (j4.f304079a.E()) {
            u7.makeText(a3.f181960a, String.valueOf(str), 0).show();
        }
        try {
            String string = new lf0.g(str).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            wVar.l(string);
        } catch (Throwable th6) {
            m2.j("GiftWallViewHelper", "[report21084ForLiteApp] e:" + th6.getMessage(), null);
        }
    }

    public static final void e(w wVar, di5.a aVar) {
        t7 t7Var;
        wVar.getClass();
        k0 k0Var = nc.f334687d;
        if (!(k0Var != null ? k0Var.isLandscape() : false)) {
            aVar.invoke();
            return;
        }
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore == null || (t7Var = (t7) liveRoomControllerStore.controller(t7.class)) == null) {
            return;
        }
        t7Var.K3(new v(aVar));
    }

    public final void f(MaxHeightWxRecyclerView contentRv, View headerView, View view, o oVar) {
        WxRecyclerAdapter wxRecyclerAdapter;
        View view2;
        kotlin.jvm.internal.o.g(contentRv, "contentRv");
        kotlin.jvm.internal.o.g(headerView, "headerView");
        this.f113884a = contentRv;
        this.f113888e = headerView;
        this.f113895l = view;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper", "initView", "(Lcom/tencent/mm/view/recyclerview/MaxHeightWxRecyclerView;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper$optParentPanelInterface;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper", "initView", "(Lcom/tencent/mm/view/recyclerview/MaxHeightWxRecyclerView;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper$optParentPanelInterface;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f113898o = oVar;
        float f16 = nk.b(a3.f181960a).y;
        k0 k0Var = nc.f334687d;
        contentRv.setMaxHeight((int) (f16 * (k0Var != null ? k0Var.isLandscape() : false ? 0.8f : 0.6f)));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(contentRv.getContext(), 3, 1, false);
        gridLayoutManager.B = new k(this);
        contentRv.setLayoutManager(gridLayoutManager);
        this.f113885b = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.live.wish.view.GiftWallViewHelper$initView$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new f(this.this$0);
            }
        }, this.f113886c, false);
        View viewInflate = ad.b(contentRv.getContext()).inflate(R.layout.ase, (ViewGroup) null, false);
        this.f113887d = viewInflate;
        this.f113889f = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.gs1) : null;
        View view3 = this.f113887d;
        this.f113890g = view3 != null ? (TextView) view3.findViewById(R.id.grv) : null;
        View view4 = this.f113887d;
        this.f113892i = view4 != null ? (WeImageView) view4.findViewById(R.id.grx) : null;
        View view5 = this.f113887d;
        this.f113893j = view5 != null ? (TextView) view5.findViewById(R.id.hd5) : null;
        View view6 = this.f113887d;
        this.f113891h = view6 != null ? (TextView) view6.findViewById(R.id.gs2) : null;
        WeImageView weImageView = this.f113892i;
        if (weImageView != null) {
            weImageView.setOnClickListener(new j(this));
        }
        if (g() && (view2 = this.f113887d) != null) {
            ((TextView) view2.findViewById(R.id.hd5)).setTextColor(Color.parseColor("#CCFFFFFF"));
            WeImageView weImageView2 = this.f113892i;
            if (weImageView2 != null) {
                weImageView2.r(Color.parseColor("#FFFFFF"), 0.3f);
            }
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f113885b;
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.P(headerView, 3, false);
        }
        View view7 = this.f113887d;
        if (view7 != null && (wxRecyclerAdapter = this.f113885b) != null) {
            wxRecyclerAdapter.P(view7, 2, false);
        }
        contentRv.setAdapter(this.f113885b);
    }

    public final boolean g() {
        return ((Boolean) ((oh5.n) this.f113896m).getValue()).booleanValue();
    }

    public final void h() {
        View view = this.f113895l;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper", "onPanelClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper", "onPanelClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f113900q.dead();
    }

    public final void i() throws Resources.NotFoundException {
        View viewFindViewById;
        this.f113894k = null;
        this.f113886c.clear();
        View view = this.f113887d;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper", "onWallEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper", "onWallEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f113888e;
        if (view2 != null && (viewFindViewById = view2.findViewById(R.id.frh)) != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                int i16 = marginLayoutParams.leftMargin;
                int i17 = marginLayoutParams.topMargin;
                int i18 = marginLayoutParams.rightMargin;
                int dimensionPixelOffset = viewFindViewById.getContext().getResources().getDimensionPixelOffset(R.dimen.do_res_0x7f07013b);
                View view3 = this.f113887d;
                marginLayoutParams.setMargins(i16, i17, i18, dimensionPixelOffset - (view3 != null ? view3.getHeight() : 0));
            }
        }
        View view4 = this.f113888e;
        if (view4 != null) {
            view4.postInvalidate();
        }
        View view5 = this.f113895l;
        if (view5 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view5, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper", "onWallEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper", "onWallEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        MaxHeightWxRecyclerView maxHeightWxRecyclerView = this.f113884a;
        if (maxHeightWxRecyclerView != null) {
            maxHeightWxRecyclerView.setPadding(maxHeightWxRecyclerView.getPaddingLeft(), maxHeightWxRecyclerView.getPaddingTop(), maxHeightWxRecyclerView.getPaddingRight(), 0);
        }
        WxRecyclerAdapter wxRecyclerAdapter = this.f113885b;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        }
    }

    public final void j(FinderJumpInfo finderJumpInfo) {
        String string;
        Context context;
        String str;
        jp1 jp1Var;
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        lf0.g gVar = new lf0.g();
        nc ncVar = nc.f334681a;
        x0 x0Var = (x0) ncVar.i(x0.class);
        String str2 = "";
        if (x0Var == null || (jp1Var = x0Var.f444317q) == null || (string = Long.valueOf(jp1Var.getLong(0)).toString()) == null) {
            string = "";
        }
        gVar.h("liveId", string);
        x0 x0Var2 = (x0) ncVar.i(x0.class);
        gVar.h("objectId", ah0.v.t(x0Var2 != null ? x0Var2.f444313m : 0L));
        v0 v0Var = (v0) ncVar.i(v0.class);
        if (v0Var != null && (str = v0Var.f444185n) != null) {
            str2 = str;
        }
        gVar.h("finderUserName", str2);
        gVar.h("liveToken", "test");
        tb2.e eVar = nc.E;
        gVar.r("isAnchor", eVar != null ? k4.f304092a.C1(eVar) : false);
        m2.j("GiftWallViewHelper", "[getLiteAppStoreData] nativeData = " + gVar, null);
        sVar.d(b1.d(new oh5.l("nativeData", gVar)));
        sVar.f135536d = new n(this, sVar, finderJumpInfo);
        MaxHeightWxRecyclerView maxHeightWxRecyclerView = this.f113884a;
        if (maxHeightWxRecyclerView == null || (context = maxHeightWxRecyclerView.getContext()) == null) {
            return;
        }
        ((d2) ((pa) n0.c(pa.class))).Nc(context, finderJumpInfo, sVar);
    }

    public final void k(xb5.t scene) {
        k0 k0Var;
        t7 t7Var;
        o82.d dVar;
        wo1 wo1Var;
        kotlin.jvm.internal.o.g(scene, "scene");
        nc ncVar = nc.f334681a;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        boolean z16 = false;
        if (liveRoomControllerStore != null && (t7Var = (t7) liveRoomControllerStore.controller(t7.class)) != null && (dVar = t7Var.f431764m) != null && (wo1Var = (wo1) dVar.getValue()) != null && wo1Var.getBoolean(0)) {
            z16 = true;
        }
        m2.j("GiftWallViewHelper", "[refreshData] hasGiftWallNow = " + z16, null);
        this.f113899p = scene;
        if (!z16) {
            i();
            return;
        }
        MaxHeightWxRecyclerView maxHeightWxRecyclerView = this.f113884a;
        if (maxHeightWxRecyclerView == null || (k0Var = nc.f334687d) == null) {
            return;
        }
        ld2.u.o(k0Var, p1.f293216c, null, new u(this, maxHeightWxRecyclerView, scene, null), 2, null);
    }

    public final void l(String str) {
        if (k4.f304092a.A1()) {
            bv4.m mVarC = n0.c(h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, i4.H1, str, null, 4, null);
        } else {
            bv4.m mVarC2 = n0.c(p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            p0.Ma((p0) mVarC2, q3.T1, str, 0L, null, null, null, null, null, 252, null);
        }
    }
}
