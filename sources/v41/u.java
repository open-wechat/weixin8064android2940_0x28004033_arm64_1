package v41;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y0;
import oh5.f0;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class u extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1447;
    private static final String NAME = "openChatTool";

    /* renamed from: g, reason: collision with root package name */
    public final int f378273g = je.a.a(this);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object C(v41.u r7, android.content.Context r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v41.u.C(v41.u, android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object D(u uVar, String str, Continuation continuation) {
        uVar.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        String str2 = z9.f182649a;
        Bundle bundle = new Bundle();
        bundle.putString("KEY_CHAT_TOOL_ROOM", str);
        d0.d(str2, bundle, o.class, new r(rVar));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public static final Object E(u uVar, t8 t8Var, String str, Continuation continuation) {
        uVar.getClass();
        m2.j("Luggage.JsApiOpenChatTool", "gotoChatToolPage env:" + t8Var + " url:" + str, null);
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        s sVar = new s(t8Var, rVar, str);
        if (t8Var.getRuntime().o1()) {
            t8Var.getRuntime().e1(sVar);
        } else {
            sVar.run();
        }
        Object objI = rVar.i();
        return objI == uh5.a.f373049d ? objI : f0.f319900a;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        m2.j("Luggage.JsApiOpenChatTool", "openChatTool data: " + jSONObject, null);
        if (c0Var == null) {
            m2.s("Luggage.JsApiOpenChatTool", "openChatTool fail, env is null", null);
        } else {
            kotlinx.coroutines.l.d(y0.b(), null, null, new t(jSONObject, this, c0Var, i16, null), 3, null);
        }
    }
}
