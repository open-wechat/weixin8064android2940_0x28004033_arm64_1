package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class album_wesee_icon_normal extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 5.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(15.630151f, 6.5180616f);
            pathInstancePath.lineTo(4.1809044f, 0.0f);
            pathInstancePath.lineTo(0.32964823f, 2.1964757f);
            pathInstancePath.lineTo(11.770854f, 8.714538f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(15.951758f, 7.0731277f);
            pathInstancePath2.lineTo(4.5025125f, 13.591189f);
            pathInstancePath2.lineTo(4.5025125f, 17.98414f);
            pathInstancePath2.lineTo(15.951758f, 11.46608f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(0.0f, 2.7515419f);
            pathInstancePath3.lineTo(3.8512564f, 4.9480176f);
            pathInstancePath3.lineTo(3.8512564f, 17.98414f);
            pathInstancePath3.lineTo(0.0f, 15.787665f);
            pathInstancePath3.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
            canvas.drawPath(pathInstancePath3, paintInstancePaint6);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
