package h23;

/* loaded from: classes10.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f258455d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f258456e;

    public c(e eVar, String str) {
        this.f258455d = eVar;
        this.f258456e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f258455d;
        if (eVar.f258473k) {
            String word = this.f258456e;
            kotlin.jvm.internal.o.f(word, "$word");
            eVar.d(word);
        }
    }
}
