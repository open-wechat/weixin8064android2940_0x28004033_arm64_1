package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_transfer_text extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.0f, 9.0f);
        pathInstancePath.lineTo(60.0f, 9.0f);
        pathInstancePath.cubicTo(61.656853f, 9.0f, 63.0f, 10.343145f, 63.0f, 12.0f);
        pathInstancePath.lineTo(63.0f, 60.0f);
        pathInstancePath.cubicTo(63.0f, 61.656853f, 61.656853f, 63.0f, 60.0f, 63.0f);
        pathInstancePath.lineTo(12.0f, 63.0f);
        pathInstancePath.cubicTo(10.343145f, 63.0f, 9.0f, 61.656853f, 9.0f, 60.0f);
        pathInstancePath.lineTo(9.0f, 12.0f);
        pathInstancePath.cubicTo(9.0f, 10.343145f, 10.343145f, 9.0f, 12.0f, 9.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.594f, 26.544f);
        pathInstancePath.lineTo(21.594f, 29.976f);
        pathInstancePath.lineTo(26.61f, 29.976f);
        pathInstancePath.cubicTo(27.996f, 34.761f, 30.471f, 38.952f, 34.035f, 42.582f);
        pathInstancePath.cubicTo(30.603f, 45.486f, 26.247f, 47.598f, 21.0f, 48.951f);
        pathInstancePath.lineTo(22.848f, 51.987f);
        pathInstancePath.cubicTo(28.227f, 50.469f, 32.781f, 48.06f, 36.477f, 44.793f);
        pathInstancePath.cubicTo(39.975f, 47.697f, 44.364f, 50.139f, 49.644f, 52.119f);
        pathInstancePath.lineTo(51.558f, 49.182f);
        pathInstancePath.cubicTo(46.542f, 47.334f, 42.318f, 45.09f, 38.919f, 42.384f);
        pathInstancePath.cubicTo(41.955f, 39.051f, 44.265f, 34.926f, 45.849f, 29.976f);
        pathInstancePath.lineTo(50.832f, 29.976f);
        pathInstancePath.lineTo(50.832f, 26.544f);
        pathInstancePath.lineTo(38.358f, 26.544f);
        pathInstancePath.cubicTo(37.368f, 24.399f, 36.279f, 22.551f, 35.091f, 21.0f);
        pathInstancePath.lineTo(31.626f, 22.254f);
        pathInstancePath.cubicTo(32.814f, 23.607f, 33.837f, 25.026f, 34.662f, 26.544f);
        pathInstancePath.lineTo(21.594f, 26.544f);
        pathInstancePath.close();
        pathInstancePath.moveTo(29.91f, 29.976f);
        pathInstancePath.lineTo(42.285f, 29.976f);
        pathInstancePath.cubicTo(40.998f, 33.969f, 39.051f, 37.401f, 36.477f, 40.239f);
        pathInstancePath.cubicTo(33.441f, 37.269f, 31.263f, 33.87f, 29.91f, 29.976f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
