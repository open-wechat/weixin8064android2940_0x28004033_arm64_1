package mf1;

/* loaded from: classes13.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f304734d;

    /* renamed from: e */
    public final /* synthetic */ boolean f304735e;

    public e(h hVar, boolean z16) {
        this.f304734d = hVar;
        this.f304735e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f304734d;
        boolean z16 = this.f304735e;
        hVar.f304746e = z16;
        hVar.c().setSpeakerphoneOn(z16);
    }
}
