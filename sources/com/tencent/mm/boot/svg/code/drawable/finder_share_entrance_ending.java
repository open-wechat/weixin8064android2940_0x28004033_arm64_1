package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_share_entrance_ending extends c {
    private final int width = 68;
    private final int height = 4;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 68;
        }
        if (i16 == 1) {
            return 4;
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(2.0816682E-15f, 1.5f);
        pathInstancePath.lineTo(24.0f, 1.5f);
        pathInstancePath.lineTo(24.0f, 2.5f);
        pathInstancePath.lineTo(2.0816682E-15f, 2.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 32.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(2.0f, 0.0f);
        pathInstancePath2.cubicTo(3.1045694f, 0.0f, 4.0f, 0.89543045f, 4.0f, 2.0f);
        pathInstancePath2.cubicTo(4.0f, 3.1045694f, 3.1045694f, 4.0f, 2.0f, 4.0f);
        pathInstancePath2.cubicTo(0.89543045f, 4.0f, 0.0f, 3.1045694f, 0.0f, 2.0f);
        pathInstancePath2.cubicTo(0.0f, 0.89543045f, 0.89543045f, 0.0f, 2.0f, 0.0f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(4.5474735E-13f, 0.0f);
        pathInstancePath3.lineTo(4.0f, 0.0f);
        pathInstancePath3.lineTo(4.0f, 4.0f);
        pathInstancePath3.lineTo(4.5474735E-13f, 4.0f);
        pathInstancePath3.lineTo(4.5474735E-13f, 0.0f);
        pathInstancePath3.close();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(44.0f, 1.5f);
        pathInstancePath4.lineTo(68.0f, 1.5f);
        pathInstancePath4.lineTo(68.0f, 2.5f);
        pathInstancePath4.lineTo(44.0f, 2.5f);
        pathInstancePath4.lineTo(44.0f, 1.5f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
