package cv;

/* loaded from: classes12.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f206208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206209e;

    public f(q qVar, int i16) {
        this.f206208d = qVar;
        this.f206209e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.c cVar = this.f206208d.f206304a;
        if (cVar != null) {
            cVar.y(this.f206209e);
        }
    }
}
