package hp2;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.sight.base.AdaptiveAdjustBitrate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.x6;
import java.io.IOException;
import java.util.Iterator;
import wq4.bd5;
import wq4.c40;
import wq4.wa6;

/* loaded from: classes13.dex */
public final class m {

    /* renamed from: a */
    public final int f264194a = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_android_use_algorithm_check_black_frame_switch, 0);

    /* renamed from: b */
    public final int f264195b = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_android_replace_user_default_thumb_switch, 0);

    public final bd5 a(String path, long j16) {
        kotlin.jvm.internal.o.g(path, "path");
        bd5 bd5Var = new bd5();
        bd5Var.f395469i = -1;
        StringBuilder sb6 = new StringBuilder("getCoverPath useAlgorithmCoverSwitch:");
        int i16 = this.f264194a;
        sb6.append(i16);
        sb6.append(" replaceUserDefaultThumbSwitch:");
        int i17 = this.f264195b;
        sb6.append(i17);
        m2.j("FinderPostReplaceCover", sb6.toString(), null);
        bd5Var.f395470m = i16;
        bd5Var.f395471n = i17;
        if (i16 > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jD = d(path, 0L, j16);
            bd5Var.f395468h = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            bd5Var.f395467g = (int) jD;
            if (i17 > 0) {
                if (0 <= jD && jD <= j16) {
                    m2.j("FinderPostReplaceCover", "getThumbBitmap replace from: to:" + jD, null);
                    String strB = x6.b(path, false);
                    kotlin.jvm.internal.o.f(strB, "exportExternalPath(...)");
                    e(c(strB, jD), new k(bd5Var));
                }
            }
        }
        return bd5Var;
    }

    public final bd5 b(c40 composition) {
        long j16;
        long j17;
        String str;
        long j18;
        kotlin.jvm.internal.o.g(composition, "composition");
        bd5 bd5Var = new bd5();
        bd5Var.f395469i = -1;
        StringBuilder sb6 = new StringBuilder("getCoverPath useAlgorithmCoverSwitch:");
        int i16 = this.f264194a;
        sb6.append(i16);
        sb6.append(" replaceUserDefaultThumbSwitch:");
        int i17 = this.f264195b;
        sb6.append(i17);
        m2.j("FinderPostReplaceCover", sb6.toString(), null);
        bd5Var.f395470m = i16;
        bd5Var.f395471n = i17;
        if (i16 > 0) {
            long j19 = composition.f396127e;
            long j26 = composition.f396128f;
            Iterator it = composition.f396126d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    j16 = j19;
                    j17 = -1;
                    str = "";
                    j18 = -1;
                    break;
                }
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                wa6 wa6Var = (wa6) next;
                if (wa6Var.f413245e == 2) {
                    j18 = wa6Var.f413248h;
                    j16 = j19;
                    j17 = wa6Var.f413247g - wa6Var.f413246f;
                    String path = wa6Var.f413244d;
                    kotlin.jvm.internal.o.f(path, "path");
                    str = path;
                    break;
                }
            }
            if (j18 >= 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jD = d(str, j18, j17);
                bd5Var.f395468h = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                bd5Var.f395467g = (int) jD;
                if (i17 > 0) {
                    if (j16 <= jD && jD <= j26) {
                        m2.j("FinderPostReplaceCover", "getThumbBitmap replace from:" + j16 + " to:" + jD, null);
                        String strB = x6.b(str, false);
                        kotlin.jvm.internal.o.f(strB, "exportExternalPath(...)");
                        e(c(strB, jD), new l(bd5Var));
                    }
                }
            }
        }
        return bd5Var;
    }

    public final Bitmap c(String str, long j16) throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(str);
                je0.a aVar = new je0.a();
                ThreadLocal threadLocal = je0.c.f279565a;
                aVar.c(3);
                aVar.c(Long.valueOf(j16 * 1000));
                ie0.a.d(mediaMetadataRetriever, aVar.b(), "com/tencent/mm/plugin/finder/widget/post/FinderPostReplaceCover", "getThumbBitmap", "(Ljava/lang/String;J)Landroid/graphics/Bitmap;", "Undefined", "getFrameAtTime", "(JI)Landroid/graphics/Bitmap;");
                je0.c.f279565a.set(aVar);
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(((Long) aVar.a(0)).longValue(), ((Integer) je0.c.a().a(1)).intValue());
                ie0.a.e(mediaMetadataRetriever, frameAtTime, "com/tencent/mm/plugin/finder/widget/post/FinderPostReplaceCover", "getThumbBitmap", "(Ljava/lang/String;J)Landroid/graphics/Bitmap;", "Undefined", "getFrameAtTime", "(JI)Landroid/graphics/Bitmap;");
                try {
                    mediaMetadataRetriever.release();
                    return frameAtTime;
                } catch (IOException unused) {
                    return frameAtTime;
                }
            } catch (IllegalArgumentException | RuntimeException unused2) {
                mediaMetadataRetriever.release();
                return null;
            } catch (Throwable th6) {
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused3) {
                }
                throw th6;
            }
        } catch (IOException unused4) {
            return null;
        }
    }

    public final long d(String str, long j16, long j17) {
        return AdaptiveAdjustBitrate.h(str, j16 / 1000.0f, j17 / 1000.0f, ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(iw1.d0.clicfg_finder_android_black_frame_avgmvthresh, -1.0f), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(iw1.d0.clicfg_finder_android_black_frame_avgqpthresh, -1.0f), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(iw1.d0.clicfg_finder_android_black_frame_skipmodethresh, -1.0f));
    }

    public final void e(Bitmap bitmap, di5.r rVar) {
        if (bitmap == null) {
            rVar.E("", "", "", 0);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        j9 j9Var = j9.f96800a;
        String str = j9.f96813n;
        sb6.append(str);
        sb6.append("cover_");
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        a20 a20Var = a20.f118939a;
        if (!com.tencent.mm.sdk.platformtools.x.z0(bitmap, a20Var.T0(), Bitmap.CompressFormat.JPEG, string, false)) {
            string = "";
        }
        String str2 = str + "full_cover_" + System.currentTimeMillis();
        if (!com.tencent.mm.sdk.platformtools.x.z0(bitmap, a20Var.T0(), Bitmap.CompressFormat.JPEG, str2, false)) {
            str2 = "";
        }
        String str3 = str + "share_cover_" + System.currentTimeMillis();
        rVar.E(str2, string, com.tencent.mm.sdk.platformtools.x.z0(bitmap, a20Var.T0(), Bitmap.CompressFormat.JPEG, str3, false) ? str3 : "", Integer.valueOf(a20Var.X0() ? AdaptiveAdjustBitrate.e(40, 0, bitmap.getWidth(), bitmap.getHeight(), a20Var.T0() / 100.0f) : 0));
    }
}
