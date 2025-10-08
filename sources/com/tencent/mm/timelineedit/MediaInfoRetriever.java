package com.tencent.mm.timelineedit;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import l65.m;
import l65.q;

/* loaded from: classes11.dex */
public class MediaInfoRetriever {
    private byte _hellAccFlag_;

    public static int[] getImageInfo(String str) {
        new BitmapFactory.Options().inJustDecodeBounds = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/timelineedit/MediaInfoRetriever", "getImageInfo", "(Ljava/lang/String;)[I", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList.get(0));
        a.e(obj, bitmapDecodeFile, "com/tencent/mm/timelineedit/MediaInfoRetriever", "getImageInfo", "(Ljava/lang/String;)[I", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
        return bitmapDecodeFile != null ? new int[]{bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight()} : new int[]{0, 0};
    }

    public static int[] getVideoOrAudioInfo(String str) {
        q qVarD = m.f296207a.d(str);
        return qVarD != null ? new int[]{qVarD.f296222d, qVarD.f296219a, qVarD.f296220b} : new int[]{0, 0, 0};
    }
}
