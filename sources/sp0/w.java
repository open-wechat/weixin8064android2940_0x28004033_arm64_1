package sp0;

import com.tencent.maas.moviecomposing.segments.Segment;
import oh5.f0;
import zp0.v0;

/* loaded from: classes6.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f357862d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(d0 d0Var) {
        super(1);
        this.f357862d = d0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Segment it = (Segment) obj;
        kotlin.jvm.internal.o.g(it, "it");
        d0 d0Var = this.f357862d;
        d0Var.B3().c4(it, true, kq0.b.f293544e, (v0) ((oh5.n) d0Var.A).getValue());
        return f0.f319900a;
    }
}
