package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes8.dex */
public class e3 implements wd1.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kb1.z f74982a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.auth.entity.m0 f74983b;

    public e3(f3 f3Var, kb1.z zVar, com.tencent.mm.plugin.appbrand.jsapi.auth.entity.m0 m0Var) {
        this.f74982a = zVar;
        this.f74983b = m0Var;
    }

    @Override // wd1.j1
    public void a(View view, wd1.h1 h1Var, int i16) throws Resources.NotFoundException {
        MotionEvent lastPointerDownTouchEvent = this.f74982a.getLastPointerDownTouchEvent();
        this.f74983b.b(view, i16, lastPointerDownTouchEvent == null ? 0 : Math.round(lastPointerDownTouchEvent.getRawX()), lastPointerDownTouchEvent != null ? Math.round(lastPointerDownTouchEvent.getRawY()) : 0);
    }
}
