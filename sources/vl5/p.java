package vl5;

/* loaded from: classes14.dex */
public class p extends ql5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f384529e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f384530f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(z zVar, String str, Object[] objArr, int i16, b bVar) {
        super(str, objArr);
        this.f384530f = zVar;
        this.f384529e = i16;
    }

    @Override // ql5.b
    public void a() {
        this.f384530f.f384560p.getClass();
        synchronized (this.f384530f) {
            this.f384530f.C.remove(Integer.valueOf(this.f384529e));
        }
    }
}
