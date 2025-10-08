package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class card_default_merchant_icon extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        canvas.saveLayerAlpha(null, 12, 31);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(20.0f, 0.0f);
        pathInstancePath.cubicTo(31.045696f, 0.0f, 40.0f, 8.954305f, 40.0f, 20.0f);
        pathInstancePath.cubicTo(40.0f, 31.045696f, 31.045696f, 40.0f, 20.0f, 40.0f);
        pathInstancePath.cubicTo(8.954305f, 40.0f, 0.0f, 31.045696f, 0.0f, 20.0f);
        pathInstancePath.cubicTo(0.0f, 8.954305f, 8.954305f, 0.0f, 20.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.saveLayerAlpha(null, 51, 31);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint6.setStrokeWidth(1.0f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(4.5f, 10.5f);
        pathInstancePath2.lineTo(4.5f, 24.0f);
        pathInstancePath2.cubicTo(4.5f, 24.276142f, 4.7238574f, 24.5f, 5.0f, 24.5f);
        pathInstancePath2.lineTo(23.0f, 24.5f);
        pathInstancePath2.cubicTo(23.276142f, 24.5f, 23.5f, 24.276142f, 23.5f, 24.0f);
        pathInstancePath2.lineTo(23.5f, 10.5f);
        pathInstancePath2.lineTo(4.5f, 10.5f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint7.setColor(-2565928);
        paintInstancePaint8.setColor(-16777216);
        paintInstancePaint8.setStrokeWidth(1.0f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(25.499073f, 10.472813f);
        pathInstancePath3.lineTo(23.211826f, 4.3734875f);
        pathInstancePath3.cubicTo(23.0148f, 3.8480787f, 22.51252f, 3.5f, 21.951384f, 3.5f);
        pathInstancePath3.lineTo(6.0486164f, 3.5f);
        pathInstancePath3.cubicTo(5.487479f, 3.5f, 4.9852014f, 3.8480787f, 4.788173f, 4.3734875f);
        pathInstancePath3.lineTo(2.5009263f, 10.472813f);
        pathInstancePath3.cubicTo(2.5478566f, 12.704954f, 4.371993f, 14.5f, 6.6153846f, 14.5f);
        pathInstancePath3.cubicTo(7.9268394f, 14.5f, 9.134812f, 13.882993f, 9.907946f, 12.853959f);
        pathInstancePath3.lineTo(10.307693f, 12.321898f);
        pathInstancePath3.lineTo(10.707439f, 12.853959f);
        pathInstancePath3.cubicTo(11.480572f, 13.882993f, 12.688545f, 14.5f, 14.0f, 14.5f);
        pathInstancePath3.cubicTo(15.311455f, 14.5f, 16.519428f, 13.882993f, 17.29256f, 12.853959f);
        pathInstancePath3.lineTo(17.692308f, 12.321898f);
        pathInstancePath3.lineTo(18.092054f, 12.853959f);
        pathInstancePath3.cubicTo(18.865187f, 13.882993f, 20.07316f, 14.5f, 21.384615f, 14.5f);
        pathInstancePath3.cubicTo(23.628008f, 14.5f, 25.452143f, 12.704954f, 25.499073f, 10.472813f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.drawPath(pathInstancePath3, paintInstancePaint8);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint9.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(5.0f, 10.0f);
        pathInstancePath4.cubicTo(5.0f, 9.723858f, 5.2238574f, 9.5f, 5.5f, 9.5f);
        pathInstancePath4.lineTo(22.5f, 9.5f);
        pathInstancePath4.cubicTo(22.776142f, 9.5f, 23.0f, 9.723858f, 23.0f, 10.0f);
        pathInstancePath4.lineTo(23.0f, 10.0f);
        pathInstancePath4.cubicTo(23.0f, 10.276142f, 22.776142f, 10.5f, 22.5f, 10.5f);
        pathInstancePath4.lineTo(5.5f, 10.5f);
        pathInstancePath4.cubicTo(5.2238574f, 10.5f, 5.0f, 10.276142f, 5.0f, 10.0f);
        pathInstancePath4.lineTo(5.0f, 10.0f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint9);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
