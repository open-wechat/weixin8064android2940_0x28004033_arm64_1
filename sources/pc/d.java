package pc;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import mq4.l;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class d {

    /* renamed from: c, reason: collision with root package name */
    public static final c f326507c = new c(null);

    /* renamed from: d, reason: collision with root package name */
    public static volatile d f326508d;

    /* renamed from: a, reason: collision with root package name */
    public final Map f326509a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public int f326510b;

    public d(i iVar) {
    }

    public final Bundle a(JSONObject jsonObject) throws JSONException {
        o.g(jsonObject, "jsonObject");
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jsonObject.keys();
        o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jsonObject.get(next);
            if (obj instanceof String) {
                bundle.putString(next, (String) obj);
            } else if (obj instanceof Integer) {
                bundle.putInt(next, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(next, ((Number) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(next, ((Number) obj).doubleValue());
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(next, ((Boolean) obj).booleanValue());
            } else if (obj instanceof JSONObject) {
                bundle.putBundle(next, a((JSONObject) obj));
            }
        }
        return bundle;
    }

    public final synchronized int b(String event, l callback) {
        int i16;
        List arrayList;
        o.g(event, "event");
        o.g(callback, "callback");
        m2.j("LiteApp.ModuleEventManager", "registerEventCallback, event: %s", event);
        i16 = this.f326510b + 1;
        this.f326510b = i16;
        if (this.f326509a.containsKey(event)) {
            Object obj = ((LinkedHashMap) this.f326509a).get(event);
            o.d(obj);
            arrayList = (List) obj;
        } else {
            arrayList = new ArrayList();
        }
        arrayList.add(new b(i16, callback));
        this.f326509a.put(event, arrayList);
        return i16;
    }
}
