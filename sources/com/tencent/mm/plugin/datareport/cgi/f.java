package com.tencent.mm.plugin.datareport.cgi;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f91276d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f91277e;

    public f(g gVar, q qVar) {
        this.f91277e = gVar;
        this.f91276d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zRemove;
        synchronized (this.f91277e.f91279b) {
            LinkedList linkedList = (LinkedList) this.f91277e.f91281d.get(this.f91276d.f91300b);
            zRemove = (linkedList == null || !linkedList.contains(this.f91276d)) ? false : linkedList.remove(this.f91276d);
            if (x8.L0(linkedList)) {
                this.f91277e.f91281d.remove(this.f91276d.f91300b);
                zRemove = true;
            }
            this.f91276d.hashCode();
            linkedList.size();
            this.f91277e.f91281d.size();
        }
        if (zRemove) {
            g.a(this.f91277e);
        }
    }
}
