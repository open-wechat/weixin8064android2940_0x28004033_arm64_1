package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.graphics.Rect;
import android.view.MotionEvent;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.xb;
import h21.e2;

/* loaded from: classes8.dex */
public final class n0 implements com.tencent.mm.plugin.appbrand.widget.e0 {

    /* renamed from: a */
    public final k6 f85952a;

    public n0(k6 rt5) {
        kotlin.jvm.internal.o.g(rt5, "rt");
        this.f85952a = rt5;
    }

    public boolean a(MotionEvent ev5) {
        xb xbVar;
        kotlin.jvm.internal.o.g(ev5, "ev");
        k6 k6Var = this.f85952a;
        HalfScreenConfig halfScreenConfig = k6Var.a0().D1;
        kotlin.jvm.internal.o.f(halfScreenConfig, "halfScreenConfig");
        if (!halfScreenConfig.c()) {
            return true;
        }
        if (halfScreenConfig.D != e2.f258156e) {
            return true;
        }
        try {
            xbVar = k6Var.f70464e;
        } catch (Throwable unused) {
        }
        AppBrandRuntime appBrandRuntimeI = xbVar != null ? xbVar.i(k6Var) : null;
        if (appBrandRuntimeI == null) {
            return true;
        }
        cb1.v vVar = appBrandRuntimeI.f70493y;
        vVar.getClass();
        Rect rect = new Rect();
        cb1.i iVar = vVar.f21685c;
        if (iVar != null) {
            iVar.getHitRect(rect);
            return !rect.contains((int) ev5.getX(), (int) ev5.getY());
        }
        kotlin.jvm.internal.o.o("capsuleBarView");
        throw null;
    }
}
