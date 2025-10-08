package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class backup_delete_icon extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 10.5f, 0.0f, 1.0f, 10.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(13.207434f, 11.899989f);
        pathInstancePath.lineTo(16.05067f, 59.66637f);
        pathInstancePath.cubicTo(16.138716f, 61.145535f, 17.363943f, 62.3f, 18.845724f, 62.3f);
        pathInstancePath.lineTo(44.154278f, 62.3f);
        pathInstancePath.cubicTo(45.636055f, 62.3f, 46.861286f, 61.145535f, 46.94933f, 59.66637f);
        pathInstancePath.lineTo(49.792564f, 11.899989f);
        pathInstancePath.lineTo(13.207434f, 11.899989f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.75f, 7.6999893f);
        pathInstancePath.lineTo(54.25f, 7.6999893f);
        pathInstancePath.lineTo(51.14191f, 59.91593f);
        pathInstancePath.cubicTo(50.921795f, 63.613834f, 47.858727f, 66.5f, 44.154278f, 66.5f);
        pathInstancePath.lineTo(18.845724f, 66.5f);
        pathInstancePath.cubicTo(15.141274f, 66.5f, 12.078204f, 63.613834f, 11.858091f, 59.91593f);
        pathInstancePath.lineTo(8.75f, 7.6999893f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(3.5f, 7.6999893f);
        pathInstancePath2.lineTo(59.5f, 7.6999893f);
        pathInstancePath2.cubicTo(60.4665f, 7.6999893f, 61.25f, 8.483491f, 61.25f, 9.449989f);
        pathInstancePath2.lineTo(61.25f, 11.899989f);
        pathInstancePath2.lineTo(1.75f, 11.899989f);
        pathInstancePath2.lineTo(1.75f, 9.449989f);
        pathInstancePath2.cubicTo(1.75f, 8.483491f, 2.5335016f, 7.6999893f, 3.5f, 7.6999893f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(38.5f, 9.549949E-5f);
        pathInstancePath3.cubicTo(39.4665f, 9.549949E-5f, 40.25f, 0.7835972f, 40.25f, 1.7500955f);
        pathInstancePath3.lineTo(40.25f, 4.2000847f);
        pathInstancePath3.lineTo(22.75f, 4.2000847f);
        pathInstancePath3.lineTo(22.75f, 1.7500955f);
        pathInstancePath3.cubicTo(22.75f, 0.7835972f, 23.533503f, 9.549949E-5f, 24.5f, 9.549949E-5f);
        pathInstancePath3.lineTo(38.5f, 9.549949E-5f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(22.75f, 21.0f);
        pathInstancePath4.lineTo(26.950043f, 21.0f);
        pathInstancePath4.lineTo(28.700043f, 52.5f);
        pathInstancePath4.lineTo(24.5f, 52.5f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(36.049957f, 21.0f);
        pathInstancePath5.lineTo(40.25f, 21.0f);
        pathInstancePath5.lineTo(38.5f, 52.5f);
        pathInstancePath5.lineTo(34.299957f, 52.5f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint8);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
