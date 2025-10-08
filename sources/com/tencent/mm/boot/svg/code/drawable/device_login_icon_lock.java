package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class device_login_icon_lock extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.0f, 21.0f);
        pathInstancePath.lineTo(12.0f, 12.0f);
        pathInstancePath.cubicTo(12.0f, 5.372583f, 17.372583f, 0.0f, 24.0f, 0.0f);
        pathInstancePath.cubicTo(30.627417f, 0.0f, 36.0f, 5.372583f, 36.0f, 12.0f);
        pathInstancePath.lineTo(36.0f, 21.0f);
        pathInstancePath.lineTo(44.997383f, 21.0f);
        pathInstancePath.cubicTo(46.65568f, 21.0f, 48.0f, 22.342468f, 48.0f, 23.995506f);
        pathInstancePath.lineTo(48.0f, 57.004494f);
        pathInstancePath.cubicTo(48.0f, 58.658867f, 46.666107f, 60.0f, 44.997383f, 60.0f);
        pathInstancePath.lineTo(3.002615f, 60.0f);
        pathInstancePath.cubicTo(1.3443165f, 60.0f, 0.0f, 58.65753f, 0.0f, 57.004494f);
        pathInstancePath.lineTo(0.0f, 23.995506f);
        pathInstancePath.cubicTo(0.0f, 22.341135f, 1.3338926f, 21.0f, 3.002615f, 21.0f);
        pathInstancePath.lineTo(12.0f, 21.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.6f, 21.0f);
        pathInstancePath.lineTo(32.399998f, 21.0f);
        pathInstancePath.lineTo(32.399998f, 12.0f);
        pathInstancePath.cubicTo(32.39999f, 7.360799f, 28.639183f, 3.5999908f, 23.99999f, 3.5999908f);
        pathInstancePath.cubicTo(19.3608f, 3.5999908f, 15.599991f, 7.360799f, 15.599991f, 11.99999f);
        pathInstancePath.lineTo(15.6f, 21.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.6f, 24.6f);
        pathInstancePath.lineTo(3.6f, 56.4f);
        pathInstancePath.lineTo(44.4f, 56.4f);
        pathInstancePath.lineTo(44.4f, 24.6f);
        pathInstancePath.lineTo(3.6f, 24.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(22.199999f, 41.62556f);
        pathInstancePath.cubicTo(20.610685f, 40.93116f, 19.5f, 39.345287f, 19.5f, 37.5f);
        pathInstancePath.cubicTo(19.5f, 35.014717f, 21.514719f, 33.0f, 24.0f, 33.0f);
        pathInstancePath.cubicTo(26.485281f, 33.0f, 28.5f, 35.014717f, 28.5f, 37.5f);
        pathInstancePath.cubicTo(28.5f, 39.345287f, 27.389315f, 40.93116f, 25.8f, 41.62556f);
        pathInstancePath.lineTo(25.8f, 48.0f);
        pathInstancePath.lineTo(22.199999f, 48.0f);
        pathInstancePath.lineTo(22.199999f, 41.62556f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
