package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class actionbar_goto_disabled_biz_icon extends c {
    private final int width = 30;
    private final int height = 30;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 30;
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
        paintInstancePaint3.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -30.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(48.870228f, 11.038835f);
        pathInstancePath.lineTo(46.0f, 13.9090605f);
        pathInstancePath.lineTo(47.16861f, 15.077669f);
        pathInstancePath.lineTo(50.038834f, 12.207443f);
        pathInstancePath.lineTo(52.90906f, 15.077669f);
        pathInstancePath.lineTo(54.07767f, 13.9090605f);
        pathInstancePath.lineTo(51.207443f, 11.038835f);
        pathInstancePath.lineTo(54.07767f, 8.168609f);
        pathInstancePath.lineTo(52.90906f, 7.0f);
        pathInstancePath.lineTo(50.038834f, 9.870226f);
        pathInstancePath.lineTo(47.16861f, 7.0f);
        pathInstancePath.lineTo(46.0f, 8.168609f);
        pathInstancePath.lineTo(48.870228f, 11.038835f);
        pathInstancePath.close();
        pathInstancePath.moveTo(37.99703f, 7.0f);
        pathInstancePath.cubicTo(37.446384f, 7.0f, 37.0f, 7.4530363f, 37.0f, 7.9970303f);
        pathInstancePath.lineTo(37.0f, 14.00297f);
        pathInstancePath.cubicTo(37.0f, 14.553615f, 37.453037f, 15.0f, 37.99703f, 15.0f);
        pathInstancePath.lineTo(44.00297f, 15.0f);
        pathInstancePath.cubicTo(44.553616f, 15.0f, 45.0f, 14.546964f, 45.0f, 14.00297f);
        pathInstancePath.lineTo(45.0f, 7.9970303f);
        pathInstancePath.cubicTo(45.0f, 7.4463854f, 44.546963f, 7.0f, 44.00297f, 7.0f);
        pathInstancePath.lineTo(37.99703f, 7.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(37.99703f, 16.0f);
        pathInstancePath.cubicTo(37.446384f, 16.0f, 37.0f, 16.453035f, 37.0f, 16.99703f);
        pathInstancePath.lineTo(37.0f, 23.00297f);
        pathInstancePath.cubicTo(37.0f, 23.553614f, 37.453037f, 24.0f, 37.99703f, 24.0f);
        pathInstancePath.lineTo(44.00297f, 24.0f);
        pathInstancePath.cubicTo(44.553616f, 24.0f, 45.0f, 23.546965f, 45.0f, 23.00297f);
        pathInstancePath.lineTo(45.0f, 16.99703f);
        pathInstancePath.cubicTo(45.0f, 16.446386f, 44.546963f, 16.0f, 44.00297f, 16.0f);
        pathInstancePath.lineTo(37.99703f, 16.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.99703f, 16.0f);
        pathInstancePath.cubicTo(46.446384f, 16.0f, 46.0f, 16.453035f, 46.0f, 16.99703f);
        pathInstancePath.lineTo(46.0f, 23.00297f);
        pathInstancePath.cubicTo(46.0f, 23.553614f, 46.453037f, 24.0f, 46.99703f, 24.0f);
        pathInstancePath.lineTo(53.00297f, 24.0f);
        pathInstancePath.cubicTo(53.553616f, 24.0f, 54.0f, 23.546965f, 54.0f, 23.00297f);
        pathInstancePath.lineTo(54.0f, 16.99703f);
        pathInstancePath.cubicTo(54.0f, 16.446386f, 53.546963f, 16.0f, 53.00297f, 16.0f);
        pathInstancePath.lineTo(46.99703f, 16.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
