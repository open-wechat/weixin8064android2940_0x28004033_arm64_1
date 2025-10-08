package cp0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import java.util.EnumSet;
import js0.m7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.pb;
import rq0.y8;

/* loaded from: classes6.dex */
public final class c2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f204749d;

    /* renamed from: e, reason: collision with root package name */
    public int f204750e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f204751f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f204751f = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c2(this.f204751f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        pq0.a0 a0VarK4;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f204750e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        boolean z16 = false;
        i1 i1Var = this.f204751f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a0VarK4 = i1Var.k4();
            if (a0VarK4 == null) {
                yn0.a.a("No focused segment!!!!", i1Var.getMainScope());
                return f0Var;
            }
            y8 y8VarG3 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f204749d = a0VarK4;
            this.f204750e = 1;
            if (y8.k4(y8VarG3, false, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0Var;
            }
            a0VarK4 = (pq0.a0) this.f204749d;
            ResultKt.throwOnFailure(obj);
        }
        pq0.r rVarN = a0VarK4.n();
        if (rVarN == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            com.tencent.mm.sdk.platformtools.m2.s("TimelineViewModel", "toggleFocusedSegmentContentRotationMode: focusedSegmentVM == null", null);
        } else {
            Segment segment = rVarN.f329847a;
            ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
            if (clipSegment == null) {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                com.tencent.mm.sdk.platformtools.m2.s("TimelineViewModel", "toggleFocusedSegmentContentRotationMode: clipSegment == null", null);
            } else {
                zf.b bVar = zf.b.None;
                Timeline timelineD = clipSegment.D();
                int iOrdinal = (timelineD != null ? ClipSegment.a1(clipSegment, timelineD) : bVar).ordinal();
                if (iOrdinal == 0) {
                    bVar = zf.b.CCW90;
                } else if (iOrdinal == 1) {
                    bVar = zf.b.CW180;
                } else if (iOrdinal == 2) {
                    bVar = zf.b.CW90;
                } else if (iOrdinal != 3) {
                    throw new oh5.j();
                }
                Timeline timelineD2 = clipSegment.D();
                if (timelineD2 != null) {
                    ClipSegment.P0(clipSegment, bVar, timelineD2);
                }
                EnumSet enumSetOf = EnumSet.of(nq0.d.f313319d);
                kotlin.jvm.internal.o.f(enumSetOf, "of(...)");
                a0VarK4.J(enumSetOf, null);
                z16 = true;
            }
        }
        if (z16) {
            m7 m7Var = (m7) i1Var.E3().O3();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.x3(m7Var, null), 3, null);
            pb pbVarL3 = i1Var.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = i1Var.getContext().getString(R.string.lmf);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
            y8 y8VarG32 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
            this.f204749d = null;
            this.f204750e = 2;
            if (y8.T3(y8VarG32, null, null, false, this, 7, null) == aVar) {
                return aVar;
            }
        }
        return f0Var;
    }
}
