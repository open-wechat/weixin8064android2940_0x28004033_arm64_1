package com.tencent.wevision2.modules.ocr;

import android.graphics.PointF;
import android.util.Size;
import com.tencent.wevision2.base.PixelBuffer;
import java.nio.ByteBuffer;
import lf5.a;

/* loaded from: classes13.dex */
public class Utils {
    static {
        int i16 = a.f298062a;
    }

    public static native Size getPerspectiveWarppedImageSize(PixelBuffer pixelBuffer, PointF[] pointFArr, int i16);

    public static native Size warpPerspective(PixelBuffer pixelBuffer, PointF[] pointFArr, int i16, ByteBuffer byteBuffer);

    public static PixelBuffer warpPerspective(PixelBuffer pixelBuffer, PointF[] pointFArr, int i16) {
        Size perspectiveWarppedImageSize;
        ByteBuffer byteBufferAllocateDirect;
        Size sizeWarpPerspective;
        if (pixelBuffer == null || pointFArr == null || pointFArr.length != 4 || (perspectiveWarppedImageSize = getPerspectiveWarppedImageSize(pixelBuffer, pointFArr, i16)) == null || perspectiveWarppedImageSize.getWidth() <= 0 || perspectiveWarppedImageSize.getHeight() <= 0 || (sizeWarpPerspective = warpPerspective(pixelBuffer, pointFArr, i16, (byteBufferAllocateDirect = ByteBuffer.allocateDirect(perspectiveWarppedImageSize.getWidth() * perspectiveWarppedImageSize.getHeight() * 4)))) == null || sizeWarpPerspective.getWidth() <= 0 || sizeWarpPerspective.getHeight() <= 0) {
            return null;
        }
        return new PixelBuffer(sizeWarpPerspective.getWidth(), sizeWarpPerspective.getHeight(), pixelBuffer.getFormat(), byteBufferAllocateDirect);
    }
}
