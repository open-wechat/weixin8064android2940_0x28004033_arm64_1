package cv;

/* loaded from: classes12.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f206176d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206177e;

    public b(q qVar, int i16) {
        this.f206176d = qVar;
        this.f206177e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.c cVar = this.f206176d.f206304a;
        if (cVar != null) {
            cVar.K(this.f206177e);
        }
    }
}
