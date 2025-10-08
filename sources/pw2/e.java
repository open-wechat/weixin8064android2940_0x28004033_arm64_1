package pw2;

/* loaded from: classes9.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f331266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ iw2.i f331267e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(j jVar, iw2.i iVar) {
        super(0);
        this.f331266d = jVar;
        this.f331267e = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f331266d;
        int iIndexOf = jVar.f331296g.indexOf(this.f331267e);
        if (iIndexOf >= 0) {
            jVar.f331296g.remove(iIndexOf);
            jVar.notifyItemRemoved(iIndexOf);
        }
        return oh5.f0.f319900a;
    }
}
