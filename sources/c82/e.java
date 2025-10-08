package c82;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.live.core.view.LiveVideoView;
import com.tencent.mm.plugin.finder.assist.w1;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import d05.u;
import d05.z;
import di5.l;
import java.util.HashSet;
import kotlin.jvm.internal.o;
import ld2.g2;
import mz.m;
import nt0.kc;
import nz.q;
import oh5.f0;
import pp2.k9;
import s00.x0;
import v52.a5;
import wd2.e4;
import wq4.b02;
import wq4.rz3;
import xh0.g0;
import xh0.t;
import xh0.w;
import xh0.y;
import y72.g;

/* loaded from: classes13.dex */
public final class e extends b82.d {
    public int A;

    /* renamed from: v, reason: collision with root package name */
    public boolean f20837v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f20838w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f20839x;

    /* renamed from: y, reason: collision with root package name */
    public final HashSet f20840y;

    /* renamed from: z, reason: collision with root package name */
    public w f20841z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context);
        o.g(context, "context");
        this.f20840y = new HashSet();
    }

    public static final void A(e eVar, Bundle bundle) {
        g gVarA = eVar.a();
        gVarA.f432758e = bundle != null ? bundle.getInt("EVT_PARAM1") : 0;
        gVarA.f432759f = bundle != null ? bundle.getInt("EVT_PARAM2") : 0;
        gVarA.f432760g = (eVar.a().f432758e == 0 || eVar.a().f432759f == 0) ? 0.0f : (eVar.a().f432758e * 1.0f) / eVar.a().f432759f;
    }

    public static final void B(e eVar, int i16) {
        eVar.getClass();
        StringBuilder sb6 = new StringBuilder("handleSwitchError: ");
        sb6.append(i16);
        sb6.append(" set: ");
        HashSet hashSet = eVar.f20840y;
        sb6.append(hashSet);
        m2.j(eVar.f13022e, sb6.toString(), null);
        hashSet.add(Integer.valueOf(i16));
        g82.b.f236753a.b(eVar.a().f432727k);
    }

    public final b02 C(long j16, long j17) {
        b02 b02Var = new b02();
        ((m) ((q) n0.c(q.class))).getClass();
        String strValueOf = ex1.a.f224471n;
        Context contextB = this.f13021d;
        if (!(contextB instanceof AppCompatActivity)) {
            contextB = null;
        }
        if (contextB == null) {
            contextB = w1.f97146a.b();
        }
        if (contextB instanceof AppCompatActivity) {
            int a16 = ((jz) ((k9) z.f207384a.a((AppCompatActivity) contextB).c(k9.class))).f126830m;
            if (a16 == 0 && (contextB instanceof MMFinderUI)) {
                a16 = ((MMFinderUI) contextB).getA();
            }
            if (a16 != 0) {
                strValueOf = String.valueOf(a16);
            }
        }
        b02Var.set(0, strValueOf);
        b02Var.set(3, Long.valueOf(j16));
        b02Var.set(4, Long.valueOf(j17));
        b02Var.set(1, "SwitchImage_" + kc.c());
        b02Var.set(5, 0);
        return b02Var;
    }

    public final void D(String str, l lVar, di5.a aVar) {
        StringBuilder sb6 = new StringBuilder("handleSwitchInLiveRoomCallback isStartedLivePlay:");
        sb6.append(this.f20837v);
        sb6.append(" invokeSource: ");
        sb6.append(str);
        sb6.append(" errorSet: ");
        HashSet hashSet = this.f20840y;
        sb6.append(hashSet);
        sb6.append(" hasCallback: ");
        sb6.append(this.f20839x);
        String string = sb6.toString();
        String str2 = this.f13022e;
        m2.j(str2, string, null);
        if (!this.f20837v && hashSet.size() == 0) {
            m2.s(str2, str + " handleSwitchInLiveRoomCallback return for isStartedLivePlay:" + this.f20837v, null);
            return;
        }
        if (!this.f20838w) {
            m2.s(str2, str + " handleSwitchInLiveRoomCallback return for isStartedLivePlay:" + this.f20837v, null);
            return;
        }
        if (this.f20839x) {
            m2.s(str2, str + " handleSwitchInLiveRoomCallback hasCallback", null);
            return;
        }
        m2.j(str2, str + " handleSwitchInLiveRoomCallback", null);
        this.f20839x = true;
        lVar.invoke(Boolean.valueOf(hashSet.size() > 0));
        if (((Boolean) aVar.invoke()).booleanValue()) {
            p();
        }
    }

    @Override // b82.d, up2.b
    public void b(di5.a onAnimationEndCallback) {
        long j16;
        long j17;
        rz3 rz3Var;
        w wVar;
        o.g(onAnimationEndCallback, "onAnimationEndCallback");
        String str = "start preloadPlayer:" + a().f432728l;
        String str2 = this.f13022e;
        m2.j(str2, str, null);
        u(onAnimationEndCallback);
        this.f20838w = false;
        if (a().f432728l) {
            g gVarA = a();
            rz3 rz3Var2 = a().f432729m;
            long j18 = a().f432755b;
            long j19 = a().f432756c;
            String str3 = gVarA.f432727k;
            if (TextUtils.isEmpty(str3)) {
                m2.s(str2, "preloadStartLivePlayer return for liveUrl:" + str3, null);
                return;
            }
            StringBuilder sb6 = new StringBuilder("preloadStartLivePlayer liveUrl:");
            sb6.append(str3);
            sb6.append(",liveSdkChannelParams is null:");
            sb6.append(rz3Var2 == null);
            m2.j(str2, sb6.toString(), null);
            this.f20837v = false;
            int iR = yh0.c.R(false);
            w wVarA3 = ((e4) ((a5) u.f207372a.e(x0.class).c(a5.class))).A3(this.f13021d, (iR == 5 || iR == 6) ? 2 : 0);
            this.f20841z = wVarA3;
            ((t) wVarA3).G(y.f423697g, 2);
            w wVar2 = this.f20841z;
            if (wVar2 != null) {
                ((t) wVar2).d(true);
            }
            w wVar3 = this.f20841z;
            if (wVar3 != null) {
                j16 = j19;
                j17 = j18;
                ((t) wVar3).C(g2.c(g2.f297647a, this.f13022e, true, null, rz3Var2, 0, 0, 52, null));
            } else {
                j16 = j19;
                j17 = j18;
            }
            w wVar4 = this.f20841z;
            if (wVar4 != null) {
                ((t) wVar4).D(true);
            }
            w wVar5 = this.f20841z;
            if (wVar5 != null) {
                ((t) wVar5).K(0);
            }
            w wVar6 = this.f20841z;
            if (wVar6 != null) {
                rz3Var = rz3Var2;
                ((t) wVar6).E(new b(this, rz3Var2, j17, j16));
            } else {
                rz3Var = rz3Var2;
            }
            g0 g0Var = a().f432730n;
            if (g0Var != null && (wVar = this.f20841z) != null) {
                ((t) wVar).H(g0Var);
            }
            w wVar7 = this.f20841z;
            if (wVar7 != null) {
                w.A(wVar7, g82.b.f236753a.a(a().f432727k, a().f432729m), 1, rz3Var, C(j17, j16), false, 16, null);
            }
        }
    }

    @Override // a82.b
    public void e(LiveVideoView renderView, l onFirstFrameRenderCallback, di5.a isDetachInvokeFun) {
        f0 f0Var;
        o.g(renderView, "renderView");
        o.g(onFirstFrameRenderCallback, "onFirstFrameRenderCallback");
        o.g(isDetachInvokeFun, "isDetachInvokeFun");
        StringBuilder sb6 = new StringBuilder("switchInLiveRoom isRunning:");
        AnimatorSet animatorSet = this.f13029o;
        sb6.append(animatorSet != null ? Boolean.valueOf(animatorSet.isRunning()) : null);
        sb6.append(" livePlayer: ");
        sb6.append(this.f20841z);
        String string = sb6.toString();
        String str = this.f13022e;
        m2.j(str, string, null);
        aq2.c cVar = y72.o.f432763a;
        aq2.c cVar2 = y72.o.f432763a;
        cVar2.c("switchInLiveRoom before");
        w wVar = this.f20841z;
        boolean z16 = wVar instanceof yh0.c;
        if (wVar != null) {
            ((t) wVar).E(new c(this, z16, onFirstFrameRenderCallback, isDetachInvokeFun));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            this.f20837v = true;
            m2.j(str, "isStartedLivePlay:" + this.f20837v, null);
        }
        w wVar2 = this.f20841z;
        if (wVar2 != null) {
            w.L(wVar2, renderView, null, 2, null);
        }
        AnimatorSet animatorSet2 = this.f13029o;
        boolean z17 = false;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            z17 = true;
        }
        if (z17) {
            AnimatorSet animatorSet3 = this.f13029o;
            if (animatorSet3 != null) {
                animatorSet3.addListener(new d(this, onFirstFrameRenderCallback, isDetachInvokeFun));
            }
        } else {
            m2.j(str, "switchInLiveRoom switch view success.", null);
            this.f20838w = true;
            D("onAnimationEnd2", onFirstFrameRenderCallback, isDetachInvokeFun);
        }
        cVar2.b("switchInLiveRoom after");
    }

    @Override // b82.d, up2.b
    public void g() {
        AnimatorSet animatorSet = this.f13029o;
        if (animatorSet != null) {
            animatorSet.pause();
        }
        p();
    }

    @Override // b82.a
    public Rect m() {
        View view = this.f13035q;
        if (view != null) {
            int[] iArr = new int[2];
            g82.a.f236748a.e(view, iArr);
            ViewGroup viewGroup = (ViewGroup) view;
            g gVarA = a();
            int i16 = iArr[0];
            gVarA.f432762i = new Rect(i16, iArr[1], viewGroup.getWidth() + i16, iArr[1] + viewGroup.getHeight());
        }
        return a().f432762i;
    }

    @Override // b82.d, b82.a
    public Rect n() {
        g82.a aVar = g82.a.f236748a;
        int i16 = g82.a.f236749b;
        int i17 = g82.a.f236750c;
        float f16 = aVar.f(z(), null);
        int i18 = (int) (z().f432758e * f16);
        int i19 = (int) (f16 * z().f432759f);
        int i26 = (i16 - i18) / 2;
        int i27 = (i17 - i19) / 2;
        return new Rect(i26, i27, i18 + i26, i19 + i27);
    }

    @Override // b82.a
    public void p() {
        this.f13036r = true;
        FrameLayout frameLayout = this.f13037s;
        if (frameLayout != null) {
            frameLayout.setOnTouchListener(null);
        }
        ViewGroup viewGroup = this.f13039u;
        if (viewGroup != null) {
            View viewFindViewWithTag = viewGroup.findViewWithTag("fluent_view_tag");
            if (viewFindViewWithTag != null) {
                viewFindViewWithTag.setOnTouchListener(null);
            }
            String str = this.f13022e;
            m2.j(str, "detachFloatView view:" + viewFindViewWithTag, null);
            g gVarA = a();
            StringBuilder sb6 = new StringBuilder("detachMaskView maskView:");
            View view = gVarA.f432726j;
            sb6.append(view);
            m2.j(str, sb6.toString(), null);
            if (!(view instanceof ImageView)) {
                ViewParent parent = view.getParent();
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(view);
                }
                View view2 = a().f432757d;
                ViewGroup viewGroup3 = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
                if (viewGroup3 != null) {
                    int i16 = this.A;
                    int i17 = (i16 <= 0 || i16 >= viewGroup3.getChildCount()) ? 0 : this.A;
                    m2.j(str, "detachMaskView recover maskView validIndex: " + i17 + " childCount: " + viewGroup3.getChildCount(), null);
                    viewGroup3.addView(view, i17);
                }
            }
            viewGroup.removeView(viewFindViewWithTag);
        }
        this.f13035q = null;
        this.f13039u = null;
    }

    @Override // b82.a
    public String r() {
        return "SwitchOutImageDirector";
    }

    @Override // b82.d
    public void v() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(q().width(), q().height());
        layoutParams.gravity = 17;
        View view = a().f432726j;
        if (view instanceof ImageView) {
            RoundedCornerFrameLayout roundedCornerFrameLayout = this.f13038t;
            if (roundedCornerFrameLayout != null) {
                ImageView imageView = new ImageView(this.f13021d);
                ImageView imageView2 = (ImageView) view;
                imageView.setImageDrawable(imageView2.getDrawable());
                imageView.setScaleType(imageView2.getScaleType());
                roundedCornerFrameLayout.addView(imageView, layoutParams);
                return;
            }
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int childCount2 = 0;
            while (true) {
                if (childCount2 >= childCount) {
                    childCount2 = viewGroup.getChildCount() - 1;
                    break;
                } else if (o.b(viewGroup.getChildAt(childCount2), view)) {
                    break;
                } else {
                    childCount2++;
                }
            }
            this.A = childCount2;
            m2.j(this.f13022e, "addMaskView originIndex: " + this.A, null);
            viewGroup.removeView(view);
        }
        RoundedCornerFrameLayout roundedCornerFrameLayout2 = this.f13038t;
        if (roundedCornerFrameLayout2 != null) {
            roundedCornerFrameLayout2.addView(view, layoutParams);
        }
    }

    @Override // b82.d
    public int w() {
        return R.drawable.b7w;
    }
}
