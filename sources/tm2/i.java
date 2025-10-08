package tm2;

import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f365872d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(JSONObject jSONObject) {
        super(0);
        this.f365872d = jSONObject;
    }

    @Override // di5.a
    public Object invoke() {
        String string = this.f365872d.toString();
        o.f(string, "toString(...)");
        return string;
    }
}
