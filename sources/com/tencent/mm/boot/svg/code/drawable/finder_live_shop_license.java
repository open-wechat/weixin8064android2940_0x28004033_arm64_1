package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_shop_license extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint3.setStrokeWidth(1.2f);
        paintInstancePaint3.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint3.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint3.setStrokeMiter(4.0f);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 3.0f, 0.0f, 0.0f, 0.0f, 3.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(3.60026f, 2.60026f);
        pathInstancePath.lineTo(20.39974f, 2.60026f);
        pathInstancePath.cubicTo(20.951822f, 2.60026f, 21.39974f, 3.048177f, 21.39974f, 3.60026f);
        pathInstancePath.lineTo(21.39974f, 20.39974f);
        pathInstancePath.cubicTo(21.39974f, 20.951822f, 20.951822f, 21.39974f, 20.39974f, 21.39974f);
        pathInstancePath.lineTo(3.60026f, 21.39974f);
        pathInstancePath.cubicTo(3.048177f, 21.39974f, 2.60026f, 20.951822f, 2.60026f, 20.39974f);
        pathInstancePath.lineTo(2.60026f, 3.60026f);
        pathInstancePath.cubicTo(2.60026f, 3.048177f, 3.048177f, 2.60026f, 3.60026f, 2.60026f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.60026f, 2.60026f);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(16.5f, 36.0f);
        pathInstancePath2.lineTo(55.5f, 36.0f);
        pathInstancePath2.lineTo(55.5f, 39.601562f);
        pathInstancePath2.lineTo(16.5f, 39.601562f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(16.5f, 36.0f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(16.5f, 45.601562f);
        pathInstancePath3.lineTo(55.5f, 45.601562f);
        pathInstancePath3.lineTo(55.5f, 49.19922f);
        pathInstancePath3.lineTo(16.5f, 49.19922f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(16.5f, 45.601562f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(36.0f, 20.398438f);
        pathInstancePath4.cubicTo(38.484375f, 20.398438f, 40.5f, 22.414062f, 40.5f, 24.898438f);
        pathInstancePath4.cubicTo(40.5f, 27.386719f, 38.484375f, 29.398438f, 36.0f, 29.398438f);
        pathInstancePath4.cubicTo(33.515625f, 29.398438f, 31.5f, 27.386719f, 31.5f, 24.898438f);
        pathInstancePath4.cubicTo(31.5f, 22.414062f, 33.515625f, 20.398438f, 36.0f, 20.398438f);
        pathInstancePath4.close();
        pathInstancePath4.moveTo(36.0f, 20.398438f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
