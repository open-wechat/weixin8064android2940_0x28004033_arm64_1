package k03;

import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* loaded from: classes11.dex */
public final class o implements com.tencent.mm.plugin.lite.api.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f285421a;

    public o(p pVar) {
        this.f285421a = pVar;
    }

    @Override // com.tencent.mm.plugin.lite.api.g
    public void a(Map map) {
    }

    @Override // com.tencent.mm.plugin.lite.api.g
    public void b(Map map) {
    }

    @Override // com.tencent.mm.plugin.lite.api.g
    public void c(Map map) {
    }

    @Override // com.tencent.mm.plugin.lite.api.g
    public void d(Map map) {
    }

    @Override // com.tencent.mm.plugin.lite.api.g
    public void e(Map map) {
    }

    @Override // com.tencent.mm.plugin.lite.api.g
    public void f(Map map) {
        m2.j("MicroMsg.LiteAppCameraView", "LiteAppCamera channel invokeMethod cameraInitEvent", null);
        MethodChannel methodChannel = this.f285421a.f285428m;
        if (methodChannel != null) {
            methodChannel.invokeMethod("cameraInitEvent", map);
        }
    }
}
