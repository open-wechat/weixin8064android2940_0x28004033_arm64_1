package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class z1 extends com.tencent.mm.plugin.finder.convert.b implements com.tencent.mm.plugin.finder.feed.j8 {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.feed.j8 f122296g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f122297h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.j8 f122298i;

    /* renamed from: m, reason: collision with root package name */
    public View f122299m;

    /* renamed from: n, reason: collision with root package name */
    public WeImageView f122300n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f122301o;

    /* renamed from: p, reason: collision with root package name */
    public ViewGroup f122302p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f122303q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(c75.s0 holder, BaseFinderFeed currentItem, com.tencent.mm.plugin.finder.feed.j8 contract, boolean z16) throws IllegalArgumentException {
        super(holder, currentItem);
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(currentItem, "currentItem");
        kotlin.jvm.internal.o.g(contract, "contract");
        this.f122296g = contract;
        this.f122297h = z16;
        if (!com.tencent.mm.plugin.finder.feed.j8.class.isInterface()) {
            throw new IllegalArgumentException("T must be an interface".toString());
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(com.tencent.mm.plugin.finder.feed.j8.class.getClassLoader(), new Class[]{com.tencent.mm.plugin.finder.feed.j8.class}, ah0.v.f3297b);
        if (objNewProxyInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderFeedContract");
        }
        this.f122298i = (com.tencent.mm.plugin.finder.feed.j8) objNewProxyInstance;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: F1 */
    public xm2.j7 getP() {
        return this.f122298i.getP();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.s4 F2(com.tencent.mm.ui.widget.dialog.i1 bottomSheet, BaseFinderFeed feed, int i16, c75.s0 holder) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return this.f122298i.F2(bottomSheet, feed, i16, holder);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 N3(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        return this.f122298i.N3(feed, sheet, holder);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void S0(BaseFinderFeed feed, boolean z16, int i16, al2 al2Var) {
        kotlin.jvm.internal.o.g(feed, "feed");
        this.f122298i.S0(feed, z16, i16, al2Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public String W1(BaseFinderFeed baseFinderFeed) {
        return this.f122298i.W1(baseFinderFeed);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 Y(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return this.f122298i.Y(feed, sheet);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: Z1 */
    public androidx.recyclerview.widget.v2 getD() {
        return this.f122298i.getD();
    }

    @Override // com.tencent.mm.plugin.finder.convert.b, com.tencent.mm.plugin.finder.convert.o0
    public void b() {
        c75.s0 holder = this.f97405d;
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.a_x);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        this.f122299m = viewN;
        View viewN2 = holder.n(R.id.i1g);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        this.f122301o = (TextView) viewN2;
        View viewN3 = holder.n(R.id.h6i);
        kotlin.jvm.internal.o.f(viewN3, "getView(...)");
        this.f122300n = (WeImageView) viewN3;
        View viewN4 = holder.n(R.id.a_x);
        kotlin.jvm.internal.o.f(viewN4, "getView(...)");
        this.f122302p = (ViewGroup) viewN4;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        View view = this.f122299m;
        if (view == null) {
            kotlin.jvm.internal.o.o("awesomeContainer");
            throw null;
        }
        ((kq1.a) vVar).pe(view, "finder_feed_like");
        View view2 = this.f122299m;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("awesomeContainer");
            throw null;
        }
        view2.setHapticFeedbackEnabled(false);
        if (this.f97406e.getFeedObject().isLive()) {
            View view3 = this.f122299m;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("awesomeContainer");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderColumnCardAwesomeLayoutHelper", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/ui/FinderColumnCardAwesomeLayoutHelper", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        c();
        View view4 = this.f122299m;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("awesomeContainer");
            throw null;
        }
        view4.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.finder.ui.w1
            /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
            /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
                /*
                    r10 = this;
                    java.lang.String r0 = "com/tencent/mm/plugin/finder/ui/FinderColumnCardAwesomeLayoutHelper$bindInteractionListeners$1"
                    java.lang.String r1 = "android/view/View$OnTouchListener"
                    java.lang.String r2 = "onTouch"
                    java.lang.String r3 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                    java.util.ArrayList r4 = new java.util.ArrayList
                    r4.<init>()
                    r4.add(r11)
                    r4.add(r12)
                    java.lang.Object[] r5 = r4.toArray()
                    r4.clear()
                    r4 = r10
                    ie0.a.b(r0, r1, r2, r3, r4, r5)
                    java.lang.String r0 = "p0"
                    kotlin.jvm.internal.o.g(r11, r0)
                    java.lang.String r11 = "p1"
                    kotlin.jvm.internal.o.g(r12, r11)
                    com.tencent.mm.plugin.finder.ui.z1 r11 = r10.f122205d
                    r11.getClass()
                    int r0 = r12.getActionMasked()
                    xc3.r r1 = xc3.r.INSTANCE
                    r2 = 1
                    java.lang.String r3 = "ce_feed_like"
                    if (r0 == 0) goto L48
                    if (r0 == r2) goto L41
                    r4 = 5
                    if (r0 == r4) goto L48
                    r11 = 6
                    if (r0 == r11) goto L41
                    goto L4f
                L41:
                    r1.r2(r3, r12)
                    r1.G9(r3)
                    goto L4f
                L48:
                    r11.f122303q = r2
                    java.lang.String r11 = "<FeedLike>"
                    r1.m7(r3, r11)
                L4f:
                    java.lang.String r6 = "com/tencent/mm/plugin/finder/ui/FinderColumnCardAwesomeLayoutHelper$bindInteractionListeners$1"
                    java.lang.String r7 = "android/view/View$OnTouchListener"
                    java.lang.String r8 = "onTouch"
                    java.lang.String r9 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                    r4 = 0
                    r5 = r10
                    ie0.a.i(r4, r5, r6, r7, r8, r9)
                    r11 = 0
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.w1.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        View view5 = this.f122299m;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("awesomeContainer");
            throw null;
        }
        view5.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.ui.x1
            @Override // android.view.View.OnClickListener
            public final void onClick(View p06) throws JSONException {
                String str;
                FinderLikeDrawer finderLikeDrawer;
                g42.d dVarR;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(p06);
                Object[] array = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderColumnCardAwesomeLayoutHelper$bindInteractionListeners$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                kotlin.jvm.internal.o.g(p06, "p0");
                z1 z1Var = this.f122232d;
                if (z1Var.f122303q) {
                    z1Var.f122303q = false;
                } else {
                    xc3.r rVar = xc3.r.INSTANCE;
                    rVar.m7("ce_feed_like", "<FeedLike>");
                    rVar.r2("ce_feed_like", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
                    rVar.G9("ce_feed_like");
                }
                BaseFinderFeed baseFinderFeed = z1Var.f97406e;
                if (baseFinderFeed != null) {
                    if (j42.i0.b(baseFinderFeed.getFeedObject().getFeedObject())) {
                        boolean zB0 = z1Var.f122296g.b0();
                        c75.s0 s0Var = z1Var.f97405d;
                        if (zB0) {
                            Context context = s0Var.itemView.getContext();
                            Activity activity = context instanceof Activity ? (Activity) context : null;
                            if (activity != null && (finderLikeDrawer = (FinderLikeDrawer) activity.findViewById(R.id.edo)) != null) {
                                FinderLikeDrawer.w(finderLikeDrawer, z1Var.f97405d, baseFinderFeed.getFeedObject(), null, 0, null, null, 56, null);
                            }
                            str = "open like in self scene";
                        } else {
                            SystemClock.elapsedRealtime();
                            BaseFinderFeed baseFinderFeed2 = (BaseFinderFeed) s0Var.f20435i;
                            oh5.l lVarK = jm2.m1.f281151h.k(baseFinderFeed2.getFeedObject().getFeedObject());
                            boolean zBooleanValue = ((Boolean) lVarK.f319907d).booleanValue();
                            boolean zBooleanValue2 = ((Boolean) lVarK.f319908e).booleanValue();
                            boolean z16 = !zBooleanValue;
                            if (z16) {
                                j42.a1.v(s0Var.itemView);
                                View viewN5 = s0Var.n(R.id.f41459g22);
                                if (viewN5 != null) {
                                    ArrayList arrayList3 = new ArrayList();
                                    ThreadLocal threadLocal2 = je0.c.f279565a;
                                    arrayList3.add(8);
                                    Collections.reverse(arrayList3);
                                    ie0.a.d(viewN5, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/FinderColumnCardAwesomeLayoutHelper", "likeFeed", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;IZ)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    viewN5.setVisibility(((Integer) arrayList3.get(0)).intValue());
                                    ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/ui/FinderColumnCardAwesomeLayoutHelper", "likeFeed", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;IZ)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                }
                                baseFinderFeed2.T0(true);
                                baseFinderFeed2.o1(false);
                            }
                            boolean z17 = z16 ? false : zBooleanValue2;
                            ((fk2.f3) bv4.n0.c(fk2.f3.class)).ga(s0Var, baseFinderFeed2.getItemId(), baseFinderFeed2.getFeedObject());
                            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                            Context context2 = s0Var.f20431e;
                            kotlin.jvm.internal.o.f(context2, "getContext(...)");
                            long itemId = baseFinderFeed2.getItemId();
                            pn2.f0 f0Var = pn2.f0.f329013a;
                            f0Var.i();
                            f3Var.ma(context2, itemId, "animation_effects_type", f0Var.i() != 0 ? 1 : 0);
                            z1Var.f122296g.f5(baseFinderFeed2, z16, false, 1, z17);
                            boolean z18 = context2 instanceof MMFragmentActivity;
                            jz jzVar = z18 ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
                            if (jzVar != null) {
                                jzVar.J3();
                            }
                            z1Var.c();
                            if (baseFinderFeed2.getFeedObject().isMsgLikeEvent()) {
                                if (z16) {
                                    FinderObject feedObject = baseFinderFeed2.getFeedObject().getFeedObject();
                                    feedObject.setIncFriendLikeCount(feedObject.getIncFriendLikeCount() + 1);
                                } else if (!zBooleanValue2) {
                                    FinderObject feedObject2 = baseFinderFeed2.getFeedObject().getFeedObject();
                                    feedObject2.setIncFriendLikeCount(feedObject2.getIncFriendLikeCount() - 1);
                                }
                            }
                            FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
                            long itemId2 = baseFinderFeed2.getItemId();
                            dl.ka kaVar = feedUpdateEvent.f51600g;
                            kaVar.f213389a = itemId2;
                            kaVar.f213390b = 4;
                            kaVar.f213393e = z16 ? 1 : 0;
                            feedUpdateEvent.e();
                            jz jzVar2 = z18 ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
                            if (jzVar2 != null && (dVarR = pp2.k9.R(jzVar2, 0, 1, null)) != null) {
                                if (z16) {
                                    dVarR.a(new g42.a(7, baseFinderFeed2.getItemId()));
                                } else {
                                    dVarR.a(new g42.a(8, baseFinderFeed2.getItemId()));
                                }
                            }
                            if (z16 && s0Var.getAdapterPosition() == 0) {
                                d05.z zVar = d05.z.f207384a;
                                if (!(context2 instanceof AppCompatActivity)) {
                                    throw new IllegalStateException("Check failed.".toString());
                                }
                                wl2.q qVar = ((wl2.w) zVar.a((AppCompatActivity) context2).a(wl2.w.class)).f393450f;
                                if (qVar != null) {
                                    qVar.a();
                                    qVar.b("like");
                                }
                            }
                            s0Var.n(R.id.a_x).setTag(R.id.e5w, Boolean.valueOf(z16));
                            str = "can like other";
                        }
                    } else {
                        str = "forbid like";
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("FinderColumnCardAwesomeLayoutHelper", "[onClickLike] feedId:" + ah0.v.t(baseFinderFeed.getItemId()) + " res=" + str, null);
                    h12.u uVar = h12.j0.f258004e;
                    p06.announceForAccessibility(uVar.a(p06, true));
                    p06.setContentDescription(uVar.a(p06, false));
                }
                ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderColumnCardAwesomeLayoutHelper$bindInteractionListeners$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        View view6 = this.f122299m;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("awesomeContainer");
            throw null;
        }
        view6.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tencent.mm.plugin.finder.ui.y1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View p06) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(p06);
                Object[] array = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderColumnCardAwesomeLayoutHelper$bindInteractionListeners$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
                kotlin.jvm.internal.o.g(p06, "p0");
                z1 z1Var = this.f122261d;
                BaseFinderFeed baseFinderFeed = z1Var.f97406e;
                if (baseFinderFeed != null && !j42.i0.g(baseFinderFeed.getFeedObject().getFeedObject()) && ((Number) ((o32.g) ((oh5.n) a20.X6).getValue()).p()).intValue() != 0 && j42.i0.b(baseFinderFeed.getFeedObject().getFeedObject()) && !z1Var.f122296g.b0() && ((Number) ((o32.g) ((oh5.n) a20.f119150o1).getValue()).p()).intValue() == 1) {
                    j42.r.f(baseFinderFeed.getContact());
                }
                ie0.a.i(true, this, "com/tencent/mm/plugin/finder/ui/FinderColumnCardAwesomeLayoutHelper$bindInteractionListeners$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                return true;
            }
        });
        this.f97407f.alive();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public boolean b0() {
        return this.f122298i.b0();
    }

    public final void c() {
        jm2.g1 g1Var = jm2.m1.f281150g;
        jm2.m1 m1Var = jm2.m1.f281151h;
        BaseFinderFeed baseFinderFeed = this.f97406e;
        oh5.l lVarK = m1Var.k(baseFinderFeed.getFeedObject().getFeedObject());
        boolean zBooleanValue = ((Boolean) lVarK.f319907d).booleanValue();
        boolean zBooleanValue2 = ((Boolean) lVarK.f319908e).booleanValue();
        if (baseFinderFeed != null) {
            pp2.w5 w5Var = (pp2.w5) bv4.n0.c(pp2.w5.class);
            pp2.v5 v5Var = new pp2.v5();
            v5Var.f329601b = zBooleanValue;
            v5Var.f329600a = baseFinderFeed.getIsPreview();
            baseFinderFeed.getFeedObject().getFeedObject().getObjectType();
            v5Var.f329602c = this.f122296g.b0();
            v5Var.f329603d = this.f122297h;
            v5Var.f329604e = j42.r.f(baseFinderFeed.getContact());
            v5Var.f329605f = zBooleanValue2;
            v5Var.f329606g = dl2.c0.f214813a.e(baseFinderFeed.getFeedObject().getFeedObject().getObjectType());
            v5Var.f329607h = baseFinderFeed.getFeedObject().getFeedObject();
            v5Var.f329609j = j42.i0.b(baseFinderFeed.getFeedObject().getFeedObject());
            WeImageView weImageView = this.f122300n;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("likeIcon");
                throw null;
            }
            jk2.m0 m0Var = (jk2.m0) w5Var;
            m0Var.ga(weImageView, v5Var);
            TextView textView = this.f122301o;
            if (textView == null) {
                kotlin.jvm.internal.o.o("likeTv");
                throw null;
            }
            ViewGroup viewGroup = this.f122302p;
            if (viewGroup != null) {
                m0Var.ya(textView, viewGroup, v5Var);
            } else {
                kotlin.jvm.internal.o.o("likeContainer");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public com.tencent.mm.plugin.finder.view.s4 c2() {
        return this.f122298i.c2();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void f5(BaseFinderFeed feed, boolean z16, boolean z17, int i16, boolean z18) {
        kotlin.jvm.internal.o.g(feed, "feed");
        this.f122298i.f5(feed, z16, z17, i16, z18);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void g3(FinderItem feed, boolean z16, c75.s0 s0Var, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        this.f122298i.g3(feed, z16, s0Var, i16);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: getActivity */
    public MMActivity getF115726d() {
        return this.f122298i.getF115726d();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.t4 j4(BaseFinderFeed feed, int i16, c75.s0 holder, di5.a aVar) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return this.f122298i.j4(feed, i16, holder, aVar);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.t4 q0(BaseFinderFeed feed, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return this.f122298i.q0(feed, holder);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.r4 q6(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return this.f122298i.q6(feed, sheet);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 t1(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return this.f122298i.t1(feed, sheet);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void w0(BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        this.f122298i.w0(feed);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public boolean w3() {
        return this.f122298i.w3();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public boolean w5() {
        return this.f122298i.w5();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 y4(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return this.f122298i.y4(feed, sheet, i16);
    }
}
