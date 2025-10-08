package com.tencent.mm.plugin.appbrand.debugger.console;

import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class d0 {

    /* renamed from: a */
    public di5.a f73229a;

    /* renamed from: b */
    public di5.a f73230b;

    /* renamed from: c */
    public final oh5.g f73231c;

    /* renamed from: d */
    public final oh5.g f73232d;

    /* renamed from: e */
    public final oh5.g f73233e;

    /* renamed from: f */
    public final oh5.g f73234f;

    /* renamed from: g */
    public boolean f73235g;

    /* renamed from: h */
    public final oh5.g f73236h;

    public d0(di5.a aVar, di5.a aVar2, int i16, kotlin.jvm.internal.i iVar) {
        aVar = (i16 & 1) != 0 ? null : aVar;
        aVar2 = (i16 & 2) != 0 ? null : aVar2;
        this.f73229a = aVar;
        this.f73230b = aVar2;
        this.f73231c = oh5.h.a(c0.f73227d);
        this.f73232d = oh5.h.a(new x(this));
        this.f73233e = oh5.h.a(new b0(this));
        this.f73234f = oh5.h.a(w.f73293d);
        this.f73236h = oh5.h.a(new y(this));
    }

    public final f0 a() {
        return (f0) ((oh5.n) this.f73236h).getValue();
    }

    public final void b() {
        m2.j("MicroMsg.AppBrand.ConsolePrintPanelFloatWindow", "hide, isShown: " + this.f73235g, null);
        if (this.f73235g) {
            try {
                WindowManager windowManager = (WindowManager) ((oh5.n) this.f73231c).getValue();
                if (windowManager != null) {
                    windowManager.removeView((View) ((oh5.n) this.f73233e).getValue());
                    this.f73235g = false;
                }
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.ConsolePrintPanelFloatWindow", "hide, removeView fail since " + e16, null);
            }
        }
    }
}
