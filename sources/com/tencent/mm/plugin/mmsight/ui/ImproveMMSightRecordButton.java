package com.tencent.mm.plugin.mmsight.ui;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\b\u001b\u0010\u001cB#\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001d\u001a\u00020\u000f\u00a2\u0006\u0004\b\u001b\u0010\u001eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\tJ\u0010\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000fJ\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton;", "Landroid/widget/FrameLayout;", "", "enable", "Loh5/f0;", "setTouchEnable", "Lcom/tencent/mm/plugin/mmsight/ui/r;", "callback", "setLongPressCallback", "Lcom/tencent/mm/plugin/mmsight/ui/s;", "setLongPressScrollCallback", "Lcom/tencent/mm/plugin/mmsight/ui/u3;", "setSimpleTapCallback", "Lcom/tencent/mm/plugin/mmsight/ui/c;", "setDelayCountDownCallback", "", "visible", "setProgressBarVisible", "color", "setInnerViewColor", "duration", "setRecordMaxDuration", "setEnableCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mmsightui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ImproveMMSightRecordButton extends FrameLayout {
    public static final /* synthetic */ int L = 0;
    public float A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public b2 F;
    public long G;
    public long H;
    public boolean I;

    /* renamed from: J */
    public boolean f140344J;
    public int K;

    /* renamed from: d */
    public View f140345d;

    /* renamed from: e */
    public View f140346e;

    /* renamed from: f */
    public ImproveMMSightCircularProgressBar f140347f;

    /* renamed from: g */
    public ImproveMMSightCircularCustomProgressBar f140348g;

    /* renamed from: h */
    public TextView f140349h;

    /* renamed from: i */
    public View f140350i;

    /* renamed from: m */
    public View f140351m;

    /* renamed from: n */
    public r f140352n;

    /* renamed from: o */
    public s f140353o;

    /* renamed from: p */
    public u3 f140354p;

    /* renamed from: q */
    public c f140355q;

    /* renamed from: r */
    public final kotlinx.coroutines.x0 f140356r;

    /* renamed from: s */
    public kotlinx.coroutines.q2 f140357s;

    /* renamed from: t */
    public boolean f140358t;

    /* renamed from: u */
    public boolean f140359u;

    /* renamed from: v */
    public ViewPropertyAnimator f140360v;

    /* renamed from: w */
    public ViewPropertyAnimator f140361w;

    /* renamed from: x */
    public ViewPropertyAnimator f140362x;

    /* renamed from: y */
    public ViewPropertyAnimator f140363y;

    /* renamed from: z */
    public ViewPropertyAnimator f140364z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveMMSightRecordButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f140356r = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));
        this.f140358t = true;
        this.A = -1.0f;
        this.I = true;
        this.f140344J = true;
        this.K = 1;
        c();
    }

    public static final void a(ImproveMMSightRecordButton improveMMSightRecordButton, boolean z16) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimator = improveMMSightRecordButton.f140361w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator2 = null;
        improveMMSightRecordButton.f140361w = null;
        View view = improveMMSightRecordButton.f140345d;
        if (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null) {
            viewPropertyAnimatorAnimate = null;
        } else {
            viewPropertyAnimatorAnimate.scaleX(0.5f);
            viewPropertyAnimatorAnimate.scaleY(0.5f);
            viewPropertyAnimatorAnimate.setDuration(50L);
            viewPropertyAnimatorAnimate.start();
        }
        improveMMSightRecordButton.f140361w = viewPropertyAnimatorAnimate;
        TextView textView = improveMMSightRecordButton.f140349h;
        if (textView != null && textView.getVisibility() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "when in record waiting and user go to longPress", null);
            TextView textView2 = improveMMSightRecordButton.f140349h;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        View view2 = improveMMSightRecordButton.f140346e;
        if (view2 != null && (viewPropertyAnimatorAnimate2 = view2.animate()) != null) {
            viewPropertyAnimatorAnimate2.scaleX(1.35f);
            viewPropertyAnimatorAnimate2.scaleY(1.35f);
            viewPropertyAnimatorAnimate2.alpha(0.0f);
            viewPropertyAnimatorAnimate2.setDuration(50L);
            viewPropertyAnimatorAnimate2.setListener(new h(improveMMSightRecordButton, z16, viewPropertyAnimatorAnimate2));
            viewPropertyAnimatorAnimate2.start();
            viewPropertyAnimator2 = viewPropertyAnimatorAnimate2;
        }
        improveMMSightRecordButton.f140362x = viewPropertyAnimator2;
    }

    public final void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "changeToRecordDelayWaiting", null);
        View view = this.f140350i;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton", "changeToRecordDelayWaiting", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton", "changeToRecordDelayWaiting", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = this.f140349h;
        if (textView != null) {
            textView.setVisibility(0);
        }
        View view2 = this.f140345d;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton", "changeToRecordDelayWaiting", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton", "changeToRecordDelayWaiting", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.K = 3;
    }

    public final void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        ad.b(getContext()).inflate(R.layout.bkx, (ViewGroup) this, true);
        this.f140345d = findViewById(R.id.hd2);
        this.f140346e = findViewById(R.id.kn_);
        this.f140348g = (ImproveMMSightCircularCustomProgressBar) findViewById(R.id.bwq);
        this.f140347f = (ImproveMMSightCircularProgressBar) findViewById(R.id.bwr);
        this.f140349h = (TextView) findViewById(R.id.csx);
        this.f140350i = findViewById(R.id.csi);
        this.f140351m = findViewById(R.id.bdy);
    }

    public final void d(AnimatorListenerAdapter animatorListenerAdapter) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimator = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "playReverseAni >> " + this.f140359u, null);
        ViewPropertyAnimator viewPropertyAnimator2 = this.f140363y;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
        this.f140363y = null;
        View view = this.f140345d;
        if (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null) {
            viewPropertyAnimatorAnimate = null;
        } else {
            viewPropertyAnimatorAnimate.scaleX(1.0f);
            viewPropertyAnimatorAnimate.scaleY(1.0f);
            viewPropertyAnimatorAnimate.setDuration(50L);
            if (!this.f140359u) {
                viewPropertyAnimatorAnimate.setListener(new i(animatorListenerAdapter, viewPropertyAnimatorAnimate));
            }
            viewPropertyAnimatorAnimate.start();
        }
        this.f140363y = viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimator3 = this.f140364z;
        if (viewPropertyAnimator3 != null) {
            viewPropertyAnimator3.cancel();
        }
        this.f140364z = null;
        View view2 = this.f140346e;
        if (view2 != null && (viewPropertyAnimatorAnimate2 = view2.animate()) != null) {
            viewPropertyAnimatorAnimate2.scaleX(1.0f);
            viewPropertyAnimatorAnimate2.scaleY(1.0f);
            viewPropertyAnimatorAnimate2.alpha(1.0f);
            if (this.f140359u) {
                viewPropertyAnimatorAnimate2.setListener(new j(animatorListenerAdapter, viewPropertyAnimatorAnimate2));
            }
            viewPropertyAnimatorAnimate2.setDuration(50L);
            viewPropertyAnimatorAnimate2.start();
            viewPropertyAnimator = viewPropertyAnimatorAnimate2;
        }
        this.f140364z = viewPropertyAnimator;
    }

    public final void e() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "resetCircularProgressBar", null);
        ImproveMMSightCircularCustomProgressBar improveMMSightCircularCustomProgressBar = this.f140348g;
        if (improveMMSightCircularCustomProgressBar != null) {
            improveMMSightCircularCustomProgressBar.setVisibility(8);
        }
        ImproveMMSightCircularProgressBar improveMMSightCircularProgressBar = this.f140347f;
        if (improveMMSightCircularProgressBar != null) {
            improveMMSightCircularProgressBar.setVisibility(8);
        }
        ImproveMMSightCircularProgressBar improveMMSightCircularProgressBar2 = this.f140347f;
        if (improveMMSightCircularProgressBar2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightCircularProgressBar", "reset", null);
            q qVar = improveMMSightCircularProgressBar2.f140343r;
            if (qVar != null) {
                qVar.f140605j = false;
                kotlinx.coroutines.q2 q2Var = qVar.f140599d;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                qVar.f140599d = null;
                qVar.f140602g = 0L;
                qVar.f140606k = null;
            }
            improveMMSightCircularProgressBar2.f140343r = null;
            improveMMSightCircularProgressBar2.f140340o = 100.0f;
            improveMMSightCircularProgressBar2.f140339n = 0.0f;
            improveMMSightCircularProgressBar2.f140341p = 0.0f;
            improveMMSightCircularProgressBar2.f140338m = null;
            improveMMSightCircularProgressBar2.invalidate();
        }
    }

    public final void f() {
        setVisibility(8);
        View view = this.f140345d;
        if (view != null) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        View view2 = this.f140346e;
        if (view2 != null) {
            view2.setScaleX(1.0f);
            view2.setScaleY(1.0f);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton", "resetWithoutAni", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton", "resetWithoutAni", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        e();
        this.f140359u = false;
    }

    public final void g(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "setRecordMode >> " + i16 + ", " + i17, null);
        this.K = i16;
        if (i16 != 1) {
            if (i16 != 3) {
                return;
            }
            TextView textView = this.f140349h;
            if (textView != null) {
                textView.setText(String.valueOf(i17));
            }
            b();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "changeToRecordDelayNormal", null);
        this.K = 1;
        TextView textView2 = this.f140349h;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x00e5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 680
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mmsight.ui.ImproveMMSightRecordButton.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setDelayCountDownCallback(c callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "setDelayCountDownCallback", null);
        this.f140355q = callback;
    }

    public final void setEnableCallback(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "setEnableCallback, " + z16, null);
        this.f140344J = z16;
    }

    public final void setInnerViewColor(int i16) {
        View view = this.f140345d;
        if (view != null) {
            view.post(new k(this, i16));
        }
    }

    public final void setLongPressCallback(r callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "setLongPressCallback", null);
        this.f140352n = callback;
    }

    public final void setLongPressScrollCallback(s callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "setLongPressScrollCallback", null);
        this.f140353o = callback;
    }

    public final void setProgressBarVisible(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "setProgressBarVisible >> " + i16, null);
        View view = this.f140351m;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton", "setProgressBarVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton", "setProgressBarVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f140345d;
        if (view2 == null) {
            return;
        }
        int i17 = i16 == 0 ? 4 : 0;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton", "setProgressBarVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton", "setProgressBarVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void setRecordMaxDuration(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "setRecordMaxDuration >> " + i16, null);
        this.E = i16;
    }

    public final void setSimpleTapCallback(u3 u3Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "setSingleTapCallback", null);
        this.f140354p = u3Var;
    }

    public final void setTouchEnable(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "setTouchEnable >> " + z16, null);
        this.f140358t = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveMMSightRecordButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f140356r = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));
        this.f140358t = true;
        this.A = -1.0f;
        this.I = true;
        this.f140344J = true;
        this.K = 1;
        c();
    }
}
