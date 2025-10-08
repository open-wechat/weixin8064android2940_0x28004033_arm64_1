package tg;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f364297d;

    /* renamed from: e */
    public final /* synthetic */ f f364298e;

    public e(String str, f fVar) {
        this.f364297d = str;
        this.f364298e = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zn.a.a(1, "errAccStats", null, null, "mapOverHeat", this.f364297d, String.valueOf(this.f364298e.size()));
    }
}
