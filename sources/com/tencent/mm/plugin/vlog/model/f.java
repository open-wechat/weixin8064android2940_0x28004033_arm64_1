package com.tencent.mm.plugin.vlog.model;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f165518a = new f();

    public final Size a(Size size, int i16) {
        int width = size.getWidth();
        if (width % i16 != 0) {
            while (width % i16 != 0) {
                width++;
            }
        }
        int height = size.getHeight();
        if (height % i16 != 0) {
            while (height % i16 != 0) {
                height++;
            }
        }
        return new Size(width, height);
    }

    public final Size b(Size size, boolean z16) {
        kotlin.jvm.internal.o.g(size, "size");
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.CompositionOutputConfigCheck", "alignByCodeC param: outputHevc: " + z16 + " targetSize: " + size, null);
        String str = z16 ? "video/hevc" : "video/avc";
        Size sizeA = a(size, 16);
        m2.j("MicroMsg.CompositionOutputConfigCheck", "align Codec set default align 16: " + sizeA, null);
        oh5.l lVarC = c(str, true);
        int iIntValue = ((Number) lVarC.f319907d).intValue();
        int iIntValue2 = ((Number) lVarC.f319908e).intValue();
        if (iIntValue2 != -1 && iIntValue != -1) {
            int width = size.getWidth();
            if (width % iIntValue != 0) {
                while (width % iIntValue != 0) {
                    width++;
                }
            }
            int height = size.getHeight();
            if (height % iIntValue2 != 0) {
                while (height % iIntValue2 != 0) {
                    height++;
                }
            }
            sizeA = new Size(width, height);
            m2.j("MicroMsg.CompositionOutputConfigCheck", "align Codec pick size: " + sizeA + " widthAlignment:" + iIntValue + ", heightAlignment:" + iIntValue2, null);
        }
        m2.j("MicroMsg.CompositionOutputConfigCheck", "alignByCodeC result:" + sizeA + " cost: " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return sizeA;
    }

    public final oh5.l c(String mimeType, boolean z16) {
        kotlin.jvm.internal.o.g(mimeType, "mimeType");
        MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
        kotlin.jvm.internal.o.d(codecInfos);
        int iMax = -1;
        int iMax2 = -1;
        for (MediaCodecInfo mediaCodecInfo : codecInfos) {
            if (mediaCodecInfo.isEncoder()) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                kotlin.jvm.internal.o.f(supportedTypes, "getSupportedTypes(...)");
                for (String str : supportedTypes) {
                    if (kotlin.jvm.internal.o.b(str, mimeType)) {
                        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
                        int widthAlignment = videoCapabilities.getWidthAlignment();
                        int heightAlignment = videoCapabilities.getHeightAlignment();
                        if (z16) {
                            m2.j("MicroMsg.CompositionOutputConfigCheck", "align Codec: " + mediaCodecInfo.getName() + ", mimeType:" + mimeType + ", widthAlignment:" + widthAlignment + ", heightAlignment:" + heightAlignment, null);
                        }
                        iMax = Math.max(iMax, widthAlignment);
                        iMax2 = Math.max(iMax2, heightAlignment);
                    }
                }
            }
        }
        return new oh5.l(Integer.valueOf(iMax), Integer.valueOf(iMax2));
    }

    public final String d(String mimeType) {
        kotlin.jvm.internal.o.g(mimeType, "mimeType");
        oh5.l lVarC = c(mimeType, true);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(((Number) lVarC.f319907d).intValue());
        sb6.append('x');
        sb6.append(((Number) lVarC.f319908e).intValue());
        return sb6.toString();
    }
}
