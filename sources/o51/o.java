package o51;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class o implements com.tencent.mm.plugin.appbrand.jsapi.v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f316594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f316595e;

    public o(z zVar, com.tencent.mm.plugin.appbrand.jsapi.t tVar, f fVar) {
        this.f316594d = tVar;
        this.f316595e = fVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public void c() {
        com.tencent.mm.plugin.appbrand.w0 w0VarD = com.tencent.mm.plugin.appbrand.x0.d(this.f316594d.getAppId());
        m2.j("MicroMsg.JsApiInsertLivePlayer", "LivePlayer enter background, pause type:%s", w0VarD.name());
        f fVar = this.f316595e;
        k1 k1VarQ = ((o1) fVar.f316552e).q(fVar.f316551d, w0VarD);
        m2.j("MicroMsg.AppBrandLivePlayerView", "onBackground code:%d info:%s", Integer.valueOf(k1VarQ.f316580a), k1VarQ.f316581b);
    }
}
