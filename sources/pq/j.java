package pq;

import java.util.Map;
import oh5.f0;

/* loaded from: classes10.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ k f329755d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(1);
        this.f329755d = kVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map result = (Map) obj;
        kotlin.jvm.internal.o.g(result, "result");
        this.f329755d.f329757e.invokeMethod("selectEmoticon", result);
        return f0.f319900a;
    }
}
