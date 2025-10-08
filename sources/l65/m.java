package l65;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import com.tencent.tav.asset.URLAsset;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tavkit.ciimage.CIImage;
import com.tencent.tavkit.composition.resource.TAVAssetTrackResource;
import com.tencent.tavkit.composition.resource.TAVEmptyResource;
import com.tencent.tavkit.composition.resource.TAVImageResource;
import com.tencent.tavkit.composition.resource.TAVResource;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes13.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    public static int f296208b = 1080;

    /* renamed from: c, reason: collision with root package name */
    public static long f296209c = 10000;

    /* renamed from: a, reason: collision with root package name */
    public static final m f296207a = new m();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f296210d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f296211e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f296212f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public static final HashMap f296213g = new HashMap();

    public final void a() {
        synchronized (this) {
            f296211e.clear();
            f296210d.clear();
            f296212f.clear();
            Iterator it = f296213g.entrySet().iterator();
            while (it.hasNext()) {
                ((URLAsset) ((Map.Entry) it.next()).getValue()).release();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x031e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap b(java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 870
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l65.m.b(java.lang.String):android.graphics.Bitmap");
    }

    public final TAVResource c(j track) {
        kotlin.jvm.internal.o.g(track, "track");
        synchronized (this) {
            HashMap map = f296211e;
            TAVResource tAVImageResource = (TAVResource) map.get(track.f296186a);
            if (tAVImageResource == null) {
                int i16 = track.f296187b;
                if (i16 == 1) {
                    Bitmap bitmapB = f296207a.b(track.f296186a);
                    if (bitmapB == null) {
                        TAVResource tAVResourceMo301clone = new TAVEmptyResource(CMTime.CMTimeZero).mo301clone();
                        kotlin.jvm.internal.o.f(tAVResourceMo301clone, "clone(...)");
                        return tAVResourceMo301clone;
                    }
                    f296210d.put(track.f296186a, bitmapB);
                    tAVImageResource = new TAVImageResource(new CIImage(bitmapB), new CMTime(f296209c, 1000), true);
                } else if (i16 == 2 || i16 == 3) {
                    URLAsset uRLAsset = new URLAsset(track.f296186a);
                    TAVAssetTrackResource tAVAssetTrackResource = new TAVAssetTrackResource(uRLAsset);
                    f296213g.put(track.f296186a, uRLAsset);
                    tAVImageResource = tAVAssetTrackResource;
                } else {
                    tAVImageResource = new TAVEmptyResource(CMTime.CMTimeZero);
                }
                map.put(track.f296186a, tAVImageResource);
            }
            TAVResource tAVResourceMo301clone2 = tAVImageResource.mo301clone();
            kotlin.jvm.internal.o.f(tAVResourceMo301clone2, "clone(...)");
            return tAVResourceMo301clone2;
        }
    }

    public final q d(String path) {
        q qVar;
        kotlin.jvm.internal.o.g(path, "path");
        synchronized (this) {
            HashMap map = f296212f;
            qVar = (q) map.get(path);
            if (qVar == null) {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                q qVar2 = null;
                try {
                    try {
                        mediaMetadataRetriever.setDataSource(path);
                        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                        int i16 = strExtractMetadata != null ? Integer.parseInt(strExtractMetadata) : 0;
                        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                        int i17 = strExtractMetadata2 != null ? Integer.parseInt(strExtractMetadata2) : 0;
                        String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                        int i18 = strExtractMetadata3 != null ? Integer.parseInt(strExtractMetadata3) : 0;
                        if (i18 != 90 && i18 != 270) {
                            int i19 = i17;
                            i17 = i16;
                            i16 = i19;
                        }
                        String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(9);
                        q qVar3 = new q(i17, i16, i18, strExtractMetadata4 != null ? Integer.parseInt(strExtractMetadata4) : 0);
                        try {
                            map.put(path, qVar3);
                            mediaMetadataRetriever.release();
                            qVar = qVar3;
                        } catch (Exception unused) {
                            qVar2 = qVar3;
                            qVar = qVar2;
                            return qVar;
                        }
                    } finally {
                        mediaMetadataRetriever.release();
                    }
                } catch (Exception unused2) {
                }
            }
        }
        return qVar;
    }
}
