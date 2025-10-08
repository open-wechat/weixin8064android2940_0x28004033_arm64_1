package u52;

import oh5.f0;
import ph5.c1;

/* loaded from: classes9.dex */
public final class z extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ c0 f370148d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(c0 c0Var) {
        super(2);
        this.f370148d = c0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        this.f370148d.c("playChangeSize", c1.k(new oh5.l("width", Integer.valueOf(((Number) obj).intValue())), new oh5.l("height", Integer.valueOf(((Number) obj2).intValue()))));
        return f0.f319900a;
    }
}
