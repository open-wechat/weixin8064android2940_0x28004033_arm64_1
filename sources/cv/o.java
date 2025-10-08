package cv;

/* loaded from: classes12.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f206292d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206293e;

    public o(q qVar, int i16) {
        this.f206292d = qVar;
        this.f206293e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.c cVar = this.f206292d.f206304a;
        if (cVar != null) {
            cVar.t(this.f206293e);
        }
    }
}
