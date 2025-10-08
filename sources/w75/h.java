package w75;

import android.util.SparseArray;
import com.tencent.pigeon.voipmp.ILinkVoIPRenderPlatformFeature;
import com.tencent.pigeon.voipmp.ILinkVoIPTextureInfo;
import io.flutter.view.TextureRegistry;
import kotlin.jvm.internal.o;
import u75.m0;
import u75.o0;
import u75.r0;

/* loaded from: classes12.dex */
public final class h implements ILinkVoIPRenderPlatformFeature {

    /* renamed from: a, reason: collision with root package name */
    public r0 f389614a;

    public final void a(r0 textureManager) {
        o.g(textureManager, "textureManager");
        n85.c.f309425a.i("MicroMsg.ILinkVoIPRenderApiImpl", "bindTextureManager " + textureManager, new Object[0]);
        this.f389614a = textureManager;
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPRenderPlatformFeature
    public ILinkVoIPTextureInfo getRenderTexture(long j16) {
        int i16;
        r0 r0Var = this.f389614a;
        o0 o0Var = null;
        if (r0Var == null) {
            o.o("textureManager");
            throw null;
        }
        int i17 = (int) j16;
        SparseArray sparseArray = r0Var.f371146d;
        m0 m0Var = (m0) sparseArray.get(i17);
        if (m0Var == null) {
            TextureRegistry.SurfaceTextureEntry surfaceTextureEntryCreateSurfaceTexture = r0Var.f371144b.createSurfaceTexture();
            o.f(surfaceTextureEntryCreateSurfaceTexture, "createSurfaceTexture(...)");
            m0 m0Var2 = new m0(surfaceTextureEntryCreateSurfaceTexture);
            sparseArray.put(i17, m0Var2);
            m0Var = m0Var2;
        }
        r0Var.f371145c.b(i17, m0Var);
        o0 o0Var2 = (o0) r0Var.f371147e.get(i17);
        if (o0Var2 != null) {
            m0Var.a(o0Var2.f371069b, o0Var2.f371070c);
            o0Var = o0Var2;
        }
        StringBuilder sb6 = new StringBuilder("getTexture ");
        sb6.append(i17);
        sb6.append(' ');
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = m0Var.f371046d;
        sb6.append(surfaceTextureEntry.id());
        n85.c.f309425a.i("MicroMsg.ILinkVoIP.FlutterTextureManager", sb6.toString(), new Object[0]);
        long jId = surfaceTextureEntry.id();
        double d16 = (o0Var == null || (i16 = o0Var.f371070c) == 0) ? 0.0d : o0Var.f371069b / i16;
        long j17 = o0Var != null ? o0Var.f371071d : 0L;
        n85.c.f309425a.i("MicroMsg.ILinkVoIPRenderApiImpl", "getRenderTexture for " + j16 + " ret " + jId, new Object[0]);
        return new ILinkVoIPTextureInfo(jId, j17, d16);
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPRenderPlatformFeature
    public void release(long j16) {
        n85.c.f309425a.i("MicroMsg.ILinkVoIPRenderApiImpl", "release texture for " + j16, new Object[0]);
        r0 r0Var = this.f389614a;
        if (r0Var == null) {
            o.o("textureManager");
            throw null;
        }
        int i16 = (int) j16;
        n85.c.f309425a.i("MicroMsg.ILinkVoIP.FlutterTextureManager", "releaseTexture " + i16, new Object[0]);
        SparseArray sparseArray = r0Var.f371146d;
        m0 m0Var = (m0) sparseArray.get(i16);
        if (m0Var != null) {
            r0Var.f371145c.g(i16, m0Var);
            m0Var.f371046d.release();
        }
        sparseArray.delete(i16);
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPRenderPlatformFeature
    public void updateTextureSize(long j16, long j17, long j18) {
        r0 r0Var = this.f389614a;
        if (r0Var == null) {
            o.o("textureManager");
            throw null;
        }
        int i16 = (int) j17;
        int i17 = (int) j18;
        m0 m0Var = (m0) r0Var.f371146d.get((int) j16);
        if (m0Var != null) {
            m0Var.a(i16, i17);
        }
    }
}
