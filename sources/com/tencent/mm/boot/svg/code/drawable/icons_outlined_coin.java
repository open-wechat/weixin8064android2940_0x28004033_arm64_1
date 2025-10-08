package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_coin extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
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
            paintInstancePaint3.setColor(-16777216);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(30.0f, 0.0f);
            pathInstancePath.cubicTo(46.568542f, 0.0f, 60.0f, 13.4314575f, 60.0f, 30.0f);
            pathInstancePath.cubicTo(60.0f, 46.568542f, 46.568542f, 60.0f, 30.0f, 60.0f);
            pathInstancePath.cubicTo(13.4314575f, 60.0f, 0.0f, 46.568542f, 0.0f, 30.0f);
            pathInstancePath.cubicTo(0.0f, 13.4314575f, 13.4314575f, 0.0f, 30.0f, 0.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(30.0f, 3.6f);
            pathInstancePath.cubicTo(15.4196825f, 3.6f, 3.6f, 15.4196825f, 3.6f, 30.0f);
            pathInstancePath.cubicTo(3.6f, 44.58032f, 15.4196825f, 56.4f, 30.0f, 56.4f);
            pathInstancePath.cubicTo(44.58032f, 56.4f, 56.4f, 44.58032f, 56.4f, 30.0f);
            pathInstancePath.cubicTo(56.4f, 15.4196825f, 44.58032f, 3.6f, 30.0f, 3.6f);
            pathInstancePath.close();
            pathInstancePath.moveTo(24.0f, 18.0f);
            pathInstancePath.lineTo(28.799f, 27.6f);
            pathInstancePath.lineTo(31.2f, 27.6f);
            pathInstancePath.lineTo(36.0f, 18.0f);
            pathInstancePath.lineTo(40.5f, 18.0f);
            pathInstancePath.lineTo(35.7f, 27.6f);
            pathInstancePath.lineTo(40.5f, 27.600037f);
            pathInstancePath.lineTo(40.5f, 31.200037f);
            pathInstancePath.lineTo(31.8f, 31.2f);
            pathInstancePath.lineTo(31.8f, 34.5f);
            pathInstancePath.lineTo(40.5f, 34.5f);
            pathInstancePath.lineTo(40.5f, 38.1f);
            pathInstancePath.lineTo(31.8f, 38.1f);
            pathInstancePath.lineTo(31.800074f, 43.5f);
            pathInstancePath.lineTo(28.200073f, 43.5f);
            pathInstancePath.lineTo(28.2f, 38.1f);
            pathInstancePath.lineTo(19.5f, 38.1f);
            pathInstancePath.lineTo(19.5f, 34.5f);
            pathInstancePath.lineTo(28.2f, 34.5f);
            pathInstancePath.lineTo(28.2f, 31.2f);
            pathInstancePath.lineTo(19.5f, 31.200037f);
            pathInstancePath.lineTo(19.5f, 27.600037f);
            pathInstancePath.lineTo(24.299f, 27.6f);
            pathInstancePath.lineTo(19.5f, 18.0f);
            pathInstancePath.lineTo(24.0f, 18.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
