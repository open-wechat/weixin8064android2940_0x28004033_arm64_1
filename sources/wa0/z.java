package wa0;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f390086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f390087e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f390088f;

    public z(d0 d0Var, String str, JSONObject jSONObject) {
        this.f390086d = d0Var;
        this.f390087e = str;
        this.f390088f = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0.aa(this.f390086d, this.f390087e, this.f390088f);
    }
}
