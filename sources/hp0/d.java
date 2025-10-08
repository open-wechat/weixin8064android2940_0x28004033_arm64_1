package hp0;

import com.tencent.maas.base.MJID;
import java.util.EnumSet;
import oh5.f0;
import pq0.a0;

/* loaded from: classes6.dex */
public final class d extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f263826d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f263827e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a0 a0Var, q qVar) {
        super(2);
        this.f263826d = a0Var;
        this.f263827e = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        gp0.n segment = (gp0.n) obj;
        gp0.n beforeSegment = (gp0.n) obj2;
        kotlin.jvm.internal.o.g(segment, "segment");
        kotlin.jvm.internal.o.g(beforeSegment, "beforeSegment");
        a0 a0Var = this.f263826d;
        a0Var.getClass();
        MJID segmentID = segment.f255126a;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        MJID beforeSegmentID = beforeSegment.f255126a;
        kotlin.jvm.internal.o.g(beforeSegmentID, "beforeSegmentID");
        a0Var.f329772b.v(segmentID, beforeSegmentID);
        EnumSet enumSetOf = EnumSet.of(nq0.d.f313321f);
        kotlin.jvm.internal.o.f(enumSetOf, "of(...)");
        a0Var.J(enumSetOf, null);
        this.f263827e.J();
        return f0.f319900a;
    }
}
