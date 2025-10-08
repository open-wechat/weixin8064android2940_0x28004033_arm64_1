package r82;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ae2.i f343302d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343303e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ae2.i iVar, o2 o2Var) {
        super(0);
        this.f343302d = iVar;
        this.f343303e = o2Var;
    }

    @Override // di5.a
    public Object invoke() {
        p82.b bVar;
        this.f343302d.d();
        p82.a aVarX3 = this.f343303e.X3();
        if (aVarX3 != null && (bVar = ((s82.v) aVarX3).f353805i) != null) {
            s82.z zVar = (s82.z) bVar;
            com.tencent.mm.sdk.platformtools.m2.j(zVar.f353821d, "pause", null);
            zVar.f353828k.pause();
        }
        return oh5.f0.f319900a;
    }
}
