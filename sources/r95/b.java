package r95;

import di5.p;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes7.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f343660d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Continuation continuation) {
        super(2, continuation);
        this.f343660d = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f343660d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b bVar = (b) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        bVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuffer stringBuffer = new StringBuffer();
        Collection<a> collectionValues = this.f343660d.f343662b.values();
        o.f(collectionValues, "<get-values>(...)");
        for (a aVar2 : collectionValues) {
            aVar2.getClass();
            Long lValueOf = Long.valueOf((System.currentTimeMillis() - aVar2.f343659e) / 1000);
            if (!(lValueOf.longValue() > 0)) {
                lValueOf = null;
            }
            long jLongValue = lValueOf != null ? lValueOf.longValue() : 1L;
            stringBuffer.append("MicroMsg.ILinkVoIP.VideoFrameTracker " + aVar2.f343655a + " succTick " + aVar2.f343656b + ", fail Tick " + aVar2.f343657c + " in " + jLongValue + " s, succ fps " + (aVar2.f343656b / jLongValue) + '\n');
            aVar2.f343656b = 0;
            aVar2.f343657c = 0;
            aVar2.f343659e = 0L;
        }
        n85.c.f309425a.i("MicroMsg.ILinkVoIP.VideoFrameTracker", "dump: " + ((Object) stringBuffer), new Object[0]);
        return f0.f319900a;
    }
}
