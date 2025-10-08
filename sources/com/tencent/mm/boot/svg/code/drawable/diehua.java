package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class diehua extends c {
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
                paintInstancePaint3.setColor(-855638017);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 18.0f, 0.0f, 1.0f, 18.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(35.200096f, 1.3362876f);
                pathInstancePath.cubicTo(35.713497f, 1.873547f, 36.0f, 2.5880585f, 36.0f, 3.331179f);
                pathInstancePath.lineTo(36.0f, 32.639317f);
                pathInstancePath.cubicTo(36.0f, 34.23404f, 34.707222f, 35.526817f, 33.1125f, 35.526817f);
                pathInstancePath.cubicTo(32.36938f, 35.526817f, 31.654867f, 35.240314f, 31.117609f, 34.726913f);
                pathInstancePath.lineTo(17.912905f, 22.108675f);
                pathInstancePath.lineTo(4.9219f, 34.66337f);
                pathInstancePath.cubicTo(3.775109f, 35.771523f, 1.9471134f, 35.740204f, 0.83895725f, 34.593414f);
                pathInstancePath.cubicTo(0.31870332f, 34.055023f, 0.027905475f, 33.335606f, 0.027905475f, 32.586918f);
                pathInstancePath.lineTo(0.027905475f, 3.3835757f);
                pathInstancePath.cubicTo(0.027905475f, 1.7888535f, 1.3206832f, 0.49607575f, 2.9154055f, 0.49607575f);
                pathInstancePath.cubicTo(3.664091f, 0.49607575f, 4.3835077f, 0.7868736f, 4.9219f, 1.3071276f);
                pathInstancePath.lineTo(17.912905f, 13.860674f);
                pathInstancePath.lineTo(31.117609f, 1.2435809f);
                pathInstancePath.cubicTo(32.270557f, 0.1418329f, 34.09835f, 0.18333909f, 35.200096f, 1.3362876f);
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
