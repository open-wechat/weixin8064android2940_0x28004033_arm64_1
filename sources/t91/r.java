package t91;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f362688d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f362689e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f362690f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(z zVar, String str, int i16) {
        super(0);
        this.f362688d = zVar;
        this.f362689e = str;
        this.f362690f = i16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        x0 x0VarA = this.f362688d.a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(StateEvent.Name.MESSAGE, this.f362689e);
        jSONObject.put("frameId", this.f362690f);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        x0VarA.d0("onMessageFromMiniprogram", string);
        return oh5.f0.f319900a;
    }
}
