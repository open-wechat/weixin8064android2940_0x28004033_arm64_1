package x94;

import org.json.JSONObject;

/* loaded from: classes14.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public String f421764d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f421765e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f421766f;

    public y0(z0 z0Var, t0 t0Var) {
        this.f421766f = z0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        z0 z0Var = this.f421766f;
        try {
            z0.a(z0Var, new JSONObject(this.f421764d), this.f421765e);
        } catch (Exception unused) {
        } catch (Throwable th6) {
            z0Var.f421771b = false;
            throw th6;
        }
        z0Var.f421771b = false;
    }
}
