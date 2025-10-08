package com.tencent.tavkit.component;

import android.graphics.Bitmap;
import com.tencent.tav.core.AssetImageGenerator;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tavkit.composition.TAVComposition;
import com.tencent.tavkit.composition.TAVSource;
import com.tencent.tavkit.composition.builder.TAVCompositionBuilder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class TAVSourceImageGenerator {
    public static final String TAG = "TAVSourceImageGenerator";
    private AssetImageGenerator assetImageGenerator;

    public TAVSourceImageGenerator(TAVComposition tAVComposition, CGSize cGSize) {
        init(new TAVCompositionBuilder(tAVComposition).buildSource(), cGSize);
    }

    private void checkRequestedTimes(List<CMTime> list) {
        List<CMTime> arrayList = list;
        if (list == null) {
            arrayList = new ArrayList();
        }
        if (arrayList.isEmpty()) {
            arrayList.add(CMTime.CMTimeZero);
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            CMTime cMTime = (CMTime) arrayList.get(i16);
            if (cMTime == null || cMTime.getTimeUs() < 0) {
                arrayList.set(i16, CMTime.CMTimeZero);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (CMTime cMTime2 : arrayList) {
            if (!arrayList2.contains(cMTime2)) {
                arrayList2.add(cMTime2);
            }
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
    }

    private void init(TAVSource tAVSource, CGSize cGSize) {
        AssetImageGenerator assetImageGenerator = new AssetImageGenerator(tAVSource.getAsset());
        this.assetImageGenerator = assetImageGenerator;
        assetImageGenerator.setMaximumSize(cGSize);
        this.assetImageGenerator.setAppliesPreferredTrackTransform(true);
        this.assetImageGenerator.setVideoComposition(tAVSource.getVideoComposition());
    }

    public void generateThumbnailAtTime(CMTime cMTime, AssetImageGenerator.ImageGeneratorListener imageGeneratorListener) {
        ArrayList arrayList = new ArrayList();
        if (cMTime == null || cMTime.getTimeUs() < 0) {
            cMTime = CMTime.CMTimeZero;
        }
        arrayList.add(cMTime);
        generateThumbnailAtTimes(arrayList, imageGeneratorListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:5:0x0007, B:8:0x0013, B:7:0x0011), top: B:14:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap generateThumbnailAtTimeSync(com.tencent.tav.coremedia.CMTime r7) throws java.lang.Exception {
        /*
            r6 = this;
            com.tencent.tav.core.AssetImageGenerator r0 = r6.assetImageGenerator
            r1 = 0
            if (r0 == 0) goto L21
            if (r7 == 0) goto L11
            long r2 = r7.getTimeUs()     // Catch: java.lang.Exception -> L1a
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L13
        L11:
            com.tencent.tav.coremedia.CMTime r7 = com.tencent.tav.coremedia.CMTime.CMTimeZero     // Catch: java.lang.Exception -> L1a
        L13:
            com.tencent.tav.core.AssetImageGenerator r0 = r6.assetImageGenerator     // Catch: java.lang.Exception -> L1a
            android.graphics.Bitmap r1 = r0.copyCGImageAtTimeAndActualTime(r7, r1)     // Catch: java.lang.Exception -> L1a
            goto L21
        L1a:
            r7 = move-exception
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>(r7)
            throw r0
        L21:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tavkit.component.TAVSourceImageGenerator.generateThumbnailAtTimeSync(com.tencent.tav.coremedia.CMTime):android.graphics.Bitmap");
    }

    public synchronized void generateThumbnailAtTimes(List<CMTime> list, final AssetImageGenerator.ImageGeneratorListener imageGeneratorListener) {
        checkRequestedTimes(list);
        if (!list.isEmpty()) {
            AssetImageGenerator assetImageGenerator = this.assetImageGenerator;
            if (assetImageGenerator == null) {
            } else {
                assetImageGenerator.generateCGImagesAsynchronouslyForTimes(list, new AssetImageGenerator.ImageGeneratorListener() { // from class: com.tencent.tavkit.component.TAVSourceImageGenerator.1
                    @Override // com.tencent.tav.core.AssetImageGenerator.ImageGeneratorListener
                    public void onCompletion(CMTime cMTime, Bitmap bitmap, CMTime cMTime2, AssetImageGenerator.AssetImageGeneratorResult assetImageGeneratorResult) {
                        imageGeneratorListener.onCompletion(cMTime, bitmap, cMTime2, assetImageGeneratorResult);
                    }
                });
            }
        }
    }

    public AssetImageGenerator getAssetImageGenerator() {
        return this.assetImageGenerator;
    }

    public TAVSourceImageGenerator(TAVSource tAVSource, CGSize cGSize) {
        init(tAVSource, cGSize);
    }
}
