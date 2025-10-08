package jr2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f283135d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar) {
        super(0);
        this.f283135d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("abandonFocus ");
        e eVar = this.f283135d;
        sb6.append(eVar.hashCode());
        m2.j("MicroMsg.FlutterPlayerAudioFocusController", sb6.toString(), null);
        ho4.j0 j0Var = eVar.f283148c;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
            eVar.f283148c = null;
        }
        return oh5.f0.f319900a;
    }
}
