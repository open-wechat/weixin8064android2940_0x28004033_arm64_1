package jc4;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public final class y {

    /* renamed from: a */
    public static final y f279247a = new y();

    public final void a(String videoPath, String thumbPath, int i16) {
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        kotlin.jvm.internal.o.g(thumbPath, "thumbPath");
        if (w6.k(thumbPath)) {
            w6.h(thumbPath);
        }
        m2.j("MicroMsg.RemuxFileUtil", "", null);
        Bitmap bitmapP = s63.d.p(videoPath);
        if (bitmapP != null) {
            com.tencent.mm.sdk.platformtools.x.z0(kk3.c0.f290904a.f(bitmapP, i16), 60, Bitmap.CompressFormat.JPEG, thumbPath, true);
        }
    }

    public final void b(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        SightVideoJNI.optimizeMP4VFS(path);
        m2.j("MicroMsg.RemuxFileUtil", "time cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
    }
}
