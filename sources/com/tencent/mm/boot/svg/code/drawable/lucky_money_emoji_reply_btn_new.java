package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class lucky_money_emoji_reply_btn_new extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 60;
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
        Paint paintInstancePaint3 = c.instancePaint(looper);
        paintInstancePaint3.setFlags(385);
        paintInstancePaint3.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.STROKE);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(1.0f);
        paintInstancePaint4.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint4.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint4.setStrokeMiter(4.0f);
        paintInstancePaint4.setPathEffect(null);
        Path pathInstancePath = c.instancePath(looper);
        c.instancePaint(paintInstancePaint3, looper).setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(60.0f, 0.0f);
        pathInstancePath2.lineTo(60.0f, 60.0f);
        pathInstancePath2.lineTo(0.0f, 60.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.addPath(pathInstancePath, matrixInstanceMatrix, pathInstancePath2, true);
        canvas.clipPath(pathInstancePath);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-3955858);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(30.0f, 0.0f);
        pathInstancePath3.cubicTo(46.5685f, 0.0f, 60.0f, 13.4315f, 60.0f, 30.0f);
        pathInstancePath3.cubicTo(60.0f, 46.5685f, 46.5685f, 60.0f, 30.0f, 60.0f);
        pathInstancePath3.cubicTo(13.4315f, 60.0f, 0.0f, 46.5685f, 0.0f, 30.0f);
        pathInstancePath3.cubicTo(0.0f, 13.4315f, 13.4315f, 0.0f, 30.0f, 0.0f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(30.0f, 4.5f);
        pathInstancePath3.cubicTo(15.9167f, 4.5f, 4.5f, 15.9167f, 4.5f, 30.0f);
        pathInstancePath3.cubicTo(4.5f, 44.0833f, 15.9167f, 55.5f, 30.0f, 55.5f);
        pathInstancePath3.cubicTo(44.0833f, 55.5f, 55.5f, 44.0833f, 55.5f, 30.0f);
        pathInstancePath3.cubicTo(55.5f, 15.9167f, 44.0833f, 4.5f, 30.0f, 4.5f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(48.0f, 31.5f);
        pathInstancePath3.cubicTo(48.0f, 41.4411f, 39.9411f, 49.5f, 30.0f, 49.5f);
        pathInstancePath3.cubicTo(20.2848f, 49.5f, 12.3673f, 41.8033f, 12.0124f, 32.1748f);
        pathInstancePath3.lineTo(12.0f, 31.5f);
        pathInstancePath3.lineTo(48.0f, 31.5f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(42.7262f, 36.0f);
        pathInstancePath3.lineTo(17.2712f, 36.0f);
        pathInstancePath3.lineTo(17.3597f, 36.2531f);
        pathInstancePath3.cubicTo(19.2135f, 41.1818f, 23.8674f, 44.7292f, 29.3626f, 44.9852f);
        pathInstancePath3.lineTo(30.0002f, 45.0f);
        pathInstancePath3.cubicTo(35.7519f, 45.0f, 40.6634f, 41.4031f, 42.6082f, 36.336f);
        pathInstancePath3.lineTo(42.7262f, 36.0f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(24.558f, 20.5477f);
        pathInstancePath3.cubicTo(24.558f, 23.2815f, 22.3418f, 25.4977f, 19.608f, 25.4977f);
        pathInstancePath3.cubicTo(16.8741f, 25.4977f, 14.658f, 23.2815f, 14.658f, 20.5477f);
        pathInstancePath3.cubicTo(14.658f, 17.8138f, 16.8741f, 15.5977f, 19.608f, 15.5977f);
        pathInstancePath3.cubicTo(22.3418f, 15.5977f, 24.558f, 17.8138f, 24.558f, 20.5477f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(40.5728f, 25.4977f);
        pathInstancePath3.cubicTo(43.3066f, 25.4977f, 45.5228f, 23.2815f, 45.5228f, 20.5477f);
        pathInstancePath3.cubicTo(45.5228f, 17.8138f, 43.3066f, 15.5977f, 40.5728f, 15.5977f);
        pathInstancePath3.cubicTo(37.839f, 15.5977f, 35.6228f, 17.8138f, 35.6228f, 20.5477f);
        pathInstancePath3.cubicTo(35.6228f, 23.2815f, 37.839f, 25.4977f, 40.5728f, 25.4977f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
