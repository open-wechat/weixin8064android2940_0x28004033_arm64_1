package rt0;

/* loaded from: classes6.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f349404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f349405e;

    public e(f fVar, String str) {
        this.f349405e = fVar;
        this.f349404d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f349405e.f349406a.setMMTitle(this.f349404d);
    }
}
