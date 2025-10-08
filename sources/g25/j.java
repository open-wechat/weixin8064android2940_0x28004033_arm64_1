package g25;

import a53.o;
import a53.q;
import k43.y;
import l43.p;
import p43.n;

/* loaded from: classes3.dex */
public final class j implements o {

    /* renamed from: a, reason: collision with root package name */
    public final l43.k f235321a;

    /* renamed from: b, reason: collision with root package name */
    public final p f235322b;

    public j(l43.k mediaInfo, p apiCenter) {
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        this.f235321a = mediaInfo;
        this.f235322b = apiCenter;
    }

    @Override // a53.o
    public void a(q type, String userName) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(userName, "userName");
        x43.a aVar = (x43.a) this.f235322b.b(x43.a.class);
        if (aVar != null) {
            aVar.H2(this.f235321a, userName);
        }
    }

    @Override // a53.o
    public void b(q type) {
        u43.a aVar;
        o43.a aVar2;
        kotlin.jvm.internal.o.g(type, "type");
        l43.k kVar = this.f235321a;
        if (kVar == null) {
            return;
        }
        int iOrdinal = type.ordinal();
        p pVar = this.f235322b;
        if (iOrdinal == 0) {
            x43.a aVar3 = (x43.a) pVar.b(x43.a.class);
            if (aVar3 != null) {
                x43.a.C2(aVar3, kVar, null, 2, null);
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
            w43.a aVar4 = (w43.a) pVar.b(w43.a.class);
            if (aVar4 != null) {
                ((h25.a) aVar4).K3(kVar);
                return;
            }
            return;
        }
        if (iOrdinal == 3) {
            p43.j jVar = (p43.j) pVar.a(p43.j.class);
            if (jVar != null) {
                ((n) jVar).O();
                return;
            }
            return;
        }
        if (iOrdinal == 4) {
            v43.a aVar5 = (v43.a) pVar.b(v43.a.class);
            if (aVar5 != null) {
                ((x15.a) aVar5).K3(kVar);
                return;
            }
            return;
        }
        if (iOrdinal == 5) {
            b53.b bVar = (b53.b) pVar.a(b53.b.class);
            if (bVar != null) {
                ((b53.g) bVar).N();
                return;
            }
            return;
        }
        if (iOrdinal == 8 && (aVar = (u43.a) pVar.b(u43.a.class)) != null) {
            g gVar = (g) aVar;
            l43.f fVar2 = gVar.f235320e;
            int iIndexOf = fVar2.indexOf(kVar);
            if (iIndexOf >= 0) {
                fVar2.remove(kVar);
            }
            o43.a aVar6 = gVar.f235319d;
            if (aVar6 != null) {
                ((y) aVar6).M3(fVar2, true);
            }
            if (fVar2.isEmpty()) {
                gVar.getActivity().finish();
            } else {
                if (iIndexOf < fVar2.size() || (aVar2 = gVar.f235319d) == null) {
                    return;
                }
                ((y) aVar2).L3(fVar2.size() - 1);
            }
        }
    }
}
