package a53;

/* loaded from: classes3.dex */
public final class a implements o {

    /* renamed from: a */
    public final l43.k f1224a;

    /* renamed from: b */
    public final l43.p f1225b;

    public a(l43.k mediaInfo, l43.p apiCenter) {
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        this.f1224a = mediaInfo;
        this.f1225b = apiCenter;
    }

    @Override // a53.o
    public void a(q type, String userName) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(userName, "userName");
        x43.a aVar = (x43.a) this.f1225b.b(x43.a.class);
        if (aVar != null) {
            aVar.H2(this.f1224a, userName);
        }
    }

    @Override // a53.o
    public void b(q type) {
        b53.b bVar;
        kotlin.jvm.internal.o.g(type, "type");
        l43.k kVar = this.f1224a;
        if (kVar == null) {
            return;
        }
        int iOrdinal = type.ordinal();
        l43.p pVar = this.f1225b;
        if (iOrdinal == 0) {
            x43.a aVar = (x43.a) pVar.b(x43.a.class);
            if (aVar != null) {
                x43.a.C2(aVar, kVar, null, 2, null);
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            y43.f fVar = (y43.f) pVar.b(y43.f.class);
            if (fVar != null) {
                ((y43.e) fVar).L3(kVar);
                return;
            }
            return;
        }
        if (iOrdinal == 2) {
            w43.a aVar2 = (w43.a) pVar.b(w43.a.class);
            if (aVar2 != null) {
                ((h25.a) aVar2).K3(kVar);
                return;
            }
            return;
        }
        if (iOrdinal == 3) {
            p43.j jVar = (p43.j) pVar.a(p43.j.class);
            if (jVar != null) {
                ((p43.n) jVar).O();
                return;
            }
            return;
        }
        if (iOrdinal != 4) {
            if (iOrdinal == 5 && (bVar = (b53.b) pVar.a(b53.b.class)) != null) {
                ((b53.g) bVar).N();
                return;
            }
            return;
        }
        v43.a aVar3 = (v43.a) pVar.b(v43.a.class);
        if (aVar3 != null) {
            ((x15.a) aVar3).K3(kVar);
        }
    }
}
