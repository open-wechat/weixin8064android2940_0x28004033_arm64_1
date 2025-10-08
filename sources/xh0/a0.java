package xh0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;

/* loaded from: classes6.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f423599d;

    public a0(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new a0((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f423599d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("PlayerCountReport", "start report create wait", null);
            this.f423599d = 1;
            if (j1.b(300000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        HashMap map = new HashMap();
        b0 b0Var = d0.H;
        Map map2 = d0.f423610J;
        synchronized (map2) {
            map.putAll(map2);
            map2.clear();
        }
        HashMap map3 = new HashMap();
        Map map4 = d0.K;
        synchronized (map4) {
            map3.putAll(map4);
            map4.clear();
        }
        z zVar = z.f423715d;
        m2.j("PlayerCountReport", "start createReportMap sum: " + map.size() + " leakReportMap sum: " + map3.size(), null);
        for (Map.Entry entry : map.entrySet()) {
            zVar.invoke(entry.getKey(), new Integer(10), String.valueOf(((Number) entry.getValue()).intValue()));
            m2.j("PlayerCountReport", "report create count playScene: " + entry.getKey() + " sum: " + ((Number) entry.getValue()).intValue(), null);
        }
        for (Map.Entry entry2 : map3.entrySet()) {
            zVar.invoke(entry2.getKey(), new Integer(11), String.valueOf(((Number) entry2.getValue()).intValue()));
            m2.j("PlayerCountReport", "report leak count playScene: " + entry2.getKey() + " sum: " + ((Number) entry2.getValue()).intValue(), null);
        }
        return oh5.f0.f319900a;
    }
}
