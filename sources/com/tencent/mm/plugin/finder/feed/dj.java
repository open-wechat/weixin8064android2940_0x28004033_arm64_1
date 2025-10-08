package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.al2;
import wq4.ku0;
import wq4.q04;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class dj {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f100708a;

    /* renamed from: b, reason: collision with root package name */
    public final zk f100709b;

    /* renamed from: c, reason: collision with root package name */
    public final FinderRefreshLayout f100710c;

    /* renamed from: d, reason: collision with root package name */
    public final WxRecyclerView f100711d;

    /* renamed from: e, reason: collision with root package name */
    public WxRecyclerAdapter f100712e;

    /* renamed from: f, reason: collision with root package name */
    public final sf2.u2 f100713f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f100714g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f100715h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f100716i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f100717j;

    /* renamed from: k, reason: collision with root package name */
    public final ni f100718k;

    /* renamed from: l, reason: collision with root package name */
    public ti2.a f100719l;

    public dj(MMActivity context, zk presenter) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f100708a = context;
        this.f100709b = presenter;
        View viewFindViewById = context.findViewById(R.id.lr8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        FinderRefreshLayout finderRefreshLayout = (FinderRefreshLayout) viewFindViewById;
        this.f100710c = finderRefreshLayout;
        View viewFindViewById2 = context.findViewById(R.id.f42764la3);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f100711d = (WxRecyclerView) viewFindViewById2;
        this.f100713f = new sf2.u2();
        this.f100714g = oh5.h.a(new qi(this));
        this.f100715h = oh5.h.a(new ri(this));
        this.f100718k = new ni(this, finderRefreshLayout);
    }

    public static void h(dj djVar, View view, c75.s0 s0Var, sf2.r1 r1Var, di5.a aVar, int i16, boolean z16, int i17, Object obj) {
        boolean z17;
        ku0 ku0Var;
        FinderItem feedObject;
        LinkedList<q04> mediaList;
        djVar.getClass();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback", "updateEndHintLayout", "(Landroid/view/View;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;Lkotlin/jvm/functions/Function0;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback", "updateEndHintLayout", "(Landroid/view/View;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedVideo;Lkotlin/jvm/functions/Function0;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = (TextView) view.findViewById(R.id.f42116iq4);
        if (com.tencent.mm.sdk.platformtools.x8.K0(r1Var.getFeedObject().getDescription())) {
            textView.setVisibility(8);
            textView.setText("");
        } else {
            textView.setVisibility(0);
            textView.setText(r1Var.getFeedObject().getDescriptionSpan());
        }
        q04 q04Var = (q04) ph5.n0.V(r1Var.getFeedObject().getMediaList());
        ImageView imageView = (ImageView) view.findViewById(R.id.qzn);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.qzm);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.f42114iq2);
        if (imageView3 != null) {
            Object obj2 = s0Var.f20435i;
            BaseFinderFeed baseFinderFeed = obj2 instanceof BaseFinderFeed ? (BaseFinderFeed) obj2 : null;
            q04 first = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (mediaList = feedObject.getMediaList()) == null) ? null : mediaList.getFirst();
            oe2.p1 p1Var = oe2.p1.f319052a;
            if (imageView != null && first != null) {
                imageView.setImageBitmap(null);
                Object o4Var = !com.tencent.mm.sdk.platformtools.x8.K0(first.getString(41)) ? new oe2.o4(first, f40.f119621e, null, 4, null) : !com.tencent.mm.sdk.platformtools.x8.K0(first.getString(16)) ? new oe2.a4(first, f40.f119621e, null, 4, null) : null;
                if (o4Var != null) {
                    gj0.c cVarB = p1Var.c().b(o4Var, p1Var.h(oe2.o1.C));
                    yi yiVar = new yi(imageView2, djVar, imageView);
                    cVarB.getClass();
                    cVarB.f247285d = yiVar;
                    cVarB.a();
                }
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(q04Var.getString(41))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLongVideoRelViewCallback", "updateEndHintLayout: use full cover url, feedId=".concat(ah0.v.t(r1Var.getItemId())), null);
                p1Var.e().c(new oe2.o4(q04Var, f40.f119621e, null, 4, null), imageView3, p1Var.h(oe2.o1.C));
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(q04Var.getString(16))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLongVideoRelViewCallback", "updateEndHintLayout: use thumb url, feedId=".concat(ah0.v.t(r1Var.getItemId())), null);
                p1Var.e().c(new oe2.l1(q04Var, f40.f119622f, null, null, 12, null), imageView3, p1Var.h(oe2.o1.C));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLongVideoRelViewCallback", "updateEndHintLayout: use cover url, feedId=".concat(ah0.v.t(r1Var.getItemId())), null);
                p1Var.e().c(new oe2.a4(q04Var, f40.f119621e, null, 4, null), imageView3, p1Var.h(oe2.o1.C));
            }
        }
        FeedData feedDataA = FeedData.Companion.a(r1Var);
        view.findViewById(R.id.iq8).setOnClickListener(new zi(djVar, s0Var));
        View viewFindViewById = view.findViewById(R.id.iq7);
        if (viewFindViewById != null) {
            djVar.f100716i = false;
            zd2 object_extend = r1Var.getFeedObject().getFinderObject().getObject_extend();
            int integer = (object_extend == null || (ku0Var = (ku0) object_extend.getCustom(38)) == null) ? 0 : ku0Var.getInteger(0);
            MMActivity context = djVar.f100708a;
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            int i18 = z16 ? 1 : 2;
            long itemId = ((sf2.j5) s0Var.f20435i).getItemId();
            kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar2.pe(viewFindViewById, "card_continue_play_button");
            StringBuilder sb6 = new StringBuilder("card_continue_play_button_");
            sb6.append(al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
            sb6.append('_');
            sb6.append(ah0.v.t(feedDataA.getId()));
            aVar2.Fe(viewFindViewById, sb6.toString());
            aVar2.xd(viewFindViewById, 32, 1, true);
            aVar2.da(viewFindViewById, new l52.u1(feedDataA, i18, itemId, integer));
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
            lVarArr[1] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
            lVarArr[2] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : "");
            aVar2.Xd(viewFindViewById, ph5.c1.j(lVarArr));
            z17 = true;
            viewFindViewById.setOnClickListener(new aj(feedDataA, djVar, z16, s0Var, integer, aVar));
        } else {
            z17 = true;
        }
        view.setOnClickListener(bj.f100527d);
        djVar.f100716i = z17;
        View viewFindViewById2 = view.findViewById(R.id.qzo);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        djVar.b((TextView) viewFindViewById2, 3, r1Var, context2, new cj(r1Var, djVar, feedDataA, s0Var, aVar), z16);
    }

    public final void a() {
        MMActivity mMActivity = this.f100708a;
        View viewFindViewById = mMActivity.findViewById(R.id.iql);
        ViewGroup.LayoutParams layoutParams = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            View viewFindViewById2 = mMActivity.findViewById(R.id.ipw);
            kotlin.jvm.internal.o.d(viewFindViewById2);
            layoutParams2.topMargin = ah0.v.s(viewFindViewById2)[1] + viewFindViewById2.getHeight();
        }
        View viewFindViewById3 = mMActivity.findViewById(R.id.iql);
        if (viewFindViewById3 != null) {
            viewFindViewById3.requestLayout();
        }
    }

    public final void b(TextView textView, int i16, sf2.r1 r1Var, Context context, di5.a aVar, boolean z16) {
        ku0 ku0Var;
        if (this.f100717j) {
            return;
        }
        int integer = 0;
        if (i16 <= 0) {
            if (z16) {
                this.f100716i = false;
                aVar.invoke();
                return;
            }
            return;
        }
        zd2 object_extend = r1Var.getFeedObject().getFinderObject().getObject_extend();
        if (object_extend != null && (ku0Var = (ku0) object_extend.getCustom(38)) != null) {
            integer = ku0Var.getInteger(0);
        }
        String string = integer != 1 ? integer != 2 ? context.getResources().getString(R.string.m2q, Integer.valueOf(i16)) : context.getResources().getString(R.string.m2r, Integer.valueOf(i16)) : context.getResources().getString(R.string.m2p, Integer.valueOf(i16));
        kotlin.jvm.internal.o.d(string);
        textView.setText(string);
        rd5.u0 u0Var = rd5.t0.f344539d;
        pi piVar = new pi(this, textView, i16, r1Var, context, aVar, z16);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.w(piVar, 1000L, "MicroMsg.FinderLongVideoRelViewCallback");
    }

    public final void c(ti2.a aVar) {
        if (aVar != null) {
            ti2.a aVar2 = this.f100719l;
            if (aVar2 != null) {
                WxRecyclerAdapter wxRecyclerAdapter = this.f100712e;
                if (wxRecyclerAdapter == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                wxRecyclerAdapter.e0(aVar2.getItemId(), false);
                this.f100719l = null;
            }
            this.f100719l = aVar;
            WxRecyclerAdapter wxRecyclerAdapter2 = this.f100712e;
            if (wxRecyclerAdapter2 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            if (wxRecyclerAdapter2.getData().size() > 0) {
                WxRecyclerAdapter wxRecyclerAdapter3 = this.f100712e;
                if (wxRecyclerAdapter3 == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                if (wxRecyclerAdapter3.S(aVar)) {
                    return;
                }
                WxRecyclerAdapter wxRecyclerAdapter4 = this.f100712e;
                if (wxRecyclerAdapter4 != null) {
                    wxRecyclerAdapter4.N(aVar, false, 0);
                } else {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            r6 = this;
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r0 = r6.f100712e
            java.lang.String r1 = "adapter"
            r2 = 0
            if (r0 == 0) goto L57
            java.util.List r0 = r0.getData()
            int r0 = r0.size()
            if (r0 <= 0) goto L56
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r0 = r6.f100712e
            if (r0 == 0) goto L52
            sf2.u2 r3 = r6.f100713f
            boolean r0 = r0.S(r3)
            if (r0 != 0) goto L56
            ti2.a r0 = r6.f100719l
            r4 = 0
            if (r0 == 0) goto L43
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r5 = r6.f100712e
            if (r5 == 0) goto L3f
            boolean r5 = r5.S(r0)
            if (r5 == 0) goto L2d
            goto L2e
        L2d:
            r0 = r2
        L2e:
            if (r0 == 0) goto L43
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r0 = r6.f100712e
            if (r0 == 0) goto L3b
            r5 = 1
            r0.N(r3, r4, r5)
            oh5.f0 r0 = oh5.f0.f319900a
            goto L44
        L3b:
            kotlin.jvm.internal.o.o(r1)
            throw r2
        L3f:
            kotlin.jvm.internal.o.o(r1)
            throw r2
        L43:
            r0 = r2
        L44:
            if (r0 != 0) goto L56
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r0 = r6.f100712e
            if (r0 == 0) goto L4e
            r0.M(r3, r4)
            goto L56
        L4e:
            kotlin.jvm.internal.o.o(r1)
            throw r2
        L52:
            kotlin.jvm.internal.o.o(r1)
            throw r2
        L56:
            return
        L57:
            kotlin.jvm.internal.o.o(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.dj.d():void");
    }

    public final View e() {
        Object value = ((oh5.n) this.f100714g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void f(int i16) {
        WxRecyclerAdapter wxRecyclerAdapter = this.f100712e;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyItemChanged(i16 + wxRecyclerAdapter.X());
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    public final void g(boolean z16) {
        View viewFindViewById = this.f100708a.findViewById(R.id.iql);
        if (viewFindViewById != null) {
            viewFindViewById.post(new wi(this));
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback", "setRelativeListProgressVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback", "setRelativeListProgressVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
