package com.tencent.mm.plugin.finder.convert;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Html;
import android.text.SpannableString;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.events.FinderColumnUpdatePostionEvent;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberTimelineUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.EllipsizedTextView;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.view.FinderCountDownTextView;
import com.tencent.mm.plugin.finder.view.FinderHotCommentLayout;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderDescPanelUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.b10;
import com.tencent.mm.plugin.finder.viewmodel.component.c10;
import com.tencent.mm.plugin.finder.viewmodel.component.d10;
import com.tencent.mm.plugin.finder.viewmodel.component.f80;
import com.tencent.mm.plugin.finder.viewmodel.component.g10;
import com.tencent.mm.plugin.finder.viewmodel.component.h00;
import com.tencent.mm.plugin.finder.viewmodel.component.i00;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.m10;
import com.tencent.mm.plugin.finder.viewmodel.component.p60;
import com.tencent.mm.plugin.finder.viewmodel.component.v40;
import com.tencent.mm.plugin.finder.viewmodel.component.v70;
import com.tencent.mm.plugin.finder.viewmodel.component.w70;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.FlowTextMixView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.RingProgressView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import wq4.al2;
import wq4.bj2;
import wq4.cd2;
import wq4.ce2;
import wq4.cj2;
import wq4.dc0;
import wq4.de2;
import wq4.ee2;
import wq4.ef2;
import wq4.hr2;
import wq4.ke2;
import wq4.kg2;
import wq4.kj2;
import wq4.nd2;
import wq4.q04;
import wq4.ss0;
import wq4.tb2;
import wq4.ua0;
import wq4.vc2;
import wq4.vl2;
import wq4.w26;
import wq4.wc2;
import wq4.xe2;
import wq4.zc2;
import wq4.zd2;

/* loaded from: classes2.dex */
public abstract class od extends b7 {
    public static boolean Q;
    public static int S;
    public View A;
    public boolean B;
    public RecyclerView C;
    public final int D;
    public boolean E;
    public final int[] F;
    public final Rect G;
    public final boolean H;
    public final boolean I;

    /* renamed from: J */
    public final FinderFeedFullConvert$uiLifecycleObserver$1 f98483J;
    public Runnable K;
    public final List L;
    public final x8 M;

    /* renamed from: f */
    public final com.tencent.mm.plugin.finder.feed.j8 f98484f;

    /* renamed from: g */
    public final boolean f98485g;

    /* renamed from: h */
    public final int f98486h;

    /* renamed from: i */
    public final boolean f98487i;

    /* renamed from: m */
    public long f98488m;

    /* renamed from: n */
    public long f98489n;

    /* renamed from: o */
    public int f98490o;

    /* renamed from: p */
    public boolean f98491p;

    /* renamed from: q */
    public AnimatorSet f98492q;

    /* renamed from: r */
    public AnimatorSet f98493r;

    /* renamed from: s */
    public final HashSet f98494s;

    /* renamed from: t */
    public final oh5.g f98495t;

    /* renamed from: u */
    public final oh5.g f98496u;

    /* renamed from: v */
    public final oh5.g f98497v;

    /* renamed from: w */
    public final oh5.g f98498w;

    /* renamed from: x */
    public final oh5.g f98499x;

    /* renamed from: y */
    public final oh5.g f98500y;

    /* renamed from: z */
    public c75.s0 f98501z;
    public static final w7 N = new w7(null);
    public static final Map P = new LinkedHashMap();
    public static float R = ((Number) a20.f118939a.o0().p()).floatValue();

    static {
        int i16;
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        S = (int) (i17 * R);
    }

