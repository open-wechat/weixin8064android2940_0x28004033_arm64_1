package fi;

/* loaded from: classes14.dex */
public class d extends j {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f229407b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar) {
        super(null);
        this.f229407b = gVar;
    }

    @Override // fi.j
    public void b(String str, int i16, long j16) {
        g gVar = this.f229407b;
        gVar.f229421l = i16;
        gVar.f229422m = new gi.b(new byte[i16]);
    }

    @Override // fi.j
    public h c(int i16, int i17, long j16) {
        return new c(this, null);
    }

    @Override // fi.j
    public void d(int i16, gi.b bVar, int i17, gi.b bVar2, int i18, long j16) {
        gi.b bVar3;
        gi.b bVar4;
        g gVar = this.f229407b;
        if (gVar.f229415f == null && (bVar4 = gVar.f229414e) != null && bVar4.equals(bVar2)) {
            gVar.f229415f = bVar;
        } else if (gVar.f229419j == null && (bVar3 = gVar.f229418i) != null && bVar3.equals(bVar2)) {
            gVar.f229419j = bVar;
        }
    }

    @Override // fi.j
    public void g(gi.b bVar, String str, int i16, long j16) {
        g gVar = this.f229407b;
        if (gVar.f229414e == null && "android.graphics.Bitmap".equals(str)) {
            gVar.f229414e = bVar;
            return;
        }
        if (gVar.f229416g == null && "mBuffer".equals(str)) {
            gVar.f229416g = bVar;
            return;
        }
        if (gVar.f229417h == null && "mRecycled".equals(str)) {
            gVar.f229417h = bVar;
            return;
        }
        if (gVar.f229418i == null && "java.lang.String".equals(str)) {
            gVar.f229418i = bVar;
        } else if (gVar.f229420k == null && "value".equals(str)) {
            gVar.f229420k = bVar;
        }
    }
}
