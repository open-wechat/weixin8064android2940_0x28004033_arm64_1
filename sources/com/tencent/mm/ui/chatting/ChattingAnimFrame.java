package com.tencent.mm.ui.chatting;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxChatSwitch;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import org.libpag.PAGFile;

/* loaded from: classes10.dex */
public class ChattingAnimFrame extends FrameLayout implements r75.a0 {
    public static String W = "";
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public Interpolator I;

    /* renamed from: J */
    public Interpolator f186562J;
    public int K;
    public int L;
    public ValueAnimator M;
    public final ValueAnimator.AnimatorUpdateListener N;
    public final Animator.AnimatorListener P;
    public boolean Q;
    public mv0.e R;
    public jt1.b S;
    public ObjectAnimator T;
    public final View.OnClickListener U;
    public x2 V;

    /* renamed from: d */
    public FrameLayout f186563d;

    /* renamed from: e */
    public final List f186564e;

    /* renamed from: f */
    public int f186565f;

    /* renamed from: g */
    public MMPAGView f186566g;

    /* renamed from: h */
    public int f186567h;

    /* renamed from: i */
    public int f186568i;

    /* renamed from: m */
    public int f186569m;

    /* renamed from: n */
    public int f186570n;

    /* renamed from: o */
    public int f186571o;

    /* renamed from: p */
    public int f186572p;

    /* renamed from: q */
    public int f186573q;

    /* renamed from: r */
    public boolean f186574r;

    /* renamed from: s */
    public int f186575s;

    /* renamed from: t */
    public ArrayList f186576t;

    /* renamed from: u */
    public MMAnimateView f186577u;

    /* renamed from: v */
    public int f186578v;

    /* renamed from: w */
    public int f186579w;

    /* renamed from: x */
    public final float f186580x;

    /* renamed from: y */
    public boolean f186581y;

    /* renamed from: z */
    public boolean f186582z;

    public ChattingAnimFrame(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f186564e = new ArrayList();
        this.f186565f = 0;
        this.f186571o = 30;
        this.f186572p = 30;
        this.f186573q = 40;
        this.f186574r = false;
        this.f186575s = 0;
        this.f186576t = new ArrayList();
        this.f186580x = 0.2f;
        this.N = new m2(this);
        this.P = new n2(this);
        this.U = new p2(this);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f186563d = frameLayout;
        addView(frameLayout);
        this.f186569m = is4.a.k(getContext());
        this.f186570n = is4.a.B(getContext());
        this.f186578v = is4.a.b(getContext(), 60);
        this.f186579w = is4.a.b(getContext(), 80);
    }

    public static float a(float f16, float f17) {
        return f16 + (((float) Math.random()) * (f17 - f16));
    }

