package a43;

import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.magicbrush.texture.IPCExternalTextureEventData;
import gl.d4;
import j23.x;
import kotlin.Metadata;
import nk0.c0;
import org.json.JSONException;
import org.json.JSONObject;
import p23.a1;
import q23.h1;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"La43/w;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/plugin/magicbrush/texture/IPCExternalTextureEventData;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "mb-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class w implements com.tencent.mm.ipcinvoker.i<IPCExternalTextureEventData, IPCVoid> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) throws JSONException {
        IPCExternalTextureEventData data = (IPCExternalTextureEventData) obj;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        nk0.i iVar = (nk0.i) ((oh5.n) ((nk0.n) ((ok0.q) n0.c(ok0.q.class))).f312474e).getValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(d4.COL_ID, data.f139399d);
        jSONObject.put("eventType", data.f139400e);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        c0 c0Var = (c0) iVar;
        c0Var.getClass();
        x xVar = c0Var.f312462e;
        if (xVar != null) {
            h1 h1Var = ((a1) xVar).f323783f;
            if (h1Var == null) {
                kotlin.jvm.internal.o.o("server");
                throw null;
            }
            h1Var.M("onExternalTexture", string);
        }
        callback.a(new IPCVoid());
    }
}
