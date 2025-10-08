package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_icon_unknow extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 24.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(72.0f, 92.8f);
        pathInstancePath.cubicTo(72.0f, 94.567314f, 70.567314f, 96.0f, 68.8f, 96.0f);
        pathInstancePath.lineTo(3.2f, 96.0f);
        pathInstancePath.cubicTo(1.4326888f, 96.0f, 0.0f, 94.567314f, 0.0f, 92.8f);
        pathInstancePath.lineTo(0.0f, 3.2f);
        pathInstancePath.cubicTo(0.0f, 1.4326888f, 1.4326888f, 0.0f, 3.2f, 0.0f);
        pathInstancePath.lineTo(48.0f, 0.0f);
        pathInstancePath.lineTo(72.0f, 24.0f);
        pathInstancePath.lineTo(72.0f, 92.8f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(201326592);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(72.0f, 92.8f);
        pathInstancePath2.cubicTo(72.0f, 94.567314f, 70.567314f, 96.0f, 68.8f, 96.0f);
        pathInstancePath2.lineTo(3.2f, 96.0f);
        pathInstancePath2.cubicTo(1.4326888f, 96.0f, 0.0f, 94.567314f, 0.0f, 92.8f);
        pathInstancePath2.lineTo(0.0f, 3.2f);
        pathInstancePath2.cubicTo(0.0f, 1.4326888f, 1.4326888f, 0.0f, 3.2f, 0.0f);
        pathInstancePath2.lineTo(48.0f, 0.0f);
        pathInstancePath2.lineTo(72.0f, 24.0f);
        pathInstancePath2.lineTo(72.0f, 92.8f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(37.294884f, 64.68197f);
        pathInstancePath3.lineTo(37.294884f, 63.296722f);
        pathInstancePath3.cubicTo(37.294884f, 61.059017f, 38.098606f, 59.865574f, 40.933952f, 58.267212f);
        pathInstancePath3.cubicTo(43.79163f, 56.62623f, 45.6f, 54.260654f, 45.6f, 50.914753f);
        pathInstancePath3.cubicTo(45.6f, 46.52459f, 41.76f, 43.2f, 36.133953f, 43.2f);
        pathInstancePath3.cubicTo(29.860466f, 43.2f, 26.645582f, 46.865574f, 26.4f, 51.468853f);
        pathInstancePath3.lineTo(30.217674f, 51.468853f);
        pathInstancePath3.cubicTo(30.463255f, 48.42131f, 32.60651f, 46.52459f, 35.977673f, 46.52459f);
        pathInstancePath3.cubicTo(39.304188f, 46.52459f, 41.44744f, 48.463936f, 41.44744f, 51.106556f);
        pathInstancePath3.cubicTo(41.44744f, 53.386887f, 40.44279f, 54.729507f, 37.853024f, 56.242622f);
        pathInstancePath3.cubicTo(34.79442f, 57.99016f, 33.36558f, 59.908195f, 33.387905f, 62.72131f);
        pathInstancePath3.lineTo(33.387905f, 64.68197f);
        pathInstancePath3.lineTo(37.294884f, 64.68197f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(35.35256f, 74.4f);
        pathInstancePath3.cubicTo(36.803722f, 74.4f, 37.897675f, 73.33443f, 37.897675f, 71.97049f);
        pathInstancePath3.cubicTo(37.897675f, 70.58524f, 36.803722f, 69.540985f, 35.35256f, 69.540985f);
        pathInstancePath3.cubicTo(33.92372f, 69.540985f, 32.80744f, 70.58524f, 32.80744f, 71.97049f);
        pathInstancePath3.cubicTo(32.80744f, 73.33443f, 33.92372f, 74.4f, 35.35256f, 74.4f);
        pathInstancePath3.close();
        canvas.saveLayerAlpha(null, 76, 31);
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint7, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint8);
        canvas.restore();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint9.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(72.0f, 24.0f);
        pathInstancePath4.lineTo(51.2f, 24.0f);
        pathInstancePath4.cubicTo(49.43269f, 24.0f, 48.0f, 22.56731f, 48.0f, 20.8f);
        pathInstancePath4.lineTo(48.0f, 0.0f);
        pathInstancePath4.lineTo(48.0f, 0.0f);
        pathInstancePath4.lineTo(72.0f, 24.0f);
        pathInstancePath4.close();
        canvas.saveLayerAlpha(null, 25, 31);
        Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint9, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint10);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
