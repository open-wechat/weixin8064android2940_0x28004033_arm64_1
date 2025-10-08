package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class lucky_money_pick_top_title_icon_normal extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(16.0f, 0.0f);
        pathInstancePath.lineTo(16.0f, 16.0f);
        pathInstancePath.lineTo(0.0f, 16.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 1.47f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.6f, 0.0f);
        pathInstancePath2.cubicTo(0.93137085f, 0.0f, 1.2f, 0.26862916f, 1.2f, 0.6f);
        pathInstancePath2.lineTo(1.2f, 8.066667f);
        pathInstancePath2.cubicTo(1.2f, 8.398038f, 0.93137085f, 8.666667f, 0.6f, 8.666667f);
        pathInstancePath2.cubicTo(0.26862916f, 8.666667f, 0.0f, 8.398038f, 0.0f, 8.066667f);
        pathInstancePath2.lineTo(0.0f, 0.6f);
        pathInstancePath2.cubicTo(0.0f, 0.26862916f, 0.26862916f, 0.0f, 0.6f, 0.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(11.0f, 2.0f);
        pathInstancePath3.cubicTo(11.552284f, 2.0f, 12.0f, 2.4477153f, 12.0f, 3.0f);
        pathInstancePath3.lineTo(12.0f, 13.0f);
        pathInstancePath3.cubicTo(12.0f, 13.552284f, 11.552284f, 14.0f, 11.0f, 14.0f);
        pathInstancePath3.lineTo(5.0f, 14.0f);
        pathInstancePath3.cubicTo(4.4477153f, 14.0f, 4.0f, 13.552284f, 4.0f, 13.0f);
        pathInstancePath3.lineTo(4.0f, 3.0f);
        pathInstancePath3.cubicTo(4.0f, 2.4477153f, 4.4477153f, 2.0f, 5.0f, 2.0f);
        pathInstancePath3.lineTo(11.0f, 2.0f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(10.8f, 3.2f);
        pathInstancePath3.lineTo(5.2f, 3.2f);
        pathInstancePath3.lineTo(5.2f, 12.8f);
        pathInstancePath3.lineTo(10.8f, 12.8f);
        pathInstancePath3.lineTo(10.8f, 3.2f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 13.333333f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint6, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(0.6f, 0.0f);
        pathInstancePath4.cubicTo(0.93137085f, 0.0f, 1.2f, 0.26862916f, 1.2f, 0.6f);
        pathInstancePath4.lineTo(1.2f, 8.066667f);
        pathInstancePath4.cubicTo(1.2f, 8.398038f, 0.93137085f, 8.666667f, 0.6f, 8.666667f);
        pathInstancePath4.cubicTo(0.26862916f, 8.666667f, 0.0f, 8.398038f, 0.0f, 8.066667f);
        pathInstancePath4.lineTo(0.0f, 0.6f);
        pathInstancePath4.cubicTo(0.0f, 0.26862916f, 0.26862916f, 0.0f, 0.6f, 0.0f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
