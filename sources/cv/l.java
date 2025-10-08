package cv;

/* loaded from: classes12.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f206253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206254e;

    public l(q qVar, int i16) {
        this.f206253d = qVar;
        this.f206254e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.c cVar = this.f206253d.f206304a;
        if (cVar != null) {
            cVar.i(this.f206254e);
        }
    }
}
