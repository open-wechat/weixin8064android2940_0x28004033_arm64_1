package r82;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ae2.i f343309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343310e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(ae2.i iVar, o2 o2Var) {
        super(0);
        this.f343309d = iVar;
        this.f343310e = o2Var;
    }

    @Override // di5.a
    public Object invoke() {
        p82.b bVar;
        gi0.e eVar;
        o2 o2Var = this.f343310e;
        ei0.v0 v0VarD3 = o2Var.D3();
        this.f343309d.e((v0VarD3 == null || (eVar = v0VarD3.f221491m) == null) ? -1 : eVar.b());
        p82.a aVarX3 = o2Var.X3();
        if (aVarX3 != null && (bVar = ((s82.v) aVarX3).f353805i) != null) {
            s82.z zVar = (s82.z) bVar;
            com.tencent.mm.sdk.platformtools.m2.j(zVar.f353821d, "resume", null);
            zVar.f353828k.resume();
        }
        return oh5.f0.f319900a;
    }
}
