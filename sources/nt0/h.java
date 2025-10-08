package nt0;

/* loaded from: classes4.dex */
public class h implements eo.c {

    /* renamed from: d */
    public final /* synthetic */ i f314240d;

    public h(i iVar, f fVar) {
        this.f314240d = iVar;
    }

    @Override // eo.c
    public void onChange(int i16) {
        g gVar;
        i iVar = this.f314240d;
        if (i16 == -3) {
            g gVar2 = iVar.f314255d;
            if (gVar2 != null) {
                gVar2.P0();
                return;
            }
            return;
        }
        if (i16 == -2) {
            g gVar3 = iVar.f314255d;
            if (gVar3 != null) {
                gVar3.M5();
                return;
            }
            return;
        }
        if (i16 != -1) {
            if (i16 == 1 && (gVar = iVar.f314255d) != null) {
                gVar.W3();
                return;
            }
            return;
        }
        g gVar4 = iVar.f314255d;
        if (gVar4 != null) {
            gVar4.c3();
        }
    }
}
