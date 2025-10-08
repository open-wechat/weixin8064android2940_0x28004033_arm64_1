package wb;

/* loaded from: classes11.dex */
public final class e extends c {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f f390287h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, k kVar) {
        super(kVar);
        this.f390287h = fVar;
    }

    @Override // wb.c
    public final /* bridge */ /* synthetic */ Object a(int i16) {
        k kVar = this.f390287h.f390288e;
        return new d(kVar, kVar.f390305i[i16], kVar.f390293p[i16], i16);
    }
}
