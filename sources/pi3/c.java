package pi3;

/* loaded from: classes12.dex */
public final class c implements hj3.a1 {

    /* renamed from: a */
    public final /* synthetic */ g f327540a;

    public c(g gVar) {
        this.f327540a = gVar;
    }

    @Override // hj3.a1
    public void a(CharSequence charSequence, int i16, int i17, String font) {
        kotlin.jvm.internal.o.g(font, "font");
        g gVar = this.f327540a;
        if (charSequence != null) {
            if (!(charSequence.length() == 0)) {
                if (gVar.f327577g.getMode() == 0) {
                    boolean z16 = gVar.f327578h;
                    oh5.g gVar2 = gVar.f327583p;
                    if (!z16) {
                        ((qe0.u0) ((oh5.n) gVar2).getValue()).D3(qe0.p.f335925d, charSequence.toString(), i16, i17, font);
                    } else if (kotlin.jvm.internal.o.b(gVar.f327579i, charSequence) && kotlin.jvm.internal.o.b(gVar.f327582o, font) && gVar.f327580m == i16 && gVar.f327581n == i17) {
                        int i18 = uk.b.f373543a;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoAddTextPlugin", "changeText but no edit change", null);
                    } else {
                        int i19 = uk.b.f373543a;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoAddTextPlugin", "changeText and change", null);
                        ((qe0.u0) ((oh5.n) gVar2).getValue()).D3(qe0.p.f335927f, charSequence.toString(), i16, i17, font);
                    }
                }
                gVar.f327577g.setShow(false);
                return;
            }
        }
        gVar.f327577g.setShow(false);
    }

    @Override // hj3.a1
    public void onCancel() {
        this.f327540a.f327577g.setShow(false);
    }
}
