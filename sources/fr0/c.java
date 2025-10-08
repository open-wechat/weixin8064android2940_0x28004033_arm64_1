package fr0;

import android.opengl.GLES30;
import com.tencent.maas.camstudio.frame.TextureVideoFrame;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class c implements TextureVideoFrame {

    /* renamed from: a, reason: collision with root package name */
    public final lm0.c f232899a;

    /* renamed from: b, reason: collision with root package name */
    public long f232900b;

    /* renamed from: c, reason: collision with root package name */
    public long f232901c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f232902d;

    /* renamed from: e, reason: collision with root package name */
    public f f232903e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f232904f;

    public c(lm0.c textureObj, long j16) {
        kotlin.jvm.internal.o.g(textureObj, "textureObj");
        this.f232899a = textureObj;
        this.f232900b = j16;
        this.f232904f = new Object();
    }

    public final void a() {
        synchronized (this.f232904f) {
            while (this.f232902d && this.f232903e == null) {
                this.f232904f.wait();
            }
            f fVar = this.f232903e;
            if (fVar != null) {
                long j16 = fVar.f232909a;
                if (j16 != 0 && GLES30.glIsSync(j16)) {
                    GLES30.glWaitSync(j16, 0, -1L);
                }
                long j17 = fVar.f232909a;
                if (j17 != 0 && GLES30.glIsSync(j17)) {
                    GLES30.glDeleteSync(j17);
                }
                this.f232902d = true;
                this.f232903e = null;
            }
        }
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public int accessibility() {
        return 0;
    }

    @Override // com.tencent.maas.camstudio.frame.TextureVideoFrame
    public long getFenceSyncObj() {
        return this.f232901c;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public int getFrameCWAngle() {
        return 0;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public int getHeight() {
        return this.f232899a.f298752n;
    }

    @Override // com.tencent.maas.camstudio.frame.TextureVideoFrame
    public int getTextureName() {
        return this.f232899a.f298746e;
    }

    @Override // com.tencent.maas.camstudio.frame.Frame
    public long getTimestamp() {
        return this.f232900b;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public int getWidth() {
        return this.f232899a.f298751m;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public boolean isMirrored() {
        return false;
    }

    @Override // com.tencent.maas.camstudio.frame.TextureVideoFrame
    public void release(long j16) {
        m2.j("CamSessionTextureVideoFrame", "release with syncObj " + j16, null);
        synchronized (this.f232904f) {
            f fVar = this.f232903e;
            if (fVar != null) {
                long j17 = fVar.f232909a;
                if (j17 != 0 && GLES30.glIsSync(j17)) {
                    GLES30.glDeleteSync(j17);
                }
                this.f232903e = null;
            }
            this.f232903e = new f(j16);
            this.f232904f.notifyAll();
        }
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public void release() {
        m2.j("CamSessionTextureVideoFrame", "release", null);
        synchronized (this.f232904f) {
            this.f232902d = false;
            this.f232904f.notifyAll();
        }
    }
}
