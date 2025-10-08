package vc;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public b f380898a;

    /* renamed from: b, reason: collision with root package name */
    public JSONObject f380899b;

    public String toString() {
        HashMap map = new HashMap();
        map.put("type", this.f380898a.name());
        map.put("data", this.f380899b);
        return new JSONObject(map).toString();
    }
}
