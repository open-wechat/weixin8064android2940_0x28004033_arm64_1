package mj4;

import com.tencent.mm.plugin.webview.luggage.u1;
import java.util.Iterator;
import org.json.JSONObject;
import zc.u0;

/* loaded from: classes6.dex */
public abstract class d {
    public static void a(String str, JSONObject jSONObject) {
        Iterator it = u1.b().iterator();
        while (it.hasNext()) {
            ((u0) it.next()).f443451i.c(new c(str, jSONObject));
        }
    }
}
