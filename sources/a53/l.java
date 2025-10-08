package a53;

/* loaded from: classes3.dex */
public final class l implements o {

    /* renamed from: a */
    public final l43.k f1244a;

    /* renamed from: b */
    public final l43.p f1245b;

    public l(l43.k mediaInfo, l43.p apiCenter) {
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        this.f1244a = mediaInfo;
        this.f1245b = apiCenter;
    }

    @Override // a53.o
    public void a(q type, String userName) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(userName, "userName");
        x43.a aVar = (x43.a) this.f1245b.b(x43.a.class);
        if (aVar != null) {
            aVar.H2(this.f1244a, userName);
        }
    }

    @Override // a53.o
    public void b(q type) {
        w43.a aVar;
        kotlin.jvm.internal.o.g(type, "type");
        int iOrdinal = type.ordinal();
        l43.k kVar = this.f1244a;
        l43.p pVar = this.f1245b;
        if (iOrdinal == 0) {
            x43.a aVar2 = (x43.a) pVar.b(x43.a.class);
            if (aVar2 != null) {
                x43.a.C2(aVar2, kVar, null, 2, null);
                return;
            }
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2 && (aVar = (w43.a) pVar.b(w43.a.class)) != null) {
                ((h25.a) aVar).K3(kVar);
                return;
            }
            return;
        }
        y43.f fVar = (y43.f) pVar.b(y43.f.class);
        if (fVar != null) {
            ((y43.e) fVar).L3(kVar);
        }
    }
}
