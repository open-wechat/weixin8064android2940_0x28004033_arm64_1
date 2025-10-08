package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_multi_device extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(19.0f, 0.0f);
        pathInstancePath.cubicTo(19.552284f, 0.0f, 20.0f, 0.44771525f, 20.0f, 1.0f);
        pathInstancePath.lineTo(20.0f, 5.0f);
        pathInstancePath.lineTo(21.0f, 5.0f);
        pathInstancePath.cubicTo(21.552284f, 5.0f, 22.0f, 5.4477153f, 22.0f, 6.0f);
        pathInstancePath.lineTo(22.0f, 17.0f);
        pathInstancePath.cubicTo(22.0f, 17.552284f, 21.552284f, 18.0f, 21.0f, 18.0f);
        pathInstancePath.lineTo(14.0f, 18.0f);
        pathInstancePath.cubicTo(13.630319f, 18.0f, 13.30749f, 17.7994f, 13.134428f, 17.501114f);
        pathInstancePath.lineTo(6.696681f, 17.5f);
        pathInstancePath.cubicTo(6.642261f, 17.5f, 6.588206f, 17.491116f, 6.5366483f, 17.473698f);
        pathInstancePath.cubicTo(6.2750325f, 17.385315f, 6.1345997f, 17.101583f, 6.2229834f, 16.839968f);
        pathInstancePath.lineTo(6.8445916f, 15.0f);
        pathInstancePath.lineTo(1.0f, 15.0f);
        pathInstancePath.cubicTo(0.44771525f, 15.0f, 0.0f, 14.552284f, 0.0f, 14.0f);
        pathInstancePath.lineTo(0.0f, 1.0f);
        pathInstancePath.cubicTo(0.0f, 0.44771525f, 0.44771525f, 0.0f, 1.0f, 0.0f);
        pathInstancePath.lineTo(19.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.8f, 6.2f);
        pathInstancePath.lineTo(14.2f, 6.2f);
        pathInstancePath.lineTo(14.2f, 16.8f);
        pathInstancePath.lineTo(20.8f, 16.8f);
        pathInstancePath.lineTo(20.8f, 6.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.0f, 14.999988f);
        pathInstancePath.lineTo(8.111226f, 14.999988f);
        pathInstancePath.lineTo(7.6720343f, 16.3f);
        pathInstancePath.lineTo(13.0f, 16.299f);
        pathInstancePath.lineTo(13.0f, 14.999988f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.5f, 14.5f);
        pathInstancePath.cubicTo(17.914213f, 14.5f, 18.25f, 14.835787f, 18.25f, 15.25f);
        pathInstancePath.cubicTo(18.25f, 15.664213f, 17.914213f, 16.0f, 17.5f, 16.0f);
        pathInstancePath.cubicTo(17.085787f, 16.0f, 16.75f, 15.664213f, 16.75f, 15.25f);
        pathInstancePath.cubicTo(16.75f, 14.835787f, 17.085787f, 14.5f, 17.5f, 14.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.0f, 13.8f);
        pathInstancePath.lineTo(13.0f, 12.2f);
        pathInstancePath.lineTo(1.199f, 12.2f);
        pathInstancePath.lineTo(1.2f, 13.8f);
        pathInstancePath.lineTo(13.0f, 13.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.799f, 5.0f);
        pathInstancePath.lineTo(18.8f, 1.2f);
        pathInstancePath.lineTo(1.2f, 1.2f);
        pathInstancePath.lineTo(1.199f, 11.0f);
        pathInstancePath.lineTo(13.0f, 11.0f);
        pathInstancePath.lineTo(13.0f, 6.0f);
        pathInstancePath.cubicTo(13.0f, 5.4477153f, 13.447716f, 5.0f, 14.0f, 5.0f);
        pathInstancePath.lineTo(18.799f, 5.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
