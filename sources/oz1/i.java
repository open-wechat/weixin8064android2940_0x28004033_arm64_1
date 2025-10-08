package oz1;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f323222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f323223e;

    public i(s sVar, int i16) {
        this.f323223e = sVar;
        this.f323222d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        w63.m mVar = this.f323223e.f323246a;
        if (mVar != null) {
            mVar.i(this.f323222d);
        }
    }
}
