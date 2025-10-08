package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class webview_bag_canceller_icon extends c {
    private final int width = 144;
    private final int height = 144;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 144;
        }
        if (i16 != 2) {
            return 0;
        }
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(30.698973f, 20.516636f);
        pathInstancePath.cubicTo(42.005985f, 11.434257f, 56.368374f, 6.0f, 72.0f, 6.0f);
        pathInstancePath.cubicTo(108.45079f, 6.0f, 138.0f, 35.549206f, 138.0f, 72.0f);
        pathInstancePath.cubicTo(138.0f, 87.63162f, 132.56575f, 101.99401f, 123.48336f, 113.301025f);
        pathInstancePath.lineTo(128.00285f, 117.82052f);
        pathInstancePath.lineTo(122.91169f, 122.91169f);
        pathInstancePath.lineTo(21.08831f, 21.088312f);
        pathInstancePath.lineTo(26.17948f, 15.997144f);
        pathInstancePath.lineTo(30.698973f, 20.516636f);
        pathInstancePath.close();
        pathInstancePath.moveTo(118.35804f, 108.1757f);
        pathInstancePath.cubicTo(126.15405f, 98.19952f, 130.8f, 85.64232f, 130.8f, 72.0f);
        pathInstancePath.cubicTo(130.8f, 39.525658f, 104.47434f, 13.200001f, 72.0f, 13.200001f);
        pathInstancePath.cubicTo(58.357685f, 13.200001f, 45.80049f, 17.845951f, 35.824303f, 25.641966f);
        pathInstancePath.lineTo(47.82981f, 37.647472f);
        pathInstancePath.cubicTo(54.664818f, 32.82958f, 63.00197f, 30.0f, 72.0f, 30.0f);
        pathInstancePath.cubicTo(95.19596f, 30.0f, 114.0f, 48.80404f, 114.0f, 72.0f);
        pathInstancePath.cubicTo(114.0f, 80.99803f, 111.170425f, 89.33518f, 106.35253f, 96.17018f);
        pathInstancePath.lineTo(118.35804f, 108.1757f);
        pathInstancePath.close();
        pathInstancePath.moveTo(101.16897f, 90.98663f);
        pathInstancePath.cubicTo(104.73026f, 85.52662f, 106.8f, 79.00501f, 106.8f, 72.0f);
        pathInstancePath.cubicTo(106.8f, 52.78049f, 91.21951f, 37.2f, 72.0f, 37.2f);
        pathInstancePath.cubicTo(64.99499f, 37.2f, 58.47338f, 39.269733f, 53.013367f, 42.83103f);
        pathInstancePath.lineTo(101.16897f, 90.98663f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.516634f, 30.698975f);
        pathInstancePath.lineTo(25.641964f, 35.824303f);
        pathInstancePath.cubicTo(17.845951f, 45.80049f, 13.200001f, 58.357685f, 13.200001f, 72.0f);
        pathInstancePath.cubicTo(13.200001f, 104.47434f, 39.525658f, 130.8f, 72.0f, 130.8f);
        pathInstancePath.cubicTo(85.64232f, 130.8f, 98.19951f, 126.15405f, 108.1757f, 118.35804f);
        pathInstancePath.lineTo(113.301025f, 123.48337f);
        pathInstancePath.cubicTo(101.99401f, 132.56575f, 87.63162f, 138.0f, 72.0f, 138.0f);
        pathInstancePath.cubicTo(35.549206f, 138.0f, 6.0f, 108.45079f, 6.0f, 72.0f);
        pathInstancePath.cubicTo(6.0f, 56.368374f, 11.434257f, 42.00599f, 20.516634f, 30.698975f);
        pathInstancePath.close();
        pathInstancePath.moveTo(37.647472f, 47.82981f);
        pathInstancePath.lineTo(42.831028f, 53.01337f);
        pathInstancePath.cubicTo(39.269733f, 58.473385f, 37.2f, 64.99499f, 37.2f, 72.0f);
        pathInstancePath.cubicTo(37.2f, 91.21951f, 52.78049f, 106.8f, 72.0f, 106.8f);
        pathInstancePath.cubicTo(79.00501f, 106.8f, 85.52662f, 104.73026f, 90.98663f, 101.16897f);
        pathInstancePath.lineTo(96.17019f, 106.35253f);
        pathInstancePath.cubicTo(89.33519f, 111.17042f, 80.99804f, 114.0f, 72.0f, 114.0f);
        pathInstancePath.cubicTo(48.80404f, 114.0f, 30.0f, 95.19596f, 30.0f, 72.0f);
        pathInstancePath.cubicTo(30.0f, 63.001965f, 32.82958f, 54.664814f, 37.647472f, 47.82981f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
