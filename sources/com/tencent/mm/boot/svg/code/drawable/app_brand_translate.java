package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_translate extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 32;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
                Canvas canvas = (Canvas) objArr[0];
                Looper looper = (Looper) objArr[1];
                c.instanceMatrix(looper);
                c.instanceMatrixArray(looper);
                Paint paintInstancePaint = c.instancePaint(looper);
                paintInstancePaint.setFlags(385);
                paintInstancePaint.setStyle(Paint.Style.FILL);
                Paint paintInstancePaint2 = c.instancePaint(looper);
                paintInstancePaint2.setFlags(385);
                paintInstancePaint2.setStyle(Paint.Style.STROKE);
                paintInstancePaint.setColor(-16777216);
                paintInstancePaint2.setStrokeWidth(1.0f);
                paintInstancePaint2.setStrokeCap(Paint.Cap.BUTT);
                paintInstancePaint2.setStrokeJoin(Paint.Join.MITER);
                paintInstancePaint2.setStrokeMiter(4.0f);
                paintInstancePaint2.setPathEffect(null);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(18.6665f, 18.6666f);
                pathInstancePath.lineTo(18.6665f, 27.9967f);
                pathInstancePath.cubicTo(18.6665f, 28.7256f, 18.0681f, 29.3333f, 17.3299f, 29.3333f);
                pathInstancePath.lineTo(4.00314f, 29.3333f);
                pathInstancePath.cubicTo(3.27419f, 29.3333f, 2.6665f, 28.7349f, 2.6665f, 27.9967f);
                pathInstancePath.lineTo(2.6665f, 14.6699f);
                pathInstancePath.cubicTo(2.6665f, 13.941f, 3.26493f, 13.3333f, 4.00314f, 13.3333f);
                pathInstancePath.lineTo(13.3332f, 13.3333f);
                pathInstancePath.lineTo(13.3332f, 4.00326f);
                pathInstancePath.cubicTo(13.3332f, 3.27431f, 13.9316f, 2.66663f, 14.6698f, 2.66663f);
                pathInstancePath.lineTo(27.9965f, 2.66663f);
                pathInstancePath.cubicTo(28.7255f, 2.66663f, 29.3332f, 3.26506f, 29.3332f, 4.00326f);
                pathInstancePath.lineTo(29.3332f, 17.33f);
                pathInstancePath.cubicTo(29.3332f, 18.0589f, 28.7347f, 18.6666f, 27.9965f, 18.6666f);
                pathInstancePath.lineTo(18.6665f, 18.6666f);
                pathInstancePath.close();
                pathInstancePath.moveTo(14.9332f, 13.3333f);
                pathInstancePath.lineTo(17.3299f, 13.3333f);
                pathInstancePath.cubicTo(17.6532f, 13.3333f, 17.9527f, 13.451f, 18.1859f, 13.6465f);
                pathInstancePath.lineTo(20.6092f, 6.66663f);
                pathInstancePath.lineTo(22.4582f, 6.66663f);
                pathInstancePath.lineTo(25.0728f, 14.1823f);
                pathInstancePath.lineTo(23.4009f, 14.1823f);
                pathInstancePath.lineTo(22.828f, 12.3593f);
                pathInstancePath.lineTo(20.1873f, 12.3593f);
                pathInstancePath.lineTo(19.6144f, 14.1823f);
                pathInstancePath.lineTo(18.5736f, 14.1823f);
                pathInstancePath.cubicTo(18.6335f, 14.3333f, 18.6665f, 14.4978f, 18.6665f, 14.6699f);
                pathInstancePath.lineTo(18.6665f, 17.0666f);
                pathInstancePath.lineTo(27.7332f, 17.0666f);
                pathInstancePath.lineTo(27.7332f, 4.26663f);
                pathInstancePath.lineTo(14.9332f, 4.26663f);
                pathInstancePath.lineTo(14.9332f, 13.3333f);
                pathInstancePath.close();
                pathInstancePath.moveTo(4.2665f, 27.7333f);
                pathInstancePath.lineTo(4.2665f, 14.9333f);
                pathInstancePath.lineTo(17.0665f, 14.9333f);
                pathInstancePath.lineTo(17.0665f, 27.7333f);
                pathInstancePath.lineTo(4.2665f, 27.7333f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.5098f, 19.5958f);
                pathInstancePath.lineTo(14.9672f, 19.5958f);
                pathInstancePath.lineTo(14.9672f, 18.2253f);
                pathInstancePath.lineTo(10.9134f, 18.2253f);
                pathInstancePath.lineTo(11.6952f, 17.984f);
                pathInstancePath.cubicTo(11.5987f, 17.5786f, 11.3284f, 16.9705f, 11.0871f, 16.5169f);
                pathInstancePath.lineTo(9.58146f, 16.9609f);
                pathInstancePath.cubicTo(9.76484f, 17.3469f, 9.93857f, 17.8392f, 10.0351f, 18.2253f);
                pathInstancePath.lineTo(6.05853f, 18.2253f);
                pathInstancePath.lineTo(6.05853f, 19.5958f);
                pathInstancePath.lineTo(7.58352f, 19.5958f);
                pathInstancePath.cubicTo(8.08542f, 20.8988f, 8.70314f, 22.0088f, 9.50424f, 22.9354f);
                pathInstancePath.cubicTo(8.5294f, 23.6496f, 7.32292f, 24.1515f, 5.84619f, 24.4797f);
                pathInstancePath.cubicTo(6.11644f, 24.8078f, 6.54112f, 25.4641f, 6.69555f, 25.802f);
                pathInstancePath.cubicTo(8.22054f, 25.3773f, 9.49459f, 24.7692f, 10.5466f, 23.9392f);
                pathInstancePath.cubicTo(11.5408f, 24.7403f, 12.7473f, 25.3387f, 14.2336f, 25.7247f);
                pathInstancePath.cubicTo(14.446f, 25.3387f, 14.861f, 24.721f, 15.1795f, 24.4121f);
                pathInstancePath.cubicTo(13.78f, 24.1032f, 12.6121f, 23.5917f, 11.6469f, 22.8968f);
                pathInstancePath.cubicTo(12.4384f, 21.9991f, 13.0561f, 20.9085f, 13.5098f, 19.5958f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.04097f, 19.5958f);
                pathInstancePath.lineTo(11.9269f, 19.5958f);
                pathInstancePath.cubicTo(11.5987f, 20.5224f, 11.1451f, 21.3042f, 10.5756f, 21.9605f);
                pathInstancePath.cubicTo(9.92894f, 21.2752f, 9.4174f, 20.4838f, 9.04097f, 19.5958f);
                pathInstancePath.close();
                pathInstancePath.moveTo(21.4894f, 8.10413f);
                pathInstancePath.lineTo(20.5259f, 11.1823f);
                pathInstancePath.lineTo(22.4894f, 11.1823f);
                pathInstancePath.lineTo(21.5259f, 8.10413f);
                pathInstancePath.lineTo(21.4894f, 8.10413f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
