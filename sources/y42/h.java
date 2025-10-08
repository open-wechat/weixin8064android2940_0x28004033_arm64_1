package y42;

/* loaded from: classes2.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f429542d;

    public h(k kVar) {
        this.f429542d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("BaseJumperEventHandler", "doPreload", null);
        this.f429542d.m();
    }
}
