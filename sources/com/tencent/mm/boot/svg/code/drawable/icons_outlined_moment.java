package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_moment extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
        if (i16 != 2) {
            return 0;
        }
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.0f, 0.0f);
        pathInstancePath.cubicTo(4.5f, 0.0f, 0.0f, 4.5f, 0.0f, 10.0f);
        pathInstancePath.cubicTo(0.0f, 15.5f, 4.5f, 20.0f, 10.0f, 20.0f);
        pathInstancePath.cubicTo(15.5f, 20.0f, 20.0f, 15.5f, 20.0f, 10.0f);
        pathInstancePath.cubicTo(20.0f, 4.5f, 15.5f, 0.0f, 10.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.0f, 6.3f);
        pathInstancePath.lineTo(14.2f, 10.0f);
        pathInstancePath.cubicTo(14.2f, 10.0f, 14.2f, 10.0f, 14.2f, 10.0f);
        pathInstancePath.lineTo(14.2f, 2.3f);
        pathInstancePath.cubicTo(15.8f, 3.2f, 17.2f, 4.6f, 18.0f, 6.3f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.1f, 12.1f);
        pathInstancePath.cubicTo(11.6f, 12.7f, 10.8f, 13.0f, 10.0f, 13.0f);
        pathInstancePath.cubicTo(9.2f, 13.0f, 8.4f, 12.7f, 7.9f, 12.1f);
        pathInstancePath.lineTo(7.9f, 12.1f);
        pathInstancePath.lineTo(7.9f, 12.1f);
        pathInstancePath.cubicTo(7.3f, 11.6f, 7.0f, 10.8f, 7.0f, 10.0f);
        pathInstancePath.cubicTo(7.0f, 8.3f, 8.3f, 7.0f, 10.0f, 7.0f);
        pathInstancePath.cubicTo(11.7f, 7.0f, 13.0f, 8.3f, 13.0f, 10.0f);
        pathInstancePath.cubicTo(13.0f, 10.8f, 12.7f, 11.6f, 12.1f, 12.1f);
        pathInstancePath.lineTo(12.1f, 12.1f);
        pathInstancePath.lineTo(12.1f, 12.1f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.0f, 1.7f);
        pathInstancePath.lineTo(13.0f, 7.0f);
        pathInstancePath.cubicTo(13.0f, 7.0f, 13.0f, 7.0f, 13.0f, 7.0f);
        pathInstancePath.lineTo(13.0f, 7.0f);
        pathInstancePath.lineTo(7.5f, 1.6f);
        pathInstancePath.cubicTo(8.3f, 1.4f, 9.1f, 1.2f, 10.0f, 1.2f);
        pathInstancePath.cubicTo(11.1f, 1.2f, 12.1f, 1.4f, 13.0f, 1.7f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.3f, 2.0f);
        pathInstancePath.lineTo(10.0f, 5.8f);
        pathInstancePath.cubicTo(10.0f, 5.8f, 10.0f, 5.8f, 10.0f, 5.8f);
        pathInstancePath.lineTo(2.3f, 5.8f);
        pathInstancePath.cubicTo(3.2f, 4.2f, 4.6f, 2.8f, 6.3f, 2.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(1.7f, 7.0f);
        pathInstancePath.lineTo(7.0f, 7.0f);
        pathInstancePath.cubicTo(7.0f, 7.0f, 7.0f, 7.0f, 7.0f, 7.0f);
        pathInstancePath.lineTo(7.0f, 7.0f);
        pathInstancePath.lineTo(1.5f, 12.5f);
        pathInstancePath.cubicTo(1.3f, 11.7f, 1.1f, 10.9f, 1.1f, 10.0f);
        pathInstancePath.cubicTo(1.2f, 8.9f, 1.4f, 7.9f, 1.7f, 7.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(2.0f, 13.7f);
        pathInstancePath.lineTo(5.8f, 10.0f);
        pathInstancePath.cubicTo(5.8f, 10.0f, 5.8f, 10.0f, 5.8f, 10.0f);
        pathInstancePath.lineTo(5.8f, 17.7f);
        pathInstancePath.cubicTo(4.2f, 16.8f, 2.8f, 15.4f, 2.0f, 13.7f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.0f, 18.3f);
        pathInstancePath.lineTo(7.0f, 13.0f);
        pathInstancePath.cubicTo(7.0f, 13.0f, 7.0f, 13.0f, 7.0f, 13.0f);
        pathInstancePath.lineTo(7.0f, 13.0f);
        pathInstancePath.lineTo(12.5f, 18.5f);
        pathInstancePath.cubicTo(11.7f, 18.7f, 10.9f, 18.9f, 10.0f, 18.9f);
        pathInstancePath.cubicTo(8.9f, 18.8f, 7.9f, 18.6f, 7.0f, 18.3f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.7f, 18.0f);
        pathInstancePath.lineTo(10.0f, 14.2f);
        pathInstancePath.cubicTo(10.0f, 14.2f, 10.0f, 14.2f, 10.0f, 14.2f);
        pathInstancePath.lineTo(17.7f, 14.2f);
        pathInstancePath.cubicTo(16.8f, 15.8f, 15.4f, 17.2f, 13.7f, 18.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.3f, 13.0f);
        pathInstancePath.lineTo(13.0f, 13.0f);
        pathInstancePath.cubicTo(13.0f, 13.0f, 13.0f, 13.0f, 13.0f, 13.0f);
        pathInstancePath.lineTo(13.0f, 13.0f);
        pathInstancePath.lineTo(18.5f, 7.5f);
        pathInstancePath.cubicTo(18.7f, 8.3f, 18.9f, 9.1f, 18.9f, 10.0f);
        pathInstancePath.cubicTo(18.8f, 11.1f, 18.6f, 12.1f, 18.3f, 13.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
