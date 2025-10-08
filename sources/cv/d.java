package cv;

/* loaded from: classes12.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f206196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206197e;

    public d(q qVar, int i16) {
        this.f206196d = qVar;
        this.f206197e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.c cVar = this.f206196d.f206304a;
        if (cVar != null) {
            cVar.J(this.f206197e);
        }
    }
}
