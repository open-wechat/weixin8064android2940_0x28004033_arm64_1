package o51;

import com.tencent.mm.plugin.appbrand.page.kd;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class m implements kd {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f316586a;

    public m(z zVar, f fVar) {
        this.f316586a = fVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.kd
    public void a() throws JSONException {
        f fVar = this.f316586a;
        fVar.getClass();
        m2.j("MicroMsg.AppBrandLivePlayerView", "onExitFullScreen", null);
        fVar.b(false);
    }
}