    private static String getDataEmojiPath() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(W)) {
            W = vj0.b.h();
            W += "/emoji";
        }
        return W;
    }

    public void b() {
        String str;
        mv0.e eVar = this.R;
        mv0.d dVar = eVar.f307212r;
        if (dVar != null) {
            mv0.h0 h0Var = dVar.f307180g;
            this.K = h0Var.f307237e;
            this.L = is4.a.b(getContext(), (int) a(h0Var.f307239g, h0Var.f307240h));
            str = h0Var.f307236d;
        } else {
            mv0.i iVar = eVar.f307213s;
            if (iVar != null) {
                mv0.h0 h0Var2 = iVar.f307242e;
                this.K = h0Var2.f307237e;
                this.L = is4.a.b(getContext(), (int) a(h0Var2.f307239g, h0Var2.f307240h));
                str = h0Var2.f307236d;
            } else {
                mv0.e0 e0Var = eVar.f307209o.f307199x;
                this.K = e0Var.f307219e;
                this.L = is4.a.b(getContext(), e0Var.f307220f);
                str = e0Var.f307218d;
            }
        }
        int i16 = this.L;
        this.f186578v = i16;
        this.f186579w = i16;
        this.A = 0.0f;
        float f16 = this.f186570n;
        this.B = f16;
        this.C = 0.0f;
        float f17 = this.f186569m;
        this.D = f17;
        float f18 = 0.9f - ((i16 * 1.0f) / f16);
        float f19 = ((-i16) * 1.1f) / f17;
        this.f186562J = new LinearInterpolator();
        int i17 = this.K;
        if (i17 == 1) {
            float fA = a(0.1f, f18);
            this.A = fA;
            float fA2 = a(fA - 0.25f, fA + 0.25f);
            this.B = fA2;
            this.B = Math.max(0.1f, Math.min(fA2, f18));
            this.C = 1.0f;
            this.D = f19;
        } else if (i17 == 2) {
            float fA3 = a(0.1f, f18);
            this.A = fA3;
            float fA4 = a(fA3 - 0.25f, fA3 + 0.25f);
            this.B = fA4;
            this.B = Math.max(0.1f, Math.min(fA4, f18));
            this.C = f19;
            this.D = 1.0f;
            this.f186562J = new lw4.a();
        } else if (i17 == 3) {
            float fA5 = a(0.1f, f18);
            this.A = fA5;
            float fA6 = a(fA5 - 0.25f, fA5 + 0.25f);
            this.B = fA6;
            this.B = Math.max(0.1f, Math.min(fA6, f18));
            this.C = 1.5f;
            this.D = a(0.25f, 0.55f);
            this.f186562J = new lw4.b(0.5f);
        } else if (i17 != 4) {
            float fA7 = a(0.1f, f18);
            this.A = fA7;
            float fA8 = a(fA7 - 0.5f, fA7 + 0.5f);
            this.B = fA8;
            this.B = Math.max(0.1f, Math.min(fA8, f18));
            this.C = f19;
            this.D = 1.0f;
        } else {
            float fA9 = a(f19, 1.0f - ((this.L * 1.0f) / this.f186568i));
            this.A = 1.0f;
            this.B = 0.0f - ((this.L * 1.0f) / this.f186570n);
            this.C = fA9;
            this.D = fA9;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "luckyBag, s[%s] e[%s].", Float.valueOf(this.A), Float.valueOf(this.B));
        float f26 = this.f186570n;
        float f27 = this.A * f26;
        this.E = f27;
        this.F = f26 * this.B;
        float f28 = this.f186569m;
        float f29 = this.C;
        this.G = f28 * f29;
        float f36 = this.D;
        this.H = f28 * f36;
        if (this.K == 4) {
            float f37 = this.f186568i;
            this.G = f29 * f37;
            this.H = f37 * f36;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "luckyBag, init: startX[%s] endX[%s] startY[%s] endY[%s].", Float.valueOf(f27), Float.valueOf(this.F), Float.valueOf(this.G), Float.valueOf(this.H));
        if (this.f186577u == null) {
            MMAnimateView mMAnimateView = new MMAnimateView(getContext(), null);
            this.f186577u = mMAnimateView;
            mMAnimateView.setOnClickListener(this.U);
        }
        this.f186577u.setPivotX(this.f186578v / 2.0f);
        this.f186577u.setPivotY(this.f186579w / 2.0f);
        this.f186577u.setRotation(0.0f);
        this.f186577u.setImageFilePath(getDataEmojiPath() + "/egg/" + str);
        this.f186577u.setLayoutParams(new FrameLayout.LayoutParams(this.f186578v, this.f186579w));
        this.f186577u.setX(this.E);
        this.f186577u.setY(this.G);
        int iA = (int) a(7000.0f, 10000.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.M = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(iA);
        this.M.setInterpolator(new LinearInterpolator());
        this.M.addUpdateListener(this.N);
        this.M.setStartDelay(1500L);
        this.M.addListener(this.P);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f186577u, (Property<MMAnimateView, Float>) View.ROTATION, 0.0f, 15.0f, -15.0f, 15.0f, -15.0f, 0.0f);
        this.T = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        this.T.setDuration(500L);
        this.T.setRepeatCount(1);
        this.f186581y = false;
        this.f186582z = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.graphics.Paint, android.util.AttributeSet] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public boolean c(mv0.e eVar) {
        List list;
        String str;
        int i16;
        double dAbs;
        double d16;
        long j16;
        e();
        ?? r86 = 0;
        String str2 = "MicroMsg.ChattingAnimFrame";
        boolean z16 = false;
        if (eVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingAnimFrame", "egg info is null. ignore.", null);
            return false;
        }
        LinkedList linkedList = eVar.f307210p;
        int size = linkedList.size();
        if (size <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingAnimFrame", "no anim!!!", null);
            return false;
        }
        mv0.h0 h0Var = (mv0.h0) linkedList.get(1 != size ? new Random().nextInt(size) : 0);
        String str3 = getDataEmojiPath() + "/egg/" + h0Var.f307236d;
        if (!com.tencent.mm.vfs.w6.k(str3)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingAnimFrame", "egg file isn't exist. ignore", null);
            return false;
        }
        this.R = eVar;
        setVisibility(0);
        if (c9.e(eVar)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1263, 3);
        }
        int i17 = h0Var.f307238f;
        if (i17 > 0) {
            this.f186571o = i17;
            if (i17 > 60) {
                this.f186571o = 60;
            }
        } else {
            this.f186571o = 30;
        }
        int i18 = h0Var.f307239g;
        if (i18 > 0) {
            this.f186572p = i18;
        } else {
            this.f186572p = 30;
        }
        int i19 = h0Var.f307240h;
        if (i19 > 0) {
            this.f186573q = i19;
        } else {
            this.f186573q = 40;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "Egg viewCount:%d minSize:%d maxSize:%d AnimType:%d reportType:%d", Integer.valueOf(this.f186571o), Integer.valueOf(this.f186572p), Integer.valueOf(this.f186573q), Integer.valueOf(h0Var.f307237e), Integer.valueOf(eVar.f307204g));
        mv0.l lVar = eVar.f307217w;
        if (lVar != null && !com.tencent.mm.sdk.platformtools.x8.K0(lVar.f307264g)) {
            MMPAGView mMPAGView = this.f186566g;
            if (mMPAGView != null) {
                mMPAGView.n();
                removeView(this.f186566g);
            }
            this.f186566g = new MMPAGView(getContext());
            boolean z17 = qy1.d.g().c(new RepairerConfigRfxChatSwitch()) == 1;
            this.f186566g.o(z17);
            String str4 = getDataEmojiPath() + "/egg/" + eVar.f307217w.f307264g;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 49;
            this.f186566g.setPath(str4);
            if (z17) {
                RfxPagFile rfxPagFileLoad = RfxPagFile.Load(str4);
                layoutParams.height = (rfxPagFileLoad.height() * ((ViewGroup) getParent()).getWidth()) / rfxPagFileLoad.width();
            } else {
                PAGFile pAGFileLoad = PAGFile.Load(str4);
                layoutParams.height = (pAGFileLoad.height() * ((ViewGroup) getParent()).getWidth()) / pAGFileLoad.width();
            }
            addView(this.f186566g, 0, layoutParams);
            this.f186566g.g();
        }
        int i26 = this.f186571o;
        if (i26 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingAnimFrame", "count is zero.", null);
        } else {
            int i27 = (int) (i26 * 0.1d);
            ArrayList arrayList = this.f186576t;
            if (arrayList != null) {
                arrayList.clear();
            } else {
                this.f186576t = new ArrayList();
            }
            while (this.f186576t.size() < i27) {
                int iA = (int) a(0.0f, i26);
                if (!this.f186576t.contains(Integer.valueOf(iA))) {
                    this.f186576t.add(Integer.valueOf(iA));
                }
            }
        }
        long jA = 0;
        int i28 = 0;
        while (true) {
            int i29 = this.f186571o;
            list = this.f186564e;
            if (i28 >= i29) {
                break;
            }
            int iB = is4.a.b(getContext(), (int) a(this.f186572p, this.f186573q));
            long j17 = jA + 500;
            int i36 = h0Var.f307237e;
            ArrayList arrayList2 = this.f186576t;
            int i37 = i28;
            w2 w2Var = new w2(this, i36, iB, j17, (arrayList2 == null || !arrayList2.contains(Integer.valueOf(i28))) ? z16 : true);
            MMAnimateView mMAnimateView = new MMAnimateView(getContext(), r86);
            mMAnimateView.setImageFilePath(str3);
            mMAnimateView.setAnimation(w2Var);
            mMAnimateView.setLayerType(2, r86);
            mMAnimateView.setVisibility(4);
            w2Var.f193262f = mMAnimateView;
            int i38 = w2Var.f193260d;
            mMAnimateView.setLayoutParams(new FrameLayout.LayoutParams(i38, i38));
            ((ArrayList) list).add(mMAnimateView);
            int i39 = this.f186565f + 1;
            this.f186565f = i39;
            com.tencent.mm.sdk.platformtools.m2.j(str2, "addView counter++: [%s]. %s", Integer.valueOf(i39), mMAnimateView);
            this.f186563d.addView(mMAnimateView);
            int i46 = h0Var.f307237e;
            int i47 = this.f186571o;
            if (i46 == 2) {
                str = str2;
                i16 = i37;
                if (i16 < 2) {
                    j16 = 800;
                    jA += j16;
                    i28 = i16 + 1;
                    str2 = str;
                    r86 = 0;
                    z16 = false;
                } else {
                    dAbs = Math.abs((i16 - (i47 * 0.5d)) - 5.0d) / (i47 * 3);
                    d16 = 0.01d;
                }
            } else if (i46 != 3) {
                jA = (int) (a(0.0f, 4.0f) * 1000.0f);
                str = str2;
                i16 = i37;
                i28 = i16 + 1;
                str2 = str;
                r86 = 0;
                z16 = false;
            } else {
                i16 = i37;
                str = str2;
                dAbs = Math.abs((i16 - (i47 * 0.5d)) - 5.0d) / (i47 * 6);
                d16 = 0.06d;
            }
            j16 = (long) ((dAbs + d16) * 1000.0d);
            jA += j16;
            i28 = i16 + 1;
            str2 = str;
            r86 = 0;
            z16 = false;
        }
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                if (view != null && (view.getAnimation() instanceof w2)) {
                    w2 w2Var2 = (w2) view.getAnimation();
                    w2Var2.setStartOffset(w2Var2.f193261e);
                    w2Var2.start();
                }
            }
        }
        return true;
    }

    public final void d() {
        MMAnimateView mMAnimateView = this.f186577u;
        if (mMAnimateView == null || !this.Q) {
            return;
        }
        mMAnimateView.y();
        this.f186563d.removeView(this.f186577u);
        this.Q = false;
        this.S = null;
        ValueAnimator valueAnimator = this.M;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.M = null;
        }
        ObjectAnimator objectAnimator = this.T;
        if (objectAnimator != null) {
            objectAnimator.end();
            this.T = null;
        }
        this.f186577u.setRotation(0.0f);
    }

    public void e() {
        List list = this.f186564e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "stop: view: %s, count:%s", Integer.valueOf(((ArrayList) list).size()), Integer.valueOf(this.f186565f));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            MMAnimateView mMAnimateView = (MMAnimateView) it.next();
            mMAnimateView.clearAnimation();
            mMAnimateView.t();
            this.f186563d.removeView(mMAnimateView);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "stop: remove view %s", mMAnimateView);
        }
        ((ArrayList) list).clear();
        d();
        MMPAGView mMPAGView = this.f186566g;
        if (mMPAGView != null) {
            mMPAGView.n();
            removeView(this.f186566g);
            this.f186566g = null;
        }
        this.f186565f = 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "stop: end child count %s", Integer.valueOf(getChildCount()));
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f186568i = getMeasuredHeight();
        this.f186567h = getMeasuredWidth();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = i19 - i17;
        this.f186568i = i26;
        int i27 = i18 - i16;
        this.f186567h = i27;
        int i28 = this.f186569m;
        if (i26 < i28) {
            this.f186574r = true;
            this.f186575s = i28 - i26;
        } else {
            this.f186574r = false;
            this.f186575s = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "onLayout width:%d height:%d isKeyBordUp:%b keyBordHeight:%d", Integer.valueOf(i27), Integer.valueOf(this.f186568i), Boolean.valueOf(this.f186574r), Integer.valueOf(this.f186575s));
    }

    public void setOnLuckyBagClick(x2 x2Var) {
        this.V = x2Var;
    }
}
