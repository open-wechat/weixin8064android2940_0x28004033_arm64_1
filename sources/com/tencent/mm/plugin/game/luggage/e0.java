package com.tencent.mm.plugin.game.luggage;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONArray;

@cv4.b
/* loaded from: classes.dex */
public class e0 extends bv4.w implements bv2.k {
    public static void aa(String str) {
        m2.j("MicroMsg.LuggageGameService", "clearGameCache key:%s", str);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        xi4.c.c().d().G0("wx62d9035fd4fd2059", jSONArray);
    }

    public boolean da(String str) {
        if (a3.q()) {
            aa(str);
            return false;
        }
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCString(str), d0.class, null);
        return false;
    }
}
