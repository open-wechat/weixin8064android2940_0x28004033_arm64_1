package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_keyboard extends c {
    private final int width = 28;
    private final int height = 28;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 28;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-983041);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -2.0f, 0.0f, 1.0f, -2.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(16.0f, 2.6666667f);
                pathInstancePath.cubicTo(23.363796f, 2.6666667f, 29.333332f, 8.636204f, 29.333332f, 16.0f);
                pathInstancePath.cubicTo(29.333332f, 23.363796f, 23.363796f, 29.333332f, 15.999999f, 29.333332f);
                pathInstancePath.cubicTo(8.636202f, 29.333332f, 2.666666f, 23.363796f, 2.666666f, 15.999999f);
                pathInstancePath.cubicTo(2.666666f, 8.636202f, 8.636203f, 2.666666f, 15.999999f, 2.666666f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.0f, 20.0f);
                pathInstancePath.lineTo(12.0f, 20.0f);
                pathInstancePath.lineTo(12.0f, 22.666666f);
                pathInstancePath.lineTo(20.0f, 22.666666f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.333333f, 14.666666f);
                pathInstancePath.lineTo(8.666666f, 14.666666f);
                pathInstancePath.lineTo(8.666666f, 17.333332f);
                pathInstancePath.lineTo(11.333333f, 17.333332f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.333333f, 14.666666f);
                pathInstancePath.lineTo(12.666666f, 14.666666f);
                pathInstancePath.lineTo(12.666666f, 17.333332f);
                pathInstancePath.lineTo(15.333332f, 17.333332f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.333332f, 14.666666f);
                pathInstancePath.lineTo(16.666666f, 14.666666f);
                pathInstancePath.lineTo(16.666666f, 17.333332f);
                pathInstancePath.lineTo(19.333332f, 17.333332f);
                pathInstancePath.close();
                pathInstancePath.moveTo(23.333332f, 14.666666f);
                pathInstancePath.lineTo(20.666666f, 14.666666f);
                pathInstancePath.lineTo(20.666666f, 17.333332f);
                pathInstancePath.lineTo(23.333332f, 17.333332f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.333332f, 10.666666f);
                pathInstancePath.lineTo(8.666665f, 10.666666f);
                pathInstancePath.lineTo(8.666665f, 13.333332f);
                pathInstancePath.lineTo(11.333332f, 13.333332f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.333332f, 10.666666f);
                pathInstancePath.lineTo(12.666666f, 10.666666f);
                pathInstancePath.lineTo(12.666666f, 13.333332f);
                pathInstancePath.lineTo(15.333332f, 13.333332f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.333332f, 10.666666f);
                pathInstancePath.lineTo(16.666666f, 10.666666f);
                pathInstancePath.lineTo(16.666666f, 13.333332f);
                pathInstancePath.lineTo(19.333332f, 13.333332f);
                pathInstancePath.close();
                pathInstancePath.moveTo(23.333332f, 10.666666f);
                pathInstancePath.lineTo(20.666666f, 10.666666f);
                pathInstancePath.lineTo(20.666666f, 13.333332f);
                pathInstancePath.lineTo(23.333332f, 13.333332f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
