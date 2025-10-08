package wa0;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f390041d;

    public b0(String str, String str2, Context context) {
        this.f390041d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("TopStoryLiteAppJsApiFeatureService", "[TopStoryLiteApp]did preload top story liteapp: wxalite71e155e932f19de48da8333a8f225708 pages/videotab/main", null);
        i40.e0 e0Var = new i40.e0();
        e0Var.f266646a = "wxalite71e155e932f19de48da8333a8f225708";
        e0Var.f266647b = "pages/videotab/main";
        e0Var.f266648c = false;
        i40.g0 g0Var = (i40.g0) n0.c(i40.g0.class);
        if (g0Var != null) {
            ((com.tencent.mm.feature.lite.i) g0Var).jd(this.f390041d, e0Var);
        }
    }
}
