package tb4;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import vj.s7;

/* loaded from: classes3.dex */
public final class f2 implements s7 {

    /* renamed from: a */
    public final /* synthetic */ long f363096a;

    /* renamed from: b */
    public final /* synthetic */ l2 f363097b;

    /* renamed from: c */
    public final /* synthetic */ di5.q f363098c;

    /* renamed from: d */
    public final /* synthetic */ boolean f363099d;

    public f2(long j16, l2 l2Var, di5.q qVar, boolean z16) {
        this.f363096a = j16;
        this.f363097b = l2Var;
        this.f363098c = qVar;
        this.f363099d = z16;
    }

    @Override // vj.s7
    public void a(Exception e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiPhotoEditContainerPlugin", "photoEditor onError: %s", e16);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 125L, 1L, false);
        boolean z16 = x8.f182599a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 128L, SystemClock.elapsedRealtime() - this.f363096a, false);
        this.f363097b.getClass();
        this.f363098c.invoke(Boolean.FALSE, null, Boolean.valueOf(this.f363099d));
    }

    @Override // vj.s7
    public void b(Bitmap bitmap, boolean z16) throws IOException {
        StringBuilder sb6 = new StringBuilder("photoEditor onSuccess: ");
        sb6.append(bitmap);
        sb6.append(" isNever\uff1a");
        sb6.append(z16);
        sb6.append("  cost:");
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j16 = this.f363096a;
        sb6.append(jElapsedRealtime - j16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiPhotoEditContainerPlugin", sb6.toString(), null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 128L, SystemClock.elapsedRealtime() - j16, false);
        if (bitmap == null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 126L, 1L, false);
        }
        if (bitmap != null) {
            yi3.h hVar = yi3.h.f437076a;
            hVar.n("KEY_CROP_MEDIA_WIDTH_INT", Integer.valueOf(bitmap.getWidth()));
            hVar.n("KEY_CROP_MEDIA_HEIGHT_INT", Integer.valueOf(bitmap.getHeight()));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiPhotoEditContainerPlugin", "photo width: " + bitmap.getWidth() + "  height:" + bitmap.getHeight(), null);
            StringBuilder sb7 = new StringBuilder();
            sb7.append(kk3.c0.f290904a.n());
            sb7.append(bitmap.hashCode());
            String string = sb7.toString();
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, string, true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiPhotoEditContainerPlugin", "saveBitmapToImage  cost:" + (SystemClock.elapsedRealtime() - j16) + "  path:" + string, null);
            this.f363097b.getClass();
            SystemClock.elapsedRealtime();
            this.f363098c.invoke(Boolean.TRUE, string, Boolean.valueOf(this.f363099d));
        }
    }
}
