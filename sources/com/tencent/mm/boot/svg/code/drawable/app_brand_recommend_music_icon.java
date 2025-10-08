package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_recommend_music_icon extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -307.0f, 0.0f, 1.0f, -749.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 307.0f, 0.0f, 1.0f, 749.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(855638016);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(16.0f, 31.5f);
        pathInstancePath.cubicTo(24.560413f, 31.5f, 31.5f, 24.560413f, 31.5f, 16.0f);
        pathInstancePath.cubicTo(31.5f, 7.439586f, 24.560413f, 0.5f, 16.0f, 0.5f);
        pathInstancePath.cubicTo(7.439586f, 0.5f, 0.5f, 7.439586f, 0.5f, 16.0f);
        pathInstancePath.cubicTo(0.5f, 24.560413f, 7.439586f, 31.5f, 16.0f, 31.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-1);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 5.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint6, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(15.0f, 3.5907052f);
        pathInstancePath2.lineTo(6.6666665f, 5.4176283f);
        pathInstancePath2.lineTo(6.6666665f, 15.163136f);
        pathInstancePath2.lineTo(6.6666665f, 16.001057f);
        pathInstancePath2.cubicTo(6.6666665f, 16.78138f, 6.1440945f, 17.542246f, 5.441226f, 17.870054f);
        pathInstancePath2.cubicTo(5.3105655f, 17.930992f, 4.485161f, 18.115479f, 4.377384f, 18.137161f);
        pathInstancePath2.cubicTo(3.3418045f, 18.345497f, 2.5461206f, 17.458466f, 2.5023015f, 16.561483f);
        pathInstancePath2.cubicTo(2.458482f, 15.664502f, 3.0467193f, 14.916552f, 3.7292247f, 14.779246f);
        pathInstancePath2.lineTo(4.656247f, 14.54665f);
        pathInstancePath2.cubicTo(5.1032343f, 14.434498f, 5.4166665f, 14.032707f, 5.4166665f, 13.571865f);
        pathInstancePath2.lineTo(5.4166665f, 5.2597876f);
        pathInstancePath2.lineTo(5.4166665f, 5.1011295f);
        pathInstancePath2.cubicTo(5.4166665f, 4.6312795f, 5.743765f, 4.224795f, 6.202738f, 4.12428f);
        pathInstancePath2.lineTo(15.643036f, 2.0568664f);
        pathInstancePath2.cubicTo(15.912786f, 1.9977916f, 16.17935f, 2.1685772f, 16.238424f, 2.4383266f);
        pathInstancePath2.cubicTo(16.246119f, 2.4734614f, 16.25f, 2.5093238f, 16.25f, 2.5452912f);
        pathInstancePath2.lineTo(16.25f, 2.9061635f);
        pathInstancePath2.lineTo(16.25f, 12.9448185f);
        pathInstancePath2.lineTo(16.25f, 13.78274f);
        pathInstancePath2.cubicTo(16.25f, 14.563063f, 15.722891f, 15.323929f, 15.013919f, 15.651737f);
        pathInstancePath2.cubicTo(14.882124f, 15.712675f, 14.049552f, 15.8971615f, 13.94084f, 15.918844f);
        pathInstancePath2.cubicTo(12.896268f, 16.12718f, 12.093675f, 15.240149f, 12.049476f, 14.343167f);
        pathInstancePath2.cubicTo(12.005276f, 13.446185f, 12.59862f, 12.698235f, 13.287052f, 12.560929f);
        pathInstancePath2.lineTo(14.23615f, 12.32634f);
        pathInstancePath2.cubicTo(14.684809f, 12.215445f, 15.0f, 11.8128605f, 15.0f, 11.3507f);
        pathInstancePath2.lineTo(15.0f, 3.5907052f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
