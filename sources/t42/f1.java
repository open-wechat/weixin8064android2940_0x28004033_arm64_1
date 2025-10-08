package t42;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderHorizontalLongVideoPlayerSeekBar;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.SimpleTouchableLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.di;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import pp2.k9;
import wq4.al2;
import wq4.dp0;
import wq4.ep0;
import wq4.mv0;
import wq4.w26;
import xm2.o9;

/* loaded from: classes2.dex */
public final class f1 extends b52.h {
    public kotlinx.coroutines.q2 A;
    public boolean C;
    public boolean D;
    public boolean E;
    public ViewGroup F;
    public ViewGroup G;
    public FrameLayout H;
    public ViewGroup I;

    /* renamed from: J, reason: collision with root package name */
    public TextView f360892J;
    public TextView K;
    public TextView L;
    public ImageView M;
    public TextView N;
    public TextView P;
    public View Q;
    public View R;
    public View S;
    public FinderHorizontalLongVideoPlayerSeekBar T;
    public View U;
    public View V;
    public View W;
    public FinderVideoLayout X;
    public com.tencent.mm.plugin.finder.view.l2 Y;

    /* renamed from: l1, reason: collision with root package name */
    public h42.d f360893l1;

    /* renamed from: p0, reason: collision with root package name */
    public View f360894p0;

    /* renamed from: p1, reason: collision with root package name */
    public long f360895p1;

    /* renamed from: q1, reason: collision with root package name */
    public long f360896q1;

    /* renamed from: r1, reason: collision with root package name */
    public long f360897r1;

    /* renamed from: w, reason: collision with root package name */
    public FinderThumbPlayerProxy f360900w;

    /* renamed from: x0, reason: collision with root package name */
    public AnimatorSet f360902x0;

    /* renamed from: y0, reason: collision with root package name */
    public h42.d f360904y0;

    /* renamed from: v, reason: collision with root package name */
    public final String f360899v = "Finder.CrossPlatformCardJumperObserver";

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f360901x = oh5.h.a(f0.f360891d);

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f360903y = oh5.h.a(e0.f360862d);

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f360905z = oh5.h.a(y0.f361380d);
    public long B = 3000;
    public final HashMap Z = new HashMap();

    /* renamed from: s1, reason: collision with root package name */
    public fk2.z2 f360898s1 = fk2.z2.f230711e;

