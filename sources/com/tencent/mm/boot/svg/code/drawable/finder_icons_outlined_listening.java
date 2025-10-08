package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_outlined_listening extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.999772f, 0.0f, 1.0f, 0.9997f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 6.504309f, 0.0f, 1.0f, 2.531457f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.2766f, 6.411f);
        pathInstancePath.cubicTo(11.5206f, 4.256f, 13.9476f, 3.21f, 16.2636f, 3.618f);
        pathInstancePath.cubicTo(16.9076f, 3.732f, 17.5426f, 3.958f, 18.1416f, 4.303f);
        pathInstancePath.cubicTo(20.8966f, 5.894f, 21.8396f, 9.415f, 20.2496f, 12.169f);
        pathInstancePath.lineTo(20.2496f, 12.169f);
        pathInstancePath.lineTo(15.0616f, 21.155f);
        pathInstancePath.cubicTo(14.5636f, 22.018f, 13.5916f, 22.437f, 12.6646f, 22.273f);
        pathInstancePath.cubicTo(12.4066f, 22.228f, 12.1516f, 22.137f, 11.9116f, 21.999f);
        pathInstancePath.cubicTo(10.8086f, 21.362f, 10.4306f, 19.952f, 11.0676f, 18.849f);
        pathInstancePath.lineTo(11.0676f, 18.849f);
        pathInstancePath.lineTo(13.4336f, 14.75f);
        pathInstancePath.cubicTo(13.0756f, 14.63f, 12.7236f, 14.473f, 12.3836f, 14.277f);
        pathInstancePath.cubicTo(9.6296f, 12.687f, 8.6866f, 9.165f, 10.2766f, 6.411f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.0556f, 4.8f);
        pathInstancePath.cubicTo(14.1756f, 4.468f, 12.2706f, 5.357f, 11.3156f, 7.011f);
        pathInstancePath.cubicTo(10.7066f, 8.065f, 10.5446f, 9.294f, 10.8606f, 10.47f);
        pathInstancePath.cubicTo(11.1756f, 11.646f, 11.9296f, 12.629f, 12.9836f, 13.238f);
        pathInstancePath.cubicTo(13.2466f, 13.389f, 13.5266f, 13.516f, 13.8166f, 13.613f);
        pathInstancePath.lineTo(13.8166f, 13.613f);
        pathInstancePath.lineTo(15.2066f, 14.08f);
        pathInstancePath.lineTo(14.4726f, 15.35f);
        pathInstancePath.lineTo(12.1066f, 19.449f);
        pathInstancePath.cubicTo(11.9596f, 19.704f, 11.9196f, 20.003f, 11.9966f, 20.288f);
        pathInstancePath.cubicTo(12.0726f, 20.573f, 12.2556f, 20.812f, 12.5116f, 20.959f);
        pathInstancePath.cubicTo(12.6246f, 21.025f, 12.7466f, 21.069f, 12.8726f, 21.091f);
        pathInstancePath.cubicTo(13.3286f, 21.172f, 13.7906f, 20.956f, 14.0226f, 20.555f);
        pathInstancePath.lineTo(14.0226f, 20.555f);
        pathInstancePath.lineTo(19.2106f, 11.569f);
        pathInstancePath.cubicTo(20.4676f, 9.393f, 19.7186f, 6.599f, 17.5416f, 5.343f);
        pathInstancePath.cubicTo(17.0776f, 5.075f, 16.5776f, 4.892f, 16.0556f, 4.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.9441f, 7.0871f);
        pathInstancePath.cubicTo(14.2371f, 7.2551f, 14.3371f, 7.6301f, 14.1681f, 7.9231f);
        pathInstancePath.lineTo(13.2821f, 9.4581f);
        pathInstancePath.cubicTo(13.1491f, 9.6871f, 12.8911f, 9.7981f, 12.6451f, 9.7551f);
        pathInstancePath.cubicTo(12.5761f, 9.7431f, 12.5091f, 9.7191f, 12.4451f, 9.6821f);
        pathInstancePath.cubicTo(12.1521f, 9.5131f, 12.0521f, 9.1391f, 12.2211f, 8.8451f);
        pathInstancePath.lineTo(13.1071f, 7.3111f);
        pathInstancePath.cubicTo(13.2761f, 7.0171f, 13.6501f, 6.9161f, 13.9441f, 7.0871f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.221f, 0.9997f);
        pathInstancePath.lineTo(7.109f, 1.8127f);
        pathInstancePath.cubicTo(5.73f, 3.3127f, 4.742f, 5.2017f, 4.363f, 7.3527f);
        pathInstancePath.cubicTo(4.22f, 8.1627f, 4.177f, 8.9657f, 4.212f, 9.7557f);
        pathInstancePath.lineTo(4.212f, 9.7557f);
        pathInstancePath.lineTo(3.012f, 9.8077f);
        pathInstancePath.cubicTo(2.974f, 8.9327f, 3.023f, 8.0427f, 3.181f, 7.1447f);
        pathInstancePath.cubicTo(3.602f, 4.7577f, 4.695f, 2.6627f, 6.221f, 0.9997f);
        pathInstancePath.lineTo(6.221f, 0.9997f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.4396f, 3.0326f);
        pathInstancePath.lineTo(9.3266f, 3.8446f);
        pathInstancePath.cubicTo(8.3236f, 4.9366f, 7.6046f, 6.3106f, 7.3286f, 7.8756f);
        pathInstancePath.cubicTo(7.2246f, 8.4646f, 7.1936f, 9.0496f, 7.2186f, 9.6246f);
        pathInstancePath.lineTo(7.2186f, 9.6246f);
        pathInstancePath.lineTo(6.0196f, 9.6766f);
        pathInstancePath.cubicTo(5.9906f, 9.0166f, 6.0276f, 8.3446f, 6.1466f, 7.6676f);
        pathInstancePath.cubicTo(6.4646f, 5.8666f, 7.2886f, 4.2866f, 8.4396f, 3.0326f);
        pathInstancePath.lineTo(8.4396f, 3.0326f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
