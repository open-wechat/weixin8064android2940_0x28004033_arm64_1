package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_start extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16268960);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 16.0f);
        pathInstancePath.cubicTo(0.0f, 7.1634436f, 7.1634436f, 0.0f, 16.0f, 0.0f);
        pathInstancePath.lineTo(16.0f, 0.0f);
        pathInstancePath.cubicTo(24.836555f, 0.0f, 32.0f, 7.1634436f, 32.0f, 16.0f);
        pathInstancePath.lineTo(32.0f, 16.0f);
        pathInstancePath.cubicTo(32.0f, 24.836555f, 24.836555f, 32.0f, 16.0f, 32.0f);
        pathInstancePath.lineTo(16.0f, 32.0f);
        pathInstancePath.cubicTo(7.1634436f, 32.0f, 0.0f, 24.836555f, 0.0f, 16.0f);
        pathInstancePath.lineTo(0.0f, 16.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 7.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(6.2467823f, 4.0457807f);
        pathInstancePath2.lineTo(15.400478f, 9.276464f);
        pathInstancePath2.cubicTo(15.8000765f, 9.504806f, 15.938908f, 10.013851f, 15.710566f, 10.413449f);
        pathInstancePath2.cubicTo(15.636742f, 10.542642f, 15.529672f, 10.649712f, 15.400478f, 10.723536f);
        pathInstancePath2.lineTo(6.2467823f, 15.95422f);
        pathInstancePath2.cubicTo(5.8471847f, 16.182562f, 5.338139f, 16.04373f, 5.1097975f, 15.644133f);
        pathInstancePath2.cubicTo(5.037846f, 15.518218f, 5.0f, 15.375706f, 5.0f, 15.230683f);
        pathInstancePath2.lineTo(5.0f, 4.769316f);
        pathInstancePath2.cubicTo(5.0f, 4.309079f, 5.373096f, 3.9359832f, 5.8333335f, 3.9359832f);
        pathInstancePath2.cubicTo(5.978356f, 3.9359832f, 6.1208677f, 3.9738293f, 6.2467823f, 4.0457807f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
