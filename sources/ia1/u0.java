package ia1;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class u0 implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f268861a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0 f268862b;

    public u0(x0 x0Var, String str) {
        this.f268862b = x0Var;
        this.f268861a = str;
    }

    @Override // ia1.d
    public void a(JSONObject jSONObject) {
    }

    @Override // ia1.d
    public void b(int i16, long j16, long j17) {
    }

    @Override // ia1.d
    public void c(int i16, String str, String str2, int i17, long j16, Map map) {
        if (i16 == -1) {
            return;
        }
        synchronized (this.f268862b.f268882i) {
            Map map2 = this.f268862b.f268882i;
            String str3 = this.f268861a;
            ((HashMap) map2).put(str3, new w0(str2, str, str3, i17, j16));
        }
    }

    @Override // ia1.d
    public void d(int i16, String str, int i17) {
    }
}
