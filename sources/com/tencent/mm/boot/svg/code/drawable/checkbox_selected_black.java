package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class checkbox_selected_black extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-13421773);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(35.0f, 0.0f);
                pathInstancePath.cubicTo(54.329967f, 0.0f, 70.0f, 15.670033f, 70.0f, 35.0f);
                pathInstancePath.cubicTo(70.0f, 54.329967f, 54.329967f, 70.0f, 35.0f, 70.0f);
                pathInstancePath.cubicTo(15.670033f, 70.0f, 0.0f, 54.329967f, 0.0f, 35.0f);
                pathInstancePath.cubicTo(0.0f, 15.670033f, 15.670033f, 0.0f, 35.0f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(50.479637f, 22.89f);
                pathInstancePath.lineTo(30.88203f, 42.48761f);
                pathInstancePath.lineTo(21.201382f, 32.806957f);
                pathInstancePath.lineTo(17.5f, 36.50834f);
                pathInstancePath.lineTo(27.70898f, 46.724705f);
                pathInstancePath.cubicTo(27.708654f, 46.725357f, 27.708818f, 46.72552f, 27.70898f, 46.725685f);
                pathInstancePath.lineTo(27.876831f, 46.885323f);
                pathInstancePath.cubicTo(29.642986f, 48.481728f, 32.37013f, 48.429077f, 34.072453f, 46.726517f);
                pathInstancePath.lineTo(34.072453f, 46.726517f);
                pathInstancePath.lineTo(54.198486f, 26.608847f);
                pathInstancePath.lineTo(50.479637f, 22.89f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(0.0f, 0.0f);
                pathInstancePath2.lineTo(72.0f, 0.0f);
                pathInstancePath2.lineTo(72.0f, 72.0f);
                pathInstancePath2.lineTo(0.0f, 72.0f);
                pathInstancePath2.lineTo(0.0f, 0.0f);
                pathInstancePath2.close();
                c.done(looper);
            }
        }
        return i17;
    }
}
