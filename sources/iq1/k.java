package iq1;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes9.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f272015d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(0);
        this.f272015d = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        jq1.c cVarA = jq1.c.f282100b.a();
        l lVar = this.f272015d;
        Object key = lVar.c();
        jq1.d dVarA = lVar.a();
        cVarA.getClass();
        o.g(key, "key");
        o.g(dVarA, "default");
        ConcurrentHashMap concurrentHashMap = cVarA.f282102a;
        Object obj = concurrentHashMap.get(key);
        if (obj == null) {
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(key, dVarA);
            if (objPutIfAbsent != 0) {
                dVarA = objPutIfAbsent;
            }
            obj = dVarA;
        }
        return (jq1.d) obj;
    }
}
