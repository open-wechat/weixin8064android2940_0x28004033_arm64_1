package dj5;

import java.util.Map;
import ph5.b1;
import ph5.q0;
import qi5.w;
import zi5.c0;

/* loaded from: classes14.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f212064d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar) {
        super(0);
        this.f212064d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        ui5.t tVar;
        h hVar = h.f212056a;
        jj5.b bVar = this.f212064d.f212049d;
        jj5.m mVar = bVar instanceof jj5.m ? (jj5.m) bVar : null;
        yj5.k kVar = (mVar == null || (tVar = (ui5.t) h.f212058c.get(sj5.g.k(((c0) mVar).f445112b.name()).h())) == null) ? null : new yj5.k(sj5.b.l(w.f337552w), sj5.g.k(tVar.name()));
        Map mapD = kVar != null ? b1.d(new oh5.l(f.f212053d, kVar)) : null;
        return mapD == null ? q0.f327432d : mapD;
    }
}
