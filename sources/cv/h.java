package cv;

/* loaded from: classes12.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f206231d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206232e;

    public h(q qVar, int i16) {
        this.f206231d = qVar;
        this.f206232e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.c cVar = this.f206231d.f206304a;
        if (cVar != null) {
            cVar.V(this.f206232e);
        }
    }
}
