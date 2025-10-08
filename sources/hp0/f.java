package hp0;

import com.tencent.maas.base.MJID;
import cp0.i1;
import oh5.f0;
import pq0.a0;

/* loaded from: classes6.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f263834d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f263835e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i1 i1Var, a0 a0Var) {
        super(1);
        this.f263834d = i1Var;
        this.f263835e = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJID segmentID = (MJID) obj;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        i1 i1Var = this.f263834d;
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new e(this.f263835e, segmentID, i1Var, null), 3, null);
        return f0.f319900a;
    }
}
