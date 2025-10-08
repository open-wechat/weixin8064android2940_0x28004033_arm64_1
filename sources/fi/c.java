package fi;

/* loaded from: classes14.dex */
public class c extends h {

    /* renamed from: b */
    public final /* synthetic */ d f229406b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, h hVar) {
        super(hVar);
        this.f229406b = dVar;
    }

    @Override // fi.h
    public void c(gi.b bVar, int i16, gi.b bVar2, gi.b bVar3, int i17, gi.a[] aVarArr, gi.a[] aVarArr2) {
        gi.b bVar4;
        gi.b bVar5;
        d dVar = this.f229406b;
        g gVar = dVar.f229407b;
        if (gVar.f229423n == null && (bVar5 = gVar.f229415f) != null && bVar5.equals(bVar)) {
            dVar.f229407b.f229423n = aVarArr2;
            return;
        }
        g gVar2 = dVar.f229407b;
        if (gVar2.f229424o == null && (bVar4 = gVar2.f229419j) != null && bVar4.equals(bVar)) {
            dVar.f229407b.f229424o = aVarArr2;
        }
    }
}
