package s1;

import j1.a2;
import java.util.Map;

/* loaded from: classes10.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p f351402d;

    /* renamed from: e */
    public final /* synthetic */ Object f351403e;

    /* renamed from: f */
    public final /* synthetic */ l f351404f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, Object obj, l lVar) {
        super(1);
        this.f351402d = pVar;
        this.f351403e = obj;
        this.f351404f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a2 DisposableEffect = (a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        p pVar = this.f351402d;
        Map map = pVar.f351411b;
        Object obj2 = this.f351403e;
        if (!(!map.containsKey(obj2))) {
            throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
        }
        pVar.f351410a.remove(obj2);
        Map map2 = pVar.f351411b;
        l lVar = this.f351404f;
        map2.put(obj2, lVar);
        return new m(lVar, pVar, obj2);
    }
}
