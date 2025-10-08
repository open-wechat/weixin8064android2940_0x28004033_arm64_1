package cv;

/* loaded from: classes8.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f206309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206310e;

    public r(u uVar, int i16) {
        this.f206309d = uVar;
        this.f206310e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.e eVar = this.f206309d.f206331a;
        if (eVar != null) {
            eVar.D(this.f206310e);
        }
    }
}
