package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_record_effect_template extends c {
    private final int width = 30;
    private final int height = 30;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 30;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.9659258f, 0.25881904f, -1.8715264f, -0.25881904f, 0.9659258f, 1.0363061f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(3.0f, 8.62598f);
        pathInstancePath.cubicTo(3.0f, 8.073695f, 3.4477153f, 7.62598f, 4.0f, 7.62598f);
        pathInstancePath.lineTo(16.0098f, 7.62598f);
        pathInstancePath.cubicTo(16.562084f, 7.62598f, 17.0098f, 8.073695f, 17.0098f, 8.62598f);
        pathInstancePath.lineTo(17.0098f, 26.64008f);
        pathInstancePath.cubicTo(17.0098f, 27.192364f, 16.562084f, 27.64008f, 16.0098f, 27.64008f);
        pathInstancePath.lineTo(4.0f, 27.64008f);
        pathInstancePath.cubicTo(3.4477153f, 27.64008f, 3.0f, 27.192364f, 3.0f, 26.64008f);
        pathInstancePath.lineTo(3.0f, 8.62598f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(22.8185f, 18.0709f);
        pathInstancePath2.lineTo(25.2145f, 9.12883f);
        pathInstancePath2.cubicTo(25.3575f, 8.59536f, 25.0409f, 8.04703f, 24.5074f, 7.90408f);
        pathInstancePath2.lineTo(19.7529f, 6.63013f);
        pathInstancePath2.lineTo(22.8185f, 18.0709f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
