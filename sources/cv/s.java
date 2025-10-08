package cv;

/* loaded from: classes8.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f206316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206317e;

    public s(u uVar, int i16) {
        this.f206316d = uVar;
        this.f206317e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.e eVar = this.f206316d.f206331a;
        if (eVar != null) {
            eVar.d(this.f206317e);
        }
    }
}
