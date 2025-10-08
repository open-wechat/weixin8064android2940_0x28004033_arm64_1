package pq;

import oh5.f0;
import vj.y9;

/* loaded from: classes7.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f329735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f329736e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, di5.l lVar) {
        super(0);
        this.f329735d = gVar;
        this.f329736e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        float fA = g.a(this.f329735d);
        boolean z16 = fA == 0.0f;
        di5.l lVar = this.f329736e;
        if (z16) {
            lVar.invoke(0);
        } else {
            lVar.invoke(Integer.valueOf(Math.round(y9.a(r0.f329746a) / fA)));
        }
        return f0.f319900a;
    }
}
