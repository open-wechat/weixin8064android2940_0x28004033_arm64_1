package rq0;

import com.tencent.maas.moviecomposing.ComposingSession;
import com.tencent.maas.moviecomposing.Timeline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class nb extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f348197d;

    /* renamed from: e */
    public final /* synthetic */ pb f348198e;

    /* renamed from: f */
    public final /* synthetic */ List f348199f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.maas.moviecomposing.c f348200g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb(pb pbVar, List list, com.tencent.maas.moviecomposing.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f348198e = pbVar;
        this.f348199f = list;
        this.f348200g = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new nb(this.f348198e, this.f348199f, this.f348200g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((nb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objG;
        ComposingSession composingSession;
        Timeline timelineE;
        androidx.lifecycle.j0 j0Var;
        androidx.lifecycle.j0 j0Var2;
        androidx.lifecycle.j0 j0Var3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348197d;
        com.tencent.maas.moviecomposing.c cVar = this.f348200g;
        pb pbVar = this.f348198e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                List list = this.f348199f;
                this.f348197d = 1;
                pbVar.getClass();
                objG = kotlinx.coroutines.l.g(kotlinx.coroutines.p1.f293216c, new ib(list, cVar, null), this);
                if (objG == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objG = obj;
            }
            composingSession = (ComposingSession) objG;
            timelineE = composingSession != null ? composingSession.e() : null;
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        } catch (Exception unused) {
        }
        if (composingSession == null || timelineE == null) {
            return null;
        }
        pbVar.f348262w = new pq0.a0(pbVar.f348263x, composingSession, timelineE, this.f348199f, pbVar.getMainScope(), null, new xo0.b(cVar, true), 32, null);
        pq0.a0 a0Var = pbVar.f348262w;
        if (a0Var != null && (j0Var3 = a0Var.f329796z) != null) {
            j0Var3.observe(pbVar.getActivity(), new kb(pbVar));
        }
        pq0.a0 a0Var2 = pbVar.f348262w;
        if (a0Var2 != null && (j0Var2 = a0Var2.B) != null) {
            j0Var2.observe(pbVar.getActivity(), new lb(pbVar));
        }
        pq0.a0 a0Var3 = pbVar.f348262w;
        if (a0Var3 != null && (j0Var = a0Var3.C) != null) {
            j0Var.observe(pbVar.getActivity(), new mb(pbVar));
        }
        pq0.a0 a0Var4 = pbVar.f348262w;
        if (a0Var4 != null) {
            Iterator it = ((ArrayList) a0Var4.f329777g.f329857e).iterator();
            while (it.hasNext()) {
                pq0.r rVar = (pq0.r) it.next();
                bg.m mVar = rVar.f329849c;
                if (mVar == bg.m.ImageClip || mVar == bg.m.VideoClip || mVar == bg.m.MovieClip) {
                    kotlinx.coroutines.l.d(a0Var4.f329773c, null, null, new pq0.z(a0Var4, rVar, null), 3, null);
                }
            }
        }
        pb.O3(pbVar);
        return pbVar.f348262w;
    }
}
