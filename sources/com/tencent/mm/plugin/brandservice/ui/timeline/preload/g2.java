package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.sdk.platformtools.r4;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes6.dex */
public final class g2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f88923d;

    public g2(List list) {
        this.f88923d = list;
    }

    @Override // java.lang.Runnable
    public final void run() throws UnknownHostException {
        LinkedList linkedList = new LinkedList();
        for (String str : this.f88923d) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcher", "pre dns:" + InetAddress.getByName(str), null);
                com.tencent.mm.sdk.platformtools.d3 d3Var = rj1.f0.f346480g;
                ((r4) rj1.f0.f346482i.i()).C(str, true);
                linkedList.add(str);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebPrefetcher", "InetAddress Error, " + e16.getMessage(), null);
            }
        }
        int size = linkedList.size();
        oh5.g gVar = vj4.s.f383556a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1200L, 1L, size);
    }
}
