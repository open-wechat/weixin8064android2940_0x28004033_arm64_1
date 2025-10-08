package com.tencent.mm.plugin.appbrand.debugger.console;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes6.dex */
public final class l implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final int f73256d;

    /* renamed from: e, reason: collision with root package name */
    public final PointF f73257e = new PointF();

    /* renamed from: f, reason: collision with root package name */
    public boolean f73258f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f73259g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o f73260h;

    public l(p pVar, o oVar) {
        this.f73259g = pVar;
        this.f73260h = oVar;
        this.f73256d = ViewConfiguration.get(pVar.getContext()).getScaledTouchSlop();
    }

    public final boolean a(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX();
        PointF pointF = this.f73257e;
        float fAbs = Math.abs(rawX - pointF.x);
        int i16 = this.f73256d;
        return fAbs > ((float) i16) || Math.abs(motionEvent.getRawY() - pointF.y) > ((float) i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00fc  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.debugger.console.l.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
