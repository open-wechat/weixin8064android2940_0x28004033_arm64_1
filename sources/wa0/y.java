package wa0;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d0 f390083d;

    /* renamed from: e */
    public final /* synthetic */ String f390084e;

    /* renamed from: f */
    public final /* synthetic */ JSONObject f390085f;

    public y(d0 d0Var, String str, JSONObject jSONObject) {
        this.f390083d = d0Var;
        this.f390084e = str;
        this.f390085f = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0.aa(this.f390083d, this.f390084e, this.f390085f);
    }
}
