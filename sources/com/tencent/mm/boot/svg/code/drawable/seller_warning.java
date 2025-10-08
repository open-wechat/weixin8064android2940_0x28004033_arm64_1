package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class seller_warning extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        paintInstancePaint3.setColor(-16896);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(22.7f, 0.0f);
        pathInstancePath.lineTo(25.07f, 0.0f);
        pathInstancePath.cubicTo(36.94f, 0.34f, 47.3f, 10.5f, 48.0f, 22.33f);
        pathInstancePath.lineTo(48.0f, 25.39f);
        pathInstancePath.cubicTo(47.47f, 37.15f, 37.36f, 47.34f, 25.6f, 48.0f);
        pathInstancePath.lineTo(22.61f, 48.0f);
        pathInstancePath.cubicTo(10.79f, 47.47f, 0.57f, 37.25f, 0.0f, 25.44f);
        pathInstancePath.lineTo(0.0f, 22.47f);
        pathInstancePath.cubicTo(0.61f, 10.66f, 10.88f, 0.5f, 22.7f, 0.0f);
        pathInstancePath.lineTo(22.7f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(23.290903f, 13.335449f);
        pathInstancePath.cubicTo(20.390598f, 14.737528f, 22.898153f, 19.267319f, 25.697754f, 17.65934f);
        pathInstancePath.cubicTo(28.628271f, 16.237654f, 26.080433f, 11.747081f, 23.290903f, 13.335449f);
        pathInstancePath.lineTo(23.290903f, 13.335449f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.0f, 20.0f);
        pathInstancePath.lineTo(20.00998f, 20.98f);
        pathInstancePath.cubicTo(20.758484f, 20.99f, 22.25549f, 21.01f, 23.003992f, 21.02f);
        pathInstancePath.lineTo(23.003992f, 34.98f);
        pathInstancePath.cubicTo(22.25549f, 34.99f, 20.758484f, 35.01f, 20.00998f, 35.02f);
        pathInstancePath.lineTo(20.00998f, 36.0f);
        pathInstancePath.lineTo(30.0f, 36.0f);
        pathInstancePath.lineTo(29.99002f, 35.02f);
        pathInstancePath.cubicTo(29.241516f, 35.01f, 27.74451f, 34.99f, 26.996008f, 34.98f);
        pathInstancePath.cubicTo(26.996008f, 29.99f, 27.005987f, 24.99f, 26.996008f, 20.0f);
        pathInstancePath.lineTo(20.0f, 20.0f);
        pathInstancePath.lineTo(20.0f, 20.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 20.0f, 0.0f, 1.0f, 13.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(3.290903f, 0.33544943f);
        pathInstancePath2.cubicTo(6.080433f, -1.2529188f, 8.628271f, 3.2376533f, 5.697754f, 4.659341f);
        pathInstancePath2.cubicTo(2.8981533f, 6.2673187f, 0.39059758f, 1.7375276f, 3.290903f, 0.33544943f);
        pathInstancePath2.lineTo(3.290903f, 0.33544943f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(0.0f, 7.0f);
        pathInstancePath3.lineTo(6.996008f, 7.0f);
        pathInstancePath3.cubicTo(7.005988f, 11.99f, 6.996008f, 16.99f, 6.996008f, 21.98f);
        pathInstancePath3.cubicTo(7.744511f, 21.99f, 9.241517f, 22.01f, 9.99002f, 22.02f);
        pathInstancePath3.lineTo(10.0f, 23.0f);
        pathInstancePath3.lineTo(0.00998004f, 23.0f);
        pathInstancePath3.lineTo(0.00998004f, 22.02f);
        pathInstancePath3.cubicTo(0.75848305f, 22.01f, 2.255489f, 21.99f, 3.003992f, 21.98f);
        pathInstancePath3.lineTo(3.003992f, 8.02f);
        pathInstancePath3.cubicTo(2.255489f, 8.01f, 0.75848305f, 7.99f, 0.00998004f, 7.98f);
        pathInstancePath3.lineTo(0.0f, 7.0f);
        pathInstancePath3.lineTo(0.0f, 7.0f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
