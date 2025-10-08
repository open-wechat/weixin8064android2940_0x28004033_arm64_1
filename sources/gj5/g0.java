package gj5;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f247621d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var) {
        super(0);
        this.f247621d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = new HashMap();
        i0 i0Var = this.f247621d;
        for (Map.Entry entry : ((Map) jk5.b0.a(i0Var.f247630o, i0Var, i0.f247627s[0])).entrySet()) {
            String str = (String) entry.getKey();
            lj5.q0 q0Var = (lj5.q0) entry.getValue();
            bk5.d dVarD = bk5.d.d(str);
            mj5.c cVar = ((yi5.g) q0Var).f437113b;
            int iOrdinal = cVar.f305641a.ordinal();
            if (iOrdinal == 2) {
                map.put(dVarD, dVarD);
            } else if (iOrdinal == 5) {
                String str2 = cVar.f305641a == mj5.b.f305638o ? cVar.f305646f : null;
                if (str2 != null) {
                    map.put(dVarD, bk5.d.d(str2));
                }
            }
        }
        return map;
    }
}
