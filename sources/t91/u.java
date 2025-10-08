package t91;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f362703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f362704e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(z zVar, int i16) {
        super(0);
        this.f362703d = zVar;
        this.f362704e = i16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        z zVar = this.f362703d;
        String str = zVar.f362730e;
        StringBuilder sb6 = new StringBuilder("onRemoveFrame frameId:");
        int i16 = this.f362704e;
        sb6.append(i16);
        m2.j(str, sb6.toString(), null);
        x0 x0VarA = zVar.a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("frameId", i16);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        x0VarA.d0("onRemoveFrame", string);
        return oh5.f0.f319900a;
    }
}
