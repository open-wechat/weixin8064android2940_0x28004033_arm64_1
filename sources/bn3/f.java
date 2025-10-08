package bn3;

import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class f extends cn3.c {

    /* renamed from: e */
    public static final f f17129e = new f();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        String str;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str2 = (String) ((HashMap) msg.f247333a).get("requestId");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = (String) ((HashMap) msg.f247333a).get("sessionId");
        if (str4 == null) {
            str4 = "";
        }
        oh5.g gVar = qn3.d.f338224a;
        qn3.a aVar = (qn3.a) qn3.d.f338225b.get(str4);
        if (aVar != null && (str = aVar.f338217b) != null) {
            str3 = str;
        }
        Object[] objArr = new Object[4];
        objArr[0] = str4;
        objArr[1] = str2;
        objArr[2] = str3;
        objArr[3] = aVar != null ? Integer.valueOf(aVar.f338218c) : null;
        m2.j("MicroMsg.JsApiGetImageTransData", "ScanJsApi-Call:getImageTransData sessionId: %s, requestId: %s, result: %s, ocrResultType: %s", objArr);
        HashMap map = new HashMap();
        map.put("requestId", str2);
        map.put("json", str3);
        map.put("ocrResultType", Integer.valueOf(aVar != null ? aVar.f338218c : -1));
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", map);
        return true;
    }

    @Override // gj4.q2
    public String c() {
        return "getImageTransData";
    }
}
