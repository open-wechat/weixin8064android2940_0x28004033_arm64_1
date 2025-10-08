package xd;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.appbrand.utils.s3;
import com.tencent.mm.plugin.appbrand.utils.u3;
import gl.d4;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class h {
    public h(kotlin.jvm.internal.i iVar) {
    }

    public final void a(com.tencent.mm.plugin.appbrand.y env, int i16, int i17, com.tencent.mm.protobuf.f fVar) {
        kotlin.jvm.internal.o.g(env, "env");
        HashMap map = new HashMap();
        map.put(d4.COL_ID, Integer.valueOf(i16));
        map.put(ProviderConstants.API_PATH, Integer.valueOf(i17));
        map.put("data", u3.e(fVar != null ? fVar.toByteArray() : null));
        u3.d(env.getJsRuntime(), map, (s3) env.b(s3.class));
        i iVar = new i(map, null);
        iVar.p(env);
        iVar.m();
    }
}
