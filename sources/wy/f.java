package wy;

import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final f f418092d = new f();

    public f() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        JSONObject jSONObjectPut = new JSONObject().put("element_id", it);
        kotlin.jvm.internal.o.f(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
