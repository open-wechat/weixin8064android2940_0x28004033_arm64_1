package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bottomsheet_icon_other_mode extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -108.0f, 0.0f, 1.0f, -698.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 96.0f, 0.0f, 1.0f, 686.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16268960);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(28.0f, 7.0f);
        pathInstancePath.cubicTo(29.10457f, 7.0f, 30.0f, 7.8954306f, 30.0f, 9.0f);
        pathInstancePath.lineTo(30.0f, 13.0f);
        pathInstancePath.cubicTo(30.0f, 14.104569f, 29.10457f, 15.0f, 28.0f, 15.0f);
        pathInstancePath.lineTo(4.0f, 15.0f);
        pathInstancePath.cubicTo(2.8954306f, 15.0f, 2.0f, 14.104569f, 2.0f, 13.0f);
        pathInstancePath.lineTo(2.0f, 9.0f);
        pathInstancePath.cubicTo(2.0f, 7.8954306f, 2.8954306f, 7.0f, 4.0f, 7.0f);
        pathInstancePath.lineTo(28.0f, 7.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 10.0f);
        pathInstancePath.lineTo(6.0f, 10.0f);
        pathInstancePath.cubicTo(5.4477153f, 10.0f, 5.0f, 10.447716f, 5.0f, 11.0f);
        pathInstancePath.cubicTo(5.0f, 11.552284f, 5.4477153f, 12.0f, 6.0f, 12.0f);
        pathInstancePath.lineTo(6.0f, 12.0f);
        pathInstancePath.lineTo(12.0f, 12.0f);
        pathInstancePath.cubicTo(12.552284f, 12.0f, 13.0f, 11.552284f, 13.0f, 11.0f);
        pathInstancePath.cubicTo(13.0f, 10.447716f, 12.552284f, 10.0f, 12.0f, 10.0f);
        pathInstancePath.lineTo(12.0f, 10.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16268960);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(28.0f, 17.0f);
        pathInstancePath2.cubicTo(29.10457f, 17.0f, 30.0f, 17.89543f, 30.0f, 19.0f);
        pathInstancePath2.lineTo(30.0f, 23.0f);
        pathInstancePath2.cubicTo(30.0f, 24.10457f, 29.10457f, 25.0f, 28.0f, 25.0f);
        pathInstancePath2.lineTo(4.0f, 25.0f);
        pathInstancePath2.cubicTo(2.8954306f, 25.0f, 2.0f, 24.10457f, 2.0f, 23.0f);
        pathInstancePath2.lineTo(2.0f, 19.0f);
        pathInstancePath2.cubicTo(2.0f, 17.89543f, 2.8954306f, 17.0f, 4.0f, 17.0f);
        pathInstancePath2.lineTo(28.0f, 17.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(12.0f, 20.0f);
        pathInstancePath2.lineTo(6.0f, 20.0f);
        pathInstancePath2.cubicTo(5.4477153f, 20.0f, 5.0f, 20.447716f, 5.0f, 21.0f);
        pathInstancePath2.cubicTo(5.0f, 21.552284f, 5.4477153f, 22.0f, 6.0f, 22.0f);
        pathInstancePath2.lineTo(6.0f, 22.0f);
        pathInstancePath2.lineTo(12.0f, 22.0f);
        pathInstancePath2.cubicTo(12.552284f, 22.0f, 13.0f, 21.552284f, 13.0f, 21.0f);
        pathInstancePath2.cubicTo(13.0f, 20.447716f, 12.552284f, 20.0f, 12.0f, 20.0f);
        pathInstancePath2.lineTo(12.0f, 20.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
