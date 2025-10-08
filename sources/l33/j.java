package l33;

import java.util.HashMap;
import l23.a0;
import l23.b0;
import l23.x;
import l23.z;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class j extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public final d f295621e = new d();

    @Override // l23.c0
    public String f() {
        return "getLocalDataSize";
    }

    @Override // l23.b0
    public void s(a0 data) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        HashMap mapA = this.f295621e.a(data, e().f302069a);
        Object obj = mapA.get("error");
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.magicbrush.base.MBErrorInfo");
        z zVar = (z) obj;
        if (!kotlin.jvm.internal.o.b(zVar, x.f295367a)) {
            r().invoke(h(zVar.f295377a, zVar.f295378b));
            return;
        }
        di5.l lVarR = r();
        a0 a0Var = new a0();
        a0Var.put("size", mapA.get("size"));
        a0Var.put("quota", mapA.get("quota"));
        m(a0Var);
        lVarR.invoke(a0Var);
    }
}
