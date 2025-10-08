package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class poi_navigation extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                paintInstancePaint3.setColor(-16777216);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.70710677f, -0.70710677f, 11.171573f, 0.70710677f, 0.70710677f, -6.970563f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(14.464238f, 1.1605959f);
                pathInstancePath.lineTo(21.408022f, 18.520058f);
                pathInstancePath.cubicTo(21.51058f, 18.77645f, 21.385872f, 19.067434f, 21.12948f, 19.16999f);
                pathInstancePath.cubicTo(20.977533f, 19.230768f, 20.805462f, 19.213343f, 20.668787f, 19.123337f);
                pathInstancePath.lineTo(14.0f, 14.731639f);
                pathInstancePath.lineTo(14.0f, 14.731639f);
                pathInstancePath.lineTo(7.3312135f, 19.123337f);
                pathInstancePath.cubicTo(7.1005883f, 19.275213f, 6.7905087f, 19.211374f, 6.638632f, 18.98075f);
                pathInstancePath.cubicTo(6.5486245f, 18.844074f, 6.531199f, 18.672003f, 6.591977f, 18.520058f);
                pathInstancePath.lineTo(13.535762f, 1.1605959f);
                pathInstancePath.cubicTo(13.638318f, 0.90420413f, 13.929303f, 0.77949613f, 14.185696f, 0.88205284f);
                pathInstancePath.cubicTo(14.312747f, 0.93287337f, 14.413418f, 1.0335445f, 14.464238f, 1.1605959f);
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
