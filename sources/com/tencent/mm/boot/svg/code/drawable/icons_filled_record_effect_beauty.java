package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class icons_filled_record_effect_beauty extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.666667f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(13.333333f, 0.6666667f);
        pathInstancePath.cubicTo(16.130625f, 0.6666667f, 18.726723f, 1.5280821f, 20.870827f, 3.0001142f);
        pathInstancePath.cubicTo(20.67294f, 3.2583961f, 20.48108f, 3.4801023f, 20.294516f, 3.6666667f);
        pathInstancePath.cubicTo(19.927374f, 4.033808f, 19.424139f, 4.421456f, 18.784813f, 4.82961f);
        pathInstancePath.cubicTo(17.189112f, 3.879174f, 15.324966f, 3.3333333f, 13.333333f, 3.3333333f);
        pathInstancePath.cubicTo(7.442296f, 3.3333333f, 2.6666667f, 8.108963f, 2.6666667f, 14.0f);
        pathInstancePath.cubicTo(2.6666667f, 19.891037f, 7.442296f, 24.666666f, 13.333333f, 24.666666f);
        pathInstancePath.cubicTo(19.224371f, 24.666666f, 24.0f, 19.891037f, 24.0f, 14.0f);
        pathInstancePath.cubicTo(24.0f, 13.76653f, 23.992498f, 13.534813f, 23.977726f, 13.305075f);
        pathInstancePath.cubicTo(24.534388f, 12.008838f, 25.34915f, 11.1179085f, 26.199657f, 10.488136f);
        pathInstancePath.cubicTo(26.504166f, 11.608049f, 26.666666f, 12.785048f, 26.666666f, 14.0f);
        pathInstancePath.cubicTo(26.666666f, 21.363796f, 20.69713f, 27.333334f, 13.333333f, 27.333334f);
        pathInstancePath.cubicTo(5.969537f, 27.333334f, 0.0f, 21.363796f, 0.0f, 14.0f);
        pathInstancePath.cubicTo(0.0f, 6.6362033f, 5.969537f, 0.6666667f, 13.333333f, 0.6666667f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 6.666667f, 0.0f, 1.0f, 9.733333f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(11.333333f, 0.0f);
        pathInstancePath2.cubicTo(12.437902f, 0.0f, 13.333333f, 0.8954305f, 13.333333f, 2.0f);
        pathInstancePath2.cubicTo(13.333333f, 3.1045694f, 12.437902f, 4.0f, 11.333333f, 4.0f);
        pathInstancePath2.cubicTo(10.228764f, 4.0f, 9.333333f, 3.1045694f, 9.333333f, 2.0f);
        pathInstancePath2.cubicTo(9.333333f, 0.8954305f, 10.228764f, 0.0f, 11.333333f, 0.0f);
        pathInstancePath2.lineTo(11.333333f, 0.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(2.0f, 0.0f);
        pathInstancePath3.cubicTo(3.1045694f, 0.0f, 4.0f, 0.8954305f, 4.0f, 2.0f);
        pathInstancePath3.cubicTo(4.0f, 3.1045694f, 3.1045694f, 4.0f, 2.0f, 4.0f);
        pathInstancePath3.cubicTo(0.8954305f, 4.0f, 0.0f, 3.1045694f, 0.0f, 2.0f);
        pathInstancePath3.cubicTo(0.0f, 0.8954305f, 0.8954305f, 0.0f, 2.0f, 0.0f);
        pathInstancePath3.lineTo(2.0f, 0.0f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(6.6666665f, 10.755723f);
        pathInstancePath4.cubicTo(8.665655f, 10.755723f, 10.32216f, 9.249073f, 10.61923f, 7.3333335f);
        pathInstancePath4.cubicTo(10.3932295f, 7.3333335f, 2.9099934f, 7.3333335f, 2.7080638f, 7.3333335f);
        pathInstancePath4.cubicTo(2.9879942f, 9.268772f, 4.653682f, 10.755723f, 6.6666665f, 10.755723f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(23.333334f, 2.0f);
        pathInstancePath5.cubicTo(23.951733f, 3.396177f, 24.535067f, 4.368399f, 25.083334f, 4.9166665f);
        pathInstancePath5.cubicTo(25.631601f, 5.4649343f, 26.603823f, 6.0482674f, 28.0f, 6.6666665f);
        pathInstancePath5.cubicTo(26.569643f, 7.3192453f, 25.597422f, 7.902579f, 25.083334f, 8.416667f);
        pathInstancePath5.cubicTo(24.569246f, 8.930755f, 23.985912f, 9.902977f, 23.333334f, 11.333333f);
        pathInstancePath5.cubicTo(22.672304f, 9.8945265f, 22.088972f, 8.922304f, 21.583334f, 8.416667f);
        pathInstancePath5.cubicTo(21.077696f, 7.911029f, 20.105473f, 7.3276954f, 18.666666f, 6.6666665f);
        pathInstancePath5.cubicTo(20.09677f, 6.014341f, 21.068993f, 5.431008f, 21.583334f, 4.9166665f);
        pathInstancePath5.cubicTo(22.097673f, 4.4023256f, 22.681007f, 3.4301035f, 23.333334f, 2.0f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint8);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
