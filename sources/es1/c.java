package es1;

import com.tencent.mm.sdk.platformtools.a3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c f223603d = new c();

    public c() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("WebKit-Version", (String) ((oh5.n) k.f223615m).getValue());
        jSONObject.put("User-Agent", "MMDevTools");
        jSONObject.put("Protocol-Version", "1.3");
        jSONObject.put("Browser", "chrome/70");
        jSONObject.put("Android-Package", a3.f181961b);
        return jSONObject.toString();
    }
}
