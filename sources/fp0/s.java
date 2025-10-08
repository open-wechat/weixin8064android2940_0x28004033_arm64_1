package fp0;

/* loaded from: classes6.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u f232549d;

    /* renamed from: e */
    public final /* synthetic */ gp0.k f232550e;

    /* renamed from: f */
    public final /* synthetic */ int f232551f;

    public s(u uVar, gp0.k kVar, int i16) {
        this.f232549d = uVar;
        this.f232550e = kVar;
        this.f232551f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f232550e.f255116d;
        u uVar = this.f232549d;
        uVar.P(i16);
        u.N(uVar, this.f232551f);
    }
}
