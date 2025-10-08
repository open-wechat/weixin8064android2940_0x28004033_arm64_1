package cv;

/* loaded from: classes8.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f206324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206325e;

    public t(u uVar, int i16) {
        this.f206324d = uVar;
        this.f206325e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.biz.e eVar = this.f206324d.f206331a;
        if (eVar != null) {
            eVar.j(this.f206325e);
        }
    }
}
