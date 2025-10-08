package cb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import com.tencent.mm.view.MMPAGView;
import gb2.z;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import md2.k4;
import oh5.f0;
import ud2.i2;
import v72.m0;
import wa2.y;
import xd2.p;

/* loaded from: classes3.dex */
public final class h extends i {
    public final z A;

    /* renamed from: x, reason: collision with root package name */
    public final m0 f21748x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f21749y;

    /* renamed from: z, reason: collision with root package name */
    public final z f21750z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01f3 A[PHI: r7
  0x01f3: PHI (r7v6 int) = 
  (r7v5 int)
  (r7v8 int)
  (r7v9 int)
  (r7v10 int)
  (r7v11 int)
  (r7v12 int)
  (r7v13 int)
  (r7v14 int)
  (r7v15 int)
  (r7v16 int)
  (r7v17 int)
  (r7v18 int)
  (r7v19 int)
  (r7v20 int)
 binds: [B:17:0x0088, B:19:0x0095, B:21:0x00a6, B:23:0x00b2, B:25:0x00bd, B:27:0x00ca, B:29:0x00d7, B:31:0x00e4, B:33:0x00f1, B:35:0x00fe, B:37:0x010b, B:39:0x0114, B:41:0x0121, B:43:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01f7 A[PHI: r6
  0x01f7: PHI (r6v4 int) = (r6v3 int), (r6v5 int), (r6v6 int), (r6v7 int), (r6v8 int) binds: [B:7:0x0047, B:9:0x0057, B:11:0x0063, B:13:0x006f, B:15:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01fb A[PHI: r5
  0x01fb: PHI (r5v2 int) = (r5v1 int), (r5v4 int) binds: [B:3:0x0031, B:5:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public h(android.content.Context r39, wa2.m0 r40, wa2.o0 r41) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cb2.h.<init>(android.content.Context, wa2.m0, wa2.o0):void");
    }

    private final TextView getMicHeartText() {
        boolean z16 = this.f21754w;
        m0 m0Var = this.f21748x;
        if (z16) {
            FinderFixedTextView finderFixedTextView = m0Var.f379833b;
            o.d(finderFixedTextView);
            return finderFixedTextView;
        }
        FinderFixedTextView finderFixedTextView2 = m0Var.f379836e;
        o.d(finderFixedTextView2);
        return finderFixedTextView2;
    }

    @Override // gb2.m
    public void M(TextView textView) {
        ViewTreeObserver viewTreeObserver;
        super.M(textView);
        if (this.f21754w && textView != null && (viewTreeObserver = textView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnPreDrawListener(new g(textView));
        }
        if (!getPluginAbility().Y().m() || textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // cb2.i
    public void U(boolean z16) throws Throwable {
        TextView micHeartText;
        f0 f0Var = null;
        m0 m0Var = this.f21748x;
        if (!z16) {
            Context context = m0Var.f379832a.getContext();
            o.f(context, "getContext(...)");
            Object systemService = context.getSystemService("window");
            o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            float f16 = displayMetrics.density / context.getResources().getDisplayMetrics().density;
            m2.j(getTAG(), "checkFontSizeMode rate: " + f16, null);
            ViewGroup.LayoutParams layoutParams = m0Var.f379846o.getLayoutParams();
            RoundCornerConstraintLayout roundCornerConstraintLayout = m0Var.f379832a;
            if (layoutParams != null) {
                int iB = (int) (is4.a.b(roundCornerConstraintLayout.getContext(), 36) * f16);
                layoutParams.width = iB;
                layoutParams.height = iB;
            }
            ViewGroup.LayoutParams layoutParams2 = m0Var.f379838g.f379672a.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = (int) (is4.a.b(roundCornerConstraintLayout.getContext(), 20) * f16);
            }
        }
        float fB = is4.a.b(getContext(), 8);
        if (!(C() ? k4.f304092a.B1() : !S())) {
            fB = 0.0f;
        }
        Drawable background = m0Var.f379848q.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(fB);
        }
        ViewGroup.LayoutParams layoutParams3 = m0Var.f379844m.getLayoutParams();
        o.e(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) layoutParams3).f6556b = z16 ? getRightOffestSize() : 0;
        if (z16) {
            m0Var.f379839h.setVisibility(0);
            m0Var.f379849r.setVisibility(8);
            m0Var.f379832a.setRadius(0.0f);
        } else {
            m0Var.f379832a.setRadius(fB);
            m0Var.f379839h.setVisibility(8);
            m0Var.f379849r.setVisibility(0);
        }
        l92.a bindMicData = getBindMicData();
        if (bindMicData != null) {
            if (z16) {
                z zVar = this.A;
                if (zVar != null) {
                    zVar.b(bindMicData, new y(zVar.f237134a, wa2.z.f390198d));
                }
            } else {
                z zVar2 = this.f21750z;
                if (zVar2 != null) {
                    zVar2.b(bindMicData, new y(this, wa2.z.f390199e));
                }
            }
        }
        p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser != null) {
            q(m0Var.f379845n);
            if (z16) {
                ArrayList<RectF> potholingRectList = getPotholingRectList();
                if (potholingRectList != null) {
                    m0Var.f379845n.r(fB, potholingRectList);
                    f0Var = f0.f319900a;
                }
                if (f0Var == null) {
                    m0Var.f379845n.p();
                }
                t(m0Var.f379840i);
                v(m0Var.f379841j);
                u(m0Var.f379842k, i2.f372285h);
            } else {
                m0Var.f379845n.p();
                t(m0Var.f379846o);
                v(m0Var.f379847p);
                f(bindLinkMicUser.f422732n, bindLinkMicUser.f422740v, false);
            }
        }
        M(getMicHeartText());
        if (!z() || (micHeartText = getMicHeartText()) == null) {
            return;
        }
        setTouchDelegate(micHeartText);
        micHeartText.setOnClickListener(this);
    }

    @Override // cb2.m
    public void a() {
        m2.j(getTAG(), "onGiftAnimationStart", null);
    }

    @Override // cb2.m
    public void d() {
        m2.j(getTAG(), "onGiftAnimationEnd", null);
    }

    @Override // wa2.l0
    public void e() {
        M(getMicHeartText());
    }

    @Override // gb2.m, wa2.l0
    public void f(boolean z16, int i16, boolean z17) {
        super.f(z16, i16, z17);
        boolean zA = A();
        m0 m0Var = this.f21748x;
        if (zA || (E() && getPluginAbility().Y().C())) {
            if (m0Var.f379839h.getVisibility() == 0) {
                m0Var.f379835d.setVisibility(0);
            } else {
                m0Var.f379837f.setVisibility(0);
            }
            m0Var.f379843l.n();
            m0Var.f379843l.setVisibility(8);
            MMPAGView mMPAGView = m0Var.f379850s;
            mMPAGView.n();
            mMPAGView.setVisibility(8);
            return;
        }
        m0Var.f379837f.setVisibility(8);
        m0Var.f379835d.setVisibility(8);
        if (this.f21749y != z16) {
            m2.j(getTAG(), "notifyMicUserTalkingState notTalking:" + z16 + " lastNotTalking: " + this.f21749y, null);
            this.f21749y = z16;
            if (z16) {
                m0Var.f379843l.n();
                m0Var.f379843l.setVisibility(8);
                MMPAGView mMPAGView2 = m0Var.f379850s;
                mMPAGView2.n();
                mMPAGView2.setVisibility(8);
                return;
            }
            if (m0Var.f379839h.getVisibility() == 0) {
                MMPAGView mMPAGView3 = m0Var.f379843l;
                mMPAGView3.setVisibility(0);
                mMPAGView3.g();
            } else {
                MMPAGView mMPAGView4 = m0Var.f379850s;
                mMPAGView4.setVisibility(0);
                mMPAGView4.g();
            }
        }
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // cb2.i, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // cb2.i, gb2.m, cb2.m
    public ViewGroup getGiftRootView() {
        RelativeLayout relativeLayout = this.f21748x.f379838g.f379672a;
        o.f(relativeLayout, "getRoot(...)");
        return relativeLayout;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public ViewGroup getLuckyMoneyRootView() {
        RelativeLayout relativeLayout = this.f21748x.f379834c.f379976a;
        o.f(relativeLayout, "getRoot(...)");
        return relativeLayout;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public m getMicGiftCallback() {
        return this;
    }

    @Override // cb2.i
    public RoundCornerConstraintLayout getRoundCornerConstraintLayout() {
        RoundCornerConstraintLayout roundCornerConstraintLayout = this.f21748x.f379832a;
        o.f(roundCornerConstraintLayout, "getRoot(...)");
        return roundCornerConstraintLayout;
    }

    @Override // wa2.i
    public String getTagString() {
        return "FocusAudioCoverWidget";
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00be  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r11) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cb2.h.onClick(android.view.View):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z zVar = this.f21750z;
        if (zVar != null) {
            zVar.c();
        }
        z zVar2 = this.A;
        if (zVar2 != null) {
            zVar2.c();
        }
    }
}
