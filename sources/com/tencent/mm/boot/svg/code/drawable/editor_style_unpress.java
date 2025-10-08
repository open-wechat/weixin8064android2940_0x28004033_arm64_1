package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class editor_style_unpress extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(3.6f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(21.0f, 11.55f);
        pathInstancePath.lineTo(63.0f, 11.55f);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(3.6f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(21.0f, 31.8f);
        pathInstancePath2.lineTo(63.0f, 31.8f);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint6.setStrokeWidth(3.6f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(21.0f, 52.05f);
        pathInstancePath3.lineTo(63.0f, 52.05f);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(5.0906253f, 18.0f);
        pathInstancePath4.lineTo(5.0906253f, 7.06875f);
        pathInstancePath4.lineTo(5.034375f, 7.06875f);
        pathInstancePath4.lineTo(1.584375f, 9.45f);
        pathInstancePath4.lineTo(1.584375f, 6.8999996f);
        pathInstancePath4.lineTo(5.08125f, 4.4718747f);
        pathInstancePath4.lineTo(7.89375f, 4.4718747f);
        pathInstancePath4.lineTo(7.89375f, 18.0f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint8.setColor(-16777216);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(6.375f, 27.75f);
        pathInstancePath5.cubicTo(8.238961f, 27.75f, 9.75f, 29.26104f, 9.75f, 31.125f);
        pathInstancePath5.cubicTo(9.75f, 32.98896f, 8.238961f, 34.5f, 6.375f, 34.5f);
        pathInstancePath5.cubicTo(4.511039f, 34.5f, 3.0f, 32.98896f, 3.0f, 31.125f);
        pathInstancePath5.cubicTo(3.0f, 29.26104f, 4.511039f, 27.75f, 6.375f, 27.75f);
        pathInstancePath5.close();
        canvas.drawPath(pathInstancePath5, paintInstancePaint8);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint9.setColor(-16777216);
        Path pathInstancePath6 = c.instancePath(looper);
        pathInstancePath6.moveTo(3.0f, 48.0f);
        pathInstancePath6.lineTo(9.75f, 48.0f);
        pathInstancePath6.lineTo(9.75f, 54.75f);
        pathInstancePath6.lineTo(3.0f, 54.75f);
        pathInstancePath6.lineTo(3.0f, 48.0f);
        pathInstancePath6.close();
        canvas.drawPath(pathInstancePath6, paintInstancePaint9);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
