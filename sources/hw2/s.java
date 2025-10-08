package hw2;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class s extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f265431d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f265432e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dw2.x f265433f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(HashMap map, x xVar, dw2.x xVar2) {
        super(2);
        this.f265431d = map;
        this.f265432e = xVar;
        this.f265433f = xVar2;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Map resultMap = (Map) obj;
        List remain = (List) obj2;
        kotlin.jvm.internal.o.g(resultMap, "resultMap");
        kotlin.jvm.internal.o.g(remain, "remain");
        HashMap map = this.f265431d;
        map.putAll(resultMap);
        boolean z16 = !remain.isEmpty();
        dw2.x xVar = this.f265433f;
        if (z16) {
            r rVar = new r(map, xVar);
            x xVar2 = this.f265432e;
            xVar2.getClass();
            new fw2.d(new LinkedList(remain)).j().H(new u(remain, rVar, new HashMap(), xVar2));
        } else {
            xVar.a(map);
        }
        return oh5.f0.f319900a;
    }
}
