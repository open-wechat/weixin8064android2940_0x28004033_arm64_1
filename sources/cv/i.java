package cv;

/* loaded from: classes12.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f206236d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206237e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.mm.biz.b1 f206238f;

    public i(q qVar, int i16, com.tencent.wechat.mm.biz.b1 b1Var) {
        this.f206236d = qVar;
        this.f206237e = i16;
        this.f206238f = b1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.c cVar = this.f206236d.f206304a;
        if (cVar != null) {
            cVar.C(this.f206237e, this.f206238f);
        }
    }
}
