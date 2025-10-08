package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fts_weapp_search_default_icon extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-855310);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(39.94915f, 0.0f);
        pathInstancePath.lineTo(39.94915f, 39.94915f);
        pathInstancePath.lineTo(0.0f, 39.94915f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-3355444);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 11.506849f, 0.0f, 1.0f, 13.150685f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(16.2035f, 12.888432f);
        pathInstancePath2.cubicTo(16.194273f, 12.974248f, 16.184774f, 13.061666f, 16.175003f, 13.150685f);
        pathInstancePath2.lineTo(11.088048f, 13.150685f);
        pathInstancePath2.lineTo(0.14068314f, 13.150685f);
        pathInstancePath2.lineTo(0.14068314f, 12.759707f);
        pathInstancePath2.cubicTo(0.052240293f, 12.619041f, 0.0f, 12.449673f, 0.0f, 12.267411f);
        pathInstancePath2.lineTo(0.0f, 0.8832736f);
        pathInstancePath2.cubicTo(0.0f, 0.39357388f, 0.3649688f, 1.33781874E-14f, 0.81518066f, 1.33781874E-14f);
        pathInstancePath2.lineTo(15.623176f, 1.33781874E-14f);
        pathInstancePath2.cubicTo(16.064133f, 1.33781874E-14f, 16.438356f, 0.39545506f, 16.438356f, 0.8832736f);
        pathInstancePath2.lineTo(16.438356f, 12.267411f);
        pathInstancePath2.cubicTo(16.438356f, 12.510094f, 16.348722f, 12.729167f, 16.2035f, 12.888432f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(14.79452f, 7.983133f);
        pathInstancePath2.lineTo(14.79452f, 1.6438357f);
        pathInstancePath2.lineTo(1.6438357f, 1.6438357f);
        pathInstancePath2.lineTo(1.6438357f, 7.9357524f);
        pathInstancePath2.lineTo(5.008241f, 5.168386f);
        pathInstancePath2.cubicTo(5.4077787f, 4.83975f, 6.049406f, 4.855688f, 6.4345326f, 5.1998596f);
        pathInstancePath2.lineTo(10.301113f, 8.65526f);
        pathInstancePath2.lineTo(12.272379f, 6.9502635f);
        pathInstancePath2.cubicTo(12.671624f, 6.6049466f, 13.306842f, 6.611962f, 13.69442f, 6.9657135f);
        pathInstancePath2.lineTo(14.79452f, 7.983133f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
