package p10;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f323658a = new d();

    public final void a(Map extParams, JSONObject extObj) throws JSONException {
        o.g(extParams, "extParams");
        o.g(extObj, "extObj");
        try {
            Iterator<String> itKeys = extObj.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = extObj.get(next);
                if (obj instanceof String) {
                    o.d(next);
                    extParams.put(next, obj);
                } else if (obj instanceof Number) {
                    o.d(next);
                    extParams.put(next, obj.toString());
                } else if (obj instanceof Boolean) {
                    o.d(next);
                    extParams.put(next, obj.toString());
                } else if (obj instanceof JSONObject) {
                    o.d(next);
                    extParams.put(next, obj.toString());
                } else if (o.b(JSONObject.NULL, obj)) {
                    o.d(next);
                    extParams.put(next, "null");
                } else {
                    o.d(next);
                    extParams.put(next, obj.toString());
                }
            }
        } catch (JSONException e16) {
            m2.n("MicroMsg.FTS.AISearchUtils", e16, "", new Object[0]);
        }
    }
}
