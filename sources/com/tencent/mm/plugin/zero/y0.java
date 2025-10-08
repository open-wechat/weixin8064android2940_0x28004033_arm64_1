package com.tencent.mm.plugin.zero;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import dv0.f2;
import java.util.concurrent.ConcurrentLinkedQueue;
import nt0.yb;

@cv4.b
/* loaded from: classes10.dex */
public class y0 extends bv4.w implements eo4.f {

    /* renamed from: d, reason: collision with root package name */
    public yb f178477d;

    /* renamed from: e, reason: collision with root package name */
    public volatile f2 f178478e;

    public yb aa() {
        rg0.j1.b().c();
        if (this.f178477d == null) {
            this.f178477d = new yb(new x0(this));
        }
        return this.f178477d;
    }

    public f2 da() {
        rg0.j1.b().c();
        if (this.f178478e == null) {
            synchronized (y0.class) {
                if (this.f178478e == null) {
                    this.f178478e = new f2();
                }
            }
        }
        return this.f178478e;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        if (this.f178478e != null) {
            f2 f2Var = this.f178478e;
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) f2Var.f216304b;
            Integer numValueOf = Integer.valueOf(concurrentLinkedQueue.size());
            ConcurrentLinkedQueue concurrentLinkedQueue2 = (ConcurrentLinkedQueue) f2Var.f216305c;
            m2.j("MicroMsg.SyncService", "clear synclist:%s notify:%s running:%s", numValueOf, Integer.valueOf(concurrentLinkedQueue2.size()), f2Var.f216307e);
            concurrentLinkedQueue.clear();
            concurrentLinkedQueue2.clear();
        }
        yb ybVar = this.f178477d;
        if (ybVar != null) {
            ybVar.b();
        }
    }
}
