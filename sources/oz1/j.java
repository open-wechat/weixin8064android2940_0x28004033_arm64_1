package oz1;

/* loaded from: classes13.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f323224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f323225e;

    public j(s sVar, float f16) {
        this.f323225e = sVar;
        this.f323224d = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        w63.m mVar = this.f323225e.f323246a;
        if (mVar != null) {
            mVar.e(this.f323224d);
        }
    }
}
