package d81;

import com.tencent.mm.plugin.appbrand.jsapi.j0;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f208965d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f208966e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f208967f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f208968g;

    public o(j0 j0Var, r rVar, JSONObject jSONObject, int i16) {
        this.f208965d = j0Var;
        this.f208966e = rVar;
        this.f208967f = jSONObject;
        this.f208968g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j0 j0Var = this.f208965d;
        kotlin.jvm.internal.o.e(j0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<com.tencent.mm.plugin.appbrand.jsapi.AppBrandComponent>");
        ((com.tencent.mm.plugin.appbrand.jsapi.f) j0Var).A(this.f208966e, this.f208967f, this.f208968g);
    }
}
