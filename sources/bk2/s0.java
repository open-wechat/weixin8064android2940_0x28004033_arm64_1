package bk2;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class s0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f16777d;

    /* renamed from: e, reason: collision with root package name */
    public int f16778e;

    /* renamed from: f, reason: collision with root package name */
    public int f16779f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f16780g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f16781h;

    /* renamed from: i, reason: collision with root package name */
    public int f16782i;

    /* renamed from: m, reason: collision with root package name */
    public int f16783m;

    public s0(WeakReference rDragPlugin) {
        kotlin.jvm.internal.o.g(rDragPlugin, "rDragPlugin");
        this.f16777d = rDragPlugin;
        this.f16781h = oh5.h.a(new r0(this));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z16;
        zj2.o oVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin$ScreenTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        u0 u0Var = (u0) this.f16777d.get();
        if (u0Var == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin$ScreenTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (u0Var.f16791q) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin$ScreenTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        u1 u1Var = (u1) u0Var.W0(u1.class);
        if (u1Var == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin$ScreenTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        boolean z17 = ((zd2.v0) u0Var.P0(zd2.v0.class)).D1;
        if (motionEvent == null) {
            u0Var.s1(0, 0, false);
            ie0.a.i(false, this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin$ScreenTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        ek2.a0 a0Var = u1Var.f16795q;
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = a0Var != null ? a0Var.f221889a : null;
        int iF3 = ((dk2.j) u1Var.P0(dk2.j.class)).F3();
        int i16 = iF3 <= 600 ? iF3 : 600;
        if (finderLiveThumbPlayerProxy == null || iF3 <= 0) {
            this.f16780g = false;
            this.f16782i = 0;
            this.f16783m = 0;
            u0Var.s1(0, 0, false);
            ie0.a.i(false, this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin$ScreenTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f16778e = (int) motionEvent.getX();
            this.f16779f = (int) motionEvent.getY();
            ie0.a.i(true, this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin$ScreenTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
        oh5.g gVar = this.f16781h;
        ViewGroup viewGroup = u0Var.f3734d;
        if (action != 1) {
            if (action != 2) {
                if (action == 3) {
                    z16 = false;
                }
            } else {
                if (motionEvent.getPointerCount() > 1) {
                    u0Var.s1(0, 0, false);
                    ie0.a.i(false, this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin$ScreenTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return false;
                }
                int x16 = (int) motionEvent.getX();
                int y16 = (int) motionEvent.getY();
                if (this.f16780g || (Math.abs((x16 - this.f16778e) / (y16 - this.f16779f)) > 1.0f && Math.abs(x16 - this.f16778e) > ((Number) ((oh5.n) gVar).getValue()).intValue())) {
                    if (!this.f16780g) {
                        this.f16782i = finderLiveThumbPlayerProxy.getCurrentPlaySecond();
                        finderLiveThumbPlayerProxy.pause();
                        y1 y1Var = (y1) u0Var.W0(y1.class);
                        if (y1Var != null) {
                            y1Var.f16814q.setDragging(true);
                        }
                        if (!z17 && (oVar = (zj2.o) u0Var.T0(zj2.o.class)) != null) {
                            oVar.S3(true);
                        }
                        m2.j("ReplayScreenDragLazyPlugin", "onFinderLiveTPProxyTouch: start track move, startTime = " + this.f16782i + " videoTotalTime=" + iF3 + ",maxDragDuration:" + i16, null);
                    }
                    this.f16780g = true;
                    viewGroup.requestDisallowInterceptTouchEvent(true);
                    int iB = this.f16782i + fi5.d.b(((x16 - this.f16778e) / finderLiveThumbPlayerProxy.getWidth()) * i16);
                    this.f16783m = iB < 0 ? 0 : iB;
                    y1 y1Var2 = (y1) u0Var.W0(y1.class);
                    if (y1Var2 != null) {
                        y1Var2.t1(this.f16783m / iF3);
                    }
                    y1 y1Var3 = (y1) u0Var.W0(y1.class);
                    if (y1Var3 != null) {
                        y1Var3.x1(this.f16783m);
                    }
                    u0Var.s1(this.f16783m, iF3, z17);
                    ie0.a.i(true, this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin$ScreenTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return true;
                }
            }
            ie0.a.i(false, this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin$ScreenTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        z16 = false;
        viewGroup.requestDisallowInterceptTouchEvent(z16);
        y1 y1Var4 = (y1) u0Var.W0(y1.class);
        if (y1Var4 != null) {
            y1Var4.f16814q.setDragging(z16);
        }
        zj2.o oVar2 = (zj2.o) u0Var.T0(zj2.o.class);
        if (oVar2 != null) {
            oVar2.Q3();
        }
        if (!this.f16780g) {
            if (Math.abs(motionEvent.getX() - this.f16778e) < ((Number) ((oh5.n) gVar).getValue()).intValue() && Math.abs(motionEvent.getY() - this.f16779f) < ((Number) ((oh5.n) gVar).getValue()).intValue()) {
                m2.j("ReplayScreenDragLazyPlugin", "onFinderLiveTPProxyTouch: performClick", null);
                finderLiveThumbPlayerProxy.performClick();
                u0Var.s1(this.f16783m, iF3, false);
            }
            ie0.a.i(false, this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin$ScreenTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        m2.j("ReplayScreenDragLazyPlugin", "onFinderLiveTPProxyTouch: seek end, target time = " + this.f16783m, null);
        this.f16780g = false;
        this.f16782i = 0;
        u0Var.s1(this.f16783m, iF3, false);
        u1Var.v1(this.f16783m, true);
        this.f16783m = 0;
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayScreenDragLazyPlugin$ScreenTouchListener", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
