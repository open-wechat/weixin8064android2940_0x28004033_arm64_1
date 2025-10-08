package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class qw implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f103010d;

    public qw(yx yxVar) {
        this.f103010d = yxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yx yxVar = this.f103010d;
        int i16 = yxVar.f105321p;
        if (i16 == 1 || i16 == 4) {
            com.tencent.mm.plugin.finder.extension.reddot.k9 k9Var = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a;
            com.tencent.mm.plugin.finder.extension.reddot.k9.A.observe(yxVar.f105314g, new ow(yxVar));
            com.tencent.mm.plugin.finder.extension.reddot.k9.f99886u.observe(yxVar.f105314g, new pw(yxVar));
        }
    }
}
