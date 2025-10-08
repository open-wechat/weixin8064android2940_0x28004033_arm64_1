package com.tencent.mm.plugin.recordvideo.util;

import android.media.MediaFormat;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.plugin.sight.base.b;
import com.tencent.mm.plugin.sight.base.e;
import e80.x0;
import java.util.HashMap;
import km0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/util/MultiMediaVideoChecker;", "", "", ConstantsKinda.INTENT_LITEAPP_PATH, "Le80/x0;", "getVideoInfoBySightJNI", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class MultiMediaVideoChecker {

    /* renamed from: a */
    public static final MultiMediaVideoChecker f147146a = new MultiMediaVideoChecker();

    /* renamed from: b */
    public static final HashMap f147147b = new HashMap();

    private final x0 getVideoInfoBySightJNI(String str) {
        try {
            b bVarC = e.c(str, true);
            if (bVarC == null) {
                return null;
            }
            int mp4RotateVFS = bVarC.f152643n;
            if (mp4RotateVFS < 0) {
                mp4RotateVFS = SightVideoJNI.getMp4RotateVFS(str);
            }
            x0 x0Var = new x0(bVarC.f152632c, bVarC.f152633d, bVarC.f152634e, bVarC.f152630a, bVarC.f152631b, mp4RotateVFS, SightVideoJNI.isH265VideoVFS(str), bVarC.f152636g, bVarC.f152635f, bVarC.f152637h, bVarC.f152641l);
            x0Var.f219721l = bVarC;
            return x0Var;
        } catch (Exception unused) {
            return null;
        }
    }

    public final x0 a(String path) throws Throwable {
        a aVar;
        o.g(path, "path");
        a aVar2 = null;
        try {
            aVar = new a(path);
            try {
                MediaFormat mediaFormat = aVar.f291471f;
                boolean z16 = true;
                long j16 = (mediaFormat != null && mediaFormat.containsKey("durationUs") ? mediaFormat.getLong("durationUs") : 0L) / 1000;
                int integer = mediaFormat != null && mediaFormat.containsKey(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE) ? mediaFormat.getInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE) : 0;
                int integer2 = mediaFormat != null && mediaFormat.containsKey("channel-count") ? mediaFormat.getInteger("channel-count") : 0;
                if (mediaFormat == null || !mediaFormat.containsKey("sample-rate")) {
                    z16 = false;
                }
                x0 x0Var = new x0(0, 0, 0.0f, j16, 0, 0, true, integer, integer2, z16 ? mediaFormat.getInteger("sample-rate") : 0, -1);
                aVar.d();
                return x0Var;
            } catch (Exception unused) {
                if (aVar != null) {
                    aVar.d();
                }
                return null;
            } catch (Throwable th6) {
                th = th6;
                aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.d();
                }
                throw th;
            }
        } catch (Exception unused2) {
            aVar = null;
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public final x0 b(String path) {
        o.g(path, "path");
        return c(path, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x012c A[Catch: all -> 0x017f, Exception -> 0x0181, TRY_LEAVE, TryCatch #7 {Exception -> 0x0181, blocks: (B:248:0x0110, B:250:0x0117, B:252:0x0120, B:257:0x012c, B:262:0x0136, B:267:0x0142, B:272:0x0150, B:277:0x015e, B:279:0x0167), top: B:312:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0142 A[Catch: all -> 0x017f, Exception -> 0x0181, TRY_LEAVE, TryCatch #7 {Exception -> 0x0181, blocks: (B:248:0x0110, B:250:0x0117, B:252:0x0120, B:257:0x012c, B:262:0x0136, B:267:0x0142, B:272:0x0150, B:277:0x015e, B:279:0x0167), top: B:312:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x015e A[Catch: all -> 0x017f, Exception -> 0x0181, TryCatch #7 {Exception -> 0x0181, blocks: (B:248:0x0110, B:250:0x0117, B:252:0x0120, B:257:0x012c, B:262:0x0136, B:267:0x0142, B:272:0x0150, B:277:0x015e, B:279:0x0167), top: B:312:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final e80.x0 c(java.lang.String r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker.c(java.lang.String, boolean):e80.x0");
    }
}
