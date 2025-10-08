package nd4;

import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes13.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f310397a = new c0();

    public final ByteBuffer a(Image image) {
        kotlin.jvm.internal.o.g(image, "image");
        Rect cropRect = image.getCropRect();
        int iWidth = cropRect.width();
        int iHeight = cropRect.height();
        Image.Plane[] planes = image.getPlanes();
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iWidth * iHeight * 4).order(ByteOrder.nativeOrder());
        ByteBuffer buffer = planes[0].getBuffer();
        int rowStride = planes[0].getRowStride();
        buffer.position((rowStride * 4 * cropRect.top) + (planes[0].getPixelStride() * cropRect.left));
        int i16 = iWidth * 4;
        if (planes[0].getRowStride() == i16) {
            byteBufferOrder.put(buffer);
        } else {
            int i17 = 0;
            for (int i18 = 0; i18 < iHeight; i18++) {
                buffer.asReadOnlyBuffer().get(byteBufferOrder.array(), i18 * iWidth * 4, i16);
                i17 += rowStride;
                if (i18 < iHeight - 1) {
                    if (i17 <= buffer.capacity()) {
                        buffer.position(i17);
                    } else {
                        buffer.position(buffer.capacity());
                    }
                }
            }
        }
        kotlin.jvm.internal.o.d(byteBufferOrder);
        return byteBufferOrder;
    }
}
