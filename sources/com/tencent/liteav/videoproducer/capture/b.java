package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.base.util.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public final class b {
    public static Size a(List<Size> list, k kVar, int i16, int i17) {
        double d16;
        Size size = new Size(i16, i17);
        LiteavLog.i("CameraSupervisor", "preview wanted: " + size + " cameraRotation:" + kVar);
        if (list == null) {
            LiteavLog.e("CameraSupervisor", "findBestMatchedPreviewSize getPreviewSizes null");
            return size;
        }
        if (kVar == k.ROTATION_90 || kVar == k.ROTATION_270) {
            size.swap();
        }
        double dAspectRatio = size.aspectRatio();
        Size size2 = new Size(640, 640);
        int i18 = size.width;
        int i19 = size2.width;
        if (i18 > i19 || size.height > size2.height) {
            int i26 = size.height;
            if (i18 > i26) {
                size2.height = (i19 * i26) / i18;
            } else {
                size2.width = (size2.height * i18) / i26;
            }
        } else {
            size2.set(size);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb6 = new StringBuilder();
        long j16 = Long.MAX_VALUE;
        for (Size size3 : list) {
            sb6.append(size3);
            sb6.append(", ");
            long jRound = (size3.width < size2.width || size3.height < size2.height) ? Long.MAX_VALUE : Math.round(Math.abs(size3.aspectRatio() - dAspectRatio) * 10.0d);
            if (jRound < j16) {
                arrayList.clear();
                arrayList.add(size3);
                j16 = jRound;
            } else if (jRound == j16) {
                arrayList.add(size3);
            }
        }
        LiteavLog.i("CameraSupervisor", "support preview size list: ".concat(String.valueOf(sb6)));
        Collections.sort(arrayList, c.a());
        Size size4 = (Size) arrayList.get(0);
        int area = size.getArea();
        Iterator it = arrayList.iterator();
        double dAbs = Double.MAX_VALUE;
        while (it.hasNext()) {
            Size size5 = (Size) it.next();
            LiteavLog.i("CameraSupervisor", "size in same buck ".concat(String.valueOf(size5)));
            if (dAspectRatio > size5.aspectRatio()) {
                int i27 = size5.width;
                d16 = (i27 * i27) / dAspectRatio;
            } else {
                int i28 = size5.height;
                d16 = i28 * i28 * dAspectRatio;
            }
            double d17 = area;
            if (d16 / d17 >= 0.9d) {
                double d18 = d16 - d17;
                if (Math.abs(d18) < dAbs) {
                    dAbs = Math.abs(d18);
                    size4 = size5;
                }
            }
        }
        LiteavLog.i("CameraSupervisor", "best match preview size ".concat(String.valueOf(size4)));
        return new Size(size4.width, size4.height);
    }

    public static com.tencent.liteav.videoproducer.a.a a(com.tencent.liteav.videoproducer.a.a[] aVarArr, int i16, boolean z16) {
        if (aVarArr != null && aVarArr.length != 0) {
            int i17 = 0;
            for (com.tencent.liteav.videoproducer.a.a aVar : aVarArr) {
                LiteavLog.i("CameraSupervisor", "supported fps range: ".concat(String.valueOf(aVar)));
            }
            if (z16) {
                Arrays.sort(aVarArr, d.a());
                int length = aVarArr.length;
                while (i17 < length) {
                    com.tencent.liteav.videoproducer.a.a aVar2 = aVarArr[i17];
                    if (aVar2.f28520a >= i16) {
                        return aVar2;
                    }
                    i17++;
                }
            } else {
                Arrays.sort(aVarArr, e.a());
                int length2 = aVarArr.length;
                while (i17 < length2) {
                    com.tencent.liteav.videoproducer.a.a aVar3 = aVarArr[i17];
                    if (aVar3.f28520a <= i16 && i16 <= aVar3.f28521b) {
                        return aVar3;
                    }
                    i17++;
                }
            }
        }
        return null;
    }
}
