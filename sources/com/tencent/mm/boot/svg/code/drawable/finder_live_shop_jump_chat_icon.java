package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_shop_jump_chat_icon extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
                Canvas canvas = (Canvas) objArr[0];
                Looper looper = (Looper) objArr[1];
                Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
                float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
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
                paintInstancePaint3.setColor(-436207616);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 1.35f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(4.44497f, 10.1786f);
                pathInstancePath.lineTo(4.73816f, 10.2635f);
                pathInstancePath.cubicTo(5.35236f, 10.4413f, 6.00147f, 10.5333f, 6.66667f, 10.5333f);
                pathInstancePath.cubicTo(9.93296f, 10.5333f, 12.53336f, 8.323f, 12.53336f, 5.66666f);
                pathInstancePath.cubicTo(12.53336f, 3.01032f, 9.93296f, 0.8f, 6.66667f, 0.8f);
                pathInstancePath.cubicTo(3.40038f, 0.8f, 0.8f, 3.01032f, 0.8f, 5.66666f);
                pathInstancePath.cubicTo(0.8f, 7.05061f, 1.50462f, 8.3507f, 2.73373f, 9.2742f);
                pathInstancePath.lineTo(3.10084f, 9.5501f);
                pathInstancePath.lineTo(2.94413f, 10.8982f);
                pathInstancePath.lineTo(4.44497f, 10.1786f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.66667f, 11.3333f);
                pathInstancePath.cubicTo(5.91401f, 11.3333f, 5.19049f, 11.2273f, 4.51564f, 11.0319f);
                pathInstancePath.lineTo(2.527f, 11.9855f);
                pathInstancePath.cubicTo(2.47024f, 12.0127f, 2.40693f, 12.0233f, 2.34439f, 12.016f);
                pathInstancePath.cubicTo(2.16153f, 11.9947f, 2.03052f, 11.8293f, 2.05178f, 11.6464f);
                pathInstancePath.lineTo(2.25317f, 9.9138f);
                pathInstancePath.cubicTo(0.87134f, 8.8756f, 8.881784E-16f, 7.3576f, 8.881784E-16f, 5.66667f);
                pathInstancePath.cubicTo(8.881784E-16f, 2.53705f, 2.98477f, 0.0f, 6.66667f, 0.0f);
                pathInstancePath.cubicTo(10.34856f, 0.0f, 13.33336f, 2.53705f, 13.33336f, 5.66667f);
                pathInstancePath.cubicTo(13.33336f, 8.7963f, 10.34856f, 11.3333f, 6.66667f, 11.3333f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(0.0f, 0.0f);
                pathInstancePath2.lineTo(16.0f, 0.0f);
                pathInstancePath2.lineTo(16.0f, 16.0f);
                pathInstancePath2.lineTo(0.0f, 16.0f);
                pathInstancePath2.lineTo(0.0f, 0.0f);
                pathInstancePath2.close();
                c.done(looper);
            }
        }
        return i17;
    }
}
