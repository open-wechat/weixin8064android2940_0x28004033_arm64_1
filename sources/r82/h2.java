package r82;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f343216d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(kotlin.jvm.internal.h0 h0Var) {
        super(2);
        this.f343216d = h0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        String key = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(key, "key");
        ((JSONObject) this.f343216d.f292782d).put(key, iIntValue);
        return oh5.f0.f319900a;
    }
}
