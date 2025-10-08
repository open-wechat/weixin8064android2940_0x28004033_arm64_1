package np0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import com.tencent.mm.vfs.r6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class b2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f313072d;

    /* renamed from: e */
    public final /* synthetic */ j2 f313073e;

    /* renamed from: f */
    public final /* synthetic */ do0.e f313074f;

    /* renamed from: g */
    public final /* synthetic */ pq0.q f313075g;

    /* renamed from: h */
    public final /* synthetic */ r6 f313076h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(j2 j2Var, do0.e eVar, pq0.q qVar, r6 r6Var, Continuation continuation) {
        super(2, continuation);
        this.f313073e = j2Var;
        this.f313074f = eVar;
        this.f313075g = qVar;
        this.f313076h = r6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b2(this.f313073e, this.f313074f, this.f313075g, this.f313076h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313072d;
        j2 j2Var = this.f313073e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            do0.e eVar = this.f313074f;
            j2.j4(j2Var, eVar.f215122a, ho0.w.f263609f);
            pq0.q qVar = this.f313075g;
            j2.i4(j2Var, qVar, eVar.f215126e);
            qVar.getClass();
            String roleID = eVar.f215123b;
            kotlin.jvm.internal.o.g(roleID, "roleID");
            String roleName = eVar.f215124c;
            kotlin.jvm.internal.o.g(roleName, "roleName");
            NarrationSegment narrationSegment = qVar.f329842q;
            narrationSegment.getClass();
            Timeline timelineD = narrationSegment.D();
            if (timelineD != null) {
                NarrationSegment.A1(narrationSegment, roleID, roleName, timelineD);
            }
            String strO = this.f313076h.o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            NarrationSegment narrationSegment2 = qVar.f329842q;
            narrationSegment2.getClass();
            Boolean boolO1 = Boolean.FALSE;
            Timeline timelineD2 = narrationSegment2.D();
            if (timelineD2 != null) {
                boolO1 = NarrationSegment.O1(narrationSegment2, strO, timelineD2);
            }
            boolO1.booleanValue();
            this.f313072d = 1;
            if (qVar.D(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        BaseTimelineView.i(j2Var.s4(), false, 1, null);
        y8 y8VarG3 = j2Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        this.f313072d = 2;
        if (y8.T3(y8VarG3, null, null, false, this, 7, null) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
