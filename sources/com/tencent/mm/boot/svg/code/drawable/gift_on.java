package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class gift_on extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-855638017);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(14.2708f, 4.16699f);
        pathInstancePath.cubicTo(17.0085f, 4.16699f, 19.3589f, 6.04344f, 20.0015f, 8.6545f);
        pathInstancePath.cubicTo(20.6165f, 6.14332f, 22.8142f, 4.31156f, 25.4169f, 4.17516f);
        pathInstancePath.lineTo(25.8333f, 4.16699f);
        pathInstancePath.cubicTo(28.5948f, 4.16699f, 30.8333f, 6.40557f, 30.8333f, 9.16699f);
        pathInstancePath.cubicTo(30.8333f, 10.0782f, 30.5896f, 10.9325f, 30.1637f, 11.6682f);
        pathInstancePath.lineTo(33.3333f, 11.667f);
        pathInstancePath.cubicTo(34.2538f, 11.667f, 35.0f, 12.4132f, 35.0f, 13.3337f);
        pathInstancePath.lineTo(35.0f, 21.667f);
        pathInstancePath.lineTo(33.3333f, 21.667f);
        pathInstancePath.lineTo(33.3333f, 33.3337f);
        pathInstancePath.cubicTo(33.3333f, 34.2541f, 32.5871f, 35.0003f, 31.6667f, 35.0003f);
        pathInstancePath.lineTo(8.33333f, 35.0003f);
        pathInstancePath.cubicTo(7.41286f, 35.0003f, 6.66667f, 34.2541f, 6.66667f, 33.3337f);
        pathInstancePath.lineTo(6.66667f, 21.667f);
        pathInstancePath.lineTo(5.0f, 21.667f);
        pathInstancePath.lineTo(5.0f, 13.3337f);
        pathInstancePath.cubicTo(5.0f, 12.4132f, 5.74619f, 11.667f, 6.66667f, 11.667f);
        pathInstancePath.lineTo(9.83627f, 11.6682f);
        pathInstancePath.cubicTo(9.41042f, 10.9325f, 9.16667f, 10.0782f, 9.16667f, 9.16699f);
        pathInstancePath.cubicTo(9.16667f, 6.40557f, 11.4052f, 4.16699f, 14.1667f, 4.16699f);
        pathInstancePath.lineTo(14.2708f, 4.16699f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.9983f, 21.667f);
        pathInstancePath.lineTo(8.66667f, 21.667f);
        pathInstancePath.lineTo(8.66667f, 32.9987f);
        pathInstancePath.lineTo(18.9983f, 32.997f);
        pathInstancePath.lineTo(18.9983f, 21.667f);
        pathInstancePath.close();
        pathInstancePath.moveTo(31.3333f, 21.667f);
        pathInstancePath.lineTo(20.9983f, 21.667f);
        pathInstancePath.lineTo(20.9983f, 32.997f);
        pathInstancePath.lineTo(31.3333f, 32.9987f);
        pathInstancePath.lineTo(31.3333f, 21.667f);
        pathInstancePath.close();
        pathInstancePath.moveTo(33.0f, 13.667f);
        pathInstancePath.lineTo(7.0f, 13.667f);
        pathInstancePath.lineTo(7.0f, 19.667f);
        pathInstancePath.lineTo(33.0f, 19.667f);
        pathInstancePath.lineTo(33.0f, 13.667f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.2708f, 6.16699f);
        pathInstancePath.lineTo(14.1667f, 6.16699f);
        pathInstancePath.cubicTo(12.5098f, 6.16699f, 11.1667f, 7.51014f, 11.1667f, 9.16699f);
        pathInstancePath.cubicTo(11.1667f, 10.2111f, 11.7001f, 11.1307f, 12.5093f, 11.668f);
        pathInstancePath.lineTo(18.4467f, 11.667f);
        pathInstancePath.lineTo(18.1325f, 9.50635f);
        pathInstancePath.cubicTo(17.8802f, 7.77628f, 16.517f, 6.44969f, 14.8296f, 6.20688f);
        pathInstancePath.lineTo(14.5455f, 6.17656f);
        pathInstancePath.lineTo(14.2708f, 6.16699f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.8333f, 6.16699f);
        pathInstancePath.lineTo(25.7292f, 6.16699f);
        pathInstancePath.cubicTo(23.8837f, 6.16699f, 22.3044f, 7.45667f, 21.9166f, 9.23589f);
        pathInstancePath.lineTo(21.8675f, 9.50635f);
        pathInstancePath.lineTo(21.5517f, 11.667f);
        pathInstancePath.lineTo(27.491f, 11.6678f);
        pathInstancePath.cubicTo(28.2359f, 11.1731f, 28.747f, 10.3545f, 28.8234f, 9.41304f);
        pathInstancePath.lineTo(28.8333f, 9.16699f);
        pathInstancePath.cubicTo(28.8333f, 7.59298f, 27.6211f, 6.30209f, 26.0794f, 6.17694f);
        pathInstancePath.lineTo(25.8333f, 6.16699f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
