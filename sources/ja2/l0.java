package ja2;

import com.tencent.mm.plugin.finder.live.widget.b8;
import qb2.h4;
import zd2.d4;

/* loaded from: classes3.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f278875d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var) {
        super(0);
        this.f278875d = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m0 m0Var = this.f278875d;
        h4 h4Var = ((d4) ((b8) m0Var.f278882b).a().a(d4.class)).Y;
        Integer numValueOf = h4Var != null ? Integer.valueOf(h4Var.f334438e) : null;
        if (numValueOf != null && numValueOf.intValue() == 6) {
            m0Var.u();
        }
        return oh5.f0.f319900a;
    }
}
