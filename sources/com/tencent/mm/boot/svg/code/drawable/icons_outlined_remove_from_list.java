package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_remove_from_list extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 4.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(1.2f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.5f, 1.0f);
        pathInstancePath.lineTo(16.0f, 1.0f);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.2f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.5f, 7.5f);
        pathInstancePath2.lineTo(16.0f, 7.5f);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint6.setStrokeWidth(1.2f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(0.5f, 14.0f);
        pathInstancePath3.lineTo(8.5f, 14.0f);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(14.975205f, 10.5f);
        pathInstancePath4.lineTo(15.823733f, 11.348528f);
        pathInstancePath4.lineTo(10.2485285f, 16.923733f);
        pathInstancePath4.lineTo(9.4f, 16.075205f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint8.setColor(-16777216);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(10.2485285f, 10.5f);
        pathInstancePath5.lineTo(15.823733f, 16.075205f);
        pathInstancePath5.lineTo(14.975205f, 16.923733f);
        pathInstancePath5.lineTo(9.4f, 11.348528f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 1);
        canvas.drawPath(pathInstancePath5, paintInstancePaint8);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
