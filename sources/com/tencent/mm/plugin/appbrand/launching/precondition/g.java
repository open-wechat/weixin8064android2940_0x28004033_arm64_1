package com.tencent.mm.plugin.appbrand.launching.precondition;

import android.os.Looper;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import rd5.t0;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f80116d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f80117e;

    public g(f fVar, AppBrandInitConfigWC appBrandInitConfigWC) {
        this.f80117e = fVar;
        this.f80116d = appBrandInitConfigWC;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            ((t0) t0.f344539d).a(this);
            return;
        }
        try {
            e eVar = this.f80117e.f80109b;
            eVar.f80087f.e(this.f80116d, eVar.f80085d.f80024o);
        } finally {
            this.f80117e.f80109b.f80085d.c();
        }
    }
}
