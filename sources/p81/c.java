package p81;

/* loaded from: classes8.dex */
public class c implements l81.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gf.b f325749a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f325750b;

    public c(h hVar, gf.b bVar, String str) {
        this.f325749a = bVar;
        this.f325750b = str;
    }

    @Override // l81.e
    public void a(String str) {
        gf.b bVar = this.f325749a;
        if (bVar != null) {
            bVar.b(this.f325750b, str);
        }
    }
}
