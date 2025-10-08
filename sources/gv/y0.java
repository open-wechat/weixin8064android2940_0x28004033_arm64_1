package gv;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f256354d;

    public y0(i1 i1Var) {
        this.f256354d = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cv.l1 l1Var = cv.l1.f206256a;
        boolean z16 = cv.l1.f206258c;
        i1 i1Var = this.f256354d;
        m2.j(i1Var.hb(), "onEnterBackground biz flutter isDestroyed:" + z16, null);
        if (z16) {
            i1Var.sa(2);
        }
    }
}
