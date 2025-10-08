package l33;

import java.util.HashMap;
import l23.a0;
import l23.d0;
import l23.x;
import l23.z;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class k extends d0 {

    /* renamed from: d, reason: collision with root package name */
    public final d f295622d = new d();

    @Override // l23.c0
    public String f() {
        return "getLocalDataSizeSync";
    }

    @Override // l23.d0
    public a0 q(a0 data) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        HashMap mapA = this.f295622d.a(data, e().f302069a);
        Object obj = mapA.get("error");
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.magicbrush.base.MBErrorInfo");
        z zVar = (z) obj;
        if (!kotlin.jvm.internal.o.b(zVar, x.f295367a)) {
            return h(zVar.f295377a, zVar.f295378b);
        }
        a0 a0Var = new a0();
        a0Var.put("size", mapA.get("size"));
        a0Var.put("quota", mapA.get("quota"));
        m(a0Var);
        return a0Var;
    }
}
