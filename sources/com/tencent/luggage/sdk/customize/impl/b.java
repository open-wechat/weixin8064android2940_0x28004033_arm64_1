package com.tencent.luggage.sdk.customize.impl;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import l41.u;

/* loaded from: classes.dex */
public final class b implements u {

    /* renamed from: d, reason: collision with root package name */
    public static final b f28844d = new b();

    /* renamed from: e, reason: collision with root package name */
    public static final ArrayList f28845e = new ArrayList(5);

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f28846f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public static int f28847g;

    @Override // l41.u
    public synchronized int G8() {
        int i16;
        m2.j("MicroMsg.AppBrand.LuggageBLEScanStats", "recordScanStart", null);
        i16 = f28847g;
        f28847g = i16 + 1;
        f28846f.put(Integer.valueOf(i16), new a(i16, SystemClock.elapsedRealtime()));
        return i16;
    }

    @Override // l41.u
    public synchronized void v8(int i16) {
        m2.j("MicroMsg.AppBrand.LuggageBLEScanStats", "recordScanStop, id: " + i16, null);
        a aVar = (a) f28846f.remove(Integer.valueOf(i16));
        if (aVar == null) {
            m2.s("MicroMsg.AppBrand.LuggageBLEScanStats", "recordScanStop, scan is null", null);
            return;
        }
        ArrayList arrayList = f28845e;
        if (arrayList.size() >= 5) {
            arrayList.remove(0);
        }
        arrayList.add(aVar);
    }

    @Override // l41.u
    public synchronized boolean wh() {
        ArrayList arrayList = f28845e;
        if (arrayList.size() < 5) {
            return false;
        }
        return SystemClock.elapsedRealtime() - ((a) arrayList.get(0)).f28843b < 30000;
    }
}