    public od(com.tencent.mm.plugin.finder.feed.j8 contract, boolean z16, int i16, boolean z17) {
        h42.c cVarL3;
        int i17;
        kotlin.jvm.internal.o.g(contract, "contract");
        this.f98484f = contract;
        this.f98485g = z16;
        this.f98486h = i16;
        this.f98487i = z17;
        this.f98488m = -1L;
        this.f98489n = -1L;
        this.f98491p = true;
        this.f98494s = new HashSet();
        this.f98495t = oh5.h.a(g8.f97842d);
        this.f98496u = oh5.h.a(d9.f97603d);
        oh5.h.a(new ld(this));
        this.f98497v = oh5.h.a(new u8(this));
        this.f98498w = oh5.h.a(new w8(this));
        oh5.h.a(new v8(this));
        oh5.h.a(new k8(this));
        oh5.h.a(new l8(this));
        this.f98499x = oh5.h.a(new md(this));
        this.f98500y = oh5.h.a(m8.f98322d);
        a20 a20Var = a20.f118939a;
        float fFloatValue = ((Number) a20Var.o0().p()).floatValue();
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        boolean z18 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i18 = pgVarA.f196354a;
        if (!z18 && i18 > (i17 = pgVarA.f196355b)) {
            i18 = i17;
        }
        int i19 = (int) (i18 * fFloatValue);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "init maxRecommendTvWidthPercentConfig=" + fFloatValue + "(ori=" + R + "),initMaxRecommendTvWidth=" + i19 + "(ori=" + S + ')', null);
        R = fFloatValue;
        S = i19;
        AppCompatActivity context = contract.getF115726d().getContext();
        if (context != null) {
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            if (jzVar != null && (cVarL3 = jzVar.L3(i16)) != null) {
                cVarL3.a(new v7(this, context));
            }
        }
        this.D = ((Number) ((o32.g) ((oh5.n) a20.f119322z8).getValue()).p()).intValue();
        com.tencent.mm.sdk.platformtools.a3.a(R.color.u6);
        is4.a.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 2.0f);
        this.F = new int[2];
        this.G = new Rect();
        this.H = ((Number) ((o32.g) ((oh5.n) a20.W).getValue()).p()).intValue() == 1;
        this.I = ((Number) a20Var.U0().p()).intValue() == 1;
        this.f98483J = new t52.c() { // from class: com.tencent.mm.plugin.finder.convert.FinderFeedFullConvert$uiLifecycleObserver$1
            public FinderFeedFullConvert$uiLifecycleObserver$1() {
            }

            @Override // t52.c
            public void onCreate(androidx.lifecycle.y var1) {
                kotlin.jvm.internal.o.g(var1, "var1");
            }

            @Override // t52.c
            public void onDestroy(androidx.lifecycle.y var1) {
                kotlin.jvm.internal.o.g(var1, "var1");
                od odVar = this.f97312d;
                Iterator it = odVar.f98494s.iterator();
                while (it.hasNext()) {
                    FinderFeedFullConvert$StateListener finderFeedFullConvert$StateListener = (FinderFeedFullConvert$StateListener) it.next();
                    hj2.c cVar = hj2.c.f262138a;
                    c75.s0 holder = finderFeedFullConvert$StateListener.f97311e;
                    kotlin.jvm.internal.o.g(holder, "holder");
                    int iHashCode = holder.hashCode();
                    hj2.c.f262139b.remove(Integer.valueOf(iHashCode));
                    hj2.c.f262140c.remove(Integer.valueOf(iHashCode));
                    finderFeedFullConvert$StateListener.dead();
                }
                odVar.f98494s.clear();
            }

            @Override // t52.c
            public void onPause(androidx.lifecycle.y var1) {
                kotlin.jvm.internal.o.g(var1, "var1");
            }

            @Override // t52.c
            public void onResume(androidx.lifecycle.y var1) {
                kotlin.jvm.internal.o.g(var1, "var1");
            }

            @Override // t52.c
            public void onStart(androidx.lifecycle.y var1) {
                kotlin.jvm.internal.o.g(var1, "var1");
            }

            @Override // t52.c
            public void onStop(androidx.lifecycle.y var1) {
                kotlin.jvm.internal.o.g(var1, "var1");
                this.f97312d.k0(var1);
            }
        };
        this.L = ph5.c0.i(Integer.valueOf(R.id.eds), Integer.valueOf(R.id.sx1));
        this.M = new x8(this);
    }

    public static void A(od odVar, c75.s0 holder, int i16, boolean z16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkJumpProfile");
        }
        if ((i18 & 2) != 0) {
            i16 = -1;
        }
        int i19 = i16;
        if ((i18 & 4) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        if ((i18 & 8) != 0) {
            i17 = 1;
        }
        int i26 = i17;
        odVar.getClass();
        kotlin.jvm.internal.o.g(holder, "holder");
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) holder.f20435i;
        if (b32.d.f(baseFinderFeed.getContact())) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "checkJumpProfile: contact, notExist", null);
            odVar.D1(holder, baseFinderFeed);
            return;
        }
        com.tencent.mm.plugin.finder.assist.m3.f96899a.a(holder, baseFinderFeed, odVar.f98484f, i19, odVar.L(holder), z17, i26);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.viewmodel.component.f4) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.f4.class)).f126305y = new d8(odVar, holder);
    }

    public static /* synthetic */ void F(od odVar, c75.s0 s0Var, BaseFinderFeed baseFinderFeed, boolean z16, int i16, Object obj) throws JSONException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkShowFollowLayout");
        }
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        odVar.E(s0Var, baseFinderFeed, z16);
    }

    public static /* synthetic */ void F0(od odVar, BaseFinderFeed baseFinderFeed, c75.s0 s0Var, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshCommentLayout");
        }
        if ((i16 & 4) != 0) {
            str = null;
        }
        odVar.E0(baseFinderFeed, s0Var, str);
    }

    public static /* synthetic */ void T0(od odVar, BaseFinderFeed baseFinderFeed, c75.s0 s0Var, int i16, boolean z16, int i17, Object obj) throws Resources.NotFoundException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshHotComment");
        }
        if ((i17 & 8) != 0) {
            z16 = false;
        }
        odVar.S0(baseFinderFeed, s0Var, i16, z16);
    }

    public static /* synthetic */ void V(od odVar, c75.s0 s0Var, BaseFinderFeed baseFinderFeed, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handlePostFakeOk");
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        odVar.U(s0Var, baseFinderFeed, z16);
    }

    public static /* synthetic */ void Z(od odVar, c75.s0 s0Var, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initBulletLayout");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        odVar.Y(s0Var, z16);
    }

    public static void h1(od odVar, BaseFinderFeed item, c75.s0 holder, boolean z16, int i16, Object obj) {
        View view;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshPostProgress");
        }
        odVar.getClass();
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean z17 = false;
        if (!item.C0()) {
            View viewN = holder.n(R.id.fw0);
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN2 = holder.n(R.id.gbz);
            if (viewN2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[refreshPostProgress] isPostFinish:" + item.getFeedObject().isPostFinish() + " isFinishPostSoon:" + item.getIsFinishPostSoon() + " postProgress:" + item.getFeedObject().getPostInfo().getInteger(4), null);
        if (item.getFeedObject().isPostFinish() || item.getFeedObject().getPostInfo().getInteger(4) >= 100 || item.w0()) {
            if (item.getIsFinishPostSoon()) {
                odVar.p0(item, holder);
                item.X0(false);
                return;
            }
            return;
        }
        if (((Boolean) a20.f118939a.W().p()).booleanValue() && holder.n(R.id.fw0) == null) {
            try {
                ViewStub viewStub = (ViewStub) holder.n(R.id.syg);
                if (viewStub != null) {
                    viewStub.inflate();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("FinderFeedFullConvert", e16, "", new Object[0]);
            }
        }
        RingProgressView ringProgressView = (RingProgressView) holder.n(R.id.l1z);
        if (ringProgressView == null) {
            return;
        }
        if (odVar.f98487i) {
            RingProgressView ringProgressView2 = (RingProgressView) holder.n(R.id.l1z);
            if (ringProgressView2 != null) {
                ringProgressView2.setForeColor(com.tencent.mm.sdk.platformtools.a3.a(R.color.u));
            }
            TextView textView = (TextView) holder.n(R.id.l1t);
            if (textView != null) {
                textView.setTextColor(com.tencent.mm.sdk.platformtools.a3.a(R.color.BW_0_Alpha_0_8));
            }
            TextView textView2 = (TextView) holder.n(R.id.dph);
            if (textView2 != null) {
                textView2.setTextColor(com.tencent.mm.sdk.platformtools.a3.a(R.color.BW_0_Alpha_0_8));
            }
            WeImageView weImageView = (WeImageView) holder.n(R.id.l06);
            if (weImageView != null) {
                weImageView.setIconColor(com.tencent.mm.sdk.platformtools.a3.a(R.color.BW_0_Alpha_0_8));
            }
            TextView textView3 = (TextView) holder.n(R.id.l08);
            if (textView3 != null) {
                textView3.setTextColor(com.tencent.mm.sdk.platformtools.a3.a(R.color.BW_0_Alpha_0_8));
            }
            WeImageView weImageView2 = (WeImageView) holder.n(R.id.l1k);
            if (weImageView2 != null) {
                weImageView2.setIconColor(com.tencent.mm.sdk.platformtools.a3.a(R.color.BW_0_Alpha_0_8));
            }
            TextView textView4 = (TextView) holder.n(R.id.l1m);
            if (textView4 != null) {
                textView4.setTextColor(com.tencent.mm.sdk.platformtools.a3.a(R.color.BW_0_Alpha_0_8));
            }
        }
        View viewN3 = holder.n(R.id.fw0);
        if (viewN3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN4 = holder.n(R.id.gbz);
        if (viewN4 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Context context = holder.f20431e;
        ringProgressView.setBackColor(context.getResources().getColor(R.color.u0));
        View viewN5 = holder.n(R.id.l20);
        View viewN6 = holder.n(R.id.l0b);
        TextView textView5 = (TextView) holder.n(R.id.dph);
        View viewN7 = holder.n(R.id.l1l);
        View viewN8 = holder.n(R.id.l07);
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal5 = je0.c.f279565a;
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(viewN8, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN8.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewN8, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (item.getFeedObject().isPostFailed()) {
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            view = viewN8;
            ie0.a.d(viewN6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewN5, arrayList7.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (item.getFeedObject().isPostFailedCanRetry()) {
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(0);
                Collections.reverse(arrayList8);
                ie0.a.d(viewN7, arrayList8.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN7.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(viewN7, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(8);
                Collections.reverse(arrayList9);
                ie0.a.d(viewN7, arrayList9.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN7.setVisibility(((Integer) arrayList9.get(0)).intValue());
                ie0.a.f(viewN7, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            kotlin.jvm.internal.o.d(textView5);
            com.tencent.mm.ui.sj.a(textView5);
            if (item.getFeedObject().isPostNoAuth()) {
                textView5.setText(Html.fromHtml(context.getResources().getString(R.string.ex6)));
                textView5.setOnClickListener(new ac(odVar));
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(0);
                Collections.reverse(arrayList10);
                ie0.a.d(viewN7, arrayList10.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN7.setVisibility(((Integer) arrayList10.get(0)).intValue());
                ie0.a.f(viewN7, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (item.getFeedObject().isEventClosed()) {
                textView5.setText(context.getResources().getString(R.string.ex4));
            } else if (item.getFeedObject().isEventExpired()) {
                textView5.setText(context.getResources().getString(R.string.ex5));
            } else {
                textView5.setText(context.getResources().getString(R.string.ngi));
            }
        } else {
            view = viewN8;
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            ie0.a.d(viewN6, arrayList11.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN6.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(0);
            Collections.reverse(arrayList12);
            ie0.a.d(viewN5, arrayList12.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList13 = new ArrayList();
            arrayList13.add(8);
            Collections.reverse(arrayList13);
            ie0.a.d(viewN7, arrayList13.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN7.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(viewN7, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostProgress", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView6 = (TextView) holder.n(R.id.l1t);
            if (textView6 != null) {
                com.tencent.mm.ui.sj.a(textView6);
            }
            j42.a1.z(ringProgressView, item.getFeedObject().getPostInfo().getInteger(4), "feed", "Finder.FeedFullConvert");
            TextView textView7 = (TextView) holder.n(R.id.r8f);
            vi2.t tVar = vi2.t.f382381d;
            long itemId = item.getItemId();
            Map map = vi2.t.f382382e;
            Long l16 = (Long) ((LinkedHashMap) map).get(Long.valueOf(itemId));
            if (l16 != null) {
                if (nt0.kc.a() - l16.longValue() >= ((Number) ((o32.g) ((oh5.n) c70.M).getValue()).p()).longValue() * 1000) {
                    z17 = true;
                }
            }
            if (z17) {
                textView7.setText(context.getResources().getString(R.string.nrg));
            } else {
                textView7.setText(context.getResources().getString(R.string.nrh));
                long itemId2 = item.getItemId();
                if (!map.containsKey(Long.valueOf(itemId2))) {
                    map.put(Long.valueOf(itemId2), Long.valueOf(nt0.kc.a()));
                }
                if (odVar.K == null) {
                    nd ndVar = new nd(textView7, context);
                    odVar.K = ndVar;
                    long jLongValue = ((Number) ((o32.g) ((oh5.n) c70.M).getValue()).p()).longValue() * 1000;
                    Pattern pattern = ah0.v.f3296a;
                    com.tencent.mm.sdk.platformtools.x3.i(ndVar, jLongValue);
                }
            }
        }
        view.setOnClickListener(new bc(item));
        viewN7.setOnClickListener(new cc(item));
    }

    public static final void p(od odVar, c75.s0 s0Var, MotionEvent motionEvent) {
        odVar.getClass();
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
        if (finderVideoLayout != null && finderVideoLayout.G()) {
            return;
        }
        WeImageView weImageView = (WeImageView) s0Var.n(R.id.h6s);
        PAGView pAGViewJ = odVar.J(s0Var);
        Context context = s0Var.f20431e;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.addView(pAGViewJ);
        View viewN = s0Var.n(R.id.jdk);
        ViewGroup viewGroup = viewN instanceof ViewGroup ? (ViewGroup) viewN : null;
        if (viewGroup != null) {
            viewGroup.addView(linearLayout);
        }
        pAGViewJ.setVisibility(0);
        int iB = is4.a.b(context, 8);
        hi5.d dVar = hi5.e.f262034d;
        int i16 = -iB;
        int iE = dVar.e(i16, iB);
        int iE2 = dVar.e(i16, iB);
        a20 a20Var = a20.f118939a;
        if (!((Boolean) a20Var.t0().p()).booleanValue()) {
            linearLayout.post(new i8(motionEvent, linearLayout, odVar, iE, iE2));
        }
        pAGViewJ.play();
        pn2.f0 f0Var = pn2.f0.f329013a;
        AnimatorSet animatorSetH = pn2.f0.h(f0Var, linearLayout, 0L, 2, null);
        j8 j8Var = new j8(s0Var, linearLayout, odVar);
        animatorSetH.addListener(new h8(j8Var, j8Var));
        if (((Boolean) a20Var.t0().p()).booleanValue()) {
            AnimatorSet animatorSet = odVar.f98493r;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            odVar.f98493r = animatorSetH;
        }
        animatorSetH.start();
        kotlin.jvm.internal.o.d(weImageView);
        pn2.f0.m(f0Var, weImageView, 0L, 2, null);
        j42.a1.v(s0Var.itemView);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void q(com.tencent.mm.plugin.finder.convert.od r17, android.content.Context r18, wq4.xe2 r19, com.tencent.mm.plugin.finder.model.BaseFinderFeed r20) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.q(com.tencent.mm.plugin.finder.convert.od, android.content.Context, wq4.xe2, com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }

    public static /* synthetic */ void t1(od odVar, c75.s0 s0Var, int i16, BaseFinderFeed baseFinderFeed, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshSnsAd");
        }
        if ((i18 & 8) != 0) {
            i17 = 0;
        }
        odVar.s1(s0Var, i16, baseFinderFeed, i17);
    }

    public static /* synthetic */ void x0(od odVar, c75.s0 s0Var, BaseFinderFeed baseFinderFeed, boolean z16, long j16, ld0 ld0Var, int i16, int i17, boolean z17, long j17, int i18, int i19, int i26, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openCommentDrawer");
        }
        odVar.w0(s0Var, baseFinderFeed, (i26 & 4) != 0 ? false : z16, (i26 & 8) != 0 ? 0L : j16, (i26 & 16) != 0 ? null : ld0Var, (i26 & 32) != 0 ? -1 : i16, (i26 & 64) != 0 ? 0 : i17, (i26 & 128) != 0 ? false : z17, (i26 & 256) != 0 ? 1000L : j17, (i26 & 512) != 0 ? 0 : i18, (i26 & 1024) != 0 ? 0 : i19);
    }

    public final void A0(BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        String strN = baseFinderFeed.n();
        boolean zF = b32.d.f(baseFinderFeed.getContact());
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (zF) {
            fj0.d dVarA = p1Var.a();
            oe2.w wVar = new oe2.w("", null, 2, null);
            View viewN = s0Var.n(R.id.a_4);
            kotlin.jvm.internal.o.f(viewN, "getView(...)");
            dVarA.c(wVar, (ImageView) viewN, p1Var.h(oe2.o1.f319029h));
            return;
        }
        fj0.d dVarA2 = p1Var.a();
        oe2.w wVar2 = new oe2.w(strN, null, 2, null);
        View viewN2 = s0Var.n(R.id.a_4);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        dVarA2.c(wVar2, (ImageView) viewN2, p1Var.h(oe2.o1.f319029h));
    }

    public final void A1(c75.s0 s0Var) {
        View viewN = s0Var.n(R.id.ee3);
        if (viewN != null) {
            viewN.setTranslationY(0.0f);
        }
        View viewN2 = s0Var.n(R.id.g1y);
        if (viewN2 != null) {
            viewN2.setTranslationY(0.0f);
        }
        View viewN3 = s0Var.n(R.id.dq6);
        if (viewN3 == null) {
            return;
        }
        viewN3.setTranslationY(0.0f);
    }

    public final boolean B(BaseFinderFeed item) {
        kotlin.jvm.internal.o.g(item, "item");
        if (j42.w.i(item) && !item.getFeedObject().isPostFinish()) {
            return !item.getFeedObject().isPostFailed() && (item.getFeedObject().isPostFinish() || item.getFeedObject().getPostInfo().getInteger(4) >= 100);
        }
        return true;
    }

    public final void B0(BaseFinderFeed item, boolean z16, boolean z17, int i16, c75.s0 holder, int i17) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.n(R.id.i1g);
        WeImageView weImageView = (WeImageView) holder.n(R.id.h6i);
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.a_x);
        pp2.w5 w5Var = (pp2.w5) bv4.n0.c(pp2.w5.class);
        pp2.v5 v5Var = new pp2.v5();
        v5Var.f329601b = z16;
        v5Var.f329600a = item.getIsPreview();
        item.getFeedObject().getFeedObject().getObjectType();
        v5Var.f329602c = this.f98484f.b0();
        v5Var.f329603d = this.f98487i;
        v5Var.f329604e = j42.r.f(item.getContact());
        v5Var.f329605f = z17;
        v5Var.f329606g = dl2.c0.f214813a.e(item.getFeedObject().getFeedObject().getObjectType());
        v5Var.f329607h = item.getFeedObject().getFeedObject();
        v5Var.f329609j = j42.i0.b(item.getFeedObject().getFeedObject());
        kotlin.jvm.internal.o.d(weImageView);
        jk2.m0 m0Var = (jk2.m0) w5Var;
        m0Var.ga(weImageView, v5Var);
        kotlin.jvm.internal.o.d(textView);
        m0Var.ya(textView, viewGroup, v5Var);
        if (z16 && ((Boolean) ((oh5.n) this.f98497v).getValue()).booleanValue()) {
            s1(holder, 0, item, 3);
        }
        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
        if (finderFullSeekBarLayout != null) {
            finderFullSeekBarLayout.S = item;
        }
        if (item.getIsDeepEnjoy()) {
            Object obj = holder.f20435i;
            kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
            G(holder, (BaseFinderFeed) obj);
        }
    }

    public final void B1(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, int i16, boolean z16) {
        xm2.o9 videoView = ((FinderVideoLayout) s0Var.n(R.id.e_k)).getVideoView();
        int currentPlaySecond = videoView != null ? videoView.getCurrentPlaySecond() : 0;
        if (!z16 || currentPlaySecond == 0) {
            zW = videoView != null ? videoView.w(i16, true, 3) : false;
            baseFinderFeed.b1(zW);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", ah0.v.t(baseFinderFeed.getItemId()) + " isAuto:" + z16 + " curPlaySec:" + currentPlaySecond + " anchorJump time:" + i16 + " result:" + zW, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:270:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x034a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C(c75.s0 r21, com.tencent.mm.plugin.finder.model.BaseFinderFeed r22) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.C(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }

    public void C0(c75.s0 holder, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final void C1(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, boolean z16, String str) {
        int iD;
        boolean z17 = this.f98487i;
        if (z16) {
            iD = is4.a.d(s0Var.f20431e, z17 ? R.color.BW_0_Alpha_0_9 : R.color.u6);
        } else {
            iD = is4.a.d(s0Var.f20431e, z17 ? R.color.BW_0_Alpha_0_4 : R.color.mr);
        }
        View viewN = s0Var.n(R.id.gbz);
        if (viewN != null) {
            TextView textView = (TextView) viewN.findViewById(R.id.msm);
            if (textView != null) {
                textView.setTextColor(iD);
            }
            WeImageView weImageView = (WeImageView) viewN.findViewById(R.id.h6p);
            if (weImageView != null) {
                weImageView.setIconColor(iD);
            }
            View viewFindViewById = viewN.findViewById(R.id.msw);
            if (viewFindViewById != null) {
                viewFindViewById.setEnabled(z16);
            }
            TextView textView2 = (TextView) viewN.findViewById(R.id.i1g);
            if (textView2 != null) {
                textView2.setTextColor(iD);
            }
            WeImageView weImageView2 = (WeImageView) viewN.findViewById(R.id.h6i);
            if (weImageView2 != null) {
                weImageView2.setIconColor(iD);
            }
            View viewFindViewById2 = viewN.findViewById(R.id.a_x);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setEnabled(z16);
            }
            TextView textView3 = (TextView) viewN.findViewById(R.id.c6s);
            if (textView3 != null) {
                textView3.setTextColor(iD);
            }
            WeImageView weImageView3 = (WeImageView) viewN.findViewById(R.id.h6b);
            if (weImageView3 != null) {
                weImageView3.setIconColor(iD);
            }
            View viewFindViewById3 = viewN.findViewById(R.id.c79);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setEnabled(z16);
            }
            TextView textView4 = (TextView) viewN.findViewById(R.id.ng3);
            if (textView4 != null) {
                textView4.setTextColor(iD);
            }
            WeImageView weImageView4 = (WeImageView) viewN.findViewById(R.id.h6s);
            if (weImageView4 != null) {
                weImageView4.setIconColor(iD);
            }
            View viewFindViewById4 = viewN.findViewById(R.id.ng5);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setEnabled(z16);
            }
            TextView textView5 = (TextView) viewN.findViewById(R.id.dty);
            if (textView5 != null) {
                textView5.setTextColor(iD);
            }
            WeImageView weImageView5 = (WeImageView) viewN.findViewById(R.id.h6f);
            if (weImageView5 != null) {
                weImageView5.setIconColor(iD);
            }
            View viewFindViewById5 = viewN.findViewById(R.id.duo);
            if (viewFindViewById5 != null) {
                viewFindViewById5.setEnabled(z16);
            }
            View viewN2 = s0Var.n(R.id.o45);
            if (viewN2 != null) {
                viewN2.setEnabled(z16);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[setOpLayoutStatus] feedId:" + ah0.v.t(baseFinderFeed.getItemId()) + " enable:" + z16 + " source:" + str, null);
    }

    public final void D(c75.s0 s0Var, boolean z16) {
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) s0Var.f20435i;
        View viewN = s0Var.n(R.id.msw);
        if (viewN != null) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((v40) d05.z.f207384a.a((MMActivity) context).a(v40.class)).B3(viewN, baseFinderFeed.getItemId(), z16 ? 4 : 3);
        }
    }

    public final void D0(c75.s0 s0Var) {
        View viewB3;
        View viewB32;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.vd vdVar = (com.tencent.mm.plugin.finder.viewmodel.component.vd) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.vd.class);
        if (vdVar != null) {
            a20 a20Var = a20.f118939a;
            if ((!((Boolean) ((o32.g) ((oh5.n) a20.f119117ld).getValue()).p()).booleanValue() || vdVar.O3(s0Var)) && (viewB32 = vdVar.B3(s0Var)) != null) {
                View viewFindViewById = viewB32.findViewById(R.id.jyc);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(new com.tencent.mm.plugin.finder.viewmodel.component.sd(vdVar, s0Var));
                }
                View viewFindViewById2 = viewB32.findViewById(R.id.b09);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(new com.tencent.mm.plugin.finder.viewmodel.component.td(vdVar, s0Var));
                }
                s65.a1.h(viewB32, null);
                s65.a1.h(viewB32, new com.tencent.mm.plugin.finder.viewmodel.component.ud(vdVar, s0Var));
            }
        }
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.ie ieVar = (com.tencent.mm.plugin.finder.viewmodel.component.ie) zVar.a((AppCompatActivity) context2).e(com.tencent.mm.plugin.finder.viewmodel.component.ie.class);
        if (ieVar == null || (viewB3 = ieVar.B3(s0Var)) == null) {
            return;
        }
        View viewFindViewById3 = viewB3.findViewById(R.id.jyc);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new com.tencent.mm.plugin.finder.viewmodel.component.zd(ieVar, s0Var));
        }
        ViewGroup viewGroup = (ViewGroup) viewB3.findViewById(R.id.b09);
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new com.tencent.mm.plugin.finder.viewmodel.component.ae(ieVar, s0Var));
        }
        s65.a1.h(viewB3, null);
        s65.a1.h(viewB3, new com.tencent.mm.plugin.finder.viewmodel.component.be(ieVar, s0Var));
    }

    public final void D1(c75.s0 holder, BaseFinderFeed item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        String strW1 = this.f98484f.W1(item);
        if (strW1.length() > 0) {
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(holder.f20431e);
            b4Var.f198353c = strW1;
            b4Var.c();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E(c75.s0 r30, com.tencent.mm.plugin.finder.model.BaseFinderFeed r31, boolean r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1028
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.E(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E0(com.tencent.mm.plugin.finder.model.BaseFinderFeed r17, c75.s0 r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.E0(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, java.lang.String):void");
    }

    public final void E1(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, int i16) throws Resources.NotFoundException {
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.ag agVar = (com.tencent.mm.plugin.finder.viewmodel.component.ag) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.ag.class);
        if (agVar != null) {
            FinderItem finderItem = baseFinderFeed.getFeedObject();
            kotlin.jvm.internal.o.g(finderItem, "finderItem");
            agVar.f125753o = true;
            agVar.f125747f = finderItem;
            String strT = ah0.v.t(finderItem.getId());
            ConcurrentHashMap concurrentHashMap = com.tencent.mm.plugin.finder.assist.n5.f96934a;
            String str = (String) com.tencent.mm.plugin.finder.assist.n5.f96934a.get(Long.valueOf(finderItem.getLocalId()));
            if (str == null) {
                str = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedShareDescToCommentUIC", "[showRedPacketBubble] bubbleType:" + i16 + " feedId:" + strT + " localId:" + finderItem.getLocalId() + " exportId:" + str, null);
            View viewInflate = View.inflate(agVar.getContext(), R.layout.ds, null);
            tw4.d5 d5Var = agVar.f125749h;
            if (d5Var != null) {
                d5Var.dismiss();
            }
            tw4.d5 d5Var2 = new tw4.d5(viewInflate);
            d5Var2.setAnimationStyle(R.style.x2);
            agVar.f125749h = d5Var2;
            TextView textView = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.qsy) : null;
            TextView textView2 = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.qsz) : null;
            View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.qsw) : null;
            WeImageView weImageView = viewInflate != null ? (WeImageView) viewInflate.findViewById(R.id.qt0) : null;
            if (i16 == 1) {
                kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
                aVar.pe(textView2, "make_red_envelope_banner");
                aVar.xd(textView2, 40, 1, false);
                pp2.k9 k9VarWc = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Wc(agVar.getActivity());
                aVar.da(textView2, new com.tencent.mm.plugin.finder.viewmodel.component.pf(k9VarWc != null ? ((jz) k9VarWc).J3() : null, finderItem));
            } else if (i16 == 2) {
                if (textView != null) {
                    textView.setText(agVar.getString(R.string.mqj));
                }
                if (textView2 != null) {
                    textView2.setBackgroundResource(R.drawable.yf);
                }
                if (textView2 != null) {
                    textView2.setTextColor(agVar.getColor(R.color.UN_BW_0_Alpha_0_9));
                }
                if (weImageView != null) {
                    weImageView.setIconColor(agVar.getColor(R.color.Yellow_100));
                }
                if (weImageView != null) {
                    weImageView.setImageResource(R.raw.icons_filled_add_emoji);
                }
                kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
                aVar2.pe(textView2, "create_emoji");
                aVar2.ae(textView2, 40, 25496);
                pp2.k9 k9VarWc2 = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Wc(agVar.getActivity());
                aVar2.da(textView2, new com.tencent.mm.plugin.finder.viewmodel.component.qf(k9VarWc2 != null ? ((jz) k9VarWc2).J3() : null, finderItem));
            }
            if (textView2 != null) {
                textView2.setOnClickListener(new com.tencent.mm.plugin.finder.viewmodel.component.rf(i16, agVar, str, finderItem));
            }
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new com.tencent.mm.plugin.finder.viewmodel.component.sf(agVar));
            }
            tw4.d5 d5Var3 = agVar.f125749h;
            if (d5Var3 != null) {
                d5Var3.setWidth(-1);
            }
            tw4.d5 d5Var4 = agVar.f125749h;
            if (d5Var4 != null) {
                d5Var4.setHeight(-2);
            }
            int dimensionPixelSize = agVar.getContext().getResources().getDimensionPixelSize(R.dimen.ab4);
            tw4.d5 d5Var5 = agVar.f125749h;
            if (d5Var5 != null) {
                d5Var5.showAtLocation(agVar.getContext().getWindow().getDecorView(), 80, 0, dimensionPixelSize);
            }
            agVar.D3(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F1(c75.s0 r22, com.tencent.mm.plugin.finder.model.BaseFinderFeed r23, com.tencent.mm.autogen.events.FinderPostRefFeedCommentEvent r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.F1(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, com.tencent.mm.autogen.events.FinderPostRefFeedCommentEvent):void");
    }

    public final void G(c75.s0 holder, BaseFinderFeed item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        a20 a20Var = a20.f118939a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) a20.f119107l3).getValue()).p()).intValue() == 1;
        oh5.l lVarK = jm2.m1.f281151h.k(item.getFeedObject().getFeedObject());
        boolean zBooleanValue = ((Boolean) lVarK.f319907d).booleanValue();
        ((Boolean) lVarK.f319908e).booleanValue();
        StringBuilder sb6 = new StringBuilder("[checkShowFollowLikeLayout] isLike=");
        sb6.append(zBooleanValue);
        sb6.append(" tabType=");
        sb6.append(this.f98486h);
        sb6.append(" id=");
        sb6.append(ah0.v.t(item.getItemId()));
        sb6.append(" nickname=");
        b32.s1 contact = item.getContact();
        sb6.append(contact != null ? contact.G0() : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", sb6.toString(), null);
        if (z16) {
            View viewN = ((Number) a20Var.M().p()).intValue() == 1 ? holder.n(R.id.gal) : holder.n(R.id.gao);
            TextView textView = ((Number) a20Var.M().p()).intValue() == 1 ? (TextView) holder.n(R.id.gam) : (TextView) holder.n(R.id.gap);
            if (textView == null) {
                return;
            }
            textView.setText(holder.f20431e.getString(R.string.cxg));
            if (viewN.getVisibility() == 0 || zBooleanValue || !e0(item)) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            View view = viewN;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "checkShowFollowLikeLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "checkShowFollowLikeLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "checkShowFollowLikeLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewN.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "checkShowFollowLikeLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewN.animate().alpha(1.0f).setDuration(300L).setListener(new f8(viewN, holder, item)).start();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:373:0x0100, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0103, code lost:
    
        r4 = r4.subSequence(0, r5 + 1);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0272 A[Catch: all -> 0x0481, TryCatch #0 {all -> 0x0481, blocks: (B:388:0x01b2, B:390:0x01f5, B:403:0x020d, B:404:0x0210, B:410:0x021e, B:411:0x0221, B:413:0x0227, B:416:0x0231, B:417:0x0234, B:432:0x025f, B:433:0x0262, B:435:0x0268, B:437:0x0272, B:439:0x027a, B:441:0x0281, B:443:0x0285, B:445:0x0289, B:447:0x028d, B:448:0x028f, B:450:0x029a, B:452:0x02a0, B:454:0x02a6, B:421:0x023f, B:424:0x0249, B:425:0x024c, B:428:0x0254, B:429:0x0257), top: B:604:0x01b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0281 A[Catch: all -> 0x0481, TryCatch #0 {all -> 0x0481, blocks: (B:388:0x01b2, B:390:0x01f5, B:403:0x020d, B:404:0x0210, B:410:0x021e, B:411:0x0221, B:413:0x0227, B:416:0x0231, B:417:0x0234, B:432:0x025f, B:433:0x0262, B:435:0x0268, B:437:0x0272, B:439:0x027a, B:441:0x0281, B:443:0x0285, B:445:0x0289, B:447:0x028d, B:448:0x028f, B:450:0x029a, B:452:0x02a0, B:454:0x02a6, B:421:0x023f, B:424:0x0249, B:425:0x024c, B:428:0x0254, B:429:0x0257), top: B:604:0x01b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0285 A[Catch: all -> 0x0481, TryCatch #0 {all -> 0x0481, blocks: (B:388:0x01b2, B:390:0x01f5, B:403:0x020d, B:404:0x0210, B:410:0x021e, B:411:0x0221, B:413:0x0227, B:416:0x0231, B:417:0x0234, B:432:0x025f, B:433:0x0262, B:435:0x0268, B:437:0x0272, B:439:0x027a, B:441:0x0281, B:443:0x0285, B:445:0x0289, B:447:0x028d, B:448:0x028f, B:450:0x029a, B:452:0x02a0, B:454:0x02a6, B:421:0x023f, B:424:0x0249, B:425:0x024c, B:428:0x0254, B:429:0x0257), top: B:604:0x01b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0289 A[Catch: all -> 0x0481, TryCatch #0 {all -> 0x0481, blocks: (B:388:0x01b2, B:390:0x01f5, B:403:0x020d, B:404:0x0210, B:410:0x021e, B:411:0x0221, B:413:0x0227, B:416:0x0231, B:417:0x0234, B:432:0x025f, B:433:0x0262, B:435:0x0268, B:437:0x0272, B:439:0x027a, B:441:0x0281, B:443:0x0285, B:445:0x0289, B:447:0x028d, B:448:0x028f, B:450:0x029a, B:452:0x02a0, B:454:0x02a6, B:421:0x023f, B:424:0x0249, B:425:0x024c, B:428:0x0254, B:429:0x0257), top: B:604:0x01b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:447:0x028d A[Catch: all -> 0x0481, TryCatch #0 {all -> 0x0481, blocks: (B:388:0x01b2, B:390:0x01f5, B:403:0x020d, B:404:0x0210, B:410:0x021e, B:411:0x0221, B:413:0x0227, B:416:0x0231, B:417:0x0234, B:432:0x025f, B:433:0x0262, B:435:0x0268, B:437:0x0272, B:439:0x027a, B:441:0x0281, B:443:0x0285, B:445:0x0289, B:447:0x028d, B:448:0x028f, B:450:0x029a, B:452:0x02a0, B:454:0x02a6, B:421:0x023f, B:424:0x0249, B:425:0x024c, B:428:0x0254, B:429:0x0257), top: B:604:0x01b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:450:0x029a A[Catch: all -> 0x0481, TryCatch #0 {all -> 0x0481, blocks: (B:388:0x01b2, B:390:0x01f5, B:403:0x020d, B:404:0x0210, B:410:0x021e, B:411:0x0221, B:413:0x0227, B:416:0x0231, B:417:0x0234, B:432:0x025f, B:433:0x0262, B:435:0x0268, B:437:0x0272, B:439:0x027a, B:441:0x0281, B:443:0x0285, B:445:0x0289, B:447:0x028d, B:448:0x028f, B:450:0x029a, B:452:0x02a0, B:454:0x02a6, B:421:0x023f, B:424:0x0249, B:425:0x024c, B:428:0x0254, B:429:0x0257), top: B:604:0x01b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:456:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x044f A[Catch: all -> 0x02c5, TRY_LEAVE, TryCatch #2 {all -> 0x02c5, blocks: (B:458:0x02b2, B:460:0x02b8, B:462:0x02be, B:467:0x02cd, B:474:0x02db, B:477:0x02ee, B:479:0x0321, B:481:0x0335, B:483:0x033b, B:488:0x0345, B:494:0x0351, B:499:0x0364, B:501:0x0369, B:504:0x0371, B:506:0x0377, B:508:0x037d, B:509:0x0383, B:511:0x03b3, B:513:0x03ba, B:518:0x03c7, B:521:0x03d5, B:524:0x03f8, B:527:0x0405, B:529:0x040b, B:534:0x0416, B:537:0x0422, B:541:0x0443, B:543:0x044f, B:535:0x041d, B:519:0x03ce, B:491:0x034c, B:475:0x02e4), top: B:608:0x02b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:573:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0520 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x02b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:629:0x0465 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:633:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void G0(c75.s0 r36, com.tencent.mm.plugin.finder.model.BaseFinderFeed r37) {
        /*
            Method dump skipped, instructions count: 1487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.G0(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }

    public void H(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final void H0(c75.s0 s0Var) {
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderDescPanelUIC finderDescPanelUIC = (FinderDescPanelUIC) zVar.a((AppCompatActivity) context).e(FinderDescPanelUIC.class);
        if (finderDescPanelUIC != null) {
            ah0.v.V(new com.tencent.mm.plugin.finder.viewmodel.component.pa(finderDescPanelUIC, this.f98484f.b0()));
        }
    }

    public abstract void I(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, int i16, int i17);

    public final void I0(c75.s0 holder, BaseFinderFeed item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewN = holder.n(R.id.dun);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFav", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFav", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final PAGView J(c75.s0 s0Var) {
        PAGView pAGView = new PAGView(s0Var.f20431e);
        Context context = s0Var.f20431e;
        int dimension = (int) context.getResources().getDimension(R.dimen.akq);
        pAGView.setVisibility(4);
        pAGView.setRepeatCount(1);
        pAGView.setProgress(0.0d);
        pAGView.setComposition(PAGFile.Load(context.getAssets(), "finder_finger_like_animator_new.pag"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimension, dimension);
        layoutParams.gravity = 17;
        pAGView.setLayoutParams(layoutParams);
        return pAGView;
    }

    public final void J0(c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        String string;
        Context context = s0Var.f20431e;
        FinderShareFeedRelUI finderShareFeedRelUI = context instanceof FinderShareFeedRelUI ? (FinderShareFeedRelUI) context : null;
        if (finderShareFeedRelUI == null || finderShareFeedRelUI.I != 13) {
            return;
        }
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend == null || (string = object_extend.getString(22)) == null) {
            string = "";
        }
        finderShareFeedRelUI.setMMTitle(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x044f  */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r33v10 */
    /* JADX WARN: Type inference failed for: r33v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K(c75.s0 r36, android.view.MotionEvent r37, int r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1176
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.K(c75.s0, android.view.MotionEvent, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x0188, code lost:
    
        if (ko2.c1.f292594a.contains(r8) != false) goto L174;
     */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0269  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void K0(c75.s0 r19, com.tencent.mm.plugin.finder.model.BaseFinderFeed r20, java.lang.Boolean r21) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.K0(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, java.lang.Boolean):void");
    }

    public int L(c75.s0 holder) {
        int i16;
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        int iC = com.tencent.mm.ui.nk.c(context == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : context);
        Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            i16 = i18 - iC;
        } else {
            if (i18 >= i17) {
                i17 = i18;
            }
            i16 = i17 - iC;
        }
        return (int) (i16 * eo2.a.f222480a.a(context));
    }

    public void L0(c75.s0 holder, BaseFinderFeed item) {
        Context context;
        hj2.a aVar;
        hj2.c cVar;
        oh5.f0 f0Var;
        FinderObject finderObject;
        int i16;
        String description;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        if (v52.i3.f378507a.b(holder, item)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "refreshFinderLivingStatusView is liveNoticeAd, skip", null);
            View viewN = holder.n(R.id.efs);
            if (viewN == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFinderLivingStatusView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFinderLivingStatusView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        b32.s1 contact = item.getContact();
        int i17 = contact != null ? contact.field_liveStatus : 2;
        View viewN2 = holder.n(R.id.efs);
        if (viewN2 != null) {
            s65.a1.h(viewN2, new ab(item, holder));
            hj2.c cVar2 = hj2.c.f262138a;
            int iHashCode = holder.hashCode();
            hj2.a aVar2 = hj2.a.f262124q;
            if (!cVar2.c(iHashCode, aVar2) || ((Boolean) a20.f118939a.R().p()).booleanValue()) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFinderLivingStatusView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFinderLivingStatusView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "refreshFinderLivingStatusView priority not ok, skip", null);
                return;
            }
            String userName = item.getFeedObject().getUserName();
            if (userName == null) {
                userName = "";
            }
            View viewN3 = holder.n(R.id.i_q);
            ViewGroup.LayoutParams layoutParams = viewN3.getLayoutParams();
            layoutParams.width = is4.a.b(viewN3.getContext(), 16);
            layoutParams.height = is4.a.b(viewN3.getContext(), 16);
            TextView textView = (TextView) holder.n(R.id.ihp);
            TextView textView2 = (TextView) holder.n(R.id.ihn);
            Context context2 = holder.f20431e;
            textView.setMaxWidth((int) (context2.getResources().getDisplayMetrics().widthPixels * 0.5d));
            textView2.setMaxWidth((int) (context2.getResources().getDisplayMetrics().widthPixels * 0.5d));
            textView2.setTextSize(0, context2.getResources().getDimension(R.dimen.b3));
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((p62.b4) ((pp2.h7) d05.z.f207384a.a((MMActivity) context2).c(pp2.h7.class))).f324651d.getClass();
            qb2.xd xdVarF = com.tencent.mm.plugin.finder.feed.model.j1.f102216a.f(userName);
            if (xdVarF == null || (finderObject = xdVarF.f335143a) == null) {
                context = context2;
                aVar = aVar2;
                cVar = cVar2;
                f0Var = null;
            } else {
                if (xdVarF.f335145c) {
                    b32.s1 contact2 = item.getContact();
                    i16 = 2;
                    if (contact2 != null) {
                        contact2.field_liveStatus = 2;
                    }
                    FinderContact contact3 = item.getFeedObject().getFeedObject().getContact();
                    if (contact3 != null) {
                        contact3.setLiveStatus(2);
                    }
                } else {
                    i16 = i17;
                }
                if (item.getFeedObject().getLiveInfo() == null) {
                    item.getFeedObject().setLiveInfo(finderObject.getLiveInfo());
                }
                FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                String description2 = objectDesc != null ? objectDesc.getDescription() : null;
                if (description2 == null || description2.length() == 0) {
                    textView2.setVisibility(8);
                } else {
                    FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
                    if (objectDesc2 == null || (description = objectDesc2.getDescription()) == null) {
                        description = "";
                    }
                    textView2.setText(j42.k.d(description));
                    textView2.setVisibility(0);
                }
                String recommendReason = finderObject.getRecommendReason();
                if (recommendReason == null || recommendReason.length() == 0) {
                    textView.setText(context2.getString(R.string.cvy));
                } else {
                    String recommendReason2 = finderObject.getRecommendReason();
                    textView.setText(j42.k.d(recommendReason2 != null ? recommendReason2 : ""));
                }
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                int i18 = i16;
                sf2.m2.f355463f.a().g(item.getItemId(), ((jz) zVar.a((AppCompatActivity) context2).a(jz.class)).f126830m, sf2.f2.f355344f);
                if (finderObject.getLiveInfo() != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    context = context2;
                    aVar = aVar2;
                    cVar = cVar2;
                    ie0.a.d(viewN2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFinderLivingStatusView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFinderLivingStatusView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    context = context2;
                    aVar = aVar2;
                    cVar = cVar2;
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewN2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFinderLivingStatusView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFinderLivingStatusView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                f0Var = oh5.f0.f319900a;
                i17 = i18;
            }
            if (f0Var == null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(viewN2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFinderLivingStatusView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFinderLivingStatusView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "refreshFinderLivingStatusView live info is null, skip", null);
            }
            if (textView2.getVisibility() == 0) {
                textView.setTextSize(0, context.getResources().getDimension(R.dimen.f9));
                textView.setTextColor(context.getResources().getColor(R.color.u4));
                com.tencent.mm.ui.sj.c(textView);
            } else {
                textView.setTextSize(0, context.getResources().getDimension(R.dimen.b3));
                textView.setTextColor(context.getResources().getColor(R.color.u6));
                com.tencent.mm.ui.sj.a(textView);
            }
            if (i17 == 1) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewN2, "living_label");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewN2, 40, 26236);
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(viewN2, new com.tencent.mm.plugin.finder.view.pp(item));
            }
            viewN2.setOnClickListener(new bb(holder, item));
            t(holder);
            cVar.e(holder, viewN2, aVar, false);
        }
    }

    public final int M(boolean z16, boolean z17, boolean z18) {
        return (!z16 || z17) ? z18 ? R.color.BW_0_Alpha_0_4 : R.color.mr : z18 ? R.color.BW_0_Alpha_0_9 : R.color.u6;
    }

    public void M0(c75.s0 holder) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) holder.f20435i;
        FrameLayout frameLayout = (FrameLayout) holder.n(R.id.dz5);
        if (frameLayout != null) {
            com.tencent.mm.plugin.finder.viewmodel.component.yg.f128392d.a(holder, frameLayout, baseFinderFeed.getItemId());
            long id6 = baseFinderFeed.getFeedObject().getId();
            String userName = baseFinderFeed.getFeedObject().getUserName();
            FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
            dl.ka kaVar = feedUpdateEvent.f51600g;
            kaVar.f213389a = id6;
            kaVar.f213395g = userName;
            kaVar.f213390b = 38;
            feedUpdateEvent.e();
        }
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int i16 = jzVar != null ? jzVar.f126830m : 0;
        TextView textView = (TextView) holder.n(R.id.i44);
        if (textView == null) {
            return;
        }
        textView.setTextSize(0, is4.a.f(textView.getContext(), R.dimen.a1));
        b32.g gVar = b32.h.f11556a;
        String str = baseFinderFeed.getFeedObject().field_username;
        wq4.mj bizInfo = baseFinderFeed.getFeedObject().getBizInfo();
        boolean zH = b32.g.h(gVar, str, bizInfo != null ? bizInfo.getString(0) : null, false, false, 12, null);
        if (this.f98485g) {
            holder.s(R.id.i44, 8);
        } else if (this.f98486h != 3 && zH && i16 != 1 && i16 != 156 && !j42.w.i(baseFinderFeed)) {
            textView.setVisibility(0);
            textView.setAlpha(1.0f);
            textView.setText(textView.getContext().getResources().getString(R.string.fw4));
            Resources resources = context.getResources();
            boolean z16 = this.f98487i;
            textView.setTextColor(resources.getColor(z16 ? R.color.BW_0_Alpha_0_3 : R.color.u4));
            textView.setBackgroundResource(z16 ? R.drawable.yx : R.drawable.yw);
            P0(holder);
        } else if (zH) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(8);
            if (baseFinderFeed.getIsDeepEnjoy()) {
                E(holder, baseFinderFeed, false);
            }
        }
        g0(holder, zH ? y42.m0.f429643e : y42.m0.f429644f);
        if (baseFinderFeed.getIsDeepEnjoy() || zH) {
            return;
        }
        textView.setVisibility(8);
    }

    public final int N() {
        return ((Number) this.f98500y.getValue()).intValue();
    }

    public final void N0(BaseFinderFeed item, c75.s0 holder) {
        TextView textView;
        String strG;
        FinderItem finderItemH;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        LinearLayout linearLayout = (LinearLayout) holder.n(R.id.msw);
        j42.i0.h(item.getFeedObject().getFeedObject());
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) holder.f20435i;
        WeImageView weImageView = (WeImageView) holder.n(R.id.h6p);
        boolean z16 = this.f98487i;
        if (weImageView != null) {
            weImageView.s(R.raw.finder_full_share_outlined, M(j42.i0.h(baseFinderFeed.getFeedObject().getFeedObject()), baseFinderFeed.getIsPreview(), z16));
        }
        View viewN = holder.n(R.id.gbz);
        if (viewN == null || (textView = (TextView) viewN.findViewById(R.id.msm)) == null) {
            return;
        }
        textView.setTextColor(com.tencent.mm.sdk.platformtools.a3.a(M(j42.i0.h(item.getFeedObject().getFeedObject()), item.getIsPreview(), z16)));
        int forwardCount = (!(((Number) a20.f118939a.K().p()).intValue() == 1) || (finderItemH = cl2.k.f24702a.h(item.getItemId())) == null) ? item.getFeedObject().getForwardCount() : finderItemH.getForwardCount();
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98484f;
        if (forwardCount > 0 || j8Var.b0()) {
            strG = com.tencent.mm.plugin.finder.assist.w2.g(j8Var.b0() ? 1 : 2, forwardCount);
            kotlin.jvm.internal.o.f(strG, "formatNumber(...)");
            if (linearLayout != null) {
                linearLayout.setTag(R.id.e5u, strG);
            }
            com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        } else {
            strG = holder.f20431e.getString(R.string.f4n);
            kotlin.jvm.internal.o.f(strG, "getString(...)");
            if (linearLayout != null) {
                linearLayout.setTag(R.id.e5u, "0");
            }
            com.tencent.mm.ui.oj.q0(textView.getPaint());
        }
        textView.setText(strG);
    }

    public final View O(c75.s0 s0Var) {
        View viewN = s0Var.n(R.id.g22);
        if (viewN == null) {
            viewN = ((ViewStub) s0Var.n(R.id.g23)).inflate();
            if (((TextView) viewN.findViewById(R.id.g21)) != null) {
                s0Var.f20431e.getString(R.string.cwt);
            }
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "getTipsView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "getTipsView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "getTipsView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewN.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "getTipsView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
        return viewN;
    }

    public final void O0(c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        Intent intent;
        AppCompatActivity context = this.f98484f.getF115726d().getContext();
        oh5.f0 f0Var = null;
        String stringExtra = (context == null || (intent = context.getIntent()) == null) ? null : intent.getStringExtra("key_mention_thank_forward_wording");
        View viewN = s0Var.n(R.id.syf);
        if (stringExtra != null) {
            TextView textView = (TextView) s0Var.n(R.id.t5d);
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshForwardThankedWording", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshForwardThankedWording", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (textView != null) {
                textView.setText(stringExtra);
            }
            kotlin.jvm.internal.o.d(viewN);
            j42.o0.e(viewN, "share_tip_bubble", 0, 0, false, false, null, new cb(s0Var, baseFinderFeed, stringExtra), 62, null);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var != null || viewN == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshForwardThankedWording", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshForwardThankedWording", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final AnimatorSet P(View view, long j16, long j17, long j18, long j19) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", 1.0f).setDuration(j16);
        kotlin.jvm.internal.o.f(duration, "setDuration(...)");
        duration.setStartDelay(j18);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "alpha", 0.0f).setDuration(j17);
        kotlin.jvm.internal.o.f(duration2, "setDuration(...)");
        duration2.setStartDelay(j19);
        duration2.addListener(new n8(view));
        animatorSet.playSequentially(duration, duration2);
        animatorSet.addListener(new o8(view));
        return animatorSet;
    }

    public void P0(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.b1 b1Var = (com.tencent.mm.plugin.finder.viewmodel.component.b1) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.b1.class);
        boolean z16 = false;
        if (b1Var != null && b1Var.Q3(holder)) {
            z16 = true;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "refreshFriendFollowCount return for account update info.", null);
            return;
        }
        TextView textView = (TextView) holder.n(R.id.ggt);
        if (this.f98487i) {
            textView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_5));
        }
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        float f16 = (12.0f * displayMetrics.density) / context.getResources().getDisplayMetrics().density;
        if (textView != null) {
            textView.setTextSize(1, f16);
        }
        FlowTextMixView flowTextMixView = (FlowTextMixView) holder.itemView.findViewById(R.id.g9g);
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (flowTextMixView != null) {
            ah0.v.a(flowTextMixView, new db(holder, flowTextMixView, textView, this));
        }
    }

    public final void Q(c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        if (baseFinderFeed.getAutoShowProductId() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "product id is empty no need to open", null);
            return;
        }
        Context context = s0Var.f20431e;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            int i16 = ((jz) d05.z.f207384a.a(mMActivity).a(jz.class)).f126830m;
            FinderItem feedObject = baseFinderFeed.getFeedObject();
            ef2 ef2Var = new ef2();
            ef2Var.set(0, Long.valueOf(feedObject.field_finderObject.getId()));
            ef2Var.set(1, feedObject.getObjectNonceId());
            ef2Var.set(2, Integer.valueOf(feedObject.field_finderObject.getAdFlag()));
            ef2Var.set(3, feedObject.field_finderObject.getCookie());
            ef2Var.set(6, Long.valueOf(baseFinderFeed.getAutoShowProductId()));
            List listC = ph5.b0.c(ef2Var);
            kotlinx.coroutines.x0 x0Var = s0Var.f20430d;
            if (x0Var != null) {
                kotlinx.coroutines.l.d(x0Var, null, null, new ua(listC, i16, baseFinderFeed, mMActivity, s0Var, null), 3, null);
            }
        }
    }

    public final void Q0(BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        if (baseFinderFeed.getIsShowGuideTips() != 1 || Q) {
            View viewN = s0Var.n(R.id.gvs);
            if (viewN == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFullGuideTips", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFullGuideTips", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewN2 = s0Var.n(R.id.gvs);
        if (viewN2 == null) {
            viewN2 = ((ViewStub) s0Var.n(R.id.a6)).inflate();
        }
        if (viewN2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFullGuideTips", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshFullGuideTips", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void R0(BaseFinderFeed baseFinderFeed, c75.s0 s0Var, String str) {
        zc2 zc2Var;
        zc2 zc2Var2;
        d05.u uVar = d05.u.f207372a;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int integer = ((jz) uVar.b(context).a(jz.class)).J3().getInteger(5);
        Context context2 = s0Var.f20431e;
        if (!(context2 instanceof FinderHomeUI) && baseFinderFeed.getFeedObject().getCommentScene() != 0 && baseFinderFeed.getFeedObject().getCommentScene() != integer) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "refreshHardAdJumper not same scene object.scene=" + baseFinderFeed.getFeedObject().getCommentScene() + ", commentScene = " + integer + ", source=" + str, null);
            return;
        }
        if ((context2 instanceof MMActivity ? (MMActivity) context2 : null) == null) {
            return;
        }
        long itemId = baseFinderFeed.getItemId();
        androidx.lifecycle.j0 j0VarI3 = ((y42.i0) uVar.e(pp2.f5.class).a(y42.i0.class)).I3(itemId, integer);
        Collection hashSet = (Set) j0VarI3.getValue();
        if (hashSet == null) {
            hashSet = new HashSet();
        }
        HashSet<y42.t> hashSet2 = new HashSet(hashSet);
        for (y42.t tVar : hashSet2) {
            ph5.h0.A(tVar.f429708d, new gb(tVar));
            tVar.f429711g.clear();
        }
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        FinderJumpInfo finderJumpInfo = (object_extend == null || (zc2Var2 = (zc2) object_extend.getCustom(4)) == null) ? null : (FinderJumpInfo) zc2Var2.getCustom(0);
        zd2 object_extend2 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        LinkedList<FinderJumpInfo> list = (object_extend2 == null || (zc2Var = (zc2) object_extend2.getCustom(4)) == null) ? null : zc2Var.getList(7);
        if (j42.i0.y(baseFinderFeed.getFeedObject().getFeedObject(), false)) {
            StringBuilder sb6 = new StringBuilder("refreshHardAdJumper: source=");
            sb6.append(str);
            sb6.append(", feedId=");
            sb6.append(ah0.v.t(baseFinderFeed.getItemId()));
            sb6.append(" jumpInfo=");
            sb6.append(finderJumpInfo != null ? j42.b0.d(finderJumpInfo) : "null");
            sb6.append(", jumpInfoList=[");
            sb6.append(list != null ? ph5.n0.e0(list, null, null, null, 0, null, hb.f97936d, 31, null) : null);
            sb6.append(']');
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", sb6.toString(), null);
        }
        StringBuilder sb7 = new StringBuilder("#refreshHardAdJumper jumpInfo=");
        sb7.append(finderJumpInfo != null ? finderJumpInfo.toString() : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", sb7.toString(), null);
        if (finderJumpInfo != null) {
            T(integer, itemId, finderJumpInfo, hashSet2);
            sf2.m2.f355463f.a().d(baseFinderFeed.getFeedObject().getFeedObject(), finderJumpInfo);
        }
        StringBuilder sb8 = new StringBuilder("#refreshHardAdJumper jumpInfoList.size=");
        sb8.append(list != null ? Integer.valueOf(list.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", sb8.toString(), null);
        if (list != null) {
            for (FinderJumpInfo finderJumpInfo2 : list) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "#refreshHardAdJumper jumpInfoList element=" + finderJumpInfo2, null);
                kotlin.jvm.internal.o.d(finderJumpInfo2);
                T(integer, itemId, finderJumpInfo2, hashSet2);
                sf2.m2.f355463f.a().d(baseFinderFeed.getFeedObject().getFeedObject(), finderJumpInfo2);
            }
        }
        j0VarI3.postValue(hashSet2);
    }

    public final void S(WxRecyclerAdapter adapter, h42.s ev5, com.tencent.mm.sdk.platformtools.q3 uiHandler) {
        c75.s0 s0Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(ev5, "ev");
        kotlin.jvm.internal.o.g(uiHandler, "uiHandler");
        uiHandler.removeCallbacksAndMessages(null);
        FeedData feedData = ev5.f258975n;
        boolean z16 = false;
        if (!(feedData != null && feedData.getMediaType() == 2)) {
            FeedData feedData2 = ev5.f258975n;
            if (feedData2 != null && feedData2.getMediaType() == 9) {
                z16 = true;
            }
            if (z16) {
                a20 a20Var = a20.f118939a;
                if (((Number) ((o32.g) ((oh5.n) a20.f119137n3).getValue()).p()).intValue() != 1 || (s0Var = (c75.s0) c75.n0.V(adapter, ev5.f258972k, false, 2, null)) == null) {
                    return;
                }
                uiHandler.postDelayed(new s8(this, s0Var), 30000L);
                return;
            }
            return;
        }
        c75.s0 s0Var2 = (c75.s0) c75.n0.V(adapter, ev5.f258972k, false, 2, null);
        if (s0Var2 != null) {
            if (N() >= 0 && N() * 1000 < 10000) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "onEventHappen: post follow anim, finderShowFollowAnimOffset = " + N(), null);
                uiHandler.postDelayed(new p8(this, s0Var2), ((long) N()) * 1000);
            }
            uiHandler.postDelayed(new q8(this, s0Var2), 10000L);
            a20 a20Var2 = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.f119137n3).getValue()).p()).intValue() == 1) {
                uiHandler.postDelayed(new r8(this, s0Var2), 30000L);
            }
        }
    }

    public void S0(BaseFinderFeed item, c75.s0 holder, int i16, boolean z16) throws Resources.NotFoundException {
        d05.v vVarA;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        Resources resources = context.getResources();
        int color = resources.getColor(R.color.BW_0_Alpha_0_9);
        int color2 = resources.getColor(R.color.BW_F_Alpha_0_8);
        int color3 = resources.getColor(R.color.BW_F_Alpha_0_5);
        TextView textView = (TextView) holder.n(R.id.ehh);
        boolean z17 = this.f98487i;
        if (textView != null) {
            textView.setTextColor(z17 ? color : color2);
            textView.setBackground(resources.getDrawable(z17 ? R.drawable.za : R.drawable.z_));
        }
        TextView textView2 = (TextView) holder.n(R.id.ehb);
        if (textView2 != null) {
            if (z17) {
                color2 = color;
            }
            textView2.setTextColor(color2);
        }
        TextView textView3 = (TextView) holder.n(R.id.ehe);
        if (textView3 != null) {
            textView3.setTextColor(z17 ? color : color3);
        }
        WeImageView weImageView = (WeImageView) holder.n(R.id.ehg);
        if (weImageView != null) {
            weImageView.setImageResource(z17 ? R.raw.finder_full_like_outlined : R.raw.finder_full_like);
            if (!z17) {
                color = color3;
            }
            weImageView.setIconColor(color);
        }
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98484f;
        yx yxVar = j8Var instanceof yx ? (yx) j8Var : null;
        FinderHomeTabFragment finderHomeTabFragment = yxVar != null ? yxVar.f105315h : null;
        if (finderHomeTabFragment != null) {
            vVarA = d05.z.f207384a.b(finderHomeTabFragment);
        } else {
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            vVarA = zVar.a((AppCompatActivity) context);
        }
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = ((com.tencent.mm.plugin.finder.viewmodel.component.a8) vVarA.a(com.tencent.mm.plugin.finder.viewmodel.component.a8.class)).f125721d;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.hd hdVar = (com.tencent.mm.plugin.finder.viewmodel.component.hd) zVar2.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.hd.class);
        ib ibVar = new ib(this, holder, item);
        hdVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedHotCommentUIC", "onBindView feedId=" + j42.w.e(item, true), null);
        hdVar.f126553p = m0Var;
        FinderHotCommentLayout finderHotCommentLayout = (FinderHotCommentLayout) holder.n(R.id.ehd);
        if (finderHotCommentLayout != null) {
            finderHotCommentLayout.setOnClickListener(new com.tencent.mm.plugin.finder.viewmodel.component.fd(hdVar, ibVar));
        }
        if (z16) {
            hdVar.N3(holder);
        }
    }

    public final void T(int i16, long j16, FinderJumpInfo finderJumpInfo, Set set) {
        Object next;
        String string;
        wq4.as asVar;
        LinkedList<w26> style = finderJumpInfo.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        for (w26 w26Var : style) {
            if (w26Var.getInteger(2) == 7) {
                dc0 dc0Var = (dc0) w26Var.getCustom(10);
                if (dc0Var == null || (asVar = (wq4.as) dc0Var.getCustom(0)) == null || (string = asVar.getString(1)) == null) {
                    string = "";
                }
                finderJumpInfo.setWording(string);
            }
            Iterator it = set.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((y42.t) next).f429707c == w26Var.getInteger(1)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            y42.t tVar = (y42.t) next;
            if (tVar == null) {
                tVar = new y42.t(i16, j16, w26Var.getInteger(1), new LinkedList(), false, null, 48, null);
            }
            ph5.h0.A(tVar.f429708d, new t8(finderJumpInfo));
            tVar.f429708d.add(finderJumpInfo);
            tVar.f429711g.add(Integer.valueOf(finderJumpInfo.hashCode()));
            set.remove(tVar);
            set.add(tVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U(c75.s0 r21, com.tencent.mm.plugin.finder.model.BaseFinderFeed r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 699
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.U(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, boolean):void");
    }

    public final void U0(BaseFinderFeed baseFinderFeed, c75.s0 s0Var, int i16) {
        String string;
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f118972c2).getValue()).p()).intValue();
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int i17 = jzVar != null ? jzVar.f126830m : 0;
        View viewN = s0Var.n(R.id.eea);
        if (iIntValue != 1 || i17 == 23 || i17 == 6 || ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode() || c0() || !hj2.c.f262138a.c(s0Var.hashCode(), hj2.a.A) || ((Boolean) a20Var.R().p()).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "hot search not enable", null);
            if (viewN == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshHotSearch", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshHotSearch", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ee2 hotWordInfo = baseFinderFeed.getFeedObject().getFinderObject().getHotWordInfo();
        if ((hotWordInfo != null ? (vl2) hotWordInfo.getCustom(0) : null) != null) {
            vl2 vl2Var = (vl2) hotWordInfo.getCustom(0);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(vl2Var != null ? vl2Var.getString(0) : null)) {
                StringBuilder sb6 = new StringBuilder("hotWordInfo: ");
                vl2 vl2Var2 = (vl2) hotWordInfo.getCustom(0);
                sb6.append(vl2Var2 != null ? vl2Var2.getString(0) : null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", sb6.toString(), null);
                if (viewN != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshHotSearch", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshHotSearch", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                vl2 vl2Var3 = (vl2) hotWordInfo.getCustom(0);
                if (vl2Var3 == null || (string = vl2Var3.getString(0)) == null) {
                    string = "";
                }
                String str = string;
                vl2 vl2Var4 = (vl2) hotWordInfo.getCustom(0);
                com.tencent.mm.protobuf.g byteString = vl2Var4 != null ? vl2Var4.getByteString(4) : null;
                com.tencent.mm.protobuf.g byteString2 = hotWordInfo.getByteString(2);
                TextView textView = (TextView) s0Var.n(R.id.dzr);
                if (viewN != null) {
                    viewN.setOnClickListener(new jb(s0Var, str, baseFinderFeed, byteString, this, hotWordInfo, byteString2));
                }
                if (textView != null) {
                    com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
                    Context context2 = s0Var.f20431e;
                    textView.setTextSize(0, context2.getResources().getDimension(R.dimen.b3));
                    textView.setText(context2.getResources().getString(R.string.d0t, str));
                    return;
                }
                return;
            }
        }
        if (viewN == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshHotSearch", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshHotSearch", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void V0(BaseFinderFeed item, c75.s0 holder) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.hd8);
        if (viewN != null) {
            viewN.setBackground(null);
        }
        String inner_recommend_reason = item.getFeedObject().getFeedObject().getInner_recommend_reason();
        if (inner_recommend_reason == null || inner_recommend_reason.length() == 0) {
            holder.s(R.id.hd8, 8);
            t(holder);
            return;
        }
        holder.s(R.id.hd8, 0);
        t(holder);
        String inner_recommend_reason2 = item.getFeedObject().getFeedObject().getInner_recommend_reason();
        FinderCollapsibleTextView finderCollapsibleTextView = (FinderCollapsibleTextView) holder.n(R.id.hd9);
        if (finderCollapsibleTextView == null) {
            return;
        }
        Context context = holder.f20431e;
        finderCollapsibleTextView.setTextColor(context.getResources().getColor(R.color.u6));
        com.tencent.mm.ui.oj.o0(finderCollapsibleTextView.getContentTextView().getPaint(), 0.8f);
        finderCollapsibleTextView.setTextSize(15.0f);
        SpannableString spannableStringYa = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).ya(context, inner_recommend_reason2, (int) finderCollapsibleTextView.getTextSize(), 1);
        int color = context.getResources().getColor(R.color.u6);
        com.tencent.mm.pluginsdk.ui.span.x0[] x0VarArr = (com.tencent.mm.pluginsdk.ui.span.x0[]) spannableStringYa.getSpans(0, spannableStringYa.length(), com.tencent.mm.pluginsdk.ui.span.x0.class);
        if (x0VarArr != null) {
            for (com.tencent.mm.pluginsdk.ui.span.x0 x0Var : x0VarArr) {
                x0Var.setColor(color, R.color.a9e);
            }
        }
        finderCollapsibleTextView.setLimitLine(1);
        bv4.m mVarC = bv4.n0.c(pp2.w5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        finderCollapsibleTextView.setText(pp2.w5.u5((pp2.w5) mVarC, spannableStringYa, (int) finderCollapsibleTextView.getTextSize(), false, null, 0, null, 60, null));
        finderCollapsibleTextView.setExpandTextColor(context.getResources().getColor(R.color.u6));
        finderCollapsibleTextView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
    }

    public final void W(c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        if (baseFinderFeed.getIsPreview()) {
            s0Var.n(R.id.a_4).setEnabled(false);
            s0Var.n(R.id.a8p).setEnabled(false);
            C1(s0Var, baseFinderFeed, false, "previewStatus");
        }
    }

    public final void W0(c75.s0 s0Var, BaseFinderFeed baseFinderFeed) throws Resources.NotFoundException, IOException {
        String string;
        String strG;
        if (d0(baseFinderFeed)) {
            View viewN = s0Var.n(R.id.ng5);
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshManagerFav", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshManagerFav", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN2 = s0Var.n(R.id.duo);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshManagerFav", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshManagerFav", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setOnClickListener(new kb(s0Var));
            jm2.o oVar = jm2.o.f281160e;
            int iB = jm2.o.f281160e.b(baseFinderFeed.getFeedObject().getFeedObject());
            TextView textView = (TextView) s0Var.n(R.id.dty);
            String str = "";
            if (textView != null) {
                com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
                com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98484f;
                if (iB > 0 || j8Var.b0()) {
                    strG = com.tencent.mm.plugin.finder.assist.w2.g(!j8Var.b0() ? 2 : 1, iB);
                    kotlin.jvm.internal.o.f(strG, "formatNumber(...)");
                    viewN2.setTag(R.id.e7i, strG);
                } else {
                    strG = "";
                }
                textView.setText(strG);
            }
            WeImageView weImageView = (WeImageView) s0Var.n(R.id.h6f);
            nd2 nd2VarA = dl2.c0.f214813a.a("FinderObjectDynamicImageKey_FinderFavManageIcon");
            if (nd2VarA != null && (string = nd2VarA.getString(1)) != null) {
                str = string;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "favManageIconUrl :" + str + '}', null);
            if (str.length() > 0) {
                oe2.p1 p1Var = oe2.p1.f319052a;
                gj0.c cVarB = p1Var.e().b(new oe2.z3(str, f40.f119621e), p1Var.h(oe2.o1.B));
                mb mbVar = new mb(weImageView, s0Var);
                cVarB.getClass();
                cVarB.f247285d = mbVar;
                cVarB.f();
                return;
            }
            Context context = s0Var.f20431e;
            Drawable drawableE = fv4.a.e(context.getResources(), R.raw.icons_outlined_channels_good_cell, 0.0f);
            weImageView.setLayerPaint(null);
            weImageView.setIconColor(0);
            weImageView.setIconColor(context.getResources().getColor(R.color.u6));
            weImageView.setImageDrawable(drawableE);
        }
    }

    public void X(c75.s0 holder, Size size) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final void X0(BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        View viewFindViewById;
        b32.s1 contact = baseFinderFeed.getContact();
        if (contact != null) {
            String strO0 = contact.O0();
            boolean zIsMemberFeed = baseFinderFeed.getFeedObject().isMemberFeed();
            if (((Boolean) a20.f118939a.W().p()).booleanValue()) {
                if (!zIsMemberFeed) {
                    View viewN = s0Var.n(R.id.efu);
                    if (viewN == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                if (s0Var.n(R.id.efu) == null) {
                    try {
                        ViewStub viewStub = (ViewStub) s0Var.n(R.id.sxq);
                        if (viewStub != null) {
                            viewStub.inflate();
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("FinderFeedFullConvert", e16, "", new Object[0]);
                    }
                }
            }
            View viewN2 = s0Var.n(R.id.efu);
            if (viewN2 == null || (viewFindViewById = viewN2.findViewById(R.id.jf3)) == null) {
                return;
            }
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            int i16 = jzVar != null ? jzVar.f126830m : 0;
            if (((Number) a20.f118939a.J0().p()).intValue() != 0) {
                ff2.f fVar = ff2.f.f228669a;
                if (!((context instanceof FinderShareFeedRelUI) || (context instanceof FinderMemberTimelineUI)) && (!j42.i0.C(baseFinderFeed.getFeedObject().getFeedObject()) || baseFinderFeed.getForceMemberPreviewMode())) {
                    if (!zIsMemberFeed) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        return;
                    }
                    if (j42.i0.C(baseFinderFeed.getFeedObject().getFeedObject()) && baseFinderFeed.getForceMemberPreviewMode()) {
                        Y0(baseFinderFeed, s0Var);
                        return;
                    }
                    zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
                    ke2 ke2Var = object_extend != null ? (ke2) object_extend.getCustom(23) : null;
                    if (ke2Var != null && ke2Var.getInteger(0) == 1) {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        ie0.a.d(viewN2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewN2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        return;
                    }
                    if (ke2Var != null && fVar.h(i16)) {
                        if (!fVar.a(ke2Var)) {
                            Y0(baseFinderFeed, s0Var);
                            return;
                        }
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal4 = je0.c.f279565a;
                        arrayList4.add(8);
                        Collections.reverse(arrayList4);
                        ie0.a.d(viewN2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewN2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        return;
                    }
                    ff2.d dVarB = fVar.b(strO0);
                    if (dVarB != null) {
                        if (!dVarB.f228663a || dVarB.f228665c == 0) {
                            Y0(baseFinderFeed, s0Var);
                            return;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        ThreadLocal threadLocal5 = je0.c.f279565a;
                        arrayList5.add(8);
                        Collections.reverse(arrayList5);
                        ie0.a.d(viewN2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewN2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        return;
                    }
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal6 = je0.c.f279565a;
                    arrayList6.add(0);
                    Collections.reverse(arrayList6);
                    ie0.a.d(viewN2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN2.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(8);
                    Collections.reverse(arrayList7);
                    ie0.a.d(viewFindViewById, arrayList7.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
            }
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(viewN2, arrayList8.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void Y(c75.s0 holder, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y0(com.tencent.mm.plugin.finder.model.BaseFinderFeed r23, c75.s0 r24) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.Y0(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0):void");
    }

    public final void Z0(BaseFinderFeed item, c75.s0 holder) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (item.getFeedObject().isMemberFeed()) {
            View viewN = holder.n(R.id.fsk);
            if (viewN == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberWaterMark", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberWaterMark", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewN2 = holder.n(R.id.fsk);
        if (viewN2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberWaterMark", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMemberWaterMark", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final boolean a0(int i16) {
        switch (i16) {
            case 29:
            case 30:
            case 31:
            case 34:
            case 35:
                return true;
            case 32:
            case 33:
            default:
                return false;
        }
    }

    public final void a1(c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        View viewN = s0Var.n(R.id.h6o);
        if (viewN != null) {
            boolean z16 = baseFinderFeed.getFeedObject().isPostFinish() || baseFinderFeed.getFeedObject().getPostInfo().getInteger(4) >= 100;
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            int i16 = jzVar != null ? jzVar.f126830m : 0;
            if (((!this.f98484f.b0() || !j42.w.i(baseFinderFeed)) && !((Boolean) ((oh5.n) this.f98498w).getValue()).booleanValue() && i16 != 21 && i16 != 2) || baseFinderFeed.getFeedObject().isLiveFeed() || !z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMoreBtn", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMoreBtn", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            viewN.setOnClickListener(new ob(this, s0Var));
            int iH = com.tencent.mm.ui.nk.h(context);
            ViewGroup.LayoutParams layoutParams = viewN.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams).topMargin = iH;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMoreBtn", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshMoreBtn", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setContentDescription(context.getString(R.string.ez_));
        }
    }

    public boolean b0() {
        return !(this instanceof lm);
    }

    public final void b1(BaseFinderFeed baseFinderFeed, c75.s0 s0Var) throws Resources.NotFoundException {
        int i16;
        tb2 tb2Var;
        View viewN = s0Var.n(R.id.t39);
        if (viewN == null) {
            return;
        }
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        xe2 xe2Var = object_extend != null ? (xe2) object_extend.getCustom(51) : null;
        FinderCountDownTextView finderCountDownTextView = (FinderCountDownTextView) s0Var.n(R.id.tim);
        ImageView imageView = (ImageView) s0Var.n(R.id.tj3);
        View viewN2 = s0Var.n(R.id.tij);
        View viewN3 = s0Var.n(R.id.sxs);
        TextView textView = (TextView) s0Var.n(R.id.sxr);
        String string = (xe2Var == null || (tb2Var = (tb2) xe2Var.getCustom(0)) == null) ? null : tb2Var.getString(7);
        if (!(string == null || string.length() == 0)) {
            i16 = 1;
            if (textView != null) {
                textView.setText(string);
            }
        } else if (viewN3 == null) {
            i16 = 1;
        } else {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            i16 = 1;
            ie0.a.d(viewN3, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (xe2Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "bind nativeDrama feedId " + ah0.v.t(baseFinderFeed.getItemId()) + " isUnlock " + xe2Var.getInteger(i16) + " isFree " + xe2Var.getInteger(3), null);
        }
        boolean zIsTeenMode = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
        if (xe2Var == null || xe2Var.getInteger(i16) != 0 || xe2Var.getInteger(3) != 0 || baseFinderFeed.getFeedObject().isNativeDramaConsumerMode(i16)) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setOnClickListener(null);
            if (finderCountDownTextView != null) {
                finderCountDownTextView.a();
                return;
            }
            return;
        }
        View viewN4 = s0Var.n(R.id.ggw);
        if (viewN4 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewN, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaCover", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView2 = (TextView) s0Var.n(R.id.tik);
        if (textView2 != null) {
            textView2.setText(s0Var.f20431e.getString(R.string.npd, Integer.valueOf(xe2Var.getInteger(2))));
        }
        xe2 xe2Var2 = xe2Var;
        viewN2.setOnClickListener(new qb(zIsTeenMode, s0Var, baseFinderFeed, finderCountDownTextView, this, xe2Var));
        if (finderCountDownTextView != null) {
            finderCountDownTextView.setWordingResId(R.string.nph);
        }
        if (!baseFinderFeed.getNativeDramaStartUnlockCountDownFinish() && !zIsTeenMode) {
            if (finderCountDownTextView != null) {
                finderCountDownTextView.setTotalCountDownMs(3000L);
            }
            if (finderCountDownTextView != null) {
                finderCountDownTextView.setCountDownFinishCallback(new rb(baseFinderFeed, s0Var, this, xe2Var2, finderCountDownTextView));
            }
        } else if (finderCountDownTextView != null) {
            finderCountDownTextView.a();
        }
        q04 q04Var = (q04) ph5.n0.V(baseFinderFeed.getFeedObject().getMediaList());
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
        StringBuilder sb6 = new StringBuilder();
        sb6.append(q04Var.getString(16));
        String string2 = q04Var.getString(20);
        if (string2 == null) {
            string2 = "";
        }
        sb6.append(string2);
        gj0.c cVarA = m1Var.a(new oe2.z3(sb6.toString(), f40.f119622f));
        kotlin.jvm.internal.o.d(imageView);
        cVarA.b(imageView, false);
    }

    public boolean c0() {
        return this instanceof com.tencent.mm.plugin.finder.feed.lq;
    }

    public final void c1(BaseFinderFeed baseFinderFeed, c75.s0 s0Var) throws Resources.NotFoundException {
        FinderCountDownTextView finderCountDownTextView;
        int i16;
        cj2 cj2Var;
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        bj2 bj2Var = object_extend != null ? (bj2) object_extend.getCustom(53) : null;
        int integer = (bj2Var == null || (cj2Var = (cj2) bj2Var.getCustom(0)) == null) ? 0 : cj2Var.getInteger(0);
        View viewN = s0Var.n(R.id.t3b);
        FinderCountDownTextView finderCountDownTextView2 = (FinderCountDownTextView) s0Var.n(R.id.tq2);
        View viewN2 = s0Var.n(R.id.svv);
        FinderCountDownTextView finderCountDownTextView3 = (FinderCountDownTextView) s0Var.n(R.id.tii);
        if (bj2Var == null || !baseFinderFeed.getFeedObject().isNativeDramaPromotionFeed()) {
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (finderCountDownTextView2 != null) {
                finderCountDownTextView2.a();
            }
            if (viewN2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (finderCountDownTextView3 != null) {
                finderCountDownTextView3.a();
                return;
            }
            return;
        }
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98484f;
        if (j8Var instanceof d42.g) {
            if (viewN2 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (finderCountDownTextView3 != null) {
                finderCountDownTextView3.a();
            }
            if (viewN != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewN, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (finderCountDownTextView2 != null) {
                finderCountDownTextView2.setWordingResId(R.string.npj);
                finderCountDownTextView2.setTotalCountDownMs(integer * 1000);
                finderCountDownTextView2.setFinishWordingResId(R.string.npn);
                cj2 cj2Var2 = (cj2) bj2Var.getCustom(0);
                int integer2 = cj2Var2 != null ? cj2Var2.getInteger(1) : 0;
                if (baseFinderFeed.getNativeDramaUnlockCountDownFinish()) {
                    finderCountDownTextView2.a();
                } else {
                    finderCountDownTextView2.setPreloadRemainMs(integer2 * 1000);
                    finderCountDownTextView2.setCountDownPreloadCallback(new sb(baseFinderFeed, this, bj2Var));
                    finderCountDownTextView2.setCountDownFinishCallback(new tb(integer2, baseFinderFeed, this, bj2Var, finderCountDownTextView2));
                }
            }
            ImageView imageView = (ImageView) s0Var.n(R.id.tq1);
            TextView textView = (TextView) s0Var.n(R.id.tpx);
            if (imageView != null) {
                imageView.setImageResource(baseFinderFeed.getPromotionMute() ? R.raw.video_mute_btn_off : R.raw.volume_on_filled);
            }
            if (imageView != null) {
                imageView.setOnClickListener(new ub(s0Var, baseFinderFeed, imageView, textView));
            }
            if (textView != null) {
                textView.setOnClickListener(new vb(this, textView, baseFinderFeed));
                return;
            }
            return;
        }
        if (!(j8Var instanceof e42.e) || ((e42.e) j8Var).f218460w != 1) {
            if (viewN != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(viewN, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (finderCountDownTextView2 != null) {
                finderCountDownTextView2.a();
            }
            if (viewN2 != null) {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(viewN2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (finderCountDownTextView3 != null) {
                finderCountDownTextView3.a();
                return;
            }
            return;
        }
        if (viewN == null) {
            finderCountDownTextView = finderCountDownTextView2;
            i16 = R.id.tii;
        } else {
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            Object[] array = arrayList7.toArray();
            finderCountDownTextView = finderCountDownTextView2;
            i16 = R.id.tii;
            ie0.a.d(viewN, array, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (finderCountDownTextView != null) {
            finderCountDownTextView.a();
        }
        ViewStub viewStub = (ViewStub) s0Var.n(R.id.sgz);
        if (viewStub != null) {
            viewStub.inflate();
        }
        View viewN3 = s0Var.n(R.id.svv);
        if (viewN3 != null) {
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal8 = je0.c.f279565a;
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(viewN3, arrayList8.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNativeDramaPromotion", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderCountDownTextView finderCountDownTextView4 = (FinderCountDownTextView) s0Var.n(i16);
        if (finderCountDownTextView4 != null) {
            finderCountDownTextView4.setWordingResId(R.string.npk);
            finderCountDownTextView4.setTotalCountDownMs(integer * 1000);
            finderCountDownTextView4.setFinishWordingResId(R.string.m1m);
            if (baseFinderFeed.getNativeDramaUnlockCountDownFinish()) {
                finderCountDownTextView4.a();
                finderCountDownTextView4.setKeepFinish(true);
            } else {
                finderCountDownTextView4.setKeepFinish(false);
                finderCountDownTextView4.setCountDownFinishCallback(new wb(baseFinderFeed, finderCountDownTextView4, this));
            }
        }
    }

    public final boolean d0(BaseFinderFeed baseFinderFeed) {
        a20 a20Var = a20.f118939a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) a20.N7).getValue()).p()).intValue() == 1 && this.f98484f.b0() && j42.w.i(baseFinderFeed) && !(this instanceof xe);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "isShowFingerLike: " + z16, null);
        return z16;
    }

    public final void d1(c75.s0 s0Var, FinderItem finderItem, String str) {
        ce2 ce2Var;
        ce2 ce2Var2;
        FinderObject feedObject;
        FinderObject feedObject2;
        de2 hotTopics;
        LinkedList list = (finderItem == null || (feedObject2 = finderItem.getFeedObject()) == null || (hotTopics = feedObject2.getHotTopics()) == null) ? null : hotTopics.getList(0);
        StringBuilder sb6 = new StringBuilder("showNewsIndicator objectType: ");
        sb6.append((finderItem == null || (feedObject = finderItem.getFeedObject()) == null) ? null : Integer.valueOf(feedObject.getObjectType()));
        sb6.append(" size:");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", sb6.toString(), null);
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    ce2Var2 = null;
                    break;
                }
                ce2Var2 = (ce2) it.next();
                if (ce2Var2 != null && ce2Var2.getInteger(2) == 5) {
                    break;
                }
            }
            ce2Var = ce2Var2;
        } else {
            ce2Var = null;
        }
        if (ce2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[refreshNewsLayout] topic null let", null);
            View viewN = s0Var.n(R.id.eeb);
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNewsLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNewsLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN2 = s0Var.n(R.id.eec);
            if (viewN2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNewsLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNewsLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            t(s0Var);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[refreshNewsLayout] topic " + ce2Var.getLong(0) + ' ' + ce2Var.getString(1) + ' ' + ce2Var.getInteger(3), null);
        if (s0Var.f20431e instanceof FinderShareFeedRelUI) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[refreshNewsLayout] topic ui is FinderShareFeedRelUI block", null);
            View viewN3 = s0Var.n(R.id.eeb);
            if (viewN3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNewsLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNewsLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN4 = s0Var.n(R.id.eec);
            if (viewN4 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNewsLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNewsLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            t(s0Var);
            return;
        }
        TextView textView = (TextView) s0Var.n(R.id.dzt);
        if (textView != null) {
            if (ce2Var.getInteger(3) > 0) {
                textView.setTextColor(textView.getResources().getColor(R.color.uf));
            } else {
                textView.setTextColor(textView.getResources().getColor(R.color.u4));
            }
            textView.setBackgroundResource(R.drawable.y2);
            textView.setTextSize(0, s0Var.f20431e.getResources().getDimension(R.dimen.b3));
        }
        WeImageView weImageView = (WeImageView) s0Var.n(R.id.fx9);
        if (weImageView != null) {
            weImageView.setIconColor(weImageView.getResources().getColor(R.color.u2));
        }
        View viewN5 = s0Var.n(R.id.eeb);
        if (viewN5 != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNewsLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshNewsLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            t(s0Var);
            viewN5.setOnClickListener(new xb(ce2Var, finderItem, this, str, s0Var, viewN5));
        }
        TextView textView2 = (TextView) s0Var.n(R.id.dzt);
        if (textView2 != null) {
            String str2 = textView2.getContext().getResources().getString(R.string.er5) + ce2Var.getString(1);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ((w90.e) xVar).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2));
        }
        TextView textView3 = (TextView) s0Var.n(R.id.dzs);
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
    }

    public final boolean e0(BaseFinderFeed baseFinderFeed) {
        jm2.g1 g1Var = jm2.m1.f281150g;
        jm2.m1 m1Var = jm2.m1.f281151h;
        LinkedList linkedListH = m1Var.h(baseFinderFeed.getFeedObject().getFeedObject());
        int iG = m1Var.g(baseFinderFeed.getFeedObject().getFeedObject());
        boolean zB0 = this.f98484f.b0();
        a20 a20Var = a20.f118939a;
        boolean zBooleanValue = ((Boolean) ((o32.g) ((oh5.n) a20.f119287x3).getValue()).p()).booleanValue();
        boolean z16 = true;
        boolean z17 = this.H;
        if (!zBooleanValue ? !z17 || com.tencent.mm.sdk.platformtools.x8.L0(linkedListH) || iG <= 0 || zB0 : !z17 || com.tencent.mm.sdk.platformtools.x8.L0(linkedListH) || iG <= 0) {
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[isShowRealNameRecommendLayout] result:" + z16 + " isRealNameLike:" + z17 + " likeList.size:" + linkedListH.size() + " totalCount:" + iG + " isSelfScene:" + zB0, null);
        return z16;
    }

    public final void e1(BaseFinderFeed item, c75.s0 holder) {
        FinderAuthInfo finderAuthInfoE;
        FinderAuthInfo finderAuthInfo;
        wq4.mj mjVarA;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        EllipsizedTextView ellipsizedTextView = (EllipsizedTextView) holder.itemView.findViewById(R.id.a8p);
        boolean z16 = this.f98487i;
        Context context = holder.f20431e;
        if (z16) {
            ellipsizedTextView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_9));
        }
        ellipsizedTextView.setText(item.getFeedObject().getNickNameSpan());
        View viewN = holder.n(R.id.i44);
        int dimension = (int) context.getResources().getDimension(R.dimen.cz);
        if (viewN.getVisibility() == 0) {
            dimension += (int) context.getResources().getDimension(R.dimen.cz);
        }
        ellipsizedTextView.setExtraEllipsizeWidth(dimension);
        b32.s1 contact = item.getContact();
        int authIconType = 0;
        if (contact == null || (mjVarA = b32.d.a(contact, false)) == null || (finderAuthInfoE = b32.d.e(mjVarA)) == null) {
            b32.s1 contact2 = item.getContact();
            finderAuthInfoE = contact2 != null ? contact2.field_authInfo : null;
        }
        FinderAuthInfo finderAuthInfo2 = finderAuthInfoE;
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.g1 g1Var = b32.g1.f11555a;
        View viewN2 = holder.n(R.id.a85);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        pp2.la.a(g1Var, (ImageView) viewN2, finderAuthInfo2, 0, 4, null);
        View viewN3 = holder.n(R.id.che);
        if (viewN3 != null) {
            viewN3.setOnClickListener(new yb(holder, item, this));
        }
        b32.s1 contact3 = item.getContact();
        int i16 = contact3 != null ? contact3.field_friendFollowCount : 0;
        ViewGroup viewGroup = (ViewGroup) holder.itemView.findViewById(R.id.dzo);
        if (viewGroup != null) {
            viewGroup.setTag(R.id.e79, item.getFeedObject().getNickNameSpan());
            b32.s1 contact4 = item.getContact();
            if (contact4 != null && (finderAuthInfo = contact4.field_authInfo) != null) {
                authIconType = finderAuthInfo.getAuthIconType();
            }
            viewGroup.setTag(R.id.e5i, Integer.valueOf(authIconType));
            viewGroup.setTag(R.id.e5t, Integer.valueOf(i16));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    public final boolean f0(c75.s0 s0Var, int i16, boolean z16, MotionEvent motionEvent, int i17) throws JSONException {
        Context context;
        String str;
        boolean z17;
        ?? r112;
        g42.d dVarR;
        boolean z18;
        boolean z19;
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) s0Var.f20435i;
        b9 b9Var = new b9(s0Var, baseFinderFeed.getFeedObject().getFeedObject().getId(), this, baseFinderFeed, motionEvent);
        if (i16 < 0) {
            b9Var.invoke();
            return true;
        }
        jm2.m1 m1Var = jm2.m1.f281151h;
        oh5.l lVarK = m1Var.k(baseFinderFeed.getFeedObject().getFeedObject());
        boolean zBooleanValue = ((Boolean) lVarK.f319907d).booleanValue();
        boolean zBooleanValue2 = ((Boolean) lVarK.f319908e).booleanValue();
        boolean z26 = !zBooleanValue;
        Context context2 = s0Var.f20431e;
        if (z26) {
            View viewN = s0Var.n(R.id.msw);
            if (viewN != null) {
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                z17 = zBooleanValue2;
                ((v40) d05.z.f207384a.a((MMActivity) context2).a(v40.class)).B3(viewN, baseFinderFeed.getItemId(), 2);
            } else {
                z17 = zBooleanValue2;
            }
            b9Var.invoke();
            if (i16 == 1 || i16 == 2 || z16) {
                j42.a1.v(s0Var.itemView);
            }
            View viewN2 = s0Var.n(R.id.g22);
            if (viewN2 == null) {
                z19 = true;
                z18 = false;
            } else {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "likeFeed", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;IZLandroid/view/MotionEvent;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                z18 = false;
                viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "likeFeed", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;IZLandroid/view/MotionEvent;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                z19 = true;
            }
            baseFinderFeed.T0(z19);
            context = context2;
            boolean z27 = z18;
            F(this, s0Var, baseFinderFeed, false, 4, null);
            str = "getContext(...)";
            kotlin.jvm.internal.o.f(context, str);
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            FinderDescPanelUIC finderDescPanelUIC = (FinderDescPanelUIC) zVar.a((AppCompatActivity) context).e(FinderDescPanelUIC.class);
            if (finderDescPanelUIC != null) {
                finderDescPanelUIC.Q3(com.tencent.mm.plugin.finder.viewmodel.component.ea.f126215f, s0Var, z27);
            }
            P0(s0Var);
            g0(s0Var, y42.m0.f429642d);
            com.tencent.mm.plugin.finder.viewmodel.component.bu buVarA = com.tencent.mm.plugin.finder.viewmodel.component.bu.f125889z.a(context);
            if (buVarA != null) {
                buVarA.V3(s0Var, 2);
            }
            baseFinderFeed.o1(z27);
            r112 = z27;
        } else {
            context = context2;
            str = "getContext(...)";
            z17 = zBooleanValue2;
            r112 = 0;
            r112 = 0;
            baseFinderFeed.o1(true);
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.W1).getValue()).p()).intValue() == 1) {
                baseFinderFeed.B1(false);
            }
        }
        boolean z28 = z26 ? r112 : z17;
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).ga(s0Var, baseFinderFeed.getItemId(), baseFinderFeed.getFeedObject());
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(context, str);
        long itemId = baseFinderFeed.getItemId();
        pn2.f0 f0Var = pn2.f0.f329013a;
        f0Var.i();
        f3Var.ma(context, itemId, "animation_effects_type", f0Var.i() != 0 ? 1 : r112);
        this.f98484f.f5(baseFinderFeed, z26, z16, i16, z28);
        boolean z29 = context instanceof MMFragmentActivity;
        jz jzVar = z29 ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar != null) {
            jzVar.J3();
        }
        B0(baseFinderFeed, z26, z16, m1Var.l(baseFinderFeed.getFeedObject().getFeedObject()), s0Var, i17);
        if (baseFinderFeed.getFeedObject().isMsgLikeEvent() && !z16) {
            if (z26) {
                FinderObject feedObject = baseFinderFeed.getFeedObject().getFeedObject();
                feedObject.setIncFriendLikeCount(feedObject.getIncFriendLikeCount() + 1);
            } else if (!z17) {
                FinderObject feedObject2 = baseFinderFeed.getFeedObject().getFeedObject();
                feedObject2.setIncFriendLikeCount(feedObject2.getIncFriendLikeCount() - 1);
            }
        }
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        long itemId2 = baseFinderFeed.getItemId();
        dl.ka kaVar = feedUpdateEvent.f51600g;
        kaVar.f213389a = itemId2;
        kaVar.f213390b = 4;
        kaVar.f213393e = (z26 && z16) ? 2 : z26 ? 1 : r112;
        feedUpdateEvent.e();
        jz jzVar2 = z29 ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar2 != null && (dVarR = pp2.k9.R(jzVar2, r112, 1, null)) != null) {
            if (z26) {
                dVarR.a(new g42.a(7, baseFinderFeed.getItemId()));
            } else {
                dVarR.a(new g42.a(8, baseFinderFeed.getItemId()));
            }
        }
        if (z26 && s0Var.getAdapterPosition() == 0) {
            if (i16 == 2) {
                d05.z zVar2 = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                wl2.q qVar = ((wl2.w) zVar2.a((AppCompatActivity) context).a(wl2.w.class)).f393450f;
                if (qVar != null) {
                    qVar.a();
                    qVar.b("double_like");
                }
            }
            d05.z zVar3 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            wl2.q qVar2 = ((wl2.w) zVar3.a((AppCompatActivity) context).a(wl2.w.class)).f393450f;
            if (qVar2 != null) {
                qVar2.a();
                qVar2.b("like");
            }
        }
        s0Var.n(R.id.a_x).setTag(R.id.e5w, Boolean.valueOf(z26));
        z1();
        hl2.f.a(this, s0Var, baseFinderFeed, s0Var.getAdapterPosition());
        return z26;
    }

    public final void f1(c75.s0 s0Var) {
        wc2 wc2Var;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.bu buVar = (com.tencent.mm.plugin.finder.viewmodel.component.bu) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.bu.class);
        if (buVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "onBindView", null);
            buVar.f125907x = System.currentTimeMillis();
            if (!buVar.S3(s0Var)) {
                if (buVar.n4(s0Var).f126690a == com.tencent.mm.plugin.finder.viewmodel.component.ks.f126922e) {
                    buVar.C3(s0Var);
                    return;
                } else {
                    buVar.R3(s0Var);
                    return;
                }
            }
            if (buVar.U3(s0Var)) {
                return;
            }
            vc2 vc2VarK4 = com.tencent.mm.plugin.finder.viewmodel.component.bu.k4(buVar, s0Var, null, 2, null);
            com.tencent.mm.plugin.finder.viewmodel.component.is isVarN4 = buVar.n4(s0Var);
            if (vc2VarK4 == null || (wc2Var = isVarN4.f126699j) == null) {
                return;
            }
            if (!(wc2Var.getInteger(3) != 1)) {
                buVar.m4(s0Var, com.tencent.mm.plugin.finder.viewmodel.component.ks.f126923f);
                View viewL3 = buVar.L3(s0Var);
                if (viewL3 != null) {
                    buVar.h4(s0Var, wc2Var, viewL3);
                    Object parent = viewL3.getParent();
                    if ((parent instanceof View ? (View) parent : null) != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewL3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "showSurveyHeaderWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewL3.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewL3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "showSurveyHeaderWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        return;
                    }
                    return;
                }
                return;
            }
            int integer = wc2Var.getInteger(4);
            if (integer != 1) {
                if (integer != 2) {
                    return;
                }
                buVar.m4(s0Var, com.tencent.mm.plugin.finder.viewmodel.component.ks.f126925h);
                View viewL4 = buVar.l4(s0Var);
                if (viewL4 != null) {
                    buVar.i4(s0Var, wc2Var, viewL4);
                    Object parent2 = viewL4.getParent();
                    if ((parent2 instanceof View ? (View) parent2 : null) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewL4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "showScoreLayoutWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewL4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewL4, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "showScoreLayoutWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        return;
                    }
                    return;
                }
                return;
            }
            buVar.m4(s0Var, com.tencent.mm.plugin.finder.viewmodel.component.ks.f126924g);
            View viewL32 = buVar.L3(s0Var);
            View viewD3 = buVar.D3(s0Var);
            if (viewL32 == null || viewD3 == null) {
                return;
            }
            buVar.h4(s0Var, wc2Var, viewL32);
            buVar.g4(viewD3, wc2Var);
            Object parent3 = viewD3.getParent();
            if ((parent3 instanceof View ? (View) parent3 : null) != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewL32, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "showSurveyLayoutWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewL32.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewL32, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "showSurveyLayoutWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewD3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "showSurveyLayoutWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewD3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewD3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC", "showSurveyLayoutWithoutAnimate", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/FinderNpsSurveyQuestion;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    @Override // c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
        this.C = recyclerView;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", j42.w.l(j42.d.f276613d, -1, null), null);
    }

    public final void g0(c75.s0 s0Var, y42.m0 m0Var) {
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode() || c0()) {
            return;
        }
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        t42.j7 j7Var = (t42.j7) zVar.a((AppCompatActivity) context).a(t42.j7.class);
        y42.n0 n0Var = new y42.n0(m0Var);
        j7Var.getClass();
        j7Var.G3(s0Var, new t42.k6(s0Var, n0Var));
    }

    public final void g1(c75.s0 s0Var, BaseFinderFeed item) throws JSONException {
        View view;
        ss0 ss0Var;
        String string;
        ss0 ss0Var2;
        ss0 ss0Var3;
        ss0 ss0Var4;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.playlist.x1 x1Var = (com.tencent.mm.plugin.finder.playlist.x1) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.playlist.x1.class);
        if (x1Var != null) {
            com.tencent.mm.plugin.finder.feed.j8 contract = this.f98484f;
            kotlin.jvm.internal.o.g(contract, "contract");
            kotlin.jvm.internal.o.g(item, "item");
            Activity context2 = x1Var.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            jz jzVar = context2 instanceof MMFragmentActivity ? (jz) zVar.a((AppCompatActivity) context2).a(jz.class) : null;
            int integer = jzVar != null ? jzVar.J3().getInteger(5) : 0;
            if (x1Var.f115588g.contains(Integer.valueOf(integer)) && !((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
                View viewN = s0Var.n(R.id.eg5);
                if (viewN != null) {
                    view = viewN;
                } else {
                    ViewStub viewStub = (ViewStub) s0Var.n(R.id.ee7);
                    if (viewStub != null) {
                        viewN = viewStub.inflate();
                        view = viewN;
                    } else {
                        view = null;
                    }
                }
                zd2 object_extend = item.getFeedObject().getFeedObject().getObject_extend();
                if (object_extend == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null) {
                    View view2 = view;
                    if (view2 == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerUIC", "onBindView", "(Lcom/tencent/mm/plugin/finder/feed/FinderFeedContract;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerUIC", "onBindView", "(Lcom/tencent/mm/plugin/finder/feed/FinderFeedContract;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                a20 a20Var = a20.f118939a;
                if ((((Boolean) ((o32.g) ((oh5.n) a20.Va).getValue()).p()).booleanValue() && integer != 39 && integer != 172) || (ss0Var.getInteger(10) != 2 && ss0Var.getInteger(10) != 1)) {
                    if (view != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        View view3 = view;
                        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerUIC", "onBindView", "(Lcom/tencent/mm/plugin/finder/feed/FinderFeedContract;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerUIC", "onBindView", "(Lcom/tencent/mm/plugin/finder/feed/FinderFeedContract;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListDrawerUIC", "ignore collection type " + ss0Var.getInteger(9), null);
                    return;
                }
                boolean z16 = (x1Var.getActivity() instanceof FinderTopicTimelineUI) && integer == 172;
                hj2.a aVar = z16 ? hj2.a.f262117g : ss0Var.getBoolean(13) ? hj2.a.f262128u : hj2.a.f262130w;
                if (view != null) {
                    hj2.c cVar = hj2.c.f262138a;
                    if (!cVar.c(s0Var.hashCode(), aVar)) {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        View view4 = view;
                        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerUIC", "onBindView", "(Lcom/tencent/mm/plugin/finder/feed/FinderFeedContract;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view4, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerUIC", "onBindView", "(Lcom/tencent/mm/plugin/finder/feed/FinderFeedContract;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        return;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    View view5 = view;
                    ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerUIC", "onBindView", "(Lcom/tencent/mm/plugin/finder/feed/FinderFeedContract;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerUIC", "onBindView", "(Lcom/tencent/mm/plugin/finder/feed/FinderFeedContract;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    zd2 object_extend2 = item.getFeedObject().getFeedObject().getObject_extend();
                    if (object_extend2 == null || (ss0Var4 = (ss0) object_extend2.getCustom(0)) == null || (string = ss0Var4.getString(1)) == null) {
                        string = "";
                    }
                    zd2 object_extend3 = item.getFeedObject().getFeedObject().getObject_extend();
                    int integer2 = (object_extend3 == null || (ss0Var3 = (ss0) object_extend3.getCustom(0)) == null) ? 0 : ss0Var3.getInteger(6);
                    WeImageView weImageView = (WeImageView) view.findViewById(R.id.eg2);
                    TextView textView = (TextView) view.findViewById(R.id.eg4);
                    TextView textView2 = (TextView) view.findViewById(R.id.eg1);
                    if (ss0Var.getInteger(9) == 2) {
                        weImageView.setIconColor(x1Var.getContext().getResources().getColor(R.color.g));
                    } else {
                        weImageView.setIconColor(x1Var.getContext().getResources().getColor(R.color.a7));
                    }
                    Context context3 = s0Var.f20431e;
                    textView.setText(context3.getResources().getString(R.string.etk, string));
                    textView2.setText(context3.getResources().getString(R.string.eto, Integer.valueOf(integer2)));
                    View viewFindViewById = view.findViewById(R.id.eg3);
                    if (viewFindViewById != null) {
                        viewFindViewById.post(new com.tencent.mm.plugin.finder.playlist.u1(viewFindViewById, x1Var, textView, textView2));
                    }
                    View view6 = view;
                    view6.setOnClickListener(new com.tencent.mm.plugin.finder.playlist.v1(s0Var, contract, item, x1Var, ss0Var, z16));
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append((Object) textView.getText());
                    sb6.append((Object) textView2.getText());
                    String string2 = sb6.toString();
                    cVar.e(s0Var, view6, aVar, false);
                    AppCompatActivity context4 = x1Var.getActivity();
                    kotlin.jvm.internal.o.g(context4, "context");
                    jz jzVar2 = context4 instanceof MMFragmentActivity ? (jz) zVar.a(context4).a(jz.class) : null;
                    int integer3 = jzVar2 != null ? jzVar2.J3().getInteger(5) : 0;
                    fk2.x1 x1Var2 = fk2.x1.f230685a;
                    String str = integer3 + "-14-$172-" + System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sourceid", str);
                    jSONObject.put("traceid", str);
                    oh5.l[] lVarArr = new oh5.l[4];
                    zd2 object_extend4 = item.getFeedObject().getFeedObject().getObject_extend();
                    lVarArr[0] = new oh5.l("collection_id", ah0.v.t((object_extend4 == null || (ss0Var2 = (ss0) object_extend4.getCustom(0)) == null) ? 0L : ss0Var2.getLong(0)));
                    lVarArr[1] = new oh5.l("bubble_text", string2);
                    lVarArr[2] = new oh5.l("feed_id", ah0.v.t(item.getItemId()));
                    lVarArr[3] = new oh5.l("jump_id", jSONObject.toString());
                    fk2.x1.l(x1Var2, view6, "feed_jumpicon", 0, 0, ph5.c1.j(lVarArr), null, 44, null);
                }
            }
        }
    }

    public void h0(c75.s0 holder, BaseFinderFeed item, View it, int i16) {
        boolean z16;
        String string;
        Object obj;
        com.tencent.mm.plugin.finder.view.xh xhVar;
        FinderItem feedObject;
        FinderObject feedObject2;
        hr2 tips_info;
        com.tencent.mm.plugin.finder.view.w2 w2Var;
        View view;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(it, "it");
        yo3.l.INSTANCE.b(540999702);
        if (!j42.i0.h(item.getFeedObject().getFeedObject())) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "disableShowForwardSheet", null);
            D1(holder, item);
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j16 = jElapsedRealtime - this.f98489n;
        if (41 <= j16 && j16 < 300) {
            this.f98489n = jElapsedRealtime;
            z16 = false;
        } else {
            this.f98489n = jElapsedRealtime;
            z16 = true;
        }
        if (z16) {
            int adapterPosition = holder.getAdapterPosition();
            Context context = holder.f20431e;
            if (adapterPosition == 0) {
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                wl2.q qVar = ((wl2.w) zVar.a((AppCompatActivity) context).a(wl2.w.class)).f393450f;
                if (qVar != null) {
                    qVar.a();
                    qVar.b("forward");
                }
            }
            z(holder);
            ga gaVar = new ga(it, this, item, i16);
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            boolean zE = j42.s.e(context);
            item.j1(i16);
            com.tencent.mm.plugin.finder.feed.j8 contract = this.f98484f;
            if (zE) {
                d05.z zVar2 = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                m10 m10Var = (m10) zVar2.a((AppCompatActivity) context).a(m10.class);
                m10Var.getClass();
                kotlin.jvm.internal.o.g(contract, "contract");
                m10Var.f127065e = item;
                m10Var.f127066f = i16;
                m10Var.f127067g = holder;
                m10Var.f127068h = contract;
                AppCompatActivity activity = m10Var.getActivity();
                if (m10Var.f127064d == null) {
                    m10Var.f127064d = new com.tencent.mm.plugin.finder.view.xh(activity);
                }
                com.tencent.mm.plugin.finder.view.xh xhVar2 = m10Var.f127064d;
                View viewFindViewById = (xhVar2 == null || (w2Var = (com.tencent.mm.plugin.finder.view.w2) ((oh5.n) xhVar2.f125320c).getValue()) == null || (view = w2Var.f125216f) == null) ? null : view.findViewById(R.id.s5b);
                if (viewFindViewById != null) {
                    int iB = is4.a.b(m10Var.getContext(), 16);
                    viewFindViewById.setPadding(iB, iB / 2, iB, iB);
                    BaseFinderFeed baseFinderFeed = m10Var.f127065e;
                    String string2 = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null || (tips_info = feedObject2.getTips_info()) == null) ? null : tips_info.getString(0);
                    if (string2 == null || string2.length() == 0) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        View view2 = viewFindViewById;
                        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfShareDrawerUIC", "prepareSelfHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfShareDrawerUIC", "prepareSelfHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    } else {
                        TextView textView = (TextView) viewFindViewById.findViewById(R.id.g2u);
                        textView.setText(string2);
                        com.tencent.mm.ui.sj.a(textView);
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        View view3 = viewFindViewById;
                        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfShareDrawerUIC", "prepareSelfHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfShareDrawerUIC", "prepareSelfHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
                BaseFinderFeed baseFinderFeed2 = m10Var.f127065e;
                if (baseFinderFeed2 != null && (xhVar = m10Var.f127064d) != null) {
                    xhVar.f125334q = new g10(m10Var, baseFinderFeed2);
                }
                com.tencent.mm.plugin.finder.view.xh xhVar3 = m10Var.f127064d;
                if (xhVar3 != null) {
                    xhVar3.f125335r = new c10(m10Var);
                }
                if (xhVar3 != null) {
                    xhVar3.f125336s = new b10(m10Var);
                }
                if (xhVar3 != null) {
                    xhVar3.f125337t = new d10(m10Var);
                }
                tw4.t4 t4Var = m10Var.f127071n;
                if (xhVar3 != null) {
                    xhVar3.f125328k.f124931e = t4Var;
                }
                if (xhVar3 != null) {
                    xhVar3.f125329l.f124931e = t4Var;
                }
                if (xhVar3 != null) {
                    xhVar3.f125330m.f124931e = t4Var;
                }
                if (xhVar3 != null) {
                    ((com.tencent.mm.plugin.finder.view.w2) ((oh5.n) xhVar3.f125320c).getValue()).f125225r = new i00(m10Var);
                }
                com.tencent.mm.plugin.finder.view.xh xhVar4 = m10Var.f127064d;
                if (xhVar4 != null) {
                    tw4.o4 o4Var = xhVar4.f125334q;
                    oh5.g gVar = xhVar4.f125321d;
                    if (o4Var != null) {
                        o4Var.onCreateMMMenu((tw4.g4) ((oh5.n) gVar).getValue());
                    }
                    tw4.g4 g4Var = (tw4.g4) ((oh5.n) gVar).getValue();
                    com.tencent.mm.plugin.finder.view.rh rhVar = xhVar4.f125328k;
                    rhVar.f124930d = g4Var;
                    rhVar.notifyDataSetChanged();
                    tw4.o4 o4Var2 = xhVar4.f125335r;
                    oh5.g gVar2 = xhVar4.f125322e;
                    if (o4Var2 != null) {
                        o4Var2.onCreateMMMenu((tw4.g4) ((oh5.n) gVar2).getValue());
                    }
                    tw4.g4 g4Var2 = (tw4.g4) ((oh5.n) gVar2).getValue();
                    com.tencent.mm.plugin.finder.view.rh rhVar2 = xhVar4.f125329l;
                    rhVar2.f124930d = g4Var2;
                    rhVar2.notifyDataSetChanged();
                    tw4.o4 o4Var3 = xhVar4.f125336s;
                    oh5.g gVar3 = xhVar4.f125323f;
                    if (o4Var3 != null) {
                        o4Var3.onCreateMMMenu((tw4.g4) ((oh5.n) gVar3).getValue());
                    }
                    tw4.g4 g4Var3 = (tw4.g4) ((oh5.n) gVar3).getValue();
                    com.tencent.mm.plugin.finder.view.rh rhVar3 = xhVar4.f125330m;
                    rhVar3.f124930d = g4Var3;
                    rhVar3.notifyDataSetChanged();
                    ((com.tencent.mm.plugin.finder.view.w2) ((oh5.n) xhVar4.f125320c).getValue()).i();
                }
                com.tencent.mm.plugin.finder.view.xh xhVar5 = m10Var.f127064d;
                it.setTag(Boolean.TRUE);
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).ga(holder, item.getItemId(), item.getFeedObject());
                if (xhVar5 != null) {
                    ((com.tencent.mm.plugin.finder.view.w2) ((oh5.n) xhVar5.f125320c).getValue()).f125225r = new ca(it, holder, this, item, i16);
                }
                fk2.n3.f230499b = nt0.kc.c();
                obj = "Check failed.";
            } else {
                hr2 tips_info2 = item.getFeedObject().getFeedObject().getTips_info();
                if (tips_info2 == null || (string = tips_info2.getString(0)) == null) {
                    string = "";
                }
                boolean z17 = !com.tencent.mm.sdk.platformtools.x8.K0(string) && item.getFeedObject().isNotShare();
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 0, z17);
                if (z17) {
                    obj = "Check failed.";
                    View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.b95, (ViewGroup) null);
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.g2u);
                    if (textView2 != null) {
                        com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
                        textView2.setText(string);
                    }
                    i1Var.r(viewInflate, true);
                } else {
                    obj = "Check failed.";
                }
                fk2.n3.f230500c = new JSONObject();
                i1Var.f198461i = contract.y4(item, i1Var, i16);
                i1Var.f198463m = contract.N3(item, i1Var, holder);
                i1Var.f198469q = contract.j4(item, i16, holder, gaVar);
                i1Var.f198475t = contract.j4(item, i16, holder, gaVar);
                i1Var.f198464n = contract.t1(item, i1Var);
                i1Var.f198477u = contract.j4(item, i16, holder, gaVar);
                i1Var.f198479v = contract.F2(i1Var, item, i16, holder);
                i1Var.f198483x = contract.q6(item, i1Var);
                it.setTag(Boolean.TRUE);
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).ga(holder, item.getItemId(), item.getFeedObject());
                i1Var.f198453d = new da(it, holder, this, item, i16);
                i1Var.f198455e = ea.f97692a;
                i1Var.A = new fa(this, item, i16);
                i1Var.u();
            }
            d05.z zVar3 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException(obj.toString());
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) context;
            FinderDescPanelUIC finderDescPanelUIC = (FinderDescPanelUIC) zVar3.a(appCompatActivity).e(FinderDescPanelUIC.class);
            if (finderDescPanelUIC != null) {
                finderDescPanelUIC.J3();
            }
            jz jzVar = context instanceof MMFragmentActivity ? (jz) zVar3.a(appCompatActivity).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            if (al2VarJ3 != null) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("share_menu", "view_clk", ph5.c1.j(new oh5.l("feed_id", ah0.v.t(item.getItemId())), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5))), new oh5.l("session_buffer", wk5.i0.r(((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(item.getItemId(), al2VarJ3.getInteger(5)), ",", ";", false)), new oh5.l("finder_username", item.getFeedObject().getUserName()), new oh5.l("extra_info", al2VarJ3.getString(11))), 1, false);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[onClickToShare] feedId:" + ah0.v.t(item.getItemId()) + " isSelf:" + zE, null);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.itemView.getLayoutParams().width = -1;
        holder.itemView.getLayoutParams().height = -1;
        recyclerView.getLayoutParams().height = -1;
        recyclerView.getLayoutParams().width = -1;
        ViewParent parent = recyclerView.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent).getLayoutParams().width = -1;
        ViewParent parent2 = recyclerView.getParent();
        kotlin.jvm.internal.o.e(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent2).getLayoutParams().height = -1;
        TextView textView = (TextView) holder.itemView.findViewById(R.id.a8p);
        FlowTextMixView flowTextMixView = (FlowTextMixView) holder.itemView.findViewById(R.id.g9g);
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        Context context = holder.f20431e;
        if (flowTextMixView != null) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            flowTextMixView.setMaxWidth((int) (((Activity) context).getBaseContext().getResources().getDisplayMetrics().widthPixels * 0.36f));
        }
        NeatTextView neatTextView = (NeatTextView) holder.n(R.id.o45);
        neatTextView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(neatTextView, new com.tencent.mm.pluginsdk.ui.span.w0(context)));
        ha haVar = new ha(this, holder);
        if (kotlin.jvm.internal.o.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            haVar.run();
        } else {
            holder.itemView.post(haVar);
        }
        View viewN = holder.n(R.id.gbz);
        if (viewN != null) {
            if (!((Boolean) a20.f118939a.p0().p()).booleanValue()) {
                viewN.setOnClickListener(ia.f97999d);
            }
            TextView textView2 = (TextView) viewN.findViewById(R.id.lja);
            if (textView2 != null) {
                textView2.setTextSize(1, 12.0f);
            }
            int iRound = Math.round(js4.e.f() * is4.a.m(context) * 28);
            int iRound2 = Math.round(js4.e.f() * is4.a.m(context) * 40);
            TextView textView3 = (TextView) viewN.findViewById(R.id.lja);
            if (textView3 != null) {
                textView3.setMaxWidth(iRound2);
            }
            View viewFindViewById = viewN.findViewById(R.id.h6m);
            if (viewFindViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                layoutParams.width = iRound;
                layoutParams.height = iRound;
                viewFindViewById.setLayoutParams(layoutParams);
            }
            TextView textView4 = (TextView) viewN.findViewById(R.id.dtx);
            if (textView4 != null) {
                textView4.setTextSize(1, 12.0f);
                textView4.setText(dl2.c0.f214813a.g());
                textView4.setMaxWidth(iRound2);
            }
            View viewFindViewById2 = viewN.findViewById(R.id.h6e);
            if (viewFindViewById2 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewFindViewById2.getLayoutParams();
                layoutParams2.width = iRound;
                layoutParams2.height = iRound;
                viewFindViewById2.setLayoutParams(layoutParams2);
            }
            TextView textView5 = (TextView) viewN.findViewById(R.id.msm);
            if (textView5 != null) {
                textView5.setTextSize(1, 12.0f);
            }
            TextView textView6 = (TextView) viewN.findViewById(R.id.msm);
            if (textView6 != null) {
                textView6.setMaxWidth(iRound2);
            }
            View viewFindViewById3 = viewN.findViewById(R.id.h6p);
            if (viewFindViewById3 != null) {
                ViewGroup.LayoutParams layoutParams3 = viewFindViewById3.getLayoutParams();
                layoutParams3.width = iRound;
                layoutParams3.height = iRound;
                viewFindViewById3.setLayoutParams(layoutParams3);
            }
            TextView textView7 = (TextView) viewN.findViewById(R.id.i1g);
            if (textView7 != null) {
                textView7.setTextSize(1, 12.0f);
            }
            TextView textView8 = (TextView) viewN.findViewById(R.id.i1g);
            if (textView8 != null) {
                textView8.setMaxWidth(iRound2);
            }
            View viewFindViewById4 = viewN.findViewById(R.id.h6i);
            if (viewFindViewById4 != null) {
                ViewGroup.LayoutParams layoutParams4 = viewFindViewById4.getLayoutParams();
                layoutParams4.width = iRound;
                layoutParams4.height = iRound;
                viewFindViewById4.setLayoutParams(layoutParams4);
            }
            TextView textView9 = (TextView) viewN.findViewById(R.id.ng3);
            if (textView9 != null) {
                textView9.setTextSize(1, 12.0f);
            }
            TextView textView10 = (TextView) viewN.findViewById(R.id.ng3);
            if (textView10 != null) {
                textView10.setMaxWidth(iRound2);
            }
            View viewFindViewById5 = viewN.findViewById(R.id.h6s);
            if (viewFindViewById5 != null) {
                ViewGroup.LayoutParams layoutParams5 = viewFindViewById5.getLayoutParams();
                layoutParams5.width = iRound;
                layoutParams5.height = iRound;
                viewFindViewById5.setLayoutParams(layoutParams5);
            }
            TextView textView11 = (TextView) viewN.findViewById(R.id.c6s);
            if (textView11 != null) {
                textView11.setTextSize(1, 12.0f);
            }
            TextView textView12 = (TextView) viewN.findViewById(R.id.c6s);
            if (textView12 != null) {
                textView12.setMaxWidth(iRound2);
            }
            View viewFindViewById6 = viewN.findViewById(R.id.h6b);
            if (viewFindViewById6 != null) {
                ViewGroup.LayoutParams layoutParams6 = viewFindViewById6.getLayoutParams();
                layoutParams6.width = iRound;
                layoutParams6.height = iRound;
                viewFindViewById6.setLayoutParams(layoutParams6);
            }
            TextView textView13 = (TextView) viewN.findViewById(R.id.dty);
            if (textView13 != null) {
                textView13.setTextSize(1, 12.0f);
            }
            TextView textView14 = (TextView) viewN.findViewById(R.id.dty);
            if (textView14 != null) {
                textView14.setMaxWidth(iRound2);
            }
            View viewFindViewById7 = viewN.findViewById(R.id.h6f);
            if (viewFindViewById7 != null) {
                ViewGroup.LayoutParams layoutParams7 = viewFindViewById7.getLayoutParams();
                layoutParams7.width = iRound;
                layoutParams7.height = iRound;
                viewFindViewById7.setLayoutParams(layoutParams7);
            }
            TextView textView15 = (TextView) viewN.findViewById(R.id.rts);
            if (textView15 != null) {
                textView15.setTextSize(1, 12.0f);
            }
            TextView textView16 = (TextView) viewN.findViewById(R.id.rts);
            if (textView16 != null) {
                textView16.setMaxWidth(iRound2);
            }
            TextView textView17 = (TextView) viewN.findViewById(R.id.s77);
            if (textView17 != null) {
                textView17.setTextSize(1, 12.0f);
            }
            TextView textView18 = (TextView) viewN.findViewById(R.id.s77);
            if (textView18 != null) {
                textView18.setMaxWidth(iRound2);
            }
        }
        TextView textView19 = (TextView) holder.n(R.id.i44);
        if (textView19 != null) {
            textView19.setTextSize(1, 10.0f);
        }
        View viewN2 = holder.n(R.id.ng5);
        if (viewN2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        r(holder);
        View viewN3 = holder.n(R.id.sxs);
        if (viewN3 != null) {
            TextView textView20 = (TextView) viewN3.findViewById(R.id.sxr);
            if (textView20 != null) {
                textView20.setTextSize(1, 12.0f);
            }
            ViewGroup.LayoutParams layoutParams8 = viewN3.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams8 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams8 : null;
            int iH = com.tencent.mm.ui.nk.h(context);
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = is4.a.f(context, R.dimen.dj) + iH;
            }
            viewN3.setLayoutParams(marginLayoutParams);
        }
    }

    public void i0(c75.s0 holder, int i16, int i17, int i18) {
        t42.j7 j7Var;
        View view;
        Iterator it;
        kotlin.jvm.internal.o.g(holder, "holder");
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) holder.f20435i;
        StringBuilder sb6 = new StringBuilder("[onDeepEnjoyMedia] ");
        b32.s1 contact = baseFinderFeed.getContact();
        sb6.append(contact != null ? contact.G0() : null);
        sb6.append(" position=");
        sb6.append(i16);
        sb6.append(" type=");
        sb6.append(i17);
        sb6.append(" source=");
        sb6.append(i18);
        sb6.append(" feedId=");
        sb6.append(ah0.v.t(baseFinderFeed.getItemId()));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", sb6.toString(), null);
        if (i18 == 0) {
            C(holder, baseFinderFeed);
            dl2.t.f214869b.put(Long.valueOf(baseFinderFeed.getItemId()), Boolean.TRUE);
        }
        if (this.f98484f.b0()) {
            return;
        }
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        boolean z16 = context instanceof AppCompatActivity;
        if (!z16) {
            throw new IllegalStateException("Check failed.".toString());
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        t42.j7 j7Var2 = (t42.j7) zVar.a(appCompatActivity).a(t42.j7.class);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        j7Var2.getClass();
        Iterator it5 = ((Map) ((oh5.n) j7Var2.f360773g).getValue()).entrySet().iterator();
        while (it5.hasNext()) {
            ViewGroup viewGroupA = ((b52.j) ((Map.Entry) it5.next()).getValue()).a(itemView);
            if (viewGroupA != null) {
                int childCount = viewGroupA.getChildCount();
                int i19 = 0;
                while (i19 < childCount) {
                    Object tag = viewGroupA.getChildAt(i19).getTag(j7Var2.f360774h);
                    b52.h hVar = tag instanceof b52.h ? (b52.h) tag : null;
                    if (hVar != null) {
                        c75.s0 s0Var = hVar.f12659h;
                        j7Var = j7Var2;
                        View view2 = hVar.f12655d;
                        view = itemView;
                        y42.l0 l0Var = hVar.f12658g;
                        if (s0Var != null && view2 != null && l0Var != null) {
                            it = it5;
                            hVar.A(s0Var, view2, l0Var, hVar.f12656e);
                        }
                        i19++;
                        j7Var2 = j7Var;
                        itemView = view;
                        it5 = it;
                    } else {
                        j7Var = j7Var2;
                        view = itemView;
                    }
                    it = it5;
                    i19++;
                    j7Var2 = j7Var;
                    itemView = view;
                    it5 = it;
                }
            }
        }
        if (baseFinderFeed.getIsDeepEnjoy()) {
            return;
        }
        baseFinderFeed.T0(true);
        F(this, holder, baseFinderFeed, false, 4, null);
        G(holder, baseFinderFeed);
        e1(baseFinderFeed, holder);
        P0(holder);
        d05.z zVar2 = d05.z.f207384a;
        if (!z16) {
            throw new IllegalStateException("Check failed.".toString());
        }
        t42.j7 j7Var3 = (t42.j7) zVar2.a(appCompatActivity).a(t42.j7.class);
        View itemView2 = holder.itemView;
        kotlin.jvm.internal.o.f(itemView2, "itemView");
        j7Var3.getClass();
        Iterator it6 = ((Map) ((oh5.n) j7Var3.f360773g).getValue()).entrySet().iterator();
        while (it6.hasNext()) {
            ViewGroup viewGroupA2 = ((b52.j) ((Map.Entry) it6.next()).getValue()).a(itemView2);
            if (viewGroupA2 != null) {
                int childCount2 = viewGroupA2.getChildCount();
                for (int i26 = 0; i26 < childCount2; i26++) {
                    Object tag2 = viewGroupA2.getChildAt(i26).getTag(j7Var3.f360774h);
                    b52.h hVar2 = tag2 instanceof b52.h ? (b52.h) tag2 : null;
                    if (hVar2 != null) {
                        c75.s0 s0Var2 = hVar2.f12659h;
                        View view3 = hVar2.f12655d;
                        y42.l0 l0Var2 = hVar2.f12658g;
                        if (s0Var2 != null && view3 != null && l0Var2 != null) {
                            String source = hVar2.f12656e;
                            kotlin.jvm.internal.o.g(source, "source");
                        }
                    }
                }
            }
        }
        d05.z zVar3 = d05.z.f207384a;
        if (!z16) {
            throw new IllegalStateException("Check failed.".toString());
        }
        v40 v40Var = (v40) zVar3.a(appCompatActivity).a(v40.class);
        v40Var.getClass();
        BaseFinderFeed baseFinderFeed2 = (BaseFinderFeed) holder.f20435i;
        View viewN = holder.n(R.id.msw);
        if (viewN != null) {
            v40Var.B3(viewN, baseFinderFeed2.getItemId(), 1);
        }
    }

    public final void i1(BaseFinderFeed baseFinderFeed, c75.s0 s0Var) throws Resources.NotFoundException {
        View viewN = s0Var.n(R.id.ee5);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            kj2 publisher_info = baseFinderFeed.getFeedObject().getFeedObject().getPublisher_info();
            if (publisher_info != null) {
                RoundLinearLayout roundLinearLayout = (RoundLinearLayout) viewN.findViewById(R.id.l01);
                if (roundLinearLayout != null) {
                    roundLinearLayout.setRadius(0.1f);
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPostRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView textView = (TextView) viewN.findViewById(R.id.kzz);
                if (textView != null) {
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    Context context = viewN.getContext();
                    String string = viewN.getContext().getResources().getString(R.string.f_b, publisher_info.getString(0));
                    ((w90.e) xVar).getClass();
                    textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
                    textView.setTextSize(0, s0Var.f20431e.getResources().getDimension(R.dimen.b3));
                }
                ImageView imageView = (ImageView) viewN.findViewById(R.id.l00);
                if (imageView != null) {
                    oe2.p1 p1Var = oe2.p1.f319052a;
                    p1Var.i().c(new oe2.w(publisher_info.getString(1), null, 2, null), imageView, p1Var.h(oe2.o1.f319032n));
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.b7, c75.r
    public void j(RecyclerView recyclerView) {
        Object tag;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", j42.w.l(j42.d.f276614e, -1, null), null);
        int childCount = recyclerView.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            androidx.recyclerview.widget.h3 h3VarL0 = recyclerView.l0(recyclerView.getChildAt(i16));
            if (h3VarL0 != null) {
                c75.s0 s0Var = h3VarL0 instanceof c75.s0 ? (c75.s0) h3VarL0 : null;
                if (s0Var != null && (tag = s0Var.itemView.getTag(R.id.edv)) != null) {
                    if (!(tag instanceof Boolean)) {
                        tag = null;
                    }
                    if (tag != null && ((Boolean) tag).booleanValue()) {
                        s0(s0Var, s0Var.getAdapterPosition(), s0Var.getItemViewType(), false);
                    }
                }
            }
        }
        this.C = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:389:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:482:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j0(c75.s0 r34) {
        /*
            Method dump skipped, instructions count: 1948
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.j0(c75.s0):void");
    }

    public final void j1(c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        if (baseFinderFeed.getFeedObject().isPrivate() && j42.w.i(baseFinderFeed)) {
            View viewN = s0Var.n(R.id.e03);
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPrivateIcon", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPrivateIcon", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN2 = s0Var.n(R.id.e02);
            if (viewN2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPrivateIcon", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPrivateIcon", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewN3 = s0Var.n(R.id.e03);
        if (viewN3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPrivateIcon", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPrivateIcon", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN4 = s0Var.n(R.id.e02);
        if (viewN4 == null) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPrivateIcon", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshPrivateIcon", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void k0(androidx.lifecycle.y owner) {
        kotlin.jvm.internal.o.g(owner, "owner");
    }

    public final void k1(BaseFinderFeed baseFinderFeed, c75.s0 s0Var) throws Exception {
        MMNeat7extView mMNeat7extView = (MMNeat7extView) s0Var.n(R.id.ran);
        if (mMNeat7extView != null) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            int i16 = jzVar != null ? jzVar.f126830m : 0;
            zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
            boolean z16 = ((object_extend != null ? object_extend.getLong(30) : 0L) & 512) == 512;
            if (i16 != 1 && i16 != 120 && !z16) {
                mMNeat7extView.setVisibility(8);
                return;
            }
            a20 a20Var = a20.f118939a;
            oh5.g gVar = a20.B9;
            ((o32.g) ((oh5.n) gVar).getValue()).j();
            if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() != 1 && !j42.s.e(context) && !z16) {
                mMNeat7extView.setVisibility(8);
            } else {
                mMNeat7extView.b(com.tencent.mm.plugin.finder.assist.w2.k(context, baseFinderFeed.getFeedObject().getCreateTime() * 1000));
                mMNeat7extView.setVisibility(0);
            }
        }
    }

    @Override // c75.r
    public void l(c75.s0 holder) throws Resources.NotFoundException {
        com.tencent.mm.plugin.finder.viewmodel.component.m8 m8Var;
        FinderVideoLayout finderVideoLayout;
        sf2.d contextInStream;
        kotlin.jvm.internal.o.g(holder, "holder");
        u42.b bVar = this.f97427e;
        bVar.getClass();
        bVar.b(holder);
        j42.d dVar = j42.d.f276616g;
        Object obj = holder.f20435i;
        sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
        int i16 = (r1Var == null || (contextInStream = r1Var.getContextInStream()) == null) ? -1 : contextInStream.f355298a;
        Object obj2 = holder.f20435i;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", j42.w.l(dVar, i16, obj2 instanceof sf2.r1 ? (sf2.r1) obj2 : null), null);
        d05.u uVar = d05.u.f207372a;
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.plugin.finder.viewmodel.component.vd vdVar = (com.tencent.mm.plugin.finder.viewmodel.component.vd) uVar.b(context).e(com.tencent.mm.plugin.finder.viewmodel.component.vd.class);
        if (vdVar != null) {
            h22.g gVar = vdVar.f128102h;
            if (gVar != null) {
                gVar.k();
            }
            vdVar.f128102h = null;
        }
        if (((FinderMediaLayout) holder.n(R.id.fs6)) != null && (finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k)) != null) {
            finderVideoLayout.R();
        }
        Object obj3 = holder.f20435i;
        sf2.r1 r1Var2 = obj3 instanceof sf2.r1 ? (sf2.r1) obj3 : null;
        if (r1Var2 != null) {
            r1Var2.J0();
        }
        hj2.c cVar = hj2.c.f262138a;
        int iHashCode = holder.hashCode();
        hj2.c.f262139b.remove(Integer.valueOf(iHashCode));
        hj2.c.f262140c.remove(Integer.valueOf(iHashCode));
        if (!((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode() && !c0()) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            t42.j7 j7Var = (t42.j7) zVar.a((AppCompatActivity) context).a(t42.j7.class);
            j7Var.getClass();
            j7Var.T3(holder);
        }
        com.tencent.mm.plugin.finder.viewmodel.component.p8 p8Var = (com.tencent.mm.plugin.finder.viewmodel.component.p8) uVar.b(context).e(com.tencent.mm.plugin.finder.viewmodel.component.p8.class);
        if (p8Var != null && (m8Var = (com.tencent.mm.plugin.finder.viewmodel.component.m8) p8Var.f127359d.remove(Integer.valueOf(holder.hashCode()))) != null) {
            ((y42.i0) uVar.e(pp2.f5.class).a(y42.i0.class)).F3(m8Var.f127091d.getItemId()).removeObserver(m8Var);
        }
        f80 f80Var = (f80) uVar.b(context).e(f80.class);
        if (f80Var != null) {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) holder.f20435i;
            kotlin.jvm.internal.o.d(baseFinderFeed);
            f80Var.E3(holder, f80Var.J3(baseFinderFeed), false);
        }
        com.tencent.mm.plugin.finder.viewmodel.component.b1 b1Var = (com.tencent.mm.plugin.finder.viewmodel.component.b1) uVar.b(context).e(com.tencent.mm.plugin.finder.viewmodel.component.b1.class);
        if (b1Var != null) {
            com.tencent.mm.plugin.finder.viewmodel.component.t0 t0Var = (com.tencent.mm.plugin.finder.viewmodel.component.t0) b1Var.f125803f.remove(Integer.valueOf(holder.hashCode()));
            if (t0Var != null) {
                ((y42.i0) uVar.e(pp2.f5.class).a(y42.i0.class)).D3(t0Var.f127818d.getItemId()).removeObserver(t0Var);
            }
            b1Var.f125804g = null;
        }
        FinderCountDownTextView finderCountDownTextView = (FinderCountDownTextView) holder.n(R.id.tim);
        if (finderCountDownTextView != null) {
            finderCountDownTextView.a();
        }
        FinderCountDownTextView finderCountDownTextView2 = (FinderCountDownTextView) holder.n(R.id.tq2);
        if (finderCountDownTextView2 != null) {
            finderCountDownTextView2.a();
        }
        com.tencent.mm.plugin.finder.highlight.c.a(holder);
        this.E = false;
        Runnable runnable = this.K;
        if (runnable != null) {
            Pattern pattern = ah0.v.f3296a;
            com.tencent.mm.sdk.platformtools.x3.l(runnable);
        }
    }

    public boolean l0(c75.s0 holder, View view, FinderObject finderObj, MotionEvent motionEvent, Intent intent) throws JSONException {
        int i16;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        o0(holder, x7.f99224d);
        this.f97427e.e(holder, view, intent);
        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
        if (finderFullSeekBarLayout != null) {
            finderFullSeekBarLayout.B();
        }
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
        if (finderVideoLayout != null) {
            finderVideoLayout.setRequestNotPlay(false);
        }
        t(holder);
        FinderFullSeekBarLayout finderFullSeekBarLayout2 = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
        if (finderFullSeekBarLayout2 != null) {
            FinderFullSeekBarLayout.M(finderFullSeekBarLayout2, null, false, 3, null);
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            Number numberValueOf = motionEvent != null ? Float.valueOf(motionEvent.getX()) : 0;
            Number numberValueOf2 = motionEvent != null ? Float.valueOf(motionEvent.getY()) : 0;
            float f16 = 100;
            int iFloatValue = (int) ((numberValueOf.floatValue() / context.getResources().getDisplayMetrics().widthPixels) * f16);
            int iFloatValue2 = (int) ((numberValueOf2.floatValue() / context.getResources().getDisplayMetrics().heightPixels) * f16);
            if (finderFullSeekBarLayout2.isSeekMode) {
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                FinderDescPanelUIC finderDescPanelUIC = (FinderDescPanelUIC) zVar.a((AppCompatActivity) context).e(FinderDescPanelUIC.class);
                if (finderDescPanelUIC != null) {
                    finderDescPanelUIC.J3();
                }
                holder.n(R.id.jdk).setContentDescription(context.getResources().getString(R.string.mgh));
                i16 = 1;
            } else {
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                FinderDescPanelUIC finderDescPanelUIC2 = (FinderDescPanelUIC) zVar2.a((AppCompatActivity) context).e(FinderDescPanelUIC.class);
                if (finderDescPanelUIC2 != null) {
                    finderDescPanelUIC2.M3(holder);
                }
                holder.n(R.id.jdk).setContentDescription(context.getResources().getString(R.string.mgg));
                i16 = 2;
            }
            fk2.p5 p5Var = fk2.p5.f230556a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedid", ah0.v.t(finderObj.getId()));
            StringBuilder sb6 = new StringBuilder();
            sb6.append(iFloatValue);
            sb6.append('_');
            sb6.append(iFloatValue2);
            jSONObject.put("push_area", sb6.toString());
            jSONObject.put("action_type", i16);
            fk2.p5.e(p5Var, al2VarJ3, "video_card", 1, jSONObject, false, 16, null);
        }
        return false;
    }

    public final void l1(c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        View view;
        int i16;
        int i17;
        int i18;
        ua0 ua0Var;
        FinderItem feedObject;
        TextView textView;
        FinderItem feedObject2;
        View viewN = s0Var.n(R.id.ljb);
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        View viewN2 = s0Var.n(R.id.s1w);
        ua0 ua0VarC = com.tencent.mm.plugin.finder.feed.model.j1.f102216a.c(baseFinderFeed.getItemId(), true);
        if (!this.f98484f.b0()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRead", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRead", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRead", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRead", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        a20 a20Var = a20.f118939a;
        oh5.g gVar = a20.H7;
        boolean zBooleanValue = ((Boolean) ((o32.g) ((oh5.n) gVar).getValue()).p()).booleanValue();
        ((o32.g) ((oh5.n) gVar).getValue()).j();
        View view2 = zBooleanValue ? viewN2 : viewN;
        if (zBooleanValue) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            view = view2;
            ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRead", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRead", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            i16 = 0;
            ie0.a.d(viewN2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRead", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRead", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            WeImageView weImageView = (WeImageView) s0Var.n(R.id.s1t);
            TextView textView2 = (TextView) s0Var.n(R.id.s1v);
            if (baseFinderFeed.getFeedObject().isOnlySelfSee()) {
                weImageView.setVisibility(0);
                weImageView.s(R.raw.icons_outlined_lock, R.color.u6);
                textView2.setText(context.getResources().getString(R.string.mrt));
                i18 = 1;
                ua0Var = ua0VarC;
                i17 = 3;
            } else {
                if (ua0VarC != null && ua0VarC.getInteger(3) == 1) {
                    weImageView.setVisibility(0);
                    weImageView.s(R.raw.icons_outlined_exclamation_mark_circle, R.color.Red_100);
                    textView2.setText(context.getResources().getString(R.string.mrs));
                } else {
                    if (!(((Number) a20Var.K().p()).intValue() == 1) || (feedObject2 = cl2.k.f24702a.h(baseFinderFeed.getItemId())) == null) {
                        feedObject2 = baseFinderFeed.getFeedObject();
                    }
                    String strI = com.tencent.mm.plugin.finder.assist.w2.i(feedObject2.getReadCount());
                    weImageView.setVisibility(8);
                    textView2.setText(context.getResources().getString(R.string.mrr, strI));
                }
                i18 = 1;
                i17 = 3;
                ua0Var = ua0VarC;
            }
        } else {
            view = view2;
            i16 = 0;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRead", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            i17 = 3;
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRead", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            i18 = 1;
            ie0.a.d(viewN, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRead", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRead", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            WeImageView weImageView2 = (WeImageView) s0Var.n(R.id.h6m);
            TextView textView3 = (TextView) s0Var.n(R.id.lja);
            ua0Var = ua0VarC;
            if (ua0Var != null && ua0Var.getInteger(3) == 1) {
                weImageView2.setClearColorFilter(true);
                weImageView2.setImageResource(R.raw.icons_outlined_eyes_abnormal);
            } else {
                weImageView2.s(R.raw.icons_outlined_eyes_on, R.color.u6);
            }
            if (!(((Number) a20Var.K().p()).intValue() == 1) || (feedObject = cl2.k.f24702a.h(baseFinderFeed.getItemId())) == null) {
                feedObject = baseFinderFeed.getFeedObject();
            }
            String strI2 = com.tencent.mm.plugin.finder.assist.w2.i(feedObject.getReadCount());
            if (textView3 != null) {
                com.tencent.mm.ui.oj.o0(textView3.getPaint(), 0.8f);
                textView3.setText(strI2);
            }
        }
        if (((Boolean) ((o32.g) ((oh5.n) a20.f118952ac).getValue()).p()).booleanValue() && (textView = (TextView) s0Var.n(R.id.rrf)) != null) {
            textView.setText(context.getResources().getString(R.string.ded));
        }
        oh5.l[] lVarArr = new oh5.l[7];
        lVarArr[i16] = new oh5.l("view_id", "profile_feed_vv");
        lVarArr[i18] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
        lVarArr[2] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(i18) : null);
        lVarArr[i17] = new oh5.l("behaviour_session_id", al2VarJ3 != null ? al2VarJ3.getString(i16) : null);
        lVarArr[4] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        lVarArr[5] = new oh5.l("feedid", ah0.v.t(baseFinderFeed.getItemId()));
        lVarArr[6] = new oh5.l("eye_state", Integer.valueOf((ua0Var == null || ua0Var.getInteger(i17) != i18) ? i16 : i18));
        Map mapJ = ph5.c1.j(lVarArr);
        View view3 = view;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_exp", view3, mapJ, 25496);
        view3.setOnClickListener(new dc(view3, mapJ, baseFinderFeed, s0Var));
    }

    public void m0(c75.s0 holder, View view, MotionEvent e16, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(e16, "e");
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) holder.f20435i;
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
        boolean z16 = false;
        if (finderVideoLayout != null && finderVideoLayout.G()) {
            z16 = true;
        }
        if (!z16 && baseFinderFeed.getFeedObject().isPostFinish()) {
            com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98484f;
            if (j8Var.b0() || j8Var.w5() || baseFinderFeed.getIsPreview() || !j42.i0.b(baseFinderFeed.getFeedObject().getFeedObject())) {
                return;
            }
            if (((Number) a20.f118939a.H().p()).intValue() == 1) {
                K(holder, e16, 3);
                o0(holder, x7.f99226f);
                return;
            }
            jm2.g1 g1Var = jm2.m1.f281150g;
            oh5.l lVarK = jm2.m1.f281151h.k(baseFinderFeed.getFeedObject().getFeedObject());
            boolean zBooleanValue = ((Boolean) lVarK.f319907d).booleanValue();
            boolean zBooleanValue2 = ((Boolean) lVarK.f319908e).booleanValue();
            if (zBooleanValue && zBooleanValue2) {
                return;
            }
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("feed_like_double_tap", view, null, 24617);
            if (zBooleanValue) {
                f0(holder, -1, false, e16, i16);
                o0(holder, x7.f99226f);
            } else {
                f0(holder, 2, false, e16, i16);
                o0(holder, x7.f99226f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0288 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0901  */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r0v64, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v67, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r38v0, types: [com.tencent.mm.plugin.finder.convert.od] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1(com.tencent.mm.plugin.finder.model.BaseFinderFeed r39, c75.s0 r40, boolean r41, int r42) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2783
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.m1(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, boolean, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n0(c75.s0 r9, android.view.View r10, com.tencent.mm.plugin.finder.model.BaseFinderFeed r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.n0(c75.s0, android.view.View, com.tencent.mm.plugin.finder.model.BaseFinderFeed, android.view.MotionEvent):void");
    }

    public final void n1(BaseFinderFeed baseFinderFeed, c75.s0 s0Var, boolean z16, String tips) throws Resources.NotFoundException {
        View viewN = s0Var.n(R.id.gac);
        if (z16 && viewN.getVisibility() == 0) {
            b32.g gVar = b32.h.f11556a;
            String str = baseFinderFeed.getFeedObject().field_username;
            wq4.mj bizInfo = baseFinderFeed.getFeedObject().getBizInfo();
            if (!b32.g.h(gVar, str, bizInfo != null ? bizInfo.getString(0) : null, false, false, 12, null)) {
                View viewO = O(s0Var);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewO, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRecommendFollowTips", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;ZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewO.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewO, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRecommendFollowTips", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;ZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                Context context = s0Var.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                com.tencent.mm.plugin.finder.view.kk kkVar = new com.tencent.mm.plugin.finder.view.kk(context, null);
                kkVar.f124513l = 5000L;
                kotlin.jvm.internal.o.g(tips, "tips");
                TextView textView = kkVar.f124507f;
                textView.setText(tips);
                kkVar.f124506e = true;
                int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.c9);
                View view = kkVar.f124509h;
                view.setPadding(dimensionPixelOffset, view.getPaddingTop(), dimensionPixelOffset, view.getPaddingBottom());
                kkVar.f124511j = context.getResources().getDimensionPixelOffset(R.dimen.cn);
                textView.setTextSize(0, context.getResources().getDimension(R.dimen.gz));
                kkVar.b(viewN);
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                if (jzVar != null) {
                    al2 al2VarJ3 = jzVar.J3();
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(kkVar.getContentView(), "follow_prompt_bubble");
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(kkVar.getContentView(), 40, 25496);
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(kkVar.getContentView(), ph5.c1.j(new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5))), new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId()))));
                }
                kkVar.a();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0268  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v29 */
    @Override // com.tencent.mm.plugin.finder.convert.b7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(c75.s0 r39, com.tencent.mm.plugin.finder.model.BaseFinderFeed r40, int r41, int r42, boolean r43, java.util.List r44) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 4042
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.o(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, int, int, boolean, java.util.List):void");
    }

    public void o0(c75.s0 holder, x7 event) {
        View view;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(event, "event");
        x7 x7Var = x7.f99224d;
        Context context = holder.f20431e;
        if (event == x7Var || event == x7.f99225e) {
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((h00) zVar.a((AppCompatActivity) context).a(h00.class)).C3();
        }
        if (event == x7.f99227g) {
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            sk2.h0 h0Var = (sk2.h0) zVar2.a((AppCompatActivity) context).a(sk2.h0.class);
            boolean z16 = false;
            if (h0Var != null && (view = h0Var.f356979e) != null && view.getVisibility() == 0) {
                z16 = true;
            }
            if (z16) {
                RecyclerView recyclerViewL = holder.l();
                RecyclerView.LayoutManager layoutManager = recyclerViewL != null ? recyclerViewL.getLayoutManager() : null;
                FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
                if (finderLinearLayoutManager != null) {
                    finderLinearLayoutManager.C = true;
                }
                RecyclerView recyclerViewL2 = holder.l();
                if (recyclerViewL2 != null) {
                    recyclerViewL2.f(new pa(holder));
                }
            }
        }
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar3 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        sk2.h0 h0Var2 = (sk2.h0) zVar3.a((AppCompatActivity) context).a(sk2.h0.class);
        if (h0Var2 != null) {
            h0Var2.P3();
        }
    }

    public void o1(BaseFinderFeed item, c75.s0 holder) throws Resources.NotFoundException {
        String recommendReason;
        Context context;
        int i16;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context2 = holder.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        boolean zJ = item.j(context2);
        if (zJ) {
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            recommendReason = item.B(context2);
        } else {
            recommendReason = item.getFeedObject().getFeedObject().getRecommendReason();
        }
        View viewN = holder.n(R.id.lo6);
        int recommendReasonType = item.getFeedObject().getFeedObject().getRecommendReasonType();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[refreshRecommendLayout] feedId:" + ah0.v.t(item.getItemId()) + " recommendReason:" + recommendReason + " recommendType:" + recommendReasonType + " isCoexist:" + a0(recommendReasonType) + " canShowFromSns:" + zJ, null);
        if (this.H) {
            jm2.g1 g1Var = jm2.m1.f281150g;
            if (!com.tencent.mm.sdk.platformtools.x8.L0(jm2.m1.f281151h.h(item.getFeedObject().getFeedObject())) || a0(recommendReasonType)) {
                if (viewN != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                t(holder);
                return;
            }
        }
        if (zJ && viewN != null) {
            viewN.postDelayed(new nc(viewN), 300L);
        }
        if ((recommendReason == null || recommendReason.length() == 0) || item.getFeedObject().isMemberFeed()) {
            if (viewN != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            t(holder);
            return;
        }
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119232t8).getValue()).p()).booleanValue()) {
            if (viewN != null) {
                viewN.setBackground(context2.getResources().getDrawable(R.drawable.uk));
            }
        } else if (viewN != null) {
            viewN.setBackground(null);
        }
        if (viewN == null) {
            context = context2;
            i16 = 0;
        } else {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            context = context2;
            i16 = 0;
            ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshRecommendLayout", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        t(holder);
        TextView textView = (TextView) holder.n(R.id.lo8);
        if (textView != null) {
            s65.a1.h(textView, new wc(item, holder, recommendReason));
        }
        if (R > 0.0f && S > 0) {
            TextView textView2 = (TextView) holder.n(R.id.lo8);
            if (textView2 != null) {
                textView2.setMaxWidth(S);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "set recommend reason tv max width " + S, null);
        }
        TextView textView3 = (TextView) holder.n(R.id.lo8);
        if (textView3 == null) {
            return;
        }
        Resources resources = context.getResources();
        int i17 = R.color.u6;
        textView3.setTextColor(resources.getColor(R.color.u6));
        com.tencent.mm.ui.oj.o0(textView3.getPaint(), 0.8f);
        textView3.setTextSize(1, 14.0f);
        Context context3 = context;
        SpannableString spannableStringYa = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).ya(context3, recommendReason, (int) textView3.getTextSize(), 1);
        int color = context3.getResources().getColor(R.color.u1);
        Resources resources2 = context3.getResources();
        if (!((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            i17 = R.color.uf;
        }
        int color2 = resources2.getColor(i17);
        com.tencent.mm.pluginsdk.ui.span.x0[] x0VarArr = (com.tencent.mm.pluginsdk.ui.span.x0[]) spannableStringYa.getSpans(i16, spannableStringYa.length(), com.tencent.mm.pluginsdk.ui.span.x0.class);
        if (x0VarArr != null) {
            int length = x0VarArr.length;
            for (int i18 = i16; i18 < length; i18++) {
                x0VarArr[i18].setColor(color2, color);
            }
        }
        bv4.m mVarC = bv4.n0.c(pp2.w5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        textView3.setText(pp2.w5.u5((pp2.w5) mVarC, spannableStringYa, (int) textView3.getTextSize(), false, null, 0, null, 60, null));
        textView3.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
    }

    public void p0(BaseFinderFeed item, c75.s0 holder) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[onPostFinished] feed=".concat(ah0.v.t(item.getItemId())), null);
        t(holder);
        a1(holder, item);
        r1(holder, item);
        View viewN = holder.n(R.id.fw0);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "onPostFinished", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "onPostFinished", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN2 = holder.n(R.id.gbz);
        if (viewN2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "onPostFinished", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "onPostFinished", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
        if (finderFullSeekBarLayout != null) {
            boolean zB0 = this.f98484f.b0();
            int i16 = FinderFullSeekBarLayout.E1;
            finderFullSeekBarLayout.I(zB0, item, false);
        }
        C1(holder, item, true, "postFinished");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
        if ((((bVarT != null ? bVarT.field_extFlag : 0) & 32) != 0) || j42.r.f(item.getContact())) {
            return;
        }
        a20 a20Var = a20.f118939a;
        if (rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_SHOW_SELF_FEED_LIKE_TIPS_TIMES_INT, 0) < 3) {
            View viewO = O(holder);
            TextView textView = (TextView) viewO.findViewById(R.id.g21);
            if (textView != null) {
                textView.setText(R.string.cwt);
            }
            viewO.animate().setDuration(300L).alpha(1.0f).start();
            viewO.postDelayed(new bd(viewO), 5000L);
        }
    }

    public final void p1(c75.s0 s0Var) {
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.ze zeVar = (com.tencent.mm.plugin.finder.viewmodel.component.ze) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.ze.class);
        if (zeVar != null) {
            zeVar.Q3(s0Var);
        }
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.edx);
        if (viewGroup == null) {
            return;
        }
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a((MMActivity) context2).a(com.tencent.mm.plugin.finder.viewmodel.component.ue.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.finder.viewmodel.component.ue ueVar = (com.tencent.mm.plugin.finder.viewmodel.component.ue) c1VarA;
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98484f;
        Intent intent = j8Var.getF115726d().getIntent();
        if (intent != null ? intent.getBooleanExtra("key_enable_ringtone_bubble", false) : false) {
            viewGroup.setVisibility(8);
            Intent intent2 = j8Var.getF115726d().getIntent();
            String stringExtra = intent2 != null ? intent2.getStringExtra("KEY_RINGTONE_REPORT_JSON") : null;
            if (stringExtra == null) {
                stringExtra = "";
            }
            ueVar.f127386f = stringExtra;
            ueVar.Q3(s0Var);
        }
    }

    public void q0(long j16, c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewFindViewById = holder.itemView.findViewById(R.id.hih);
        if (!(viewFindViewById instanceof View)) {
            viewFindViewById = null;
        }
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        View view = viewFindViewById;
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "onScrollIdle", "(JLcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "onScrollIdle", "(JLcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q1(com.tencent.mm.plugin.finder.model.BaseFinderFeed r21, c75.s0 r22) {
        /*
            Method dump skipped, instructions count: 685
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.q1(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0):void");
    }

    public final void r(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Iterator it = ph5.c0.i(Integer.valueOf(R.id.h6t), Integer.valueOf(R.id.h6q), Integer.valueOf(R.id.h6k), Integer.valueOf(R.id.h6c)).iterator();
        while (it.hasNext()) {
            FrameLayout frameLayout = (FrameLayout) holder.n(((Number) it.next()).intValue());
            if (frameLayout != null) {
                int iRound = Math.round(js4.e.f() * 10);
                frameLayout.setPadding(iRound, 0, iRound, 0);
            }
        }
        FrameLayout frameLayout2 = (FrameLayout) holder.n(R.id.h6c);
        int iRound2 = Math.round(js4.e.f() * 16) - (frameLayout2 != null ? frameLayout2.getPaddingEnd() : 0);
        View viewN = holder.n(R.id.m44);
        if (viewN != null) {
            ViewGroup.LayoutParams layoutParams = viewN.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginEnd(iRound2);
            viewN.setLayoutParams(marginLayoutParams);
        }
    }

    public void r0(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) holder.f20435i;
        StringBuilder sb6 = new StringBuilder("[onTenSecEnjoy] ");
        b32.s1 contact = baseFinderFeed.getContact();
        sb6.append(contact != null ? contact.G0() : null);
        sb6.append(" position=");
        sb6.append(holder.getAdapterPosition());
        sb6.append(" feedId=");
        sb6.append(ah0.v.t(baseFinderFeed.getItemId()));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", sb6.toString(), null);
        if (baseFinderFeed.getHasShowFollowAnim()) {
            return;
        }
        baseFinderFeed.d1(true);
        F(this, holder, baseFinderFeed, false, 4, null);
        e1(baseFinderFeed, holder);
    }

    public final void r1(c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        if (!this.f98484f.b0() || (!baseFinderFeed.getFeedObject().isPostFinish() && !baseFinderFeed.w0())) {
            View viewN = s0Var.n(R.id.e0d);
            if (viewN == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshSelfScene", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshSelfScene", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        FlowTextMixView flowTextMixView = (FlowTextMixView) s0Var.n(R.id.e0d);
        if (flowTextMixView != null) {
            flowTextMixView.setMaxWidth(fi5.d.b(s0Var.f20431e.getResources().getDisplayMetrics().widthPixels / 1.6f));
        }
        View viewN2 = s0Var.n(R.id.e0d);
        if (viewN2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshSelfScene", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshSelfScene", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN3 = s0Var.n(R.id.ggt);
        if (viewN3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshSelfScene", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshSelfScene", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN4 = s0Var.n(R.id.dz5);
        if (viewN4 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshSelfScene", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshSelfScene", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (baseFinderFeed.getFeedObject().getPrivate_flag() == 1) {
            View viewN5 = s0Var.n(R.id.kij);
            if (viewN5 == null) {
                return;
            }
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshSelfScene", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshSelfScene", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewN6 = s0Var.n(R.id.kij);
        if (viewN6 == null) {
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal6 = je0.c.f279565a;
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(viewN6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshSelfScene", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshSelfScene", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void s(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        ImageView imageView = (ImageView) holder.n(R.id.r2o);
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        t42.j3.f361011x.d(holder, "adjustRedPacketCover");
    }

    public void s0(c75.s0 holder, int i16, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        this.f97427e.f(holder, i16, i17, z16);
        Object tag = holder.itemView.getTag(R.id.edv);
        if (tag != null) {
            if (!(tag instanceof Boolean)) {
                tag = null;
            }
            if (tag != null && !((Boolean) tag).booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[onUnFocusFeedCenter] has been un focus , return ", null);
                return;
            }
        }
        holder.itemView.setTag(R.id.edv, Boolean.FALSE);
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) holder.f20435i;
        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) holder.n(R.id.ghd);
        if (finderFullSeekBarLayout != null) {
            boolean z17 = finderFullSeekBarLayout.V;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[onUnFocusFeedCenter] tabType=" + this.f98486h + " pos=" + i16 + " isInSeekMode=" + finderFullSeekBarLayout.isSeekMode + " isPlaying=" + z17 + " id=" + ah0.v.t(baseFinderFeed.getItemId()), null);
            if (finderFullSeekBarLayout.isSeekMode && z17) {
                finderFullSeekBarLayout.v("onUnFocusFeedCenter");
            }
        }
        View viewN = holder.n(R.id.g22);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "onUnFocusFeedCenter", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "onUnFocusFeedCenter", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;IIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (z16) {
            M0(holder);
        }
        d05.u uVar = d05.u.f207372a;
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((h00) uVar.b(context).a(h00.class)).C3();
        FinderDescPanelUIC finderDescPanelUIC = (FinderDescPanelUIC) uVar.b(context).a(FinderDescPanelUIC.class);
        if (finderDescPanelUIC.f125495t) {
            finderDescPanelUIC.L3();
            finderDescPanelUIC.D3();
        }
        BaseFinderFeed baseFinderFeed2 = finderDescPanelUIC.f125484f;
        if (baseFinderFeed2 != null) {
            finderDescPanelUIC.K3(baseFinderFeed2.getItemId(), finderDescPanelUIC.getActivity());
        }
        finderDescPanelUIC.f125484f = null;
        finderDescPanelUIC.f125485g = null;
        f80 f80Var = (f80) uVar.b(context).a(f80.class);
        f80Var.getClass();
        BaseFinderFeed baseFinderFeed3 = (BaseFinderFeed) holder.f20435i;
        kotlin.jvm.internal.o.d(baseFinderFeed3);
        w70 w70VarJ3 = f80Var.J3(baseFinderFeed3);
        if (baseFinderFeed3.getEnhanceFromEventType() == 16 && w70VarJ3 != null && w70VarJ3.f128164b != v70.f128074d && !w70VarJ3.f128165c) {
            j42.o0.c(f80Var.getContext(), qq1.c.FinderBreakReminder, "page_slide_up", false, ph5.b1.d(new oh5.l("feed_id", f80Var.C3(baseFinderFeed3.getItemId()))), 4, null);
            w70VarJ3.f128166d = true;
        }
        f80Var.E3(holder, w70VarJ3, false);
        pp2.w5 w5Var = (pp2.w5) bv4.n0.c(pp2.w5.class);
        View view = holder.itemView;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        jk2.m0 m0Var = (jk2.m0) w5Var;
        m0Var.getClass();
        kotlinx.coroutines.q2 q2Var = m0Var.f280593f;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        View viewFindViewWithTag = viewGroup.findViewWithTag("playLikeFloatPagView");
        if (viewFindViewWithTag != null) {
            viewGroup.removeView(viewFindViewWithTag);
        }
        com.tencent.mm.plugin.finder.viewmodel.component.b1 b1Var = (com.tencent.mm.plugin.finder.viewmodel.component.b1) uVar.b(context).e(com.tencent.mm.plugin.finder.viewmodel.component.b1.class);
        if (b1Var != null) {
            b1Var.f125807m = null;
            b1Var.O3(holder);
        }
        AnimatorSet animatorSet = this.f98492q;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f98492q = null;
        AnimatorSet animatorSet2 = this.f98493r;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.f98493r = null;
        com.tencent.mm.sdk.platformtools.m2.j("LikeIconAnimationHelper", "cancel runnable", null);
        ValueAnimator valueAnimator = pn2.f0.f329014b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        pn2.f0.f329014b = null;
        pn2.f0.f329015c = null;
        f52.d dVar = (f52.d) uVar.b(context).e(f52.d.class);
        if (dVar != null) {
            dVar.f225987f = null;
            Iterator it = dVar.f225985d.entrySet().iterator();
            while (it.hasNext()) {
                ((f52.c) ((Map.Entry) it.next()).getValue()).f225983b.dismiss();
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedBubbleTipsManager", "unBind holder", null);
        }
        FinderCountDownTextView finderCountDownTextView = (FinderCountDownTextView) holder.n(R.id.tim);
        if (finderCountDownTextView != null) {
            CountDownTimer countDownTimer = finderCountDownTextView.f123197o;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            finderCountDownTextView.f123197o = null;
            finderCountDownTextView.remainTimeMs = -1L;
            finderCountDownTextView.c();
        }
        FinderCountDownTextView finderCountDownTextView2 = (FinderCountDownTextView) holder.n(R.id.tq2);
        if (finderCountDownTextView2 != null) {
            CountDownTimer countDownTimer2 = finderCountDownTextView2.f123197o;
            if (countDownTimer2 != null) {
                countDownTimer2.cancel();
            }
            finderCountDownTextView2.f123197o = null;
        }
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        s42.e eVar = (s42.e) zVar.a((AppCompatActivity) context).e(s42.e.class);
        if (eVar != null) {
            eVar.f351774d = null;
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedAlphaManagerUIC", "unBind holder", null);
        }
        TextView textView = (TextView) holder.n(R.id.sxr);
        if (textView != null) {
            textView.clearAnimation();
        }
    }

    public final void s1(c75.s0 s0Var, int i16, BaseFinderFeed baseFinderFeed, int i17) {
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode() || c0()) {
            return;
        }
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((ej) zVar.a((AppCompatActivity) context).a(ej.class)).D3(s0Var, i16, baseFinderFeed, i17, this.f98484f, new sc(this, s0Var));
    }

    public void t(c75.s0 holder) {
        View viewN;
        View viewFindViewById;
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN2 = holder.n(R.id.fs3);
        if (viewN2 == null || (viewN = holder.n(R.id.g1y)) == null || (viewFindViewById = viewN.findViewById(R.id.kp7)) == null) {
            return;
        }
        viewFindViewById.post(new a8(this, holder, viewN2, viewN, viewFindViewById));
    }

    public void t0(g42.f ev5) {
        c75.s0 s0Var;
        kotlin.jvm.internal.o.g(ev5, "ev");
        RecyclerView recyclerView = this.C;
        androidx.recyclerview.widget.c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter == null || (s0Var = (c75.s0) c75.n0.V(wxRecyclerAdapter, ev5.f236022j, false, 2, null)) == null) {
            return;
        }
        this.f97427e.g(s0Var, ev5);
        FinderCountDownTextView finderCountDownTextView = (FinderCountDownTextView) s0Var.n(R.id.tq2);
        if (finderCountDownTextView != null) {
            CountDownTimer countDownTimer = finderCountDownTextView.f123197o;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            finderCountDownTextView.f123197o = null;
        }
        FinderCountDownTextView finderCountDownTextView2 = (FinderCountDownTextView) s0Var.n(R.id.tii);
        if (finderCountDownTextView2 != null) {
            CountDownTimer countDownTimer2 = finderCountDownTextView2.f123197o;
            if (countDownTimer2 != null) {
                countDownTimer2.cancel();
            }
            finderCountDownTextView2.f123197o = null;
        }
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderSpeedControlUIC finderSpeedControlUIC = (FinderSpeedControlUIC) zVar.a((AppCompatActivity) context).e(FinderSpeedControlUIC.class);
        if (finderSpeedControlUIC != null) {
            finderSpeedControlUIC.N3(s0Var);
        }
    }

    public final void u(c75.s0 holder) {
        View viewFindViewById;
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.g1y);
        if (viewN == null) {
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((p60) zVar.a((AppCompatActivity) context).a(p60.class)).B3(holder);
            return;
        }
        View viewFindViewById2 = viewN.findViewById(R.id.kp7);
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98484f;
        if (viewFindViewById2 == null) {
            MMActivity activity = j8Var.getF115726d();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((p60) d05.z.f207384a.a(activity).a(p60.class)).B3(holder);
            return;
        }
        MMActivity activity2 = j8Var.getF115726d();
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((p60) d05.z.f207384a.a(activity2).a(p60.class)).getClass();
        View view = holder.itemView;
        if (view == null || (viewFindViewById = view.findViewById(R.id.t58)) == null) {
            return;
        }
        int[] iArr = new int[2];
        viewFindViewById2.getLocationInWindow(iArr);
        int dimensionPixelSize = (com.tencent.mm.ui.qg.a(viewFindViewById.getContext()).f196355b - iArr[1]) + viewFindViewById.getContext().getResources().getDimensionPixelSize(R.dimen.cs);
        if (dimensionPixelSize > 0) {
            viewFindViewById.getLayoutParams();
            com.tencent.mm.ui.wj.d(viewFindViewById, dimensionPixelSize);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:545:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x085f  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0881  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0897  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void u0(g42.f r37) {
        /*
            Method dump skipped, instructions count: 2375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.u0(g42.f):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u1(c75.s0 r18, com.tencent.mm.plugin.finder.model.BaseFinderFeed r19) {
        /*
            Method dump skipped, instructions count: 786
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.u1(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }

    public final void v(c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.a_x);
        boolean[] zArr = {false};
        viewN.setOnTouchListener(new b8(zArr));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewN, "finder_feed_like");
        viewN.setOnClickListener(new c8(zArr, holder, this, i16, viewN));
        viewN.setHapticFeedbackEnabled(false);
    }

    public void v0(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04b4  */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.lifecycle.y, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v1(com.tencent.mm.plugin.finder.model.BaseFinderFeed r30, c75.s0 r31) {
        /*
            Method dump skipped, instructions count: 1216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.v1(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0):void");
    }

    public void w(c75.s0 holder, BaseFinderFeed item, int i16) {
        Float fValueOf;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
        LinkedList<q04> mediaList = item.getFeedObject().getMediaList();
        Size resizedWidthHeight = item.getResizedWidthHeight();
        Float fValueOf2 = resizedWidthHeight != null ? Float.valueOf(resizedWidthHeight.getWidth()) : null;
        Float fValueOf3 = resizedWidthHeight != null ? Float.valueOf(resizedWidthHeight.getHeight()) : null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "calculateMediaLayoutParams, case:resizedWidthHeight, width: %s, height: %s, feedId: %s", fValueOf2, fValueOf3, Long.valueOf(item.getItemId()));
        if (fValueOf2 == null || fValueOf3 == null || fValueOf2.floatValue() <= 0.0f || fValueOf3.floatValue() <= 0.0f) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "calculateMediaLayoutParams, resizedWidthHeight is null, use getMaxMediaHWRadio, feedId: %s", String.valueOf(item.getItemId()));
            fValueOf = null;
        } else {
            fValueOf = Float.valueOf(fValueOf3.floatValue() / fValueOf2.floatValue());
        }
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : cl2.z.f(mediaList, "FinderFeedFullConvert", false, 2, null);
        Object parent = holder.l().getParent().getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        int bottom = ((View) parent).getBottom();
        b32.s1 contact = item.getContact();
        String strG0 = contact != null ? contact.G0() : null;
        long itemId = item.getItemId();
        zd2 object_extend = item.getFeedObject().getFeedObject().getObject_extend();
        oh5.l lVarA = j42.a1.a(activity, fFloatValue, bottom, strG0, itemId, object_extend != null ? object_extend.getInteger(13) : 0, 0, 32, null);
        ViewGroup.LayoutParams layoutParams = finderMediaLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        Object obj = lVarA.f319907d;
        layoutParams2.topMargin = ((Number) ((oh5.o) obj).f319915d).intValue();
        layoutParams2.bottomMargin = ((Number) ((oh5.o) obj).f319916e).intValue();
        layoutParams2.gravity = ((Number) ((oh5.o) obj).f319917f).intValue();
        ViewGroup.LayoutParams layoutParams3 = finderMediaLayout.c().getLayoutParams();
        Object obj2 = lVarA.f319908e;
        layoutParams3.width = ((Number) ((oh5.l) obj2).f319907d).intValue();
        layoutParams3.height = ((Number) ((oh5.l) obj2).f319908e).intValue();
        finderMediaLayout.requestLayout();
        StringBuilder sb6 = new StringBuilder("isLiveFeed:");
        sb6.append(md2.j4.f304079a.C(item));
        sb6.append(" desc: ");
        FinderObjectDesc objectDesc = item.getFeedObject().getFeedObject().getObjectDesc();
        sb6.append(objectDesc != null ? objectDesc.getDescription() : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", sb6.toString(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:171:0x022e  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [com.tencent.mm.plugin.finder.feed.yx] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [com.tencent.mm.plugin.finder.model.BaseFinderFeed] */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v2, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void w0(c75.s0 r33, com.tencent.mm.plugin.finder.model.BaseFinderFeed r34, boolean r35, long r36, com.tencent.mm.plugin.finder.storage.ld0 r38, int r39, int r40, boolean r41, long r42, int r44, int r45) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.od.w0(c75.s0, com.tencent.mm.plugin.finder.model.BaseFinderFeed, boolean, long, com.tencent.mm.plugin.finder.storage.ld0, int, int, boolean, long, int, int):void");
    }

    public final void w1(c75.s0 s0Var) {
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public boolean x(int i16) {
        return true;
    }

    public final void x1(BaseFinderFeed item, c75.s0 holder) {
        String string;
        cd2 cd2Var;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.ghh);
        if (viewN == null) {
            ViewStub viewStub = (ViewStub) holder.n(R.id.ee8);
            viewN = viewStub != null ? viewStub.inflate() : null;
        }
        if (viewN != null) {
            int warnFlag = item.getFeedObject().getFeedObject().getWarnFlag();
            if (warnFlag == 0) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshWarnWording", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshWarnWording", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshWarnWording", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "refreshWarnWording", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = (TextView) holder.n(R.id.ghj);
            Context context = holder.f20431e;
            if (textView != null) {
                textView.setText(item.getFeedObject().getFeedObject().getWarnWording());
                textView.setTextSize(0, context.getResources().getDimension(R.dimen.b3));
            }
            WeImageView weImageView = (WeImageView) holder.n(R.id.ghi);
            if (weImageView != null) {
                if ((warnFlag & 2) != 0) {
                    weImageView.setImageResource(R.raw.icons_outlined_exclamation_mark_circle);
                } else {
                    weImageView.setImageResource(R.raw.icons_filled_error);
                }
            }
            dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
            long itemId = item.getItemId();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.s5 s5VarCa = ((dz0.d2) paVar).Ca(itemId, jzVar != null ? jzVar.f126830m : 0);
            if (s5VarCa == null || (cd2Var = s5VarCa.f230623a) == null || (string = cd2Var.getString(1)) == null) {
                string = "";
            }
            fk2.x1.l(fk2.x1.f230685a, viewN, "reminder_bar", 0, 0, ph5.c1.j(new oh5.l("feed_id", ah0.v.t(item.getFeedObject().getId())), new oh5.l("session_buffer", string), new oh5.l("show_word", item.getFeedObject().getFeedObject().getWarnWording()), new oh5.l("promotion_reminder_type", 0)), null, 44, null);
        }
    }

    public final void y(c75.s0 holder, BaseFinderFeed item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        if (item instanceof sf2.r1) {
            if (((to2.i2) d05.u.f207372a.e(dz0.w6.class).a(to2.i2.class)).E3(item.getItemId()) != null) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FeedFullConvert", "checkAutoSeek return for mp jump.", null);
                return;
            }
            kg2 playhistory_info = item.getFeedObject().getFeedObject().getPlayhistory_info();
            int integer = (playhistory_info != null ? playhistory_info.getInteger(0) : 0) / 1000;
            FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
            if (finderVideoLayout != null) {
                int i16 = FinderVideoLayout.f122927u1;
                finderVideoLayout.t(integer, -1L, "getCommentDetail");
            }
            ((sf2.r1) item).f355561f = true;
        }
    }

    public final void y0(int i16, long j16) {
        FinderColumnUpdatePostionEvent finderColumnUpdatePostionEvent = new FinderColumnUpdatePostionEvent();
        dl.ua uaVar = finderColumnUpdatePostionEvent.f51610g;
        uaVar.f214229a = i16;
        uaVar.f214230b = j16;
        finderColumnUpdatePostionEvent.e();
    }

    public final void y1(String str, View view, BaseFinderFeed baseFinderFeed, CharSequence charSequence) {
        String string;
        fk2.x1 x1Var = fk2.x1.f230685a;
        oh5.l[] lVarArr = new oh5.l[2];
        lVarArr[0] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        lVarArr[1] = new oh5.l("bubble_text", string);
        fk2.x1.l(x1Var, view, str, 32, 0, ph5.c1.j(lVarArr), null, 40, null);
    }

    public void z(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final void z0(List list, List list2, List list3, float f16) {
        int i16 = 0;
        for (Object obj : list2) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            ImageView imageView = (ImageView) obj;
            if (imageView != null) {
                ViewParent parent = imageView.getParent();
                RoundLinearLayout roundLinearLayout = parent instanceof RoundLinearLayout ? (RoundLinearLayout) parent : null;
                if (roundLinearLayout != null) {
                    roundLinearLayout.setRadius(f16);
                }
                if (i16 >= list.size()) {
                    View view = (View) list3.get(i16);
                    if (view != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "realNameLayoutSetAvatar", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "realNameLayoutSetAvatar", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                } else {
                    View view2 = (View) list3.get(i16);
                    if (view2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "realNameLayoutSetAvatar", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert", "realNameLayoutSetAvatar", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    int size = list.size();
                    if (size < 0) {
                        size = 0;
                    }
                    if (size > 3) {
                        size = 3;
                    }
                    int i18 = (size - i16) - 1;
                    String headUrl = ((FinderCommentInfo) list.get(i18)).getHeadUrl();
                    if (headUrl == null) {
                        headUrl = "";
                    }
                    String username = ((FinderCommentInfo) list.get(i18)).getUsername();
                    String strS = nt0.w1.s();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[setLikeAvatar] " + i16 + ", " + username + ", " + strS + ", " + headUrl + ", " + imageView, null);
                    imageView.setImageDrawable(null);
                    boolean zB = kotlin.jvm.internal.o.b(username, strS);
                    oe2.p1 p1Var = oe2.p1.f319052a;
                    if (zB) {
                        p1Var.i().c(new oe2.w("", null, 2, null), imageView, p1Var.h(oe2.o1.f319032n));
                        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(imageView, strS, 0.0f);
                    } else if (headUrl.length() > 0) {
                        p1Var.i().c(new oe2.w(headUrl, null, 2, null), imageView, p1Var.h(oe2.o1.f319032n));
                    } else {
                        x05.a.a(imageView, username);
                    }
                }
            }
            i16 = i17;
        }
    }

    public final void z1() {
        FinderHomeTabFragment finderHomeTabFragment;
        View view;
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98484f;
        yx yxVar = j8Var instanceof yx ? (yx) j8Var : null;
        if (yxVar == null || (finderHomeTabFragment = yxVar.f105315h) == null || (view = finderHomeTabFragment.f193371h) == null || (refreshLoadMoreLayout = (RefreshLoadMoreLayout) view.findViewById(R.id.m6e)) == null) {
            return;
        }
        int i16 = RefreshLoadMoreLayout.f200102r1;
        a20 a20Var = a20.f118939a;
        long jFloatValue = (long) (((Number) ((o32.g) ((oh5.n) a20.D9).getValue()).p()).floatValue() * 1000);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RLMoreLayout", "requestOptLayout forbidVerticalScroll", null);
        refreshLoadMoreLayout.forbidVerticalScroll = true;
        kotlinx.coroutines.q2 q2Var = refreshLoadMoreLayout.forbidVerticalScrollJob;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        refreshLoadMoreLayout.forbidVerticalScrollJob = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new s65.t4(jFloatValue, refreshLoadMoreLayout, null), 3, null);
    }
}
