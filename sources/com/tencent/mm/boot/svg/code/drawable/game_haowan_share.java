package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_haowan_share extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
        paintInstancePaint3.setColor(-419430401);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -10.0f, 0.0f, 1.0f, -8.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 10.0f, 0.0f, 1.0f, 8.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(5.6f, 4.668629f);
        pathInstancePath.lineTo(5.599f, 5.867629f);
        pathInstancePath.lineTo(4.0f, 5.868629f);
        pathInstancePath.lineTo(4.0f, 13.468629f);
        pathInstancePath.lineTo(12.0f, 13.468629f);
        pathInstancePath.lineTo(12.0f, 5.868629f);
        pathInstancePath.lineTo(10.399f, 5.867629f);
        pathInstancePath.lineTo(10.4f, 4.668629f);
        pathInstancePath.lineTo(12.16f, 4.668629f);
        pathInstancePath.cubicTo(12.734376f, 4.668629f, 13.2f, 5.1163445f, 13.2f, 5.668629f);
        pathInstancePath.lineTo(13.2f, 13.66863f);
        pathInstancePath.cubicTo(13.2f, 14.220914f, 12.734376f, 14.66863f, 12.16f, 14.66863f);
        pathInstancePath.lineTo(3.84f, 14.66863f);
        pathInstancePath.cubicTo(3.2656238f, 14.66863f, 2.8f, 14.220914f, 2.8f, 13.66863f);
        pathInstancePath.lineTo(2.8f, 5.668629f);
        pathInstancePath.cubicTo(2.8f, 5.1163445f, 3.2656238f, 4.668629f, 3.84f, 4.668629f);
        pathInstancePath.lineTo(5.6f, 4.668629f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.594112f, 1.2343146f);
        pathInstancePath.lineTo(10.856854f, 3.4970562f);
        pathInstancePath.lineTo(10.008327f, 4.3455844f);
        pathInstancePath.lineTo(8.6f, 2.937f);
        pathInstancePath.lineTo(8.6f, 8.668629f);
        pathInstancePath.lineTo(7.4f, 8.668629f);
        pathInstancePath.lineTo(7.4f, 2.993f);
        pathInstancePath.lineTo(6.048528f, 4.3455844f);
        pathInstancePath.lineTo(5.2f, 3.4970562f);
        pathInstancePath.lineTo(7.462742f, 1.2343146f);
        pathInstancePath.cubicTo(7.7751613f, 0.92189515f, 8.281693f, 0.92189515f, 8.594112f, 1.2343146f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
