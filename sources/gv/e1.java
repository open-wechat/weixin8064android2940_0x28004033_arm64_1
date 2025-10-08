package gv;

import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BeforeAggressiveCleanCacheEvent f256264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f256265e;

    public e1(BeforeAggressiveCleanCacheEvent beforeAggressiveCleanCacheEvent, i1 i1Var) {
        this.f256264d = beforeAggressiveCleanCacheEvent;
        this.f256265e = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BeforeAggressiveCleanCacheEvent beforeAggressiveCleanCacheEvent = this.f256264d;
        boolean z16 = (beforeAggressiveCleanCacheEvent.f51346g.f213888a & 1) != 0;
        boolean z17 = com.tencent.mm.storage.i1.f183474d;
        i1 i1Var = this.f256265e;
        m2.j(i1Var.hb(), "hy: received clean event, flag is " + beforeAggressiveCleanCacheEvent.f51346g.f213888a + ", is system " + z16 + ", is biz attached to engine " + z17, null);
        if (!z16 || z17) {
            return;
        }
        i1Var.sa(4);
    }
}
