package com.tencent.mm.plugin.appbrand.page;

import android.view.ViewGroup;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class ic implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pc f81666d;

    public ic(pc pcVar) {
        this.f81666d = pcVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        pc pcVar = this.f81666d;
        ViewGroup viewGroup = pcVar.f81317f;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (g4.a1.b(viewGroup)) {
            ((com.tencent.luggage.sdk.jsapi.component.b) pcVar.F()).q0(new hc(this, viewGroup));
        }
    }
}
