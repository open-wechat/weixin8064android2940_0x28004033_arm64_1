package r62;

import java.util.LinkedList;
import oh5.f0;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f342844d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.l f342845e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, oh5.l lVar) {
        super(0);
        this.f342844d = pVar;
        this.f342845e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        p pVar = (p) this.f342844d.business(p.class);
        oh5.l lVar = this.f342845e;
        pVar.B3((LinkedList) lVar.f319907d, (LinkedList) lVar.f319908e);
        xi0.h.f423953a.b();
        return f0.f319900a;
    }
}
