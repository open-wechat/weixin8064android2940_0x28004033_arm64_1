package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_ad_lookbook_weapp_dark_icon extends c {
    private final int width = 12;
    private final int height = 12;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 12;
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
                paintInstancePaint3.setColor(1291845631);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(10.425f, 4.23582f);
                pathInstancePath.cubicTo(10.425f, 3.04196f, 9.35212f, 2.0752f, 8.02471f, 2.0752f);
                pathInstancePath.cubicTo(6.6973f, 2.0752f, 5.62447f, 3.04196f, 5.62447f, 4.23582f);
                pathInstancePath.lineTo(5.62447f, 7.83007f);
                pathInstancePath.cubicTo(5.62447f, 8.62492f, 4.8761f, 9.26369f, 3.95123f, 9.26369f);
                pathInstancePath.cubicTo(3.02636f, 9.26369f, 2.27799f, 8.62492f, 2.27799f, 7.83007f);
                pathInstancePath.cubicTo(2.27799f, 7.19414f, 2.76962f, 6.63798f, 3.47236f, 6.46836f);
                pathInstancePath.cubicTo(3.70383f, 6.41049f, 3.95597f, 6.2144f, 3.9553f, 5.98502f);
                pathInstancePath.cubicTo(3.9553f, 5.75227f, 3.74339f, 5.68439f, 3.53115f, 5.71652f);
                pathInstancePath.cubicTo(2.40414f, 5.88714f, 1.57495f, 6.78383f, 1.57495f, 7.83007f);
                pathInstancePath.cubicTo(1.57495f, 9.02392f, 2.64778f, 9.99069f, 3.97519f, 9.99069f);
                pathInstancePath.cubicTo(5.3026f, 9.99069f, 6.37543f, 9.02392f, 6.37543f, 7.83007f);
                pathInstancePath.lineTo(6.37543f, 4.23582f);
                pathInstancePath.cubicTo(6.37543f, 3.44097f, 7.1238f, 2.80219f, 8.04867f, 2.80219f);
                pathInstancePath.cubicTo(8.97354f, 2.80219f, 9.72192f, 3.44097f, 9.72192f, 4.23582f);
                pathInstancePath.cubicTo(9.72192f, 4.89096f, 9.23536f, 5.45064f, 8.52562f, 5.62194f);
                pathInstancePath.cubicTo(8.31855f, 5.66795f, 8.14452f, 5.80695f, 8.06849f, 5.98433f);
                pathInstancePath.cubicTo(7.93306f, 6.28904f, 8.23112f, 6.4164f, 8.48662f, 6.37138f);
                pathInstancePath.cubicTo(9.61794f, 6.17203f, 10.425f, 5.28687f, 10.425f, 4.23582f);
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
