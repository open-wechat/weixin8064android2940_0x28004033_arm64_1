package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes8.dex */
public final class w3 implements wd1.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kb1.z f75304a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.auth.entity.p f75305b;

    public w3(kb1.z zVar, com.tencent.mm.plugin.appbrand.jsapi.auth.entity.p pVar) {
        this.f75304a = zVar;
        this.f75305b = pVar;
    }

    @Override // wd1.j1
    public void a(View v16, wd1.h1 item, int i16) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        MotionEvent lastPointerDownTouchEvent = this.f75304a.getLastPointerDownTouchEvent();
        int iB = lastPointerDownTouchEvent != null ? fi5.d.b(lastPointerDownTouchEvent.getRawX()) : 0;
        int iB2 = lastPointerDownTouchEvent != null ? fi5.d.b(lastPointerDownTouchEvent.getRawY()) : 0;
        com.tencent.mm.plugin.appbrand.jsapi.auth.entity.p pVar = this.f75305b;
        if (pVar != null) {
            pVar.b(v16, i16, iB, iB2);
        }
    }
}
