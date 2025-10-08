package om0;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class j implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f320724d;

    public j(k kVar) {
        this.f320724d = kVar;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        String str = this.f320724d.f320727b;
        StringBuilder sb6 = new StringBuilder("onFrameAvailable, thread:");
        sb6.append(Thread.currentThread());
        sb6.append(", surface timestamp:");
        SurfaceTexture surfaceTexture2 = this.f320724d.f320733h;
        sb6.append(surfaceTexture2 != null ? Long.valueOf(surfaceTexture2.getTimestamp()) : null);
        sb6.append(", drawInOnFrameAvailable:");
        sb6.append(this.f320724d.f320740o);
        m2.j(str, sb6.toString(), null);
        k kVar = this.f320724d;
        SurfaceTexture surfaceTexture3 = kVar.f320733h;
        if (surfaceTexture3 != null) {
            if (surfaceTexture3.getTimestamp() <= 0) {
                kVar.f320744s++;
            } else {
                kVar.f320744s = 0;
            }
            if (!kVar.f320734i || surfaceTexture3.getTimestamp() > 0) {
                kVar.f320749x = surfaceTexture3.getTimestamp();
            } else {
                m2.j(kVar.f320727b, "first frame available and new timestamp still zero!!", null);
                if (kVar.f320744s >= 3) {
                    m2.j(kVar.f320727b, "continue 3 frames pts is zero!!!", null);
                    kVar.f320740o = false;
                    di5.a aVar = kVar.f320742q;
                    if (aVar != null) {
                        aVar.invoke();
                        return;
                    }
                    return;
                }
            }
            if (!kVar.f320734i) {
                kVar.f320734i = true;
            }
            if (kVar.f320740o) {
                Bitmap bitmap = kVar.f320738m;
                if (bitmap != null) {
                    k.a(kVar, kVar.f320749x, bitmap, null);
                    return;
                }
                long j16 = kVar.f320749x;
                di5.l lVar = kVar.f320737l;
                Bitmap bitmap2 = lVar != null ? (Bitmap) lVar.invoke(Long.valueOf(surfaceTexture3.getTimestamp() / 1000)) : null;
                di5.l lVar2 = kVar.f320739n;
                k.a(kVar, j16, bitmap2, lVar2 != null ? (Bitmap) lVar2.invoke(Long.valueOf(surfaceTexture3.getTimestamp() / 1000)) : null);
            }
        }
    }
}
