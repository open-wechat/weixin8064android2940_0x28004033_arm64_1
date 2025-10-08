package cv;

/* loaded from: classes12.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f206217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206218e;

    public g(q qVar, int i16) {
        this.f206217d = qVar;
        this.f206218e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.c cVar = this.f206217d.f206304a;
        if (cVar != null) {
            cVar.Q(this.f206218e);
        }
    }
}
