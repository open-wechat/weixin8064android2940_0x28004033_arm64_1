package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_lottery_gift_background extends c {
    private final int width = 157;
    private final int height = 160;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 157;
        }
        if (i16 == 1) {
            return 160;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(48.216f, 0.0f);
        pathInstancePath.cubicTo(62.4543f, 0.0f, 74.6782f, 9.73722f, 78.0203f, 23.2865f);
        pathInstancePath.cubicTo(81.2186f, 10.2556f, 92.6486f, 0.75017f, 106.185f, 0.042372f);
        pathInstancePath.lineTo(108.351f, 0.0f);
        pathInstancePath.cubicTo(122.712f, 0.0f, 134.355f, 11.6164f, 134.355f, 25.9459f);
        pathInstancePath.cubicTo(134.355f, 30.6744f, 133.087f, 35.1074f, 130.872f, 38.9252f);
        pathInstancePath.lineTo(147.357f, 38.9189f);
        pathInstancePath.cubicTo(152.144f, 38.9189f, 156.025f, 42.791f, 156.025f, 47.5676f);
        pathInstancePath.lineTo(156.025f, 90.8108f);
        pathInstancePath.lineTo(147.357f, 90.8108f);
        pathInstancePath.lineTo(147.357f, 151.351f);
        pathInstancePath.cubicTo(147.357f, 156.128f, 143.476f, 160.0f, 138.689f, 160.0f);
        pathInstancePath.lineTo(17.3361f, 160.0f);
        pathInstancePath.cubicTo(12.5489f, 160.0f, 8.66805f, 156.128f, 8.66805f, 151.351f);
        pathInstancePath.lineTo(8.66805f, 90.8108f);
        pathInstancePath.lineTo(0.0f, 90.8108f);
        pathInstancePath.lineTo(0.0f, 47.5676f);
        pathInstancePath.cubicTo(0.0f, 42.791f, 3.88082f, 38.9189f, 8.66805f, 38.9189f);
        pathInstancePath.lineTo(25.1526f, 38.9252f);
        pathInstancePath.cubicTo(22.9378f, 35.1074f, 21.6701f, 30.6744f, 21.6701f, 25.9459f);
        pathInstancePath.cubicTo(21.6701f, 11.6164f, 33.3126f, 0.0f, 47.6743f, 0.0f);
        pathInstancePath.lineTo(48.216f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(48.216f, 10.3784f);
        pathInstancePath.lineTo(47.6743f, 10.3784f);
        pathInstancePath.cubicTo(39.0572f, 10.3784f, 32.0718f, 17.3482f, 32.0718f, 25.9459f);
        pathInstancePath.cubicTo(32.0718f, 31.3643f, 34.8461f, 36.136f, 39.0547f, 38.9243f);
        pathInstancePath.lineTo(69.9338f, 38.9189f);
        pathInstancePath.lineTo(68.2999f, 27.7069f);
        pathInstancePath.cubicTo(66.9877f, 18.7293f, 59.8979f, 11.8453f, 51.1223f, 10.5854f);
        pathInstancePath.lineTo(49.6447f, 10.4281f);
        pathInstancePath.lineTo(48.216f, 10.3784f);
        pathInstancePath.close();
        pathInstancePath.moveTo(108.351f, 10.3784f);
        pathInstancePath.lineTo(107.809f, 10.3784f);
        pathInstancePath.cubicTo(98.2107f, 10.3784f, 89.9972f, 17.0708f, 87.9804f, 26.3035f);
        pathInstancePath.lineTo(87.725f, 27.7069f);
        pathInstancePath.lineTo(86.0824f, 38.9189f);
        pathInstancePath.lineTo(116.972f, 38.9231f);
        pathInstancePath.cubicTo(120.846f, 36.3559f, 123.504f, 32.1082f, 123.901f, 27.2227f);
        pathInstancePath.lineTo(123.953f, 25.9459f);
        pathInstancePath.cubicTo(123.953f, 17.7781f, 117.649f, 11.0794f, 109.63f, 10.43f);
        pathInstancePath.lineTo(108.351f, 10.3784f);
        pathInstancePath.close();
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint5 = c.instancePaint(looper);
        paintInstancePaint5.setFlags(385);
        paintInstancePaint5.setStyle(Paint.Style.STROKE);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.0f);
        paintInstancePaint5.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint5.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint5.setStrokeMiter(4.0f);
        paintInstancePaint5.setPathEffect(null);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 4.96894f, 157.019f, 136.646f, 8.44721f, new int[]{653898594, 1258280356, 872393290}, new float[]{0.0576392f, 0.554649f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
