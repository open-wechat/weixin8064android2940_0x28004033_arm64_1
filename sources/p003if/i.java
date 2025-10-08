package p003if;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import kf.c;
import kf.d;
import t81.a0;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f269693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f269694e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f269695f;

    public i(f fVar, int i16, int i17) {
        this.f269695f = fVar;
        this.f269693d = i16;
        this.f269694e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f269695f;
        int i16 = this.f269693d;
        int i17 = this.f269694e;
        if (!fVar.B) {
            m2.j(fVar.B(), "onMediaPlayerError, mp released", null);
            return;
        }
        m2.j(fVar.B(), "onError, what:%d, extra:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        d dVar = fVar.f269650n;
        if (dVar != null) {
            m2.j("MicroMsg.SameLayer.AppBrandVideoErrorHandler", "onVideoError(%d, %d)", Integer.valueOf(i16), Integer.valueOf(i17));
            c cVar = ((a0) dVar).f362269a;
            if (cVar != null) {
                cVar.a(i16 == -1024 ? "VIDEO_ERROR" : i16 == -20000 ? "MEDIA_ERR_DRM" : (i16 == -1010 || i16 == -1007) ? "MEDIA_ERR_SRC_NOT_SUPPORTED" : (i16 != -1004 ? w4.s(a3.f181960a) : w4.s(a3.f181960a)) ? "MEDIA_ERR_DECODE" : "MEDIA_ERR_NETWORK", i16, i17);
            }
        }
    }
}
