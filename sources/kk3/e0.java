package kk3;

import android.graphics.Point;
import android.media.MediaMetadataRetriever;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;

/* loaded from: classes10.dex */
public final class e0 {

    /* renamed from: a */
    public static final e0 f290924a = new e0();

    public final d0 a(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(path, true);
        if (bVarC == null) {
            return null;
        }
        if (bVarC.f152633d <= 0 || bVarC.f152632c <= 0) {
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(path);
                bVarC.f152632c = x8.O(mediaMetadataRetriever.extractMetadata(18), 0);
                bVarC.f152633d = x8.O(mediaMetadataRetriever.extractMetadata(19), 0);
                bVarC.f152631b = x8.O(mediaMetadataRetriever.extractMetadata(20), 0);
                mediaMetadataRetriever.release();
            } catch (Exception unused) {
            }
        }
        int mp4RotateVFS = SightVideoJNI.getMp4RotateVFS(path);
        Point pointH = oj.h(a3.f181960a);
        boolean z16 = mp4RotateVFS == 270 || mp4RotateVFS == 90;
        return new d0(bVarC.f152632c, bVarC.f152633d, bVarC.f152630a, mp4RotateVFS, bVarC.f152631b, bVarC.f152634e, ((double) Math.abs((((float) (z16 ? bVarC.f152633d : bVarC.f152632c)) / ((float) (z16 ? bVarC.f152632c : bVarC.f152633d))) - (((float) pointH.x) / ((float) pointH.y)))) <= 0.01d, bVarC.f152638i, bVarC.f152640k, bVarC.f152639j);
    }
}
