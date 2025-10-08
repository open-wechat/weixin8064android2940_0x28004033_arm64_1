package wm4;

/* loaded from: classes.dex */
public final class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f393777d;

    public h2(int i16) {
        this.f393777d = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).aa(188);
        k2 k2Var = k2.f393808a;
        qw.a aVar = (qw.a) ((rw.r) bv4.n0.c(rw.r.class));
        int i16 = this.f393777d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WaveVideoModelResMgr", "force update subtype " + i16 + " result " + k2Var.d(aVar.fa(188, i16), i16), null);
    }
}
