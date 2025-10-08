package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes6.dex */
public final class t2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f89061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f89062e;

    public t2(long j16, List list) {
        this.f89061d = j16;
        this.f89062e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = x2.f89099c;
        long j16 = this.f89061d;
        if (!map.containsKey(Long.valueOf(j16))) {
            map.put(Long.valueOf(j16), new HashMap());
        }
        for (kl1.b bVar : this.f89062e) {
            HashMap map2 = (HashMap) x2.f89099c.get(Long.valueOf(j16));
            if (map2 != null) {
            }
        }
    }
}
