package com.tencent.mm.plugin.backup.roambackup;

/* loaded from: classes7.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f87553d;

    public z(long j16) {
        this.f87553d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = b.f87146a;
        long j16 = this.f87553d;
        bVar.b(j16);
        ((ut.o1) bv4.n0.c(ut.o1.class)).ma(j16);
        q0.f87256a.c();
    }
}
