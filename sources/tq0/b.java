package tq0;

import bg.m;
import com.tencent.maas.moviecomposing.segments.Segment;
import di5.p;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class b extends l implements p {

    /* renamed from: d */
    public int f366508d;

    /* renamed from: e */
    public final /* synthetic */ g f366509e;

    /* renamed from: f */
    public final /* synthetic */ op0.c f366510f;

    /* renamed from: g */
    public final /* synthetic */ List f366511g;

    /* renamed from: h */
    public final /* synthetic */ Segment f366512h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, op0.c cVar, List list, Segment segment, Continuation continuation) {
        super(2, continuation);
        this.f366509e = gVar;
        this.f366510f = cVar;
        this.f366511g = list;
        this.f366512h = segment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f366509e, this.f366510f, this.f366511g, this.f366512h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f366508d;
        g gVar = this.f366509e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f366508d = 1;
            obj = g.i(gVar, this.f366510f, this.f366511g, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List list = (List) obj;
        m mVarC = this.f366512h.C();
        o.f(mVarC, "getSegmentType(...)");
        gVar.getClass();
        if (!list.isEmpty()) {
            gVar.f366534b.h4(mVarC, list);
        }
        return f0.f319900a;
    }
}
