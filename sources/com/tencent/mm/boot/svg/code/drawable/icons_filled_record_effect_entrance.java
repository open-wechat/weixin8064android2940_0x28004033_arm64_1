package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_record_effect_entrance extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(25.5f, 42.0f);
        pathInstancePath.cubicTo(30.257812f, 42.0f, 34.273438f, 45.164062f, 35.566406f, 49.5f);
        pathInstancePath.lineTo(66.0f, 49.5f);
        pathInstancePath.lineTo(66.0f, 55.5f);
        pathInstancePath.lineTo(35.5625f, 55.503906f);
        pathInstancePath.cubicTo(34.273438f, 59.839844f, 30.253906f, 63.0f, 25.5f, 63.0f);
        pathInstancePath.cubicTo(20.746094f, 63.0f, 16.726562f, 59.839844f, 15.4375f, 55.503906f);
        pathInstancePath.lineTo(6.0f, 55.5f);
        pathInstancePath.lineTo(6.0f, 49.5f);
        pathInstancePath.lineTo(15.433594f, 49.5f);
        pathInstancePath.cubicTo(16.726562f, 45.164062f, 20.742188f, 42.0f, 25.5f, 42.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.5f, 48.0f);
        pathInstancePath.cubicTo(23.015625f, 48.0f, 21.0f, 50.015625f, 21.0f, 52.5f);
        pathInstancePath.cubicTo(21.0f, 54.984375f, 23.015625f, 57.0f, 25.5f, 57.0f);
        pathInstancePath.cubicTo(27.984375f, 57.0f, 30.0f, 54.984375f, 30.0f, 52.5f);
        pathInstancePath.cubicTo(30.0f, 50.015625f, 27.984375f, 48.0f, 25.5f, 48.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.5f, 9.0f);
        pathInstancePath.cubicTo(52.92578f, 9.0f, 58.30078f, 13.488281f, 59.664062f, 19.5f);
        pathInstancePath.lineTo(66.0f, 19.5f);
        pathInstancePath.lineTo(66.0f, 25.5f);
        pathInstancePath.lineTo(59.664062f, 25.503906f);
        pathInstancePath.cubicTo(58.30078f, 31.511719f, 52.921875f, 36.0f, 46.5f, 36.0f);
        pathInstancePath.cubicTo(40.078125f, 36.0f, 34.69922f, 31.511719f, 33.335938f, 25.503906f);
        pathInstancePath.lineTo(6.0f, 25.5f);
        pathInstancePath.lineTo(6.0f, 19.5f);
        pathInstancePath.lineTo(33.335938f, 19.5f);
        pathInstancePath.cubicTo(34.69922f, 13.488281f, 40.07422f, 9.0f, 46.5f, 9.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.5f, 15.0f);
        pathInstancePath.cubicTo(42.359375f, 15.0f, 39.0f, 18.359375f, 39.0f, 22.5f);
        pathInstancePath.cubicTo(39.0f, 26.640625f, 42.359375f, 30.0f, 46.5f, 30.0f);
        pathInstancePath.cubicTo(50.640625f, 30.0f, 54.0f, 26.640625f, 54.0f, 22.5f);
        pathInstancePath.cubicTo(54.0f, 18.359375f, 50.640625f, 15.0f, 46.5f, 15.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.5f, 15.0f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
