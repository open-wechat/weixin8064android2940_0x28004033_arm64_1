package nx0;

/* loaded from: classes7.dex */
public final class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mx0.w f315003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f315004e;

    public a1(mx0.w wVar, String str) {
        this.f315003d = wVar;
        this.f315004e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mx0.w wVar = this.f315003d;
        if (wVar != null) {
            wVar.b(this.f315004e);
        }
    }
}
