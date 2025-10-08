package cv;

/* loaded from: classes12.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f206279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206280e;

    public n(q qVar, int i16) {
        this.f206279d = qVar;
        this.f206280e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.c cVar = this.f206279d.f206304a;
        if (cVar != null) {
            cVar.t(this.f206280e);
        }
    }
}
