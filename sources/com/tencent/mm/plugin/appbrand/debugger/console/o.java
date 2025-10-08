package com.tencent.mm.plugin.appbrand.debugger.console;

import android.graphics.Point;
import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public di5.a f73271a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f73272b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f73273c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f73274d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f73275e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f73276f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f73277g;

    public o(di5.a aVar, int i16, kotlin.jvm.internal.i iVar) {
        this.f73271a = (i16 & 1) != 0 ? null : aVar;
        this.f73272b = oh5.h.a(n.f73264d);
        this.f73273c = oh5.h.a(new i(this));
        this.f73274d = oh5.h.a(j.f73252d);
        this.f73275e = oh5.h.a(new m(this));
        this.f73276f = oh5.h.a(new h(this));
    }

    public static final Point a(o oVar) {
        return (Point) ((oh5.n) oVar.f73273c).getValue();
    }

    public final View b() {
        return (View) ((oh5.n) this.f73275e).getValue();
    }

    public final void c() {
        m2.j("MicroMsg.AppBrand.ConsolePrintControlFloatWindow", "hide, isShown: " + this.f73277g, null);
        if (this.f73277g) {
            try {
                WindowManager windowManager = (WindowManager) ((oh5.n) this.f73272b).getValue();
                if (windowManager != null) {
                    windowManager.removeView(b());
                    this.f73277g = false;
                }
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.ConsolePrintControlFloatWindow", "hide, removeView fail since " + e16, null);
            }
        }
    }

    public final void d() {
        m2.j("MicroMsg.AppBrand.ConsolePrintControlFloatWindow", "show, isShown: " + this.f73277g, null);
        if (this.f73277g) {
            return;
        }
        try {
            WindowManager windowManager = (WindowManager) ((oh5.n) this.f73272b).getValue();
            if (windowManager != null) {
                windowManager.addView(b(), (WindowManager.LayoutParams) ((oh5.n) this.f73276f).getValue());
                this.f73277g = true;
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.ConsolePrintControlFloatWindow", "show, addView fail since " + e16, null);
        }
    }
}
