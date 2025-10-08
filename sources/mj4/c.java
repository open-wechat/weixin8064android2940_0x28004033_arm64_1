package mj4;

import org.json.JSONObject;
import zc.e;

/* loaded from: classes6.dex */
public class c extends e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f305629a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f305630b;

    public c(String str, JSONObject jSONObject) {
        this.f305629a = str;
        this.f305630b = jSONObject;
    }

    @Override // zc.e
    public JSONObject a() {
        return this.f305630b;
    }

    @Override // zc.e
    public String b() {
        return this.f305629a;
    }
}
