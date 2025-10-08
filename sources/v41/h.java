package v41;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class h {
    public h(kotlin.jvm.internal.i iVar) {
    }

    public final void a(com.tencent.mm.plugin.appbrand.y env, String chatToolMode, int i16, String chatToolUser) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(chatToolMode, "chatToolMode");
        kotlin.jvm.internal.o.g(chatToolUser, "chatToolUser");
        m2.j("Luggage.EventOnChatToolStatusChange", "onChatToolStatusChange dispatch chatToolMode:" + chatToolMode + " chatType:" + i16 + " chatToolUser:" + chatToolUser, null);
        HashMap map = new HashMap(4);
        map.put("chatToolMode", chatToolMode);
        if (x8.K0(chatToolUser)) {
            map.put("chatToolRoom", "");
        } else {
            map.put("chatType", Integer.valueOf(i16));
            map.put("chatToolRoom", chatToolUser);
        }
        i iVar = new i();
        iVar.t(map);
        iVar.u(env);
        iVar.m();
    }
}
