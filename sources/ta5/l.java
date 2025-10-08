package ta5;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.StringReader;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class l {
    public l(kotlin.jvm.internal.i iVar) {
    }

    public final JSONObject a(String xml) {
        o.g(xml, "xml");
        try {
            Character ch6 = i.f362883a;
            j jVar = j.f362892e;
            StringReader stringReader = new StringReader(xml);
            e eVar = new e();
            k kVar = new k(stringReader);
            while (kVar.b()) {
                kVar.i("<");
                if (kVar.b()) {
                    i.b(kVar, eVar, null, jVar);
                }
            }
            return new JSONObject(eVar.toString());
        } catch (Exception e16) {
            m2.n("MicroMsg.Json.XmlToJsonUtil", e16, "toJsonString", new Object[0]);
            return null;
        }
    }
}
