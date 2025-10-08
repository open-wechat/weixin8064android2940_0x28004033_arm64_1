package com.tencent.mm.plugin.appbrand.jsapi;

import android.util.SparseLongArray;
import java.util.Map;

/* loaded from: classes5.dex */
public final class re {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f77984a = oh5.h.a(qe.f77976d);

    /* renamed from: b, reason: collision with root package name */
    public boolean f77985b = true;

    /* renamed from: c, reason: collision with root package name */
    public final SparseLongArray f77986c = new SparseLongArray();

    public final synchronized void a(int i16, String apiName) {
        kotlin.jvm.internal.o.g(apiName, "apiName");
        if (this.f77985b) {
            return;
        }
        long j16 = this.f77986c.get(i16, -1L);
        if (j16 >= 0) {
            b(apiName, System.currentTimeMillis() - j16);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("Luggage.JsInvokeCostManager", "get startTime fail, id:" + i16, null);
    }

    public final synchronized void b(String apiName, long j16) {
        kotlin.jvm.internal.o.g(apiName, "apiName");
        if (this.f77985b) {
            return;
        }
        pe peVar = (pe) ((Map) ((oh5.n) this.f77984a).getValue()).get(apiName);
        if (peVar == null) {
            ((Map) ((oh5.n) this.f77984a).getValue()).put(apiName, new pe(1, j16));
        } else {
            peVar.f77822a++;
            peVar.f77823b += j16;
        }
    }
}
