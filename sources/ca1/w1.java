package ca1;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes.dex */
public class w1 implements p53.a1 {
    @Override // p53.a1
    public String ua(Map map, String str, Bundle bundle) {
        if (!rg0.j1.a()) {
            return "";
        }
        if (map == null || map.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaSysTemplateMsgDigestHandler", "values map is null or nil", null);
            return "";
        }
        String str2 = (String) map.get(str + ".title");
        boolean z16 = x8.f182599a;
        return str2 == null ? "" : str2;
    }
}
