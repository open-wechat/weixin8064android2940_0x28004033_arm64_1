package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class kinda_honey_pay_bank_logo extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        paintInstancePaint3.setColor(-15616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(20.0f, 0.0f);
        pathInstancePath.cubicTo(31.045696f, 0.0f, 40.0f, 8.954305f, 40.0f, 20.0f);
        pathInstancePath.cubicTo(40.0f, 31.045696f, 31.045696f, 40.0f, 20.0f, 40.0f);
        pathInstancePath.cubicTo(8.954305f, 40.0f, 0.0f, 31.045696f, 0.0f, 20.0f);
        pathInstancePath.cubicTo(0.0f, 8.954305f, 8.954305f, 0.0f, 20.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 3.2f, 0.0f, 1.0f, 3.466667f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(21.952038f, 12.523949f);
        pathInstancePath2.cubicTo(24.222239f, 8.749648f, 24.676779f, 5.066351f, 22.907307f, 3.2968793f);
        pathInstancePath2.cubicTo(21.453276f, 1.8428482f, 18.613134f, 1.8441888f, 15.334306f, 3.369651f);
        pathInstancePath2.cubicTo(14.933711f, 3.5560262f, 14.457878f, 3.3823671f, 14.271503f, 2.9817724f);
        pathInstancePath2.cubicTo(14.085128f, 2.5811777f, 14.258787f, 2.1053445f, 14.659382f, 1.9189694f);
        pathInstancePath2.cubicTo(18.480469f, 0.141224f, 22.012726f, 0.13955672f, 24.03868f, 2.1655085f);
        pathInstancePath2.cubicTo(26.496927f, 4.6237583f, 25.918806f, 9.221988f, 23.116028f, 13.687938f);
        pathInstancePath2.lineTo(24.75405f, 15.325959f);
        pathInstancePath2.cubicTo(25.326818f, 15.898728f, 25.326818f, 16.82737f, 24.75405f, 17.400139f);
        pathInstancePath2.lineTo(17.400139f, 24.75405f);
        pathInstancePath2.cubicTo(16.82737f, 25.326818f, 15.898728f, 25.326818f, 15.325959f, 24.75405f);
        pathInstancePath2.lineTo(13.115574f, 22.543665f);
        pathInstancePath2.cubicTo(9.492017f, 24.143118f, 6.058259f, 24.160192f, 4.0511265f, 22.15306f);
        pathInstancePath2.cubicTo(2.647475f, 20.749409f, 2.2076728f, 18.60638f, 2.6895852f, 16.114594f);
        pathInstancePath2.cubicTo(2.7734802f, 15.680804f, 3.1931465f, 15.397159f, 3.626936f, 15.481053f);
        pathInstancePath2.cubicTo(4.0607257f, 15.564948f, 4.3443713f, 15.984614f, 4.260476f, 16.418404f);
        pathInstancePath2.cubicTo(3.8710227f, 18.432123f, 4.201048f, 20.04024f, 5.1824975f, 21.021688f);
        pathInstancePath2.cubicTo(6.5531187f, 22.392311f, 9.072025f, 22.428535f, 11.892057f, 21.320147f);
        pathInstancePath2.lineTo(0.42957672f, 9.857667f);
        pathInstancePath2.cubicTo(-0.14319225f, 9.284898f, -0.14319225f, 8.3562565f, 0.42957672f, 7.7834873f);
        pathInstancePath2.lineTo(7.7834873f, 0.42957672f);
        pathInstancePath2.cubicTo(8.3562565f, -0.14319225f, 9.284898f, -0.14319225f, 9.857667f, 0.42957672f);
        pathInstancePath2.lineTo(21.952038f, 12.523949f);
        pathInstancePath2.lineTo(21.952038f, 12.523949f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(21.05361f, 13.888261f);
        pathInstancePath2.lineTo(8.820578f, 1.6552285f);
        pathInstancePath2.lineTo(1.6552285f, 8.820578f);
        pathInstancePath2.lineTo(13.443747f, 20.609095f);
        pathInstancePath2.cubicTo(15.178481f, 19.702929f, 16.966202f, 18.399763f, 18.625792f, 16.740173f);
        pathInstancePath2.cubicTo(19.547262f, 15.818703f, 20.358849f, 14.857731f, 21.05361f, 13.888261f);
        pathInstancePath2.lineTo(21.05361f, 13.888261f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(22.19977f, 15.03442f);
        pathInstancePath2.cubicTo(21.486336f, 16.005684f, 20.669256f, 16.95945f, 19.757162f, 17.871544f);
        pathInstancePath2.cubicTo(18.133266f, 19.49544f, 16.377274f, 20.818161f, 14.625621f, 21.79097f);
        pathInstancePath2.lineTo(16.363049f, 23.528399f);
        pathInstancePath2.lineTo(23.528399f, 16.363049f);
        pathInstancePath2.lineTo(22.19977f, 15.03442f);
        pathInstancePath2.lineTo(22.19977f, 15.03442f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-2565928);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(0.0f, 0.0f);
        pathInstancePath3.lineTo(32.0f, 0.0f);
        pathInstancePath3.lineTo(32.0f, 32.0f);
        pathInstancePath3.lineTo(0.0f, 32.0f);
        pathInstancePath3.lineTo(0.0f, 0.0f);
        pathInstancePath3.close();
        canvas.saveLayerAlpha(null, 0, 31);
        canvas.drawPath(pathInstancePath3, c.instancePaint(paintInstancePaint6, looper));
        canvas.restore();
        canvas.restore();
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(0.0f, 0.0f);
        pathInstancePath4.lineTo(40.0f, 0.0f);
        pathInstancePath4.lineTo(40.0f, 40.0f);
        pathInstancePath4.lineTo(0.0f, 40.0f);
        pathInstancePath4.lineTo(0.0f, 0.0f);
        pathInstancePath4.close();
        c.done(looper);
        return 0;
    }
}
