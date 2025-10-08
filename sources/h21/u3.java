package h21;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f258383d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f258384e;

    public u3(s3 s3Var, String str, String str2) {
        this.f258383d = str;
        this.f258384e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            g1.b(this.f258384e, n2.a(new JSONObject(this.f258383d)).f414966d, true);
        } catch (Exception unused) {
        }
    }
}
