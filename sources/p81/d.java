package p81;

/* loaded from: classes8.dex */
public class d implements l81.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gf.b f325751a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f325752b;

    public d(h hVar, gf.b bVar, String str) {
        this.f325751a = bVar;
        this.f325752b = str;
    }

    @Override // l81.e
    public void a(String str) {
        gf.b bVar = this.f325751a;
        if (bVar != null) {
            bVar.b(this.f325752b, str);
        }
    }
}
