package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_move_to_cellphone extends c {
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(14.956522f, 0.0f);
        pathInstancePath.cubicTo(15.532819f, 0.0f, 16.0f, 0.46718112f, 16.0f, 1.0434783f);
        pathInstancePath.lineTo(16.0f, 16.1979f);
        pathInstancePath.cubicTo(16.0f, 16.774199f, 15.532819f, 17.241379f, 14.956522f, 17.241379f);
        pathInstancePath.lineTo(11.13f, 17.241f);
        pathInstancePath.lineTo(11.13f, 16.281f);
        pathInstancePath.lineTo(14.956522f, 16.28138f);
        pathInstancePath.cubicTo(14.991099f, 16.28138f, 15.020767f, 16.260357f, 15.03344f, 16.230394f);
        pathInstancePath.lineTo(15.04f, 16.1979f);
        pathInstancePath.lineTo(15.04f, 1.0434783f);
        pathInstancePath.cubicTo(15.04f, 1.0089004f, 15.018977f, 0.97923285f, 14.989016f, 0.9665601f);
        pathInstancePath.lineTo(14.956522f, 0.96f);
        pathInstancePath.lineTo(5.9130435f, 0.96f);
        pathInstancePath.cubicTo(5.8784657f, 0.96f, 5.8487983f, 0.98102313f, 5.8361254f, 1.0109848f);
        pathInstancePath.lineTo(5.829565f, 1.0434783f);
        pathInstancePath.lineTo(5.829f, 2.758f);
        pathInstancePath.lineTo(4.869f, 2.758f);
        pathInstancePath.lineTo(4.869565f, 1.0434783f);
        pathInstancePath.cubicTo(4.869565f, 0.46718112f, 5.336746f, 0.0f, 5.9130435f, 0.0f);
        pathInstancePath.lineTo(14.956522f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(0.96f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.48f, 4.282099f);
        pathInstancePath2.cubicTo(0.48f, 3.7058015f, 0.9471811f, 3.2386208f, 1.5234783f, 3.2386208f);
        pathInstancePath2.lineTo(9.6069565f, 3.2386208f);
        pathInstancePath2.cubicTo(10.183253f, 3.2386208f, 10.6504345f, 3.7058015f, 10.6504345f, 4.282099f);
        pathInstancePath2.lineTo(10.6504345f, 18.476522f);
        pathInstancePath2.cubicTo(10.6504345f, 19.05282f, 10.183253f, 19.52f, 9.6069565f, 19.52f);
        pathInstancePath2.lineTo(1.5234783f, 19.52f);
        pathInstancePath2.cubicTo(0.9471811f, 19.52f, 0.48f, 19.05282f, 0.48f, 18.476522f);
        pathInstancePath2.lineTo(0.48f, 4.282099f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-436207616);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(4.019324f, 17.020592f);
        pathInstancePath3.cubicTo(4.019324f, 16.932226f, 4.090958f, 16.860592f, 4.1793237f, 16.860592f);
        pathInstancePath3.lineTo(6.9511113f, 16.860592f);
        pathInstancePath3.cubicTo(7.039477f, 16.860592f, 7.111111f, 16.932226f, 7.111111f, 17.020592f);
        pathInstancePath3.lineTo(7.111111f, 17.700592f);
        pathInstancePath3.cubicTo(7.111111f, 17.788958f, 7.039477f, 17.860592f, 6.9511113f, 17.860592f);
        pathInstancePath3.lineTo(4.1793237f, 17.860592f);
        pathInstancePath3.cubicTo(4.090958f, 17.860592f, 4.019324f, 17.788958f, 4.019324f, 17.700592f);
        pathInstancePath3.lineTo(4.019324f, 17.020592f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
