package at0;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.maas.MaasFlutterApi;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.view.TextureRegistry;
import kotlin.Result;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ls0.g5;
import ls0.l7;
import ph5.p0;

/* loaded from: classes6.dex */
public final class m implements FlutterPlugin, MaasFlutterApi {

    /* renamed from: e, reason: collision with root package name */
    public TextureRegistry f9074e;

    /* renamed from: g, reason: collision with root package name */
    public l7 f9076g;

    /* renamed from: h, reason: collision with root package name */
    public TextureRegistry.SurfaceTextureEntry f9077h;

    /* renamed from: i, reason: collision with root package name */
    public Surface f9078i;

    /* renamed from: d, reason: collision with root package name */
    public final os0.h f9073d = new os0.h("TemplateRecommendv2", false, true, -1, false, p0.f327427d, 0, false, null, false);

    /* renamed from: f, reason: collision with root package name */
    public final x0 f9075f = y0.b();

    @Override // com.tencent.pigeon.maas.MaasFlutterApi
    public void initRenderSurface(long j16, long j17, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "initRenderSurface: width " + j16 + ", height " + j17, null);
        StringBuilder sb6 = new StringBuilder("setReportScene: 6, field: ");
        sb6.append(ms0.a.f306466b);
        m2.j("MicroMsg.MaasMovieSessionManager", sb6.toString(), null);
        ms0.a.f306466b = 6;
        if (this.f9078i != null) {
            m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "initRenderSurface: renderSurface is not null", null);
            return;
        }
        TextureRegistry textureRegistry = this.f9074e;
        if (textureRegistry == null) {
            m2.e("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "textureRegistry is null", null);
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(-1L)));
            return;
        }
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntryCreateSurfaceTexture = textureRegistry.createSurfaceTexture();
        if (surfaceTextureEntryCreateSurfaceTexture == null) {
            m2.e("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "createTexture error", null);
            Result.Companion companion2 = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(-1L)));
            return;
        }
        Surface surface = this.f9078i;
        if (surface != null) {
            surface.release();
        }
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = this.f9077h;
        if (surfaceTextureEntry != null) {
            surfaceTextureEntry.release();
        }
        Surface surface2 = new Surface(surfaceTextureEntryCreateSurfaceTexture.surfaceTexture());
        surfaceTextureEntryCreateSurfaceTexture.surfaceTexture().setDefaultBufferSize((int) j16, (int) j17);
        this.f9077h = surfaceTextureEntryCreateSurfaceTexture;
        this.f9078i = surface2;
        g5.s(g5.f299614a, false, null, false, 7, null);
        Result.Companion companion3 = Result.INSTANCE;
        callback.invoke(Result.m310boximpl(Result.m311constructorimpl(Long.valueOf(surfaceTextureEntryCreateSurfaceTexture.id()))));
        m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "initRenderSurface id " + surfaceTextureEntryCreateSurfaceTexture.id(), null);
        if (this.f9076g != null) {
            m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "initRenderSurface: setSurface", null);
            l7 l7Var = this.f9076g;
            if (l7Var != null) {
                l7Var.f299793a.setSurface(surface2);
            }
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "onAttachedToEngine", null);
        this.f9074e = p06.getTextureRegistry();
        MaasFlutterApi.Companion companion = MaasFlutterApi.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        MaasFlutterApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "onDetachedFromEngine", null);
        this.f9074e = null;
    }

    @Override // com.tencent.pigeon.maas.MaasFlutterApi
    public void recreateCreation(String templateId, String musicId, di5.l callback) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        kotlin.jvm.internal.o.g(musicId, "musicId");
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "recreateCreation: " + templateId + ' ' + musicId, null);
        kotlinx.coroutines.l.d(this.f9075f, null, null, new d(this, templateId, musicId, callback, null), 3, null);
    }

    @Override // com.tencent.pigeon.maas.MaasFlutterApi
    public void release() {
        m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "release", null);
        l7 l7Var = this.f9076g;
        if (l7Var != null) {
            l7Var.f299793a.setSurface(null);
        }
        l7 l7Var2 = this.f9076g;
        if (l7Var2 != null) {
            l7Var2.k();
        }
        this.f9076g = null;
        Surface surface = this.f9078i;
        if (surface != null) {
            surface.release();
        }
        this.f9078i = null;
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = this.f9077h;
        if (surfaceTextureEntry != null) {
            surfaceTextureEntry.release();
        }
        this.f9077h = null;
    }

    @Override // com.tencent.pigeon.maas.MaasFlutterApi
    public void startMovieCreation(String templateId, String musicId, byte[] mediaInfo, di5.l callback) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        kotlin.jvm.internal.o.g(musicId, "musicId");
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "startMovieCreation() called with: templateId = " + templateId + ", musicId = " + musicId + ", mediaInfo = " + mediaInfo, null);
        kotlinx.coroutines.l.d(this.f9075f, null, null, new j(this, mediaInfo, templateId, musicId, callback, null), 3, null);
    }

    @Override // com.tencent.pigeon.maas.MaasFlutterApi
    public void startPlay(long j16, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "startPlay: " + j16, null);
        kotlinx.coroutines.l.d(this.f9075f, null, null, new k(this, j16, callback, null), 3, null);
    }

    @Override // com.tencent.pigeon.maas.MaasFlutterApi
    public void stopPlay(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "stopPlay", null);
        kotlinx.coroutines.l.d(this.f9075f, null, null, new l(this, callback, null), 3, null);
    }
}
