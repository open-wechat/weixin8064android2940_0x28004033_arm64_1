package jr2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f283141d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f283141d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        ho4.k0 k0Var = (ho4.k0) bv4.n0.c(ho4.k0.class);
        e eVar = this.f283141d;
        ho4.j0 j0VarIg = k0Var.ig(eVar.f283147b, new c(eVar));
        io4.e eVar2 = (io4.e) j0VarIg;
        boolean z16 = eVar2.f271784c;
        ho4.i0 i0Var = eVar.f283147b;
        if (z16) {
            m2.j("MicroMsg.FlutterPlayerAudioFocusController", "requestFocus success " + eVar.hashCode() + ", currentLockFocusScene: " + eVar2.f271785d + ", scene: " + i0Var.f263800a, null);
        } else {
            m2.j("MicroMsg.FlutterPlayerAudioFocusController", "requestFocus fail " + eVar.hashCode() + ", scene: " + i0Var.f263800a, null);
        }
        eVar.f283148c = j0VarIg;
        return oh5.f0.f319900a;
    }
}
