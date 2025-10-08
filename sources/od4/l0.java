package od4;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class l0 extends SurfaceTexture {

    /* renamed from: a, reason: collision with root package name */
    public final String f318820a;

    public l0(int i16) {
        super(i16);
        this.f318820a = "MicroMsg.VoipSurfaceTexture";
        try {
            detachFromGLContext();
        } catch (Exception unused) {
            m2.j(this.f318820a, "detachFromGLContext  in init error", null);
        }
    }
}
