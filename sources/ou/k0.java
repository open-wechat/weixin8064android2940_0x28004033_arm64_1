package ou;

import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BeforeAggressiveCleanCacheEvent f322404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f322405e;

    public k0(BeforeAggressiveCleanCacheEvent beforeAggressiveCleanCacheEvent, o0 o0Var) {
        this.f322404d = beforeAggressiveCleanCacheEvent;
        this.f322405e = o0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BeforeAggressiveCleanCacheEvent beforeAggressiveCleanCacheEvent = this.f322404d;
        boolean z16 = (beforeAggressiveCleanCacheEvent.f51346g.f213888a & 1) != 0;
        boolean z17 = com.tencent.mm.storage.i1.f183474d;
        o0 o0Var = this.f322405e;
        m2.j(o0Var.Ra(), "hy: received clean event, flag is " + beforeAggressiveCleanCacheEvent.f51346g.f213888a + ", is system " + z16 + ", is biz attached to engine " + z17, null);
        if (!z16 || z17) {
            return;
        }
        o0Var.ma(4);
    }
}
