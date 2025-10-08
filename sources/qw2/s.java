package qw2;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.gamelive.GameLiveAppbrandProcessService$EnterFinderLiveRequest;
import com.tencent.mm.plugin.gamelive.GameLiveAppbrandProcessService$EnterFinderLiveResult;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f340641d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandProxyUIProcessTask$ProcessRequest f340642e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(u uVar, AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        super(1);
        this.f340641d = uVar;
        this.f340642e = appBrandProxyUIProcessTask$ProcessRequest;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        u uVar = this.f340641d;
        if (zBooleanValue) {
            m2.j(uVar.TAG, "recover success", null);
        } else {
            m2.j(uVar.TAG, "recover failed, start game again", null);
            g1 g1Var = (g1) bv4.n0.c(g1.class);
            MMActivity activityContext = uVar.getActivityContext();
            kotlin.jvm.internal.o.f(activityContext, "access$getActivityContext(...)");
            GameLiveAppbrandProcessService$EnterFinderLiveRequest gameLiveAppbrandProcessService$EnterFinderLiveRequest = (GameLiveAppbrandProcessService$EnterFinderLiveRequest) this.f340642e;
            g1Var.ya(activityContext, gameLiveAppbrandProcessService$EnterFinderLiveRequest.getAppid(), gameLiveAppbrandProcessService$EnterFinderLiveRequest.getVersionType(), true, gameLiveAppbrandProcessService$EnterFinderLiveRequest.getCom.tencent.kinda.framework.widget.tools.ConstantsKinda.INTENT_LITEAPP_PATH java.lang.String(), gameLiveAppbrandProcessService$EnterFinderLiveRequest.getReportInfo(), gameLiveAppbrandProcessService$EnterFinderLiveRequest.getEntranceType(), gameLiveAppbrandProcessService$EnterFinderLiveRequest.getEntranceId());
        }
        uVar.finishProcess(new GameLiveAppbrandProcessService$EnterFinderLiveResult(0));
        return oh5.f0.f319900a;
    }
}
