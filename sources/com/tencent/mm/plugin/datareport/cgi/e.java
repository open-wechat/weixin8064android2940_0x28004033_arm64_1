package com.tencent.mm.plugin.datareport.cgi;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f91274d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f91275e;

    public e(g gVar, q qVar) {
        this.f91275e = gVar;
        this.f91274d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f91275e.f91279b) {
            LinkedList linkedList = (LinkedList) this.f91275e.f91281d.get(this.f91274d.f91300b);
            if (linkedList == null) {
                linkedList = new LinkedList();
                this.f91275e.f91281d.put(this.f91274d.f91300b, linkedList);
            }
            if (!linkedList.contains(this.f91274d)) {
                linkedList.add(this.f91274d);
            }
            if (linkedList.size() >= 50) {
                int size = linkedList.size() - 50;
                for (int i16 = 0; i16 <= size; i16++) {
                    linkedList.remove(i16);
                }
            }
            m2.j("MicroMsg.SDKCGIReport.CollectLogic", "setUnReqSvrItem [%s] array[%d] map[%d]", Integer.valueOf(this.f91274d.hashCode()), Integer.valueOf(linkedList.size()), Integer.valueOf(this.f91275e.f91281d.size()));
        }
        g.a(this.f91275e);
    }
}
