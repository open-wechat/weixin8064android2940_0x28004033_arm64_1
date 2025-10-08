package qw2;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.gamelive.GameLiveAppbrandProcessService$EnterFinderLiveRequest;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* loaded from: classes8.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f340594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f340595e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f340596f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f340597g;

    public g0(k6 k6Var, Context context, String str, int i16) {
        this.f340594d = k6Var;
        this.f340595e = context;
        this.f340596f = str;
        this.f340597g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws ExecutionException, InterruptedException {
        h7 h7VarG2 = this.f340594d.g2();
        jd.g gVar = h7VarG2 != null ? (jd.g) h7VarG2.P0(jd.g.class) : null;
        if (gVar != null) {
            ((jd.o) gVar).S(true, false, new kd.c());
        }
        String str = this.f340596f;
        int i16 = this.f340597g;
        v[] vVarArr = v.f340648d;
        GameLiveAppbrandProcessService$EnterFinderLiveRequest gameLiveAppbrandProcessService$EnterFinderLiveRequest = new GameLiveAppbrandProcessService$EnterFinderLiveRequest(str, i16, 1, 0, null, null, 0, 0L, 248, null);
        f0 f0Var = f0.f340592a;
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(this.f340595e, AppBrandProcessProxyUI.class, gameLiveAppbrandProcessService$EnterFinderLiveRequest, f0Var, null);
    }
}
