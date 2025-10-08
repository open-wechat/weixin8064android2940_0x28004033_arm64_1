package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voice2txt_hint_cancel extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        canvas.saveLayerAlpha(null, 128, 31);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(6.5857863f, 6.0f);
        pathInstancePath.lineTo(8.414213f, 7.8284273f);
        pathInstancePath.lineTo(7.0f, 9.2426405f);
        pathInstancePath.lineTo(3.464466f, 5.7071066f);
        pathInstancePath.cubicTo(3.0739417f, 5.3165827f, 3.0739417f, 4.6834173f, 3.464466f, 4.2928934f);
        pathInstancePath.lineTo(7.0f, 0.7573593f);
        pathInstancePath.lineTo(8.414213f, 2.171573f);
        pathInstancePath.lineTo(6.5857863f, 4.0f);
        pathInstancePath.lineTo(11.0f, 4.0f);
        pathInstancePath.cubicTo(14.313708f, 4.0f, 17.0f, 6.6862917f, 17.0f, 10.0f);
        pathInstancePath.cubicTo(17.0f, 13.313708f, 14.313708f, 16.0f, 11.0f, 16.0f);
        pathInstancePath.lineTo(0.0f, 16.0f);
        pathInstancePath.lineTo(0.0f, 14.0f);
        pathInstancePath.lineTo(11.0f, 14.0f);
        pathInstancePath.cubicTo(13.209139f, 14.0f, 15.0f, 12.209139f, 15.0f, 10.0f);
        pathInstancePath.cubicTo(15.0f, 7.790861f, 13.209139f, 6.0f, 11.0f, 6.0f);
        pathInstancePath.lineTo(6.5857863f, 6.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
