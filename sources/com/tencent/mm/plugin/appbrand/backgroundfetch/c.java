package com.tencent.mm.plugin.appbrand.backgroundfetch;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f72389d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f72390e;

    public c(String str, String str2) {
        this.f72389d = str;
        this.f72390e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        HashMap map = new HashMap();
        map.put(this.f72389d, this.f72390e);
        h.a(map, new t0());
    }
}
