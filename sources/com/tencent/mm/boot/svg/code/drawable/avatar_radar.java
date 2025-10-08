package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class avatar_radar extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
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
        paintInstancePaint3.setColor(-10197008);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 12.0f);
        pathInstancePath.cubicTo(0.0f, 5.3725824f, 5.3725824f, 0.0f, 12.0f, 0.0f);
        pathInstancePath.lineTo(108.0f, 0.0f);
        pathInstancePath.cubicTo(114.62742f, 0.0f, 120.0f, 5.3725824f, 120.0f, 12.0f);
        pathInstancePath.lineTo(120.0f, 108.0f);
        pathInstancePath.cubicTo(120.0f, 114.62742f, 114.62742f, 120.0f, 108.0f, 120.0f);
        pathInstancePath.lineTo(12.0f, 120.0f);
        pathInstancePath.cubicTo(5.3725824f, 120.0f, 0.0f, 114.62742f, 0.0f, 108.0f);
        pathInstancePath.lineTo(0.0f, 12.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 24.0f, 0.0f, 1.0f, 24.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(50.71693f, 17.040428f);
        pathInstancePath2.cubicTo(46.65288f, 13.881245f, 41.546135f, 12.0f, 36.0f, 12.0f);
        pathInstancePath2.cubicTo(22.745167f, 12.0f, 12.0f, 22.745167f, 12.0f, 36.0f);
        pathInstancePath2.cubicTo(12.0f, 49.254833f, 22.745167f, 60.0f, 36.0f, 60.0f);
        pathInstancePath2.cubicTo(49.254833f, 60.0f, 60.0f, 49.254833f, 60.0f, 36.0f);
        pathInstancePath2.cubicTo(60.0f, 30.453865f, 58.118755f, 25.34712f, 54.95957f, 21.283068f);
        pathInstancePath2.lineTo(50.672245f, 25.570396f);
        pathInstancePath2.cubicTo(52.767628f, 28.512854f, 54.0f, 32.112507f, 54.0f, 36.0f);
        pathInstancePath2.cubicTo(54.0f, 45.941124f, 45.941124f, 54.0f, 36.0f, 54.0f);
        pathInstancePath2.cubicTo(26.058874f, 54.0f, 18.0f, 45.941124f, 18.0f, 36.0f);
        pathInstancePath2.cubicTo(18.0f, 26.058874f, 26.058874f, 18.0f, 36.0f, 18.0f);
        pathInstancePath2.cubicTo(39.887493f, 18.0f, 43.48715f, 19.232372f, 46.429604f, 21.327757f);
        pathInstancePath2.lineTo(50.71693f, 17.040428f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(42.0959f, 25.661457f);
        pathInstancePath2.cubicTo(40.30936f, 24.605787f, 38.225426f, 24.0f, 36.0f, 24.0f);
        pathInstancePath2.cubicTo(29.372583f, 24.0f, 24.0f, 29.372583f, 24.0f, 36.0f);
        pathInstancePath2.cubicTo(24.0f, 42.62742f, 29.372583f, 48.0f, 36.0f, 48.0f);
        pathInstancePath2.cubicTo(42.62742f, 48.0f, 48.0f, 42.62742f, 48.0f, 36.0f);
        pathInstancePath2.cubicTo(48.0f, 33.774574f, 47.39421f, 31.690638f, 46.338543f, 29.904099f);
        pathInstancePath2.lineTo(41.796772f, 34.44587f);
        pathInstancePath2.cubicTo(41.92933f, 34.94155f, 42.0f, 35.46252f, 42.0f, 36.0f);
        pathInstancePath2.cubicTo(42.0f, 39.31371f, 39.31371f, 42.0f, 36.0f, 42.0f);
        pathInstancePath2.cubicTo(32.68629f, 42.0f, 30.0f, 39.31371f, 30.0f, 36.0f);
        pathInstancePath2.cubicTo(30.0f, 32.68629f, 32.68629f, 30.0f, 36.0f, 30.0f);
        pathInstancePath2.cubicTo(36.53748f, 30.0f, 37.05845f, 30.070671f, 37.55413f, 30.20323f);
        pathInstancePath2.lineTo(42.0959f, 25.661457f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(36.0f, 66.0f);
        pathInstancePath2.cubicTo(19.431458f, 66.0f, 6.0f, 52.568542f, 6.0f, 36.0f);
        pathInstancePath2.cubicTo(6.0f, 19.431458f, 19.431458f, 6.0f, 36.0f, 6.0f);
        pathInstancePath2.cubicTo(52.568542f, 6.0f, 66.0f, 19.431458f, 66.0f, 36.0f);
        pathInstancePath2.cubicTo(66.0f, 52.568542f, 52.568542f, 66.0f, 36.0f, 66.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
