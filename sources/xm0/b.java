package xm0;

import android.graphics.Point;
import android.media.Image;
import android.media.ImageReader;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import ym0.l;

/* loaded from: classes13.dex */
public final class b implements ImageReader.OnImageAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f424778d;

    public b(c cVar) {
        this.f424778d = cVar;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markImageAvailable", null);
        g0.INSTANCE.B(1099L, 13L, 1L);
        c cVar = this.f424778d;
        l lVar = cVar.f424786g;
        ym0.c cVar2 = ym0.c.f437746a;
        Point point = ym0.c.f437750e;
        o.d(point);
        boolean z16 = !o.b(ym0.c.f437748c, cVar2.b(1));
        Image imageAcquireLatestImage = imageReader.acquireLatestImage();
        o.f(imageAcquireLatestImage, "acquireLatestImage(...)");
        cVar.post(new ym0.a(lVar, point, z16, imageAcquireLatestImage, new a(cVar)));
    }
}
