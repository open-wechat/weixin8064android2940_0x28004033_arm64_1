package pi3;

/* loaded from: classes3.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g f327533d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar) {
        super(1);
        this.f327533d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoAddTextPlugin", "setOnVisibleChangeCallback " + zBooleanValue, null);
        g gVar = this.f327533d;
        if (zBooleanValue) {
            ((qe0.u0) ((oh5.n) gVar.f327583p).getValue()).R3(3, Boolean.TRUE);
        } else {
            ((qe0.u0) ((oh5.n) gVar.f327583p).getValue()).R3(3, Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}
