package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class appbrand_icon_star_off extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 32;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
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
                paintInstancePaint3.setColor(-1);
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.733333f, 0.0f, 1.0f, 3.733333f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(5.6f, 13.6f);
                pathInstancePath.cubicTo(8.545519f, 13.6f, 10.933333f, 15.987815f, 10.933333f, 18.933332f);
                pathInstancePath.cubicTo(10.933333f, 21.878853f, 8.545519f, 24.266666f, 5.6f, 24.266666f);
                pathInstancePath.cubicTo(2.6544814f, 24.266666f, 0.26666668f, 21.878853f, 0.26666668f, 18.933332f);
                pathInstancePath.cubicTo(0.26666668f, 15.987815f, 2.6544814f, 13.6f, 5.6f, 13.6f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.133333f, 14.666667f);
                pathInstancePath.lineTo(22.133333f, 16.8f);
                pathInstancePath.lineTo(18.307667f, 16.799667f);
                pathInstancePath.lineTo(24.08758f, 22.579086f);
                pathInstancePath.lineTo(22.579086f, 24.08758f);
                pathInstancePath.lineTo(16.799667f, 18.307667f);
                pathInstancePath.lineTo(16.8f, 22.133333f);
                pathInstancePath.lineTo(14.666667f, 22.133333f);
                pathInstancePath.lineTo(14.666667f, 14.666667f);
                pathInstancePath.lineTo(22.133333f, 14.666667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(5.6f, 0.26666668f);
                pathInstancePath.cubicTo(8.545519f, 0.26666668f, 10.933333f, 2.6544814f, 10.933333f, 5.6f);
                pathInstancePath.cubicTo(10.933333f, 8.545519f, 8.545519f, 10.933333f, 5.6f, 10.933333f);
                pathInstancePath.cubicTo(2.6544814f, 10.933333f, 0.26666668f, 8.545519f, 0.26666668f, 5.6f);
                pathInstancePath.cubicTo(0.26666668f, 2.6544814f, 2.6544814f, 0.26666668f, 5.6f, 0.26666668f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.933332f, 0.26666668f);
                pathInstancePath.cubicTo(21.878853f, 0.26666668f, 24.266666f, 2.6544814f, 24.266666f, 5.6f);
                pathInstancePath.cubicTo(24.266666f, 8.545519f, 21.878853f, 10.933333f, 18.933332f, 10.933333f);
                pathInstancePath.cubicTo(15.987815f, 10.933333f, 13.6f, 8.545519f, 13.6f, 5.6f);
                pathInstancePath.cubicTo(13.6f, 2.6544814f, 15.987815f, 0.26666668f, 18.933332f, 0.26666668f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
