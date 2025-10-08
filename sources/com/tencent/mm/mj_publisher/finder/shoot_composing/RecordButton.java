package com.tencent.mm.mj_publisher.finder.shoot_composing;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import di5.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import xq0.a0;
import xq0.b0;
import xq0.ba;
import xq0.c3;
import xq0.z2;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0004\b\u001e\u0010\u001fB#\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u0010 \u001a\u00020\u000f\u00a2\u0006\u0004\b\u001e\u0010!J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u000bJ\u0010\u0010\u000e\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\rJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0002J\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000fJ\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\u0019\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/RecordButton;", "Landroid/widget/FrameLayout;", "", "enable", "Loh5/f0;", "setTouchEnable", "isTapToAutoRecord", "setIsTapToAutoRecord", "Lxq0/a0;", "callback", "setLongPressCallback", "Lxq0/b0;", "setLongPressScrollCallback", "Lxq0/ba;", "setSimpleTapCallback", "", "color", "setInnerViewColor", "showCircularProgressBar", "setShowCircularProgressBar", "duration", "setRecordMaxDuration", "setEnableCallback", "Lkotlin/Function0;", "interceptor", "setRecordInterceptor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RecordButton extends FrameLayout {
    public static final /* synthetic */ int G = 0;
    public long A;
    public boolean B;
    public boolean C;
    public boolean D;
    public a E;
    public boolean F;

    /* renamed from: d */
    public View f65416d;

    /* renamed from: e */
    public View f65417e;

    /* renamed from: f */
    public View f65418f;

    /* renamed from: g */
    public RecordButtonCircularProgressBar f65419g;

    /* renamed from: h */
    public RecordButtonCircularCustomProgressBar f65420h;

    /* renamed from: i */
    public a0 f65421i;

    /* renamed from: m */
    public ba f65422m;

    /* renamed from: n */
    public final x0 f65423n;

    /* renamed from: o */
    public q2 f65424o;

    /* renamed from: p */
    public boolean f65425p;

    /* renamed from: q */
    public boolean f65426q;

    /* renamed from: r */
    public ViewPropertyAnimator f65427r;

    /* renamed from: s */
    public ViewPropertyAnimator f65428s;

    /* renamed from: t */
    public ViewPropertyAnimator f65429t;

    /* renamed from: u */
    public ViewPropertyAnimator f65430u;

    /* renamed from: v */
    public ViewPropertyAnimator f65431v;

    /* renamed from: w */
    public float f65432w;

    /* renamed from: x */
    public int f65433x;

    /* renamed from: y */
    public int f65434y;

    /* renamed from: z */
    public long f65435z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f65423n = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
        this.f65425p = true;
        this.f65432w = -1.0f;
        this.B = true;
        this.C = true;
        this.F = true;
        d();
    }

    public static final void a(RecordButton recordButton, boolean z16) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimator = recordButton.f65428s;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator2 = null;
        recordButton.f65428s = null;
        View view = recordButton.f65416d;
        if (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null) {
            viewPropertyAnimatorAnimate = null;
        } else {
            viewPropertyAnimatorAnimate.scaleX(0.5f);
            viewPropertyAnimatorAnimate.scaleY(0.5f);
            viewPropertyAnimatorAnimate.setDuration(50L);
            viewPropertyAnimatorAnimate.start();
        }
        recordButton.f65428s = viewPropertyAnimatorAnimate;
        View view2 = recordButton.f65417e;
        if (view2 != null && (viewPropertyAnimatorAnimate2 = view2.animate()) != null) {
            viewPropertyAnimatorAnimate2.scaleX(1.35f);
            viewPropertyAnimatorAnimate2.scaleY(1.35f);
            viewPropertyAnimatorAnimate2.alpha(0.0f);
            viewPropertyAnimatorAnimate2.setDuration(50L);
            viewPropertyAnimatorAnimate2.setListener(new z2(recordButton, z16, viewPropertyAnimatorAnimate2));
            viewPropertyAnimatorAnimate2.start();
            viewPropertyAnimator2 = viewPropertyAnimatorAnimate2;
        }
        recordButton.f65429t = viewPropertyAnimator2;
    }

    public final void b() {
        m2.j("MicroMsg.RecordButton", "cancelAllAni", null);
        ViewPropertyAnimator viewPropertyAnimator = this.f65428s;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.f65428s = null;
        ViewPropertyAnimator viewPropertyAnimator2 = this.f65427r;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
        this.f65427r = null;
        ViewPropertyAnimator viewPropertyAnimator3 = this.f65430u;
        if (viewPropertyAnimator3 != null) {
            viewPropertyAnimator3.cancel();
        }
        this.f65430u = null;
        ViewPropertyAnimator viewPropertyAnimator4 = this.f65429t;
        if (viewPropertyAnimator4 != null) {
            viewPropertyAnimator4.cancel();
        }
        this.f65429t = null;
        ViewPropertyAnimator viewPropertyAnimator5 = this.f65431v;
        if (viewPropertyAnimator5 != null) {
            viewPropertyAnimator5.cancel();
        }
        this.f65431v = null;
    }

    public final void c() {
        m2.j("MicroMsg.RecordButton", "cancelAllDelayJob", null);
        q2 q2Var = this.f65424o;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f65424o = null;
    }

    public final void d() {
        m2.j("MicroMsg.RecordButton", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        ad.b(getContext()).inflate(R.layout.ddd, (ViewGroup) this, true);
        this.f65416d = findViewById(R.id.hd2);
        this.f65417e = findViewById(R.id.kn_);
        this.f65418f = findViewById(R.id.lbl);
        this.f65420h = (RecordButtonCircularCustomProgressBar) findViewById(R.id.bwq);
        this.f65419g = (RecordButtonCircularProgressBar) findViewById(R.id.bwr);
    }

    public final void e() {
        m2.j("MicroMsg.RecordButton", "resetCircularProgressBar", null);
        RecordButtonCircularCustomProgressBar recordButtonCircularCustomProgressBar = this.f65420h;
        if (recordButtonCircularCustomProgressBar != null) {
            recordButtonCircularCustomProgressBar.setVisibility(8);
        }
        RecordButtonCircularProgressBar recordButtonCircularProgressBar = this.f65419g;
        if (recordButtonCircularProgressBar != null) {
            recordButtonCircularProgressBar.setVisibility(8);
        }
        RecordButtonCircularProgressBar recordButtonCircularProgressBar2 = this.f65419g;
        if (recordButtonCircularProgressBar2 != null) {
            recordButtonCircularProgressBar2.f65449m = 0.0f;
            recordButtonCircularProgressBar2.invalidate();
        }
        RecordButtonCircularProgressBar recordButtonCircularProgressBar3 = this.f65419g;
        if (recordButtonCircularProgressBar3 != null) {
            m2.j("MicroMsg.RecordButtonCircularProgressBar", "reset", null);
            recordButtonCircularProgressBar3.f65450n = 100.0f;
            recordButtonCircularProgressBar3.f65449m = 0.0f;
            recordButtonCircularProgressBar3.invalidate();
        }
    }

    public final void f() {
        setVisibility(8);
        View view = this.f65416d;
        if (view != null) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        View view2 = this.f65417e;
        if (view2 != null) {
            view2.setScaleX(1.0f);
            view2.setScaleY(1.0f);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/RecordButton", "resetWithoutAni", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/shoot_composing/RecordButton", "resetWithoutAni", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        e();
        this.f65426q = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0098  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButton.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setEnableCallback(boolean z16) {
        m2.j("MicroMsg.RecordButton", "setEnableCallback, " + z16, null);
        this.C = z16;
    }

    public final void setInnerViewColor(int i16) {
        View view = this.f65416d;
        if (view != null) {
            view.post(new c3(this, i16));
        }
    }

    public final void setIsTapToAutoRecord(boolean z16) {
        m2.j("MicroMsg.RecordButton", "setIsTapToAutoRecord >> " + z16, null);
        this.D = z16;
    }

    public final void setLongPressCallback(a0 callback) {
        o.g(callback, "callback");
        m2.j("MicroMsg.RecordButton", "setLongPressCallback", null);
        this.f65421i = callback;
    }

    public final void setLongPressScrollCallback(b0 callback) {
        o.g(callback, "callback");
        m2.j("MicroMsg.RecordButton", "setLongPressScrollCallback", null);
    }

    public final void setRecordInterceptor(a interceptor) {
        o.g(interceptor, "interceptor");
        this.E = interceptor;
    }

    public final void setRecordMaxDuration(int i16) {
        m2.j("MicroMsg.RecordButton", "setRecordMaxDuration >> " + i16, null);
        this.f65434y = i16;
    }

    public final void setShowCircularProgressBar(boolean z16) {
        this.F = z16;
    }

    public final void setSimpleTapCallback(ba baVar) {
        m2.j("MicroMsg.RecordButton", "setSingleTapCallback", null);
        this.f65422m = baVar;
    }

    public final void setTouchEnable(boolean z16) {
        m2.j("MicroMsg.RecordButton", "setTouchEnable >> " + z16, null);
        this.f65425p = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f65423n = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
        this.f65425p = true;
        this.f65432w = -1.0f;
        this.B = true;
        this.C = true;
        this.F = true;
        d();
    }
}
