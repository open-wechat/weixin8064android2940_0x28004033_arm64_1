package ne;

import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineRuntime;
import com.tencent.skyline.jni.SkylineRuntimeInfo;

/* loaded from: classes8.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f310596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppServiceSkylineExtensionImpl f310597e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(s1 s1Var, AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl) {
        super(0);
        this.f310596d = s1Var;
        this.f310597e = appServiceSkylineExtensionImpl;
    }

    @Override // di5.a
    public Object invoke() {
        s1 s1Var = this.f310596d;
        AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl = this.f310597e;
        s1Var.getClass();
        SkylineRuntime skylineRuntime = appServiceSkylineExtensionImpl.f29222d;
        ge.n nVarJ = s1Var.f310637e.J();
        if (skylineRuntime == null || nVarJ == null) {
            StringBuilder sb6 = new StringBuilder("getSkylineRuntimeInfo fail, skylineRuntime is null?: ");
            sb6.append(skylineRuntime == null);
            sb6.append(", appbrandRuntime is null?: ");
            sb6.append(nVarJ == null);
            m2.j("SkylineViewRenderEngine", sb6.toString(), null);
            return null;
        }
        SkylineRuntimeInfo skylineRuntimeInfo = new SkylineRuntimeInfo();
        skylineRuntimeInfo.appId = nVarJ.f70470m;
        skylineRuntimeInfo.clientRevision = qq2.h.a();
        skylineRuntimeInfo.sessionId = nVarJ.a0().f28806v;
        skylineRuntimeInfo.instanceId = nVarJ.a0().f28808w;
        skylineRuntimeInfo.appVersion = nVarJ.A1();
        skylineRuntimeInfo.appVersionType = nVarJ.f70472o.f72851g + 1;
        skylineRuntimeInfo.appServiceType = nVarJ.a0().f28816z + 1000;
        m2.j("SkylineViewRenderEngine", "getSkylineRuntimeInfo build info", null);
        m2.j("SkylineViewRenderEngine", "getSkylineRuntimeInfo finished", null);
        return skylineRuntimeInfo;
    }
}