    public static final void F(f1 f1Var) {
        View view = f1Var.R;
        View view2 = f1Var.S;
        if (view == null || view2 == null) {
            return;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr);
        view2.getLocationInWindow(iArr2);
        boolean z16 = false;
        int width = (iArr[0] - iArr2[0]) - (view2.getWidth() / 2);
        com.tencent.mm.plugin.finder.view.l2 l2Var = f1Var.Y;
        if (l2Var != null && l2Var.isShowing()) {
            z16 = true;
        }
        if (!z16) {
            com.tencent.mm.plugin.finder.view.l2 l2Var2 = f1Var.Y;
            if (l2Var2 != null) {
                l2Var2.f124550q = width;
                return;
            }
            return;
        }
        com.tencent.mm.plugin.finder.view.l2 l2Var3 = f1Var.Y;
        if (l2Var3 != null) {
            l2Var3.f124550q = width;
            View viewFindViewById = l2Var3.getContentView().findViewById(R.id.a4x);
            View viewFindViewById2 = l2Var3.getContentView().findViewById(R.id.a4q);
            int measuredWidth = (view2.getMeasuredWidth() - viewFindViewById.getMeasuredWidth()) / 2;
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = null;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.rightMargin = measuredWidth - width;
            } else {
                marginLayoutParams2 = null;
            }
            viewFindViewById.setLayoutParams(marginLayoutParams2);
            if (viewFindViewById2 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams3 != null) {
                    marginLayoutParams3.rightMargin = measuredWidth - width;
                    marginLayoutParams = marginLayoutParams3;
                }
                viewFindViewById2.setLayoutParams(marginLayoutParams);
            }
            viewFindViewById.requestLayout();
            if (viewFindViewById2 != null) {
                viewFindViewById2.requestLayout();
            }
        }
    }

    public static final Map G(f1 f1Var, c75.s0 s0Var) {
        String string;
        dp0 dp0Var;
        String string2;
        dp0 dp0Var2;
        f1Var.getClass();
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        ep0 ep0Var = (ep0) ((y42.i0) d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class)).L3(f1Var.f12657f).getValue();
        FinderVideoLayout finderVideoLayout = f1Var.X;
        pp2.k4 videoView = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
        FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
        oh5.l[] lVarArr = new oh5.l[8];
        lVarArr[0] = new oh5.l("feed_id", ah0.v.t(f1Var.f12657f));
        lVarArr[1] = new oh5.l("session_buffer", ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(f1Var.f12657f, al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
        String str = "";
        if (ep0Var == null || (dp0Var2 = (dp0) ep0Var.getCustom(0)) == null || (string = dp0Var2.getString(2)) == null) {
            string = "";
        }
        lVarArr[2] = new oh5.l("report_extra_data", string);
        lVarArr[3] = new oh5.l("videodurations", Integer.valueOf(finderThumbPlayerProxy != null ? finderThumbPlayerProxy.getVideoDuration() : 0));
        lVarArr[4] = new oh5.l("ad_play_time", Long.valueOf(f1Var.f360897r1));
        lVarArr[5] = new oh5.l("ad_show_playtime", Long.valueOf(finderThumbPlayerProxy != null ? finderThumbPlayerProxy.getCurrentPlayMs() : 0L));
        if (ep0Var != null && (dp0Var = (dp0) ep0Var.getCustom(0)) != null && (string2 = dp0Var.getString(7)) != null) {
            str = string2;
        }
        lVarArr[6] = new oh5.l("ad_pos_id", str);
        lVarArr[7] = new oh5.l("video_total_time", Long.valueOf(f1Var.f360896q1));
        return ph5.c1.j(lVarArr);
    }

    public static final void H(f1 f1Var, c75.s0 s0Var, fk2.y2 y2Var) {
        f1Var.getClass();
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        Context context = s0Var.f20431e;
        fk2.d3 d3VarK = f1Var.K();
        fk2.a3 a3Var = fk2.a3.f230201e;
        fk2.b3 b3Var = fk2.b3.f230221f;
        kotlin.jvm.internal.o.d(f3Var);
        kotlin.jvm.internal.o.d(context);
        fk2.f3.sg(f3Var, context, d3VarK, b3Var, a3Var, y2Var, null, 32, null);
    }

    @Override // b52.h
    public void B(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j(this.f360899v, "onViewRecycled, hideCard", null);
        y42.l0 l0Var = this.f12658g;
        O(holder, false, true, l0Var != null ? M(l0Var) : null);
        super.B(holder);
    }

    public final void I(c75.s0 s0Var) {
        kotlinx.coroutines.q2 q2Var = this.A;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        Q(s0Var);
        ViewGroup viewGroup = this.G;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        h42.d dVar = this.f360893l1;
        if (dVar != null) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            Object objA = zVar.a((AppCompatActivity) context).a(jz.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            h42.c cVarO0 = k9.O0((k9) objA, 0, 1, null);
            if (cVarO0 != null) {
                cVarO0.d(dVar);
            }
            this.f360893l1 = null;
        }
    }

    public final void J(View view, int i16) {
        float f16 = i16 == 0 ? 0.0f : 1.0f;
        float f17 = i16 == 0 ? 1.0f : 0.0f;
        HashMap map = this.Z;
        ValueAnimator valueAnimator = (ValueAnimator) map.get(Integer.valueOf(view.hashCode()));
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
            map.put(Integer.valueOf(view.hashCode()), valueAnimator);
            com.tencent.mm.sdk.platformtools.m2.j(this.f360899v, "alphaAnimators size: " + map.size(), null);
        }
        if (view.getVisibility() == i16) {
            return;
        }
        valueAnimator.cancel();
        valueAnimator.removeAllListeners();
        valueAnimator.removeAllUpdateListeners();
        valueAnimator.setFloatValues(f16, f17);
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setDuration(300L);
        valueAnimator.addUpdateListener(new r(view));
        valueAnimator.addListener(new s(view, f17, i16));
        valueAnimator.start();
    }

    public final fk2.d3 K() {
        dp0 dp0Var;
        dp0 dp0Var2;
        ep0 ep0Var = (ep0) ((y42.i0) d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class)).L3(this.f12657f).getValue();
        return new fk2.d3(this.f12657f, System.currentTimeMillis() - this.f360895p1, 1, this.f360897r1, this.f360896q1, (ep0Var == null || (dp0Var2 = (dp0) ep0Var.getCustom(0)) == null) ? null : dp0Var2.getString(2), (ep0Var == null || (dp0Var = (dp0) ep0Var.getCustom(0)) == null) ? null : dp0Var.getString(3));
    }

    public final sf2.b L(c75.s0 s0Var, long j16) {
        sf2.j5 j5Var = (sf2.j5) s0Var.f20435i;
        if (!(j5Var instanceof BaseFinderFeed)) {
            return null;
        }
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
        if (baseFinderFeed.getAdCardState() == null) {
            baseFinderFeed.K0(new sf2.b(j16, false, false, null, null, 30, null));
        }
        sf2.b adCardState = baseFinderFeed.getAdCardState();
        boolean z16 = false;
        if (adCardState != null && adCardState.f355263a == j16) {
            z16 = true;
        }
        if (!z16) {
            baseFinderFeed.K0(new sf2.b(j16, false, false, null, null, 30, null));
        }
        return baseFinderFeed.getAdCardState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final mv0 M(y42.l0 l0Var) {
        w26 next;
        w26 w26Var = this.f12660i;
        if (w26Var == null) {
            LinkedList<w26> style = l0Var.f429607a.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = 0;
                    break;
                }
                next = it.next();
                w26 w26Var2 = (w26) next;
                boolean z16 = true;
                if (w26Var2.getInteger(1) != l0Var.f429628r || w26Var2.getInteger(2) != 28) {
                    z16 = false;
                }
                if (z16) {
                    break;
                }
            }
            w26Var = next;
        }
        if (w26Var != null) {
            return (mv0) w26Var.getCustom(34);
        }
        return null;
    }

    public final FinderObject N(mv0 mv0Var) {
        FinderObject finderObjectCreate = FinderObject.create();
        com.tencent.mm.protobuf.g byteString = mv0Var.getByteString(10);
        if (byteString != null) {
            finderObjectCreate.parseFrom(byteString.g());
        }
        kotlin.jvm.internal.o.d(finderObjectCreate);
        return finderObjectCreate;
    }

    public final void O(c75.s0 s0Var, boolean z16, boolean z17, mv0 mv0Var) {
        sf2.b bVarL;
        if (mv0Var != null) {
            sf2.b bVarL2 = L(s0Var, N(mv0Var).getId());
            if (z16 && bVarL2 != null) {
                bVarL2.f355264b = true;
            }
            FinderThumbPlayerProxy finderThumbPlayerProxy = this.f360900w;
            if (finderThumbPlayerProxy != null) {
                long currentPlayMs = finderThumbPlayerProxy.getCurrentPlayMs();
                if (bVarL2 != null) {
                    bVarL2.f355266d = Long.valueOf(currentPlayMs);
                }
            }
        }
        h42.d dVar = this.f360904y0;
        if (dVar != null) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            Object objA = zVar.a((AppCompatActivity) context).a(jz.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            h42.c cVarO0 = k9.O0((k9) objA, 0, 1, null);
            if (cVarO0 != null) {
                cVarO0.d(dVar);
            }
            this.f360904y0 = null;
        }
        I(s0Var);
        FinderThumbPlayerProxy finderThumbPlayerProxy2 = this.f360900w;
        if (finderThumbPlayerProxy2 != null) {
            finderThumbPlayerProxy2.c();
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy3 = this.f360900w;
        if (finderThumbPlayerProxy3 != null) {
            finderThumbPlayerProxy3.b();
        }
        this.f360900w = null;
        FrameLayout frameLayout = this.H;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((to2.z0) zVar2.a((AppCompatActivity) context2).a(to2.z0.class)).f366425e.remove(Long.valueOf(this.f12657f));
        this.Y = null;
        ViewGroup viewGroup = this.G;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        s65.a1.f(new q(this));
        this.D = false;
        this.E = false;
        y42.l0 l0Var = this.f12658g;
        z7 z7Var = l0Var != null ? l0Var.f429606J : null;
        if (z7Var != null) {
            z7Var.f361404a = false;
        }
        Context context3 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        di diVar = (di) zVar2.a((AppCompatActivity) context3).e(di.class);
        if (diVar != null) {
            diVar.f126125y = false;
        }
        Activity activity = context3 instanceof Activity ? (Activity) context3 : null;
        if (activity != null) {
            activity.setRequestedOrientation(-1);
        }
        if (z17) {
            P();
            if (mv0Var != null && (bVarL = L(s0Var, N(mv0Var).getId())) != null) {
                bVarL.f355265c = true;
            }
            View viewN = s0Var.n(R.id.jdk);
            View viewN2 = s0Var.n(R.id.g1y);
            View viewN3 = s0Var.n(R.id.edq);
            FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout = (FinderFeedNewSeekBarLayout) s0Var.n(R.id.f41407qk3);
            FinderFullSeekBarLayout fullSeekBarLayout = finderFeedNewSeekBarLayout != null ? finderFeedNewSeekBarLayout.getFullSeekBarLayout() : null;
            if (fullSeekBarLayout != null) {
                fullSeekBarLayout.setRequestNotSeek(false);
            }
            if (viewN != null) {
                J(viewN, 0);
            }
            if (viewN2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver", "showOtherViews", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver", "showOtherViews", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (viewN3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver", "showOtherViews", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver", "showOtherViews", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            FinderVideoLayout finderVideoLayout = this.X;
            if (finderVideoLayout != null) {
                finderVideoLayout.setRequestNotPlay(false);
            }
            String str = this.f360899v;
            com.tencent.mm.sdk.platformtools.m2.j(str, "requestNotPlay set false", null);
            if (z16) {
                FinderVideoLayout finderVideoLayout2 = this.X;
                o9 videoView = finderVideoLayout2 != null ? finderVideoLayout2.getVideoView() : null;
                FinderThumbPlayerProxy finderThumbPlayerProxy4 = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
                if (finderThumbPlayerProxy4 != null) {
                    finderThumbPlayerProxy4.setVideoViewFocused(true);
                    pp2.k4.o(finderThumbPlayerProxy4, null, 1, null);
                }
            }
            View view = s0Var.itemView;
            SimpleTouchableLayout simpleTouchableLayout = view instanceof SimpleTouchableLayout ? (SimpleTouchableLayout) view : null;
            if (simpleTouchableLayout != null) {
                simpleTouchableLayout.a(false, str);
            }
            ViewGroup viewGroup2 = this.F;
            if (viewGroup2 != null) {
                J(viewGroup2, 8);
            }
        }
    }

    public final void P() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f360899v, "hideCardAndToastLayout", null);
        ViewGroup viewGroup = this.F;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.G;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }

    public final void Q(c75.s0 s0Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f360899v, "resetShowCardCountdown", null);
        this.B = 3000L;
        this.C = false;
        this.A = null;
        h42.d dVar = this.f360893l1;
        if (dVar != null) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            Object objA = zVar.a((AppCompatActivity) context).a(jz.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            h42.c cVarO0 = k9.O0((k9) objA, 0, 1, null);
            if (cVarO0 != null) {
                cVarO0.d(dVar);
            }
            this.f360893l1 = null;
        }
    }

    public final void R(c75.s0 s0Var, View view, y42.l0 l0Var) {
        String str = this.f360899v;
        com.tencent.mm.sdk.platformtools.m2.j(str, "showAfterFooterLayoutReady", null);
        mv0 mv0VarM = M(l0Var);
        if (mv0VarM == null) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "showAfterFooterLayoutReady, cardStyle is null", null);
            return;
        }
        z7 z7Var = l0Var.f429606J;
        if (z7Var != null) {
            z7Var.f361404a = true;
        }
        ah0.v.V(new h0(s0Var, this, mv0VarM));
    }

    @Override // b52.h, b52.k
    public void c(c75.s0 holder, View jumpView, y42.l0 infoEx, boolean z16, di5.a aVar) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        com.tencent.mm.sdk.platformtools.m2.j(this.f360899v, "no need super.onRealHide, CrossPlatformCardJumper show control by self", null);
        O(holder, false, true, M(infoEx));
    }

    @Override // b52.h, b52.k
    public void d(c75.s0 holder, View jumpView, y42.l0 infoEx, boolean z16, di5.a aVar) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        com.tencent.mm.sdk.platformtools.m2.j(this.f360899v, "no need super.onRealShow,CrossPlatformCardJumper show control by self", null);
    }

    @Override // b52.h
    public String j() {
        return this.f360899v;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        return M(infoEx) != null;
    }

    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) throws Resources.NotFoundException {
        char c16;
        int i16;
        int i17;
        View view;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        this.F = (ViewGroup) holder.n(R.id.spw);
        this.G = (ViewGroup) holder.n(R.id.sx7);
        FrameLayout frameLayout = (FrameLayout) holder.n(R.id.f40625sq3);
        if (frameLayout == null) {
            return;
        }
        this.H = frameLayout;
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.spt);
        if (viewGroup == null) {
            return;
        }
        this.I = viewGroup;
        this.f360892J = (TextView) holder.n(R.id.spx);
        this.K = (TextView) holder.n(R.id.sqa);
        this.L = (TextView) holder.n(R.id.f40626sq4);
        this.M = (ImageView) holder.n(R.id.spu);
        this.N = (TextView) holder.n(R.id.sq_);
        this.P = (TextView) holder.n(R.id.f40623sq1);
        this.Q = holder.n(R.id.sq7);
        this.R = holder.n(R.id.sq8);
        this.S = holder.n(R.id.f40622sq0);
        this.T = (FinderHorizontalLongVideoPlayerSeekBar) holder.n(R.id.sq6);
        this.U = holder.n(R.id.spy);
        this.V = holder.n(R.id.spv);
        this.W = holder.n(R.id.f40624sq2);
        this.f360894p0 = holder.n(R.id.sq5);
        this.X = (FinderVideoLayout) holder.n(R.id.e_k);
        this.f360895p1 = 0L;
        this.f360896q1 = 0L;
        this.f360897r1 = 0L;
        this.f360898s1 = fk2.z2.f230711e;
        z7 z7Var = infoEx.f429606J;
        if (!(z7Var != null && z7Var.f361404a)) {
            P();
        }
        mv0 mv0VarM = M(infoEx);
        if (mv0VarM == null) {
            return;
        }
        sf2.b bVarL = L(holder, N(mv0VarM).getId());
        if (bVarL != null && bVarL.f355264b) {
            return;
        }
        ViewGroup viewGroup2 = this.I;
        ViewGroup.LayoutParams layoutParams = viewGroup2 != null ? viewGroup2.getLayoutParams() : null;
        Context context = holder.f20431e;
        if (layoutParams != null) {
            layoutParams.width = (int) Math.min(((Number) ((oh5.n) this.f360901x).getValue()).intValue() - context.getResources().getDimension(R.dimen.f36526d7), context.getResources().getDimension(R.dimen.amc));
        }
        TextView textView = this.P;
        if (textView != null) {
            textView.setText(mv0VarM.getString(3));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(context.getResources().getDimension(R.dimen.f36462bl));
            gradientDrawable.setColor(Color.parseColor(mv0VarM.getString(4)));
            textView.setBackground(gradientDrawable);
            textView.setTextColor(Color.parseColor(mv0VarM.getString(5)));
            textView.setOnClickListener(new t(holder, infoEx, this));
        }
        View view2 = this.U;
        if (view2 != null) {
            view2.setOnClickListener(new u(holder, infoEx, this));
        }
        TextView textView2 = this.K;
        if (textView2 != null) {
            textView2.setText(mv0VarM.getString(2));
        }
        wq4.f1 f1Var = (wq4.f1) mv0VarM.getCustom(8);
        if (f1Var != null) {
            TextView textView3 = this.L;
            if (textView3 != null) {
                textView3.setText(f1Var.getString(0));
            }
            ImageView imageView = this.M;
            if (imageView != null) {
                oe2.p1 p1Var = oe2.p1.f319052a;
                p1Var.a().c(new oe2.w(f1Var.getString(1), null, 2, null), imageView, p1Var.h(oe2.o1.f319029h));
            }
        }
        ep0 ep0Var = (ep0) ((y42.i0) d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class)).L3(this.f12657f).getValue();
        dp0 dp0Var = ep0Var != null ? (dp0) ep0Var.getCustom(0) : null;
        View view3 = this.Q;
        View view4 = this.S;
        if (view3 == null || view4 == null) {
            c16 = 2;
            i16 = 8;
            i17 = R.dimen.f36462bl;
        } else {
            i16 = 8;
            c16 = 2;
            i17 = R.dimen.f36462bl;
            view3.setOnClickListener(new x(holder, this, dp0Var, view4, view3, mv0VarM));
            j42.o0.e(view3, "ad_feedback_button", 8, 0, false, false, null, new y(this, holder), 60, null);
        }
        View view5 = this.S;
        if (view5 != null) {
            view5.addOnLayoutChangeListener(new z(this));
        }
        int dimension = (int) context.getResources().getDimension(R.dimen.f36457bh);
        FinderHorizontalLongVideoPlayerSeekBar finderHorizontalLongVideoPlayerSeekBar = this.T;
        if (finderHorizontalLongVideoPlayerSeekBar != null && (view = finderHorizontalLongVideoPlayerSeekBar.f122796p0) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/FinderHorizontalLongVideoPlayerSeekBar", "hidePoint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/video/FinderHorizontalLongVideoPlayerSeekBar", "hidePoint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderHorizontalLongVideoPlayerSeekBar finderHorizontalLongVideoPlayerSeekBar2 = this.T;
        if (finderHorizontalLongVideoPlayerSeekBar2 != null) {
            View view6 = finderHorizontalLongVideoPlayerSeekBar2.f152720e;
            ViewGroup.LayoutParams layoutParams2 = view6 != null ? view6.getLayoutParams() : null;
            if (layoutParams2 != null) {
                layoutParams2.height = dimension;
            }
            View view7 = finderHorizontalLongVideoPlayerSeekBar2.f122797x0;
            ViewGroup.LayoutParams layoutParams3 = view7 != null ? view7.getLayoutParams() : null;
            if (layoutParams3 != null) {
                layoutParams3.height = dimension;
            }
            View view8 = finderHorizontalLongVideoPlayerSeekBar2.f122798y0;
            ViewGroup.LayoutParams layoutParams4 = view8 != null ? view8.getLayoutParams() : null;
            if (layoutParams4 != null) {
                layoutParams4.height = dimension;
            }
            View view9 = finderHorizontalLongVideoPlayerSeekBar2.f122795l1;
            ViewGroup.LayoutParams layoutParams5 = view9 != null ? view9.getLayoutParams() : null;
            if (layoutParams5 != null) {
                layoutParams5.height = dimension;
            }
        }
        FinderHorizontalLongVideoPlayerSeekBar finderHorizontalLongVideoPlayerSeekBar3 = this.T;
        if (finderHorizontalLongVideoPlayerSeekBar3 != null) {
            View view10 = finderHorizontalLongVideoPlayerSeekBar3.f122797x0;
            ViewGroup.LayoutParams layoutParams6 = view10 != null ? view10.getLayoutParams() : null;
            FrameLayout.LayoutParams layoutParams7 = layoutParams6 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams6 : null;
            if (layoutParams7 != null) {
                layoutParams7.setMargins(0, 0, 0, 0);
            }
            View view11 = finderHorizontalLongVideoPlayerSeekBar3.f122798y0;
            ViewGroup.LayoutParams layoutParams8 = view11 != null ? view11.getLayoutParams() : null;
            FrameLayout.LayoutParams layoutParams9 = layoutParams8 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams8 : null;
            if (layoutParams9 != null) {
                layoutParams9.setMargins(0, 0, 0, 0);
            }
            View view12 = finderHorizontalLongVideoPlayerSeekBar3.f122795l1;
            ViewGroup.LayoutParams layoutParams10 = view12 != null ? view12.getLayoutParams() : null;
            FrameLayout.LayoutParams layoutParams11 = layoutParams10 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams10 : null;
            if (layoutParams11 != null) {
                layoutParams11.setMargins(0, 0, 0, 0);
            }
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        float dimension2 = context.getResources().getDimension(i17);
        float[] fArr = new float[i16];
        fArr[0] = dimension2;
        fArr[1] = dimension2;
        fArr[c16] = dimension2;
        fArr[3] = dimension2;
        fArr[4] = dimension2;
        fArr[5] = dimension2;
        fArr[6] = dimension2;
        fArr[7] = dimension2;
        gradientDrawable2.setCornerRadii(fArr);
        gradientDrawable2.setColor(context.getColor(R.color.BW_100_Alpha_0_1));
        FinderHorizontalLongVideoPlayerSeekBar finderHorizontalLongVideoPlayerSeekBar4 = this.T;
        View viewFindViewById = finderHorizontalLongVideoPlayerSeekBar4 != null ? finderHorizontalLongVideoPlayerSeekBar4.findViewById(R.id.kxi) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(gradientDrawable2);
        }
        FinderHorizontalLongVideoPlayerSeekBar finderHorizontalLongVideoPlayerSeekBar5 = this.T;
        View viewFindViewById2 = finderHorizontalLongVideoPlayerSeekBar5 != null ? finderHorizontalLongVideoPlayerSeekBar5.findViewById(R.id.kxk) : null;
        if (viewFindViewById2 == null) {
            return;
        }
        viewFindViewById2.setBackground(gradientDrawable2);
    }

    @Override // b52.h
    public void q(c75.s0 holder, View jumpView, y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
    }

    @Override // b52.h
    public void u(c75.s0 holder, View jumpView, y42.l0 infoEx) throws JSONException {
        FinderThumbPlayerProxy finderThumbPlayerProxy;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.u(holder, jumpView, infoEx);
        mv0 mv0VarM = M(infoEx);
        oh5.f0 f0Var = null;
        if (mv0VarM == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f360899v, "cardStyle is null, return", null);
            O(holder, false, true, null);
            return;
        }
        sf2.b bVarL = L(holder, N(mv0VarM).getId());
        if (bVarL != null && bVarL.f355264b) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f360899v, "isClosed == true", null);
            O(holder, false, true, null);
            return;
        }
        if (this.D && (finderThumbPlayerProxy = this.f360900w) != null) {
            if (!(finderThumbPlayerProxy != null && finderThumbPlayerProxy.getCurrentPlayState() == 11)) {
                if (!this.E) {
                    FinderThumbPlayerProxy finderThumbPlayerProxy2 = this.f360900w;
                    if (finderThumbPlayerProxy2 != null) {
                        finderThumbPlayerProxy2.play();
                    }
                    View view = this.f360894p0;
                    if (view != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver", "onJumpViewFocus", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver", "onJumpViewFocus", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j(this.f360899v, "isCurrentCardShown is true, return", null);
                return;
            }
        }
        this.D = false;
        com.tencent.mm.sdk.platformtools.m2.j(this.f360899v, "before showCard", null);
        if (bVarL != null && bVarL.f355265c) {
            P();
        }
        ViewGroup viewGroup = this.I;
        if (viewGroup != null) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewGroup, "cardLayout");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Cd(viewGroup, 160, new a0(viewGroup, this));
        }
        FinderVideoLayout finderVideoLayout = this.X;
        o9 videoView = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
        FinderThumbPlayerProxy finderThumbPlayerProxy3 = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
        Long l16 = bVarL != null ? bVarL.f355266d : null;
        if (l16 != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f360899v, "has shown, lastPlayOffset: " + l16, null);
            if (finderThumbPlayerProxy3 != null) {
                boolean z16 = finderThumbPlayerProxy3.f122880q;
                oh5.f0 f0Var2 = oh5.f0.f319900a;
                if (z16) {
                    R(holder, jumpView, infoEx);
                } else {
                    b0 b0Var = new b0(holder, this, jumpView, infoEx);
                    this.f360904y0 = b0Var;
                    Context context = holder.f20431e;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    Object objA = zVar.a((AppCompatActivity) context).a(jz.class);
                    kotlin.jvm.internal.o.f(objA, "get(...)");
                    h42.c cVarO0 = k9.O0((k9) objA, 0, 1, null);
                    if (cVarO0 != null) {
                        cVarO0.a(b0Var);
                    }
                }
                f0Var = f0Var2;
            }
            if (f0Var == null) {
                R(holder, jumpView, infoEx);
                return;
            }
            return;
        }
        P();
        ((ap.i) bv4.n0.c(ap.i.class)).getClass();
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.T4).getValue()).p()).intValue();
        if (iIntValue == -1) {
            iIntValue = mv0VarM.getInteger(14);
        }
        int i16 = iIntValue;
        ((ap.i) bv4.n0.c(ap.i.class)).getClass();
        int iIntValue2 = ((Number) ((o32.g) ((oh5.n) a20.U4).getValue()).p()).intValue();
        if (iIntValue2 == -1) {
            iIntValue2 = (int) (mv0VarM.getInteger(17) / 1000);
        }
        int i17 = iIntValue2;
        ((ap.i) bv4.n0.c(ap.i.class)).getClass();
        int iIntValue3 = ((Number) ((o32.g) ((oh5.n) a20.V4).getValue()).p()).intValue();
        if (iIntValue3 == -1) {
            iIntValue3 = mv0VarM.getInteger(16);
        }
        int i18 = iIntValue3;
        Context context2 = holder.f20431e;
        Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
        RefreshLoadMoreLayout refreshLoadMoreLayout = activity != null ? (RefreshLoadMoreLayout) activity.findViewById(R.id.m6e) : null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f360899v, "add OnPlayInfoUpdateListener", null);
        Context context3 = holder.f20431e;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        to2.z0 z0Var = (to2.z0) zVar2.a((AppCompatActivity) context3).a(to2.z0.class);
        long j16 = this.f12657f;
        d0 d0Var = new d0(this, holder, i16, i17, mv0VarM, i18, refreshLoadMoreLayout, jumpView, infoEx);
        z0Var.getClass();
        z0Var.f366425e.put(Long.valueOf(j16), d0Var);
    }

    @Override // b52.h
    public void v(c75.s0 holder, View jumpView, y42.l0 infoEx) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.v(holder, jumpView, infoEx);
        O(holder, false, false, M(infoEx));
    }
}
