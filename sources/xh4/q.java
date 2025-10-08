package xh4;

import a15.c0;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import org.json.JSONObject;
import vr.b2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lxh4/q;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class q extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g */
    public final p f423920g = new p(this);

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        m2.j("MicroMsg.LiteAppJsApiRegisterNativeEventMonitor", jSONObject != null ? jSONObject.toString() : null, null);
        b2 b2Var = (b2) n0.c(b2.class);
        Context contextC = c();
        kotlin.jvm.internal.o.f(contextC, "getContext(...)");
        ((c0) b2Var).aa(contextC, this.f423920g);
    }
}
