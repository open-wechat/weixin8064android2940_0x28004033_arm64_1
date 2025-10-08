package jq3;

import wq4.yf5;

/* loaded from: classes15.dex */
public final /* synthetic */ class a$$b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f282196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yf5 f282197e;

    public /* synthetic */ a$$b(a aVar, yf5 yf5Var) {
        this.f282196d = aVar;
        this.f282197e = yf5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f282196d;
        if (aVar.f282190s) {
            return;
        }
        aVar.f282190s = true;
        aVar.f282185n.a(this.f282197e, 0L, false);
    }
}
