package p62;

import org.json.JSONException;

/* loaded from: classes8.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f325159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t21.h f325160e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(b3 b3Var, t21.h hVar) {
        super(0);
        this.f325159d = b3Var;
        this.f325160e = hVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        tb2.e eVar;
        b3 b3Var = this.f325159d;
        String str = b3Var.f324635h;
        StringBuilder sb6 = new StringBuilder("onLinkingDevice mrDevice:");
        t21.h hVar = this.f325160e;
        sb6.append(hVar);
        h62.i iVar = null;
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        b2 b2Var = b3Var.f324634g;
        if (b2Var != null && (eVar = ((k2) b2Var).f324877d) != null) {
            iVar = (h62.i) eVar.a(h62.i.class);
        }
        if (iVar != null) {
            iVar.f259273f = hVar;
        }
        b3Var.e(b3Var.f324639o);
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Db(yc2.j1.f434042i, b3Var.a());
        return oh5.f0.f319900a;
    }
}
