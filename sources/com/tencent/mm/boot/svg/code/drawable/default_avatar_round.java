package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class default_avatar_round extends c {
    private final int width = 160;
    private final int height = 160;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-526345);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(80.0f, 0.0f);
        pathInstancePath.cubicTo(124.182785f, 0.0f, 160.0f, 35.81722f, 160.0f, 80.0f);
        pathInstancePath.cubicTo(160.0f, 124.182785f, 124.182785f, 160.0f, 80.0f, 160.0f);
        pathInstancePath.cubicTo(35.81722f, 160.0f, 0.0f, 124.182785f, 0.0f, 80.0f);
        pathInstancePath.cubicTo(0.0f, 35.81722f, 35.81722f, 0.0f, 80.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 40.0f, 0.0f, 1.0f, 40.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.saveLayerAlpha(null, 25, 31);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(8.333333f, 66.666664f);
        pathInstancePath2.lineTo(8.333333f, 64.38488f);
        pathInstancePath2.lineTo(8.333333f, 64.38488f);
        pathInstancePath2.cubicTo(8.333333f, 62.10125f, 9.993836f, 59.439693f, 12.046992f, 58.437775f);
        pathInstancePath2.lineTo(30.914835f, 49.230476f);
        pathInstancePath2.cubicTo(33.651257f, 47.895134f, 34.28753f, 44.937542f, 32.311485f, 42.595463f);
        pathInstancePath2.lineTo(31.106375f, 41.167126f);
        pathInstancePath2.cubicTo(28.654392f, 38.260952f, 26.666666f, 32.831654f, 26.666666f, 29.030968f);
        pathInstancePath2.lineTo(26.666666f, 23.331934f);
        pathInstancePath2.cubicTo(26.666666f, 15.96891f, 32.651188f, 10.0f, 40.0f, 10.0f);
        pathInstancePath2.cubicTo(47.363796f, 10.0f, 53.333332f, 15.976601f, 53.333332f, 23.334024f);
        pathInstancePath2.lineTo(53.333332f, 29.033953f);
        pathInstancePath2.cubicTo(53.333332f, 32.830986f, 51.33644f, 38.2762f, 48.893623f, 41.17191f);
        pathInstancePath2.lineTo(47.688515f, 42.60044f);
        pathInstancePath2.cubicTo(45.723442f, 44.929836f, 46.33729f, 47.894657f, 49.085163f, 49.235035f);
        pathInstancePath2.lineTo(67.95301f, 58.438526f);
        pathInstancePath2.cubicTo(70.004005f, 59.438976f, 71.666664f, 62.0839f, 71.666664f, 64.38488f);
        pathInstancePath2.lineTo(71.666664f, 66.666664f);
        pathInstancePath2.cubicTo(71.666664f, 68.507614f, 70.174286f, 70.0f, 68.333336f, 70.0f);
        pathInstancePath2.lineTo(11.666667f, 70.0f);
        pathInstancePath2.cubicTo(9.825718f, 70.0f, 8.333333f, 68.507614f, 8.333333f, 66.666664f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
