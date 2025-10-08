package tg;

/* loaded from: classes7.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f364293d;

    /* renamed from: e */
    public final /* synthetic */ d f364294e;

    public c(String str, d dVar) {
        this.f364293d = str;
        this.f364294e = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zn.a.a(1, "errAccStats", null, null, "listOverHeat", this.f364293d, String.valueOf(this.f364294e.size()));
    }
}
