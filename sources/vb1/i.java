package vb1;

import com.tencent.mm.plugin.appbrand.jsapi.j0;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f380760d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(0);
        this.f380760d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        j0 j0Var;
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f380760d.f380747a.entrySet()) {
            String str = (String) entry.getKey();
            ub1.a aVar = (ub1.a) entry.getValue();
            di5.a aVar2 = aVar.f371805b;
            if (aVar2 == null || (j0Var = (j0) aVar2.invoke()) == null) {
                j0Var = (j0) aVar.f371804a.newInstance();
            }
            map.put(str, j0Var);
        }
        return map;
    }
}
