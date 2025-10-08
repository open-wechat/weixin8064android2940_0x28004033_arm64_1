package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_outlined_search extends c {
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.6f, 0.0f, 1.0f, 3.6f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(7.245378f, 0.0f);
        pathInstancePath2.cubicTo(11.246897f, 0.0f, 14.490756f, 3.2438593f, 14.490756f, 7.245378f);
        pathInstancePath2.cubicTo(14.490756f, 9.048666f, 13.831973f, 10.698084f, 12.741946f, 11.966092f);
        pathInstancePath2.lineTo(17.0f, 16.225233f);
        pathInstancePath2.lineTo(16.121727f, 17.103506f);
        pathInstancePath2.lineTo(11.853742f, 12.836574f);
        pathInstancePath2.cubicTo(10.601368f, 13.869984f, 8.995869f, 14.490756f, 7.245378f, 14.490756f);
        pathInstancePath2.cubicTo(3.2438593f, 14.490756f, 0.0f, 11.246897f, 0.0f, 7.245378f);
        pathInstancePath2.cubicTo(0.0f, 3.2438593f, 3.2438593f, 0.0f, 7.245378f, 0.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(7.245375f, 1.2420775f);
        pathInstancePath2.cubicTo(3.9298308f, 1.2420775f, 1.2420616f, 3.9298465f, 1.2420616f, 7.245391f);
        pathInstancePath2.cubicTo(1.2420616f, 10.560935f, 3.9298308f, 13.248704f, 7.245375f, 13.248704f);
        pathInstancePath2.cubicTo(10.560919f, 13.248704f, 13.248688f, 10.560935f, 13.248688f, 7.245391f);
        pathInstancePath2.cubicTo(13.248688f, 3.9298465f, 10.560919f, 1.2420775f, 7.245375f, 1.2420775f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
