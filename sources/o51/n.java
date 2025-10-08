package o51;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class n implements com.tencent.mm.plugin.appbrand.jsapi.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f316591d;

    public n(z zVar, f fVar) {
        this.f316591d = fVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.x
    public void b() {
        k1 k1VarJ = ((o1) this.f316591d.f316552e).j();
        m2.j("MicroMsg.AppBrandLivePlayerView", "onForeground code:%d info:%s", Integer.valueOf(k1VarJ.f316580a), k1VarJ.f316581b);
    }
}
