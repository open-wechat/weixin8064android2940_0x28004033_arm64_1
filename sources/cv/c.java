package cv;

/* loaded from: classes12.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f206189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206190e;

    public c(q qVar, int i16) {
        this.f206189d = qVar;
        this.f206190e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.c cVar = this.f206189d.f206304a;
        if (cVar != null) {
            cVar.R(this.f206190e);
        }
    }
}
