package n90;

import android.graphics.Bitmap;
import android.view.Surface;
import bv4.n0;
import bv4.w;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.feature.sight.api.n;
import com.tencent.mm.feature.sight.api.o;
import com.tencent.mm.plugin.sight.base.ABAPrams;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.repairer.config.fundation.RepairerConfigVideoAudioLimitList;
import com.tencent.mm.sdk.platformtools.m2;
import fj1.w0;
import java.util.HashSet;
import java.util.Iterator;

@cv4.b
/* loaded from: classes13.dex */
public class e extends w implements o, ISightJNIService, n {

    /* renamed from: d */
    public static boolean f309436d;

    public void aa() {
        synchronized (w0.class) {
            if (!f309436d) {
                n0.c(w0.class);
                f309436d = true;
            }
        }
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public void addReportMetadata(String str, ABAPrams aBAPrams, int i16, int i17) {
        SightVideoJNI.addReportMetadata(str, aBAPrams, i16, i17);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public String calcVideoRangeTs(String str, double d16, long j16) {
        return SightVideoJNI.nativeCalcAllVideoRangeTs(str, d16, j16);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int drawFrame(int i16, Bitmap bitmap, int i17, Bitmap bitmap2, boolean z16, boolean z17) {
        return SightVideoJNI.drawFrame(i16, bitmap, i17, bitmap2, z16, z17);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int drawScaledFrame(int i16, Bitmap bitmap, int i17, int i18) {
        return SightVideoJNI.drawScaledFrame(i16, bitmap, i17, i18);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int drawSurfaceColor(Surface surface, int i16) {
        return SightVideoJNI.drawSurfaceColor(surface, i16);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int drawSurfaceFrame(int i16, Surface surface, int i17, Bitmap bitmap, boolean z16) {
        return SightVideoJNI.drawSurfaceFrame(i16, surface, i17, bitmap, z16);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int drawSurfaceThumb(Surface surface, Bitmap bitmap, Bitmap bitmap2) {
        return SightVideoJNI.drawSurfaceThumb(surface, bitmap, bitmap2);
    }

    public boolean fa(String path) {
        Object[] objArr;
        boolean z16;
        boolean z17;
        com.tencent.mm.plugin.sight.base.f fVar = com.tencent.mm.plugin.sight.base.f.f152658a;
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.plugin.sight.base.b bVarA = fVar.a(path);
        String strF = qy1.d.g().f(new RepairerConfigVideoAudioLimitList());
        HashSet hashSet = com.tencent.mm.plugin.sight.base.f.f152659b;
        synchronized (hashSet) {
            hashSet.clear();
            if (strF == null || strF.length() == 0) {
                hashSet.add("ipcm");
                hashSet.add("apac");
                StringBuilder sb6 = new StringBuilder("updateAudioLimitSet with default, set:[");
                objArr = null;
                sb6.append(ph5.n0.e0(hashSet, ",", null, null, 0, null, null, 62, null));
                sb6.append(']');
                m2.e("SightUtilCacheWrapper", sb6.toString(), null);
                z16 = true;
                z17 = false;
            } else {
                objArr = null;
                kotlin.jvm.internal.o.d(strF);
                z16 = true;
                z17 = false;
                Iterator it = wk5.n0.b0(strF, new String[]{","}, false, 0, 6, null).iterator();
                while (it.hasNext()) {
                    com.tencent.mm.plugin.sight.base.f.f152659b.add((String) it.next());
                }
                m2.e("SightUtilCacheWrapper", "updateAudioLimitSet with config, set:[" + ph5.n0.e0(com.tencent.mm.plugin.sight.base.f.f152659b, ",", null, null, 0, null, null, 62, null) + ']', null);
            }
        }
        HashSet hashSet2 = com.tencent.mm.plugin.sight.base.f.f152659b;
        synchronized (hashSet2) {
            if (bVarA != null) {
                if (hashSet2.contains(bVarA.f152648s)) {
                    m2.e("SightUtilCacheWrapper", "check audio codec tag is not supported, path:" + path + " mediaInfo:" + bVarA, objArr);
                    return z17;
                }
            }
            m2.j("SightUtilCacheWrapper", "unknown audio, default allow, path: " + path + " mediaInfo:" + bVarA, objArr);
            return z16;
        }
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int freeAll() {
        return SightVideoJNI.freeAll();
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int freeObj(int i16) {
        return SightVideoJNI.freeObj(i16);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int getMp4RotateVFS(String str) {
        return SightVideoJNI.getMp4RotateVFS(str);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public String getSimpleMp4InfoVFS(String str) {
        return SightVideoJNI.getSimpleMp4InfoVFS(str);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public double getVideoDuration(int i16) {
        return SightVideoJNI.getVideoDuration(i16);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int getVideoHeight(int i16) {
        return SightVideoJNI.getVideoHeight(i16);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public String getVideoInfo(int i16) {
        return SightVideoJNI.getVideoInfo(i16);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public double getVideoPlayTime(int i16) {
        return SightVideoJNI.getVideoPlayTime(i16);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public double getVideoRate(int i16) {
        return SightVideoJNI.getVideoRate(i16);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public double getVideoStartTime(int i16) {
        return SightVideoJNI.getVideoStartTime(i16);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int getVideoWidth(int i16) {
        return SightVideoJNI.getVideoWidth(i16);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int handleThumb(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3) {
        return SightVideoJNI.handleThumb(bitmap, bitmap2, bitmap3);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public boolean isH265VideoVFS(String str) {
        return SightVideoJNI.isH265VideoVFS(str);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public void mirrorCameraData(byte[] bArr, int i16, int i17, boolean z16) {
        SightVideoJNI.mirrorCameraData(bArr, i16, i17, z16);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int openFileVFS(String str, int i16, int i17, boolean z16) {
        return SightVideoJNI.openFileVFS(str, i16, i17, z16);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public boolean optimizeMP4VFS(String str) {
        return SightVideoJNI.optimizeMP4VFS(str);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int remuxingVFS(String str, String str2, int i16, int i17, int i18, int i19, int i26, int i27, float f16, float f17, byte[] bArr, int i28, boolean z16, int i29, int i36) {
        return SightVideoJNI.remuxingVFS(str, str2, i16, i17, i18, i19, i26, i27, f16, f17, bArr, i28, z16, i29, i36);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int seekStream(double d16, int i16) {
        return SightVideoJNI.seekStream(d16, i16);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int seekStreamWithFlag(double d16, int i16, int i17) {
        return SightVideoJNI.seekStreamWithFlag(d16, i16, i17);
    }

    @Override // com.tencent.mm.feature.sight.api.ISightJNIService
    public int shouldRemuxingVFS(String str, int i16, int i17, int i18, double d16, int i19) {
        return SightVideoJNI.shouldRemuxingVFS(str, i16, i17, i18, d16, i19);
    }
}
