package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class c2c_remittance_icon extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
        }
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-1);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(60.0f, 0.0f);
            pathInstancePath.cubicTo(93.137085f, 0.0f, 120.0f, 26.862915f, 120.0f, 60.0f);
            pathInstancePath.cubicTo(120.0f, 93.137085f, 93.137085f, 120.0f, 60.0f, 120.0f);
            pathInstancePath.cubicTo(26.862915f, 120.0f, 0.0f, 93.137085f, 0.0f, 60.0f);
            pathInstancePath.cubicTo(0.0f, 26.862915f, 26.862915f, 0.0f, 60.0f, 0.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(60.0f, 7.2f);
            pathInstancePath.cubicTo(30.839365f, 7.2f, 7.2f, 30.839365f, 7.2f, 60.0f);
            pathInstancePath.cubicTo(7.2f, 89.16064f, 30.839365f, 112.8f, 60.0f, 112.8f);
            pathInstancePath.cubicTo(89.16064f, 112.8f, 112.8f, 89.16064f, 112.8f, 60.0f);
            pathInstancePath.cubicTo(112.8f, 30.839365f, 89.16064f, 7.2f, 60.0f, 7.2f);
            pathInstancePath.close();
            pathInstancePath.moveTo(87.0f, 65.28f);
            pathInstancePath.cubicTo(88.65685f, 65.28f, 90.0f, 66.623146f, 90.0f, 68.28f);
            pathInstancePath.cubicTo(90.0f, 69.1679f, 89.60669f, 70.01019f, 88.9259f, 70.58019f);
            pathInstancePath.lineTo(69.95742f, 86.462135f);
            pathInstancePath.cubicTo(68.94113f, 87.31306f, 67.42746f, 87.17899f, 66.576546f, 86.162704f);
            pathInstancePath.cubicTo(65.89622f, 85.35017f, 65.829346f, 84.18759f, 66.412025f, 83.30241f);
            pathInstancePath.lineTo(73.53589f, 72.48f);
            pathInstancePath.lineTo(30.275295f, 72.48f);
            pathInstancePath.lineTo(30.275295f, 65.28f);
            pathInstancePath.lineTo(87.0f, 65.28f);
            pathInstancePath.close();
            pathInstancePath.moveTo(53.69875f, 33.859333f);
            pathInstancePath.cubicTo(54.379078f, 34.671875f, 54.445946f, 35.834446f, 53.86327f, 36.719635f);
            pathInstancePath.lineTo(46.73941f, 47.542038f);
            pathInstancePath.lineTo(90.0f, 47.542038f);
            pathInstancePath.lineTo(90.0f, 54.74204f);
            pathInstancePath.lineTo(33.275295f, 54.74204f);
            pathInstancePath.cubicTo(31.61844f, 54.74204f, 30.275295f, 53.39889f, 30.275295f, 51.74204f);
            pathInstancePath.cubicTo(30.275295f, 50.854137f, 30.668608f, 50.01185f, 31.349388f, 49.441845f);
            pathInstancePath.lineTo(50.31787f, 33.559902f);
            pathInstancePath.cubicTo(51.33416f, 32.708984f, 52.84783f, 32.843044f, 53.69875f, 33.859333f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
