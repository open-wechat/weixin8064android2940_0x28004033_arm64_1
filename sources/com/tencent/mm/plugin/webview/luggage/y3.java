package com.tencent.mm.plugin.webview.luggage;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes6.dex */
public final class y3 implements el5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s83.a f172682a;

    public y3(s83.a aVar) {
        this.f172682a = aVar;
    }

    @Override // el5.e
    public void a(MotionEvent ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        s83.a aVar = this.f172682a;
        if (aVar != null) {
            aVar.a(ev5);
        }
    }

    @Override // el5.e
    public int b(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageWebViewMultiTaskPageAdapter", "onViewReleased, " + z16, null);
        s83.a aVar = this.f172682a;
        if (aVar != null) {
            return aVar.h(z16);
        }
        return 1;
    }

    @Override // el5.e
    public void c(View view, int i16, int i17) {
    }

    @Override // el5.e
    public void d(int i16, float f16) {
        s83.a aVar = this.f172682a;
        if (aVar != null) {
            aVar.f(f16);
        }
    }

    @Override // el5.e
    public void e(int i16) {
        s83.a aVar = this.f172682a;
        if (aVar != null) {
            aVar.c(1, 0);
        }
    }

    @Override // el5.e
    public void f() {
    }

    @Override // el5.e
    public boolean g() {
        return false;
    }
}
