package cv;

/* loaded from: classes12.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f206201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206202e;

    public e(q qVar, int i16) {
        this.f206201d = qVar;
        this.f206202e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.c cVar = this.f206201d.f206304a;
        if (cVar != null) {
            cVar.s(this.f206202e);
        }
    }
}
