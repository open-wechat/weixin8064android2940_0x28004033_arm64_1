package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class connect_android_pad extends c {
    private final int width = 104;
    private final int height = 104;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 104;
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
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 16.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(100.590164f, 0.0f);
        pathInstancePath.cubicTo(102.473366f, 0.0f, 104.0f, 1.5266356f, 104.0f, 3.409836f);
        pathInstancePath.lineTo(104.0f, 68.196724f);
        pathInstancePath.cubicTo(104.0f, 70.079926f, 102.473366f, 71.60656f, 100.590164f, 71.60656f);
        pathInstancePath.lineTo(3.409836f, 71.60656f);
        pathInstancePath.cubicTo(1.5266356f, 71.60656f, 0.0f, 70.079926f, 0.0f, 68.196724f);
        pathInstancePath.lineTo(0.0f, 3.409836f);
        pathInstancePath.cubicTo(0.0f, 1.5266356f, 1.5266356f, 0.0f, 3.409836f, 0.0f);
        pathInstancePath.lineTo(100.590164f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(100.590164f, 0.852459f);
        pathInstancePath.lineTo(3.409836f, 0.852459f);
        pathInstancePath.cubicTo(2.0478785f, 0.852459f, 0.9345842f, 1.9171121f, 0.8568003f, 3.2595708f);
        pathInstancePath.lineTo(0.852459f, 3.409836f);
        pathInstancePath.lineTo(0.852459f, 68.196724f);
        pathInstancePath.cubicTo(0.852459f, 69.55868f, 1.9171121f, 70.671974f, 3.2595708f, 70.749756f);
        pathInstancePath.lineTo(3.409836f, 70.7541f);
        pathInstancePath.lineTo(100.590164f, 70.7541f);
        pathInstancePath.cubicTo(101.952126f, 70.7541f, 103.065414f, 69.689445f, 103.1432f, 68.346985f);
        pathInstancePath.lineTo(103.14754f, 68.196724f);
        pathInstancePath.lineTo(103.14754f, 3.409836f);
        pathInstancePath.cubicTo(103.14754f, 2.0478785f, 102.082886f, 0.9345842f, 100.74043f, 0.8568003f);
        pathInstancePath.lineTo(100.590164f, 0.852459f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(52.0f, 2.409836f);
        pathInstancePath2.cubicTo(52.552284f, 2.409836f, 53.0f, 2.8575513f, 53.0f, 3.409836f);
        pathInstancePath2.cubicTo(53.0f, 3.9621208f, 52.552284f, 4.409836f, 52.0f, 4.409836f);
        pathInstancePath2.cubicTo(51.447716f, 4.409836f, 51.0f, 3.9621208f, 51.0f, 3.409836f);
        pathInstancePath2.cubicTo(51.0f, 2.8575513f, 51.447716f, 2.409836f, 52.0f, 2.409836f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
