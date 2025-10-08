package com.tencent.mm.plugin.appbrand.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import rd5.t0;

/* loaded from: classes8.dex */
public class q extends FrameLayout {

    /* renamed from: m */
    public static final LinkedList f86597m = new LinkedList();

    /* renamed from: d */
    public final com.tencent.mm.plugin.appbrand.profile.a f86598d;

    /* renamed from: e */
    public final p f86599e;

    /* renamed from: f */
    public f0 f86600f;

    /* renamed from: g */
    public boolean f86601g;

    /* renamed from: h */
    public View f86602h;

    /* renamed from: i */
    public final Set f86603i;

    public q(Context context) {
        super((context == null || context.getApplicationContext() == null) ? a3.f181960a : context.getApplicationContext());
        this.f86599e = new p(this);
        this.f86600f = null;
        this.f86603i = new HashSet();
        setWillNotDraw(false);
        this.f86598d = (com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true);
    }

    public void a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (!s4.a()) {
            ((t0) t0.f344539d).B(new n(this, runnable));
        } else if (getAnimation() == null) {
            runnable.run();
        } else {
            ((HashSet) this.f86603i).add(runnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws Exception {
        if (willNotDraw()) {
            return;
        }
        try {
            super.dispatchDraw(canvas);
        } catch (Exception e16) {
            m2.n("Luggage.WXA.AppBrandRuntimeFrameLayout", e16, "", new Object[0]);
            boolean z16 = e16 instanceof NullPointerException;
            com.tencent.mm.plugin.appbrand.profile.a aVar = this.f86598d;
            if (z16) {
                ((q91.c) aVar).c(1088L, 0L, 1L, false);
                throw e16;
            }
            ((q91.c) aVar).c(1088L, 1L, 1L, false);
            throw e16;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View view;
        return (!this.f86601g || (view = this.f86602h) == null) ? super.dispatchTouchEvent(motionEvent) : view.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Set set = this.f86603i;
        Iterator it = ((HashSet) set).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((HashSet) set).clear();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Context context = getContext();
        p pVar = this.f86599e;
        o oVar = pVar.f86520a;
        if (oVar != null) {
            float[] fArrA = oVar.a(context);
            Rect rect = pVar.f86521b;
            rect.setEmpty();
            pVar.f86524e.getGlobalVisibleRect(rect);
            RectF rectF = new RectF(0.0f, 0.0f, rect.right - rect.left, rect.bottom - rect.top);
            RectF rectF2 = pVar.f86522c;
            rectF2.setEmpty();
            rectF2.left = 0.0f;
            rectF2.top = 0.0f;
            rectF2.right = rect.right - rect.left;
            rectF2.bottom = rect.bottom - rect.top;
            Path path = pVar.f86523d;
            path.rewind();
            path.addRoundRect(rectF, fArrA, Path.Direction.CW);
            path.close();
            canvas.clipPath(path);
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        f0 f0Var = this.f86600f;
        if (f0Var != null) {
            f0Var.o(i16, i17, i18, i19);
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m2.j("Luggage.WXA.AppBrandRuntimeFrameLayout", "onViewRemoved %s", view);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        Log.getStackTraceString(new Throwable());
        super.removeAllViews();
    }

    public void setRoundCornerProvider(o oVar) {
        this.f86599e.f86520a = oVar;
    }

    public void setWxaHalfScreenGestureController(f0 f0Var) {
        this.f86600f = f0Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }
}
