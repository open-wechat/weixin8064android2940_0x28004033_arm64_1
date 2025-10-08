package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.config.GetOnLineInfoInfoResult;
import com.tencent.mm.plugin.gamelife.conversation.GameLifeOutputDataWrapper;

/* loaded from: classes6.dex */
public class a7 implements com.tencent.mm.plugin.appbrand.ipc.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k6 f70567a;

    public a7(k6 k6Var) {
        this.f70567a = k6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.i0
    public void a(Object obj) {
        if (obj instanceof GetOnLineInfoInfoResult) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "onCustomDataNotify, appId[%s], GetOnLineInfoInfoResult", this.f70567a.f70470m);
            GetOnLineInfoInfoResult getOnLineInfoInfoResult = (GetOnLineInfoInfoResult) obj;
            i6.a(this.f70567a.f70470m).f73920p = getOnLineInfoInfoResult.f72930d;
            i6.a(this.f70567a.f70470m).f73921q = getOnLineInfoInfoResult.f72931e;
            i6.a(this.f70567a.f70470m).f73922r = getOnLineInfoInfoResult.f72932f;
            i6.a(this.f70567a.f70470m).f73923s = getOnLineInfoInfoResult.f72933g;
        }
        if (obj instanceof GameLifeOutputDataWrapper) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "gamelifeManager ,get event,GameLifeOutputDataWrapper.onCustomDataNotify, appId[%s]", this.f70567a.f70470m);
            com.tencent.mm.plugin.appbrand.service.c0 component = (com.tencent.mm.plugin.appbrand.service.c0) this.f70567a.f70473p;
            GameLifeOutputDataWrapper gameLifeOutputDataWrapper = (GameLifeOutputDataWrapper) obj;
            String sessionId = gameLifeOutputDataWrapper.f133530d;
            String fromUserName = gameLifeOutputDataWrapper.f133531e;
            String toUserName = gameLifeOutputDataWrapper.f133532f;
            j51.a aVar = j51.a.f276885i;
            kotlin.jvm.internal.o.g(component, "component");
            kotlin.jvm.internal.o.g(sessionId, "sessionId");
            kotlin.jvm.internal.o.g(fromUserName, "fromUserName");
            kotlin.jvm.internal.o.g(toUserName, "toUserName");
            j51.a aVar2 = j51.a.f276885i;
            aVar2.u(component);
            aVar2.t(ph5.c1.j(new oh5.l("sessionId", sessionId), new oh5.l("fromUserName", fromUserName), new oh5.l("toUserName", toUserName)));
            aVar2.m();
        }
    }
}
