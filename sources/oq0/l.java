package oq0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.m0;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.x0;
import oh5.f0;
import pq0.a0;

/* loaded from: classes12.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f321390d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f321391e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJID f321392f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f321393g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ClipSegment f321394h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, MJID mjid, boolean z16, ClipSegment clipSegment, Continuation continuation) {
        super(2, continuation);
        this.f321391e = nVar;
        this.f321392f = mjid;
        this.f321393g = z16;
        this.f321394h = clipSegment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f321391e, this.f321392f, this.f321393g, this.f321394h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321390d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a0 a0Var = this.f321391e.f321402d;
            if (a0Var == null) {
                kotlin.jvm.internal.o.o("timelineVM");
                throw null;
            }
            MJID segmentID = this.f321392f;
            kotlin.jvm.internal.o.g(segmentID, "segmentID");
            a0Var.D.remove(segmentID);
            if (this.f321393g) {
                Set setKeySet = this.f321391e.f321407i.keySet();
                kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
                ClipSegment clipSegment = this.f321394h;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : setKeySet) {
                    if (kotlin.jvm.internal.o.b(((r) obj2).f321415a, clipSegment.f29972a)) {
                        arrayList.add(obj2);
                    }
                }
                n nVar = this.f321391e;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    r rVar = (r) it.next();
                    ConcurrentHashMap concurrentHashMap = nVar.f321407i;
                    kotlin.jvm.internal.o.d(rVar);
                    synchronized (concurrentHashMap) {
                        concurrentHashMap.remove(rVar);
                    }
                }
            }
            m0 m0VarC = m0.c(this.f321394h, this.f321391e.b(), this.f321394h.C() != bg.m.ImageClip);
            a0 a0Var2 = this.f321391e.f321402d;
            if (a0Var2 == null) {
                kotlin.jvm.internal.o.o("timelineVM");
                throw null;
            }
            MJID segmentID2 = this.f321392f;
            kotlin.jvm.internal.o.g(segmentID2, "segmentID");
            a0Var2.D.put(segmentID2, m0VarC);
            n nVar2 = this.f321391e;
            o0 o0Var = nVar2.f321400b;
            k kVar = new k(nVar2, this.f321392f, null);
            this.f321390d = 1;
            if (kotlinx.coroutines.l.g(o0Var, kVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
