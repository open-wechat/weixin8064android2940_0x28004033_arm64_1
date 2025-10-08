package wa0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import rd5.t0;
import rd5.u0;

/* loaded from: classes9.dex */
public final class a0 implements i40.f0 {

    /* renamed from: a */
    public final /* synthetic */ String f390035a;

    /* renamed from: b */
    public final /* synthetic */ String f390036b;

    /* renamed from: c */
    public final /* synthetic */ long f390037c;

    /* renamed from: d */
    public final /* synthetic */ d0 f390038d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f390039e;

    public a0(String str, String str2, long j16, d0 d0Var, JSONObject jSONObject) {
        this.f390035a = str;
        this.f390036b = str2;
        this.f390037c = j16;
        this.f390038d = d0Var;
        this.f390039e = jSONObject;
    }

    @Override // i40.f0
    public void fail() {
        m2.e("TopStoryLiteAppJsApiFeatureService", "createStore fail", null);
    }

    @Override // i40.f0
    public void success() {
        m2.j("TopStoryLiteAppJsApiFeatureService", "create k1k liteapp store appid:" + this.f390035a, null);
        ConcurrentHashMap concurrentHashMap = d0.f390044e;
        ConcurrentHashMap concurrentHashMap2 = d0.f390045f;
        String str = this.f390036b;
        u0 u0Var = t0.f344539d;
        z zVar = new z(this.f390038d, this.f390035a, this.f390039e);
        long j16 = this.f390037c;
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        de5.c cVarZ = t0Var.z(zVar, j16, false);
        kotlin.jvm.internal.o.f(cVarZ, "uiDelay(...)");
        concurrentHashMap2.put(str, cVarZ);
    }
}
