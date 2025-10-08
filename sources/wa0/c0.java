package wa0;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class c0 implements Runnable {
    public c0(String str, String str2) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("TopStoryLiteAppJsApiFeatureService", "[TopStoryLiteApp]release k1k Page appid: wxalite71e155e932f19de48da8333a8f225708", null);
        i40.g0 g0Var = (i40.g0) n0.c(i40.g0.class);
        if (g0Var != null) {
            ((com.tencent.mm.feature.lite.i) g0Var).Fd("wxalite71e155e932f19de48da8333a8f225708", "pages/videotab/main");
        }
    }
}
