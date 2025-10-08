package f74;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.pigeon.ting.TingMVTextureUpdateListenerApi;
import com.tencent.pigeon.ting.TingTextureInfo;
import io.flutter.view.TextureRegistry;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a84.b f227090d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a3 f227091e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f227092f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f227093g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f227094h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(a84.b bVar, a3 a3Var, String str, String str2, di5.l lVar) {
        super(0);
        this.f227090d = bVar;
        this.f227091e = a3Var;
        this.f227092f = str;
        this.f227093g = str2;
        this.f227094h = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        a84.b bVar = this.f227090d;
        if (bVar != null) {
            a3 a3Var = this.f227091e;
            if (a3Var.f226595h == null) {
                v4.f("prepared, " + bVar + ", but api not ready", "FlutterTingMVTexturePlugin");
            } else {
                int iVideoWidth = bVar.videoWidth();
                int iVideoHeight = bVar.videoHeight();
                v4.g("prepared, " + bVar + ", width:" + iVideoWidth + ", height:" + iVideoHeight, "FlutterTingMVTexturePlugin");
                StringBuilder sb6 = new StringBuilder();
                String str = this.f227092f;
                sb6.append(str);
                sb6.append('_');
                String str2 = this.f227093g;
                sb6.append(str2);
                String string = sb6.toString();
                HashMap map = a3Var.f226591d;
                Object objCreateSurfaceTexture = map.get(string);
                if (objCreateSurfaceTexture == null) {
                    v4.e("create entry", "FlutterTingMVTexturePlugin");
                    TextureRegistry textureRegistry = a3Var.f226594g;
                    objCreateSurfaceTexture = textureRegistry != null ? textureRegistry.createSurfaceTexture() : null;
                }
                TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = (TextureRegistry.SurfaceTextureEntry) objCreateSurfaceTexture;
                if (surfaceTextureEntry != null) {
                    map.put(string, objCreateSurfaceTexture);
                    SurfaceTexture surfaceTexture = surfaceTextureEntry.surfaceTexture();
                    surfaceTexture.setDefaultBufferSize(iVideoWidth, iVideoHeight);
                    bVar.setSurface(new Surface(surfaceTexture));
                    TingTextureInfo tingTextureInfo = new TingTextureInfo(Long.valueOf(surfaceTextureEntry.id()), Long.valueOf(iVideoWidth), Long.valueOf(iVideoHeight));
                    this.f227094h.invoke(tingTextureInfo);
                    TingMVTextureUpdateListenerApi tingMVTextureUpdateListenerApi = a3Var.f226595h;
                    if (tingMVTextureUpdateListenerApi != null) {
                        tingMVTextureUpdateListenerApi.onTextureUpdate(str, str2, tingTextureInfo, w2.f227076d);
                    }
                    v4.e("TextureInfo id:" + tingTextureInfo.getTextureId() + ", width:" + tingTextureInfo.getTextureWidth() + ", height:" + tingTextureInfo.getTextureHeight(), "FlutterTingMVTexturePlugin");
                } else {
                    v4.g("createOnPrepared onPrepared, entry is null", "FlutterTingMVTexturePlugin");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
