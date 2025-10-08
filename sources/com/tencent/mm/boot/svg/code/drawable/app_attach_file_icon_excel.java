package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_icon_excel extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-14650554);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(48.0f, 0.0f);
        pathInstancePath.lineTo(72.0f, 24.0f);
        pathInstancePath.lineTo(72.0f, 3.1482964f);
        pathInstancePath.cubicTo(72.0f, 3.1654983f, 72.0f, 3.1827333f, 72.0f, 3.2f);
        pathInstancePath.lineTo(72.0f, 92.8f);
        pathInstancePath.cubicTo(72.0f, 94.567314f, 70.567314f, 96.0f, 68.8f, 96.0f);
        pathInstancePath.lineTo(3.2f, 96.0f);
        pathInstancePath.cubicTo(1.4326888f, 96.0f, 0.0f, 94.567314f, 0.0f, 92.8f);
        pathInstancePath.lineTo(0.0f, 3.2f);
        pathInstancePath.cubicTo(0.0f, 1.4326888f, 1.4326888f, 0.0f, 3.2f, 0.0f);
        pathInstancePath.lineTo(48.0f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(72.0f, 24.0f);
        pathInstancePath2.lineTo(51.2f, 24.0f);
        pathInstancePath2.cubicTo(49.43269f, 24.0f, 48.0f, 22.56731f, 48.0f, 20.8f);
        pathInstancePath2.lineTo(48.0f, 0.0f);
        pathInstancePath2.lineTo(48.0f, 0.0f);
        pathInstancePath2.lineTo(72.0f, 24.0f);
        pathInstancePath2.close();
        canvas.saveLayerAlpha(null, 51, 31);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(29.29375f, 72.8f);
        pathInstancePath3.lineTo(35.74375f, 62.8625f);
        pathInstancePath3.lineTo(35.89375f, 62.8625f);
        pathInstancePath3.lineTo(42.26875f, 72.8f);
        pathInstancePath3.lineTo(47.8375f, 72.8f);
        pathInstancePath3.lineTo(38.96875f, 59.35625f);
        pathInstancePath3.lineTo(38.96875f, 59.225f);
        pathInstancePath3.lineTo(47.9875f, 45.74375f);
        pathInstancePath3.lineTo(42.56875f, 45.74375f);
        pathInstancePath3.lineTo(36.23125f, 55.90625f);
        pathInstancePath3.lineTo(36.08125f, 55.90625f);
        pathInstancePath3.lineTo(29.81875f, 45.74375f);
        pathInstancePath3.lineTo(24.1f, 45.74375f);
        pathInstancePath3.lineTo(32.8375f, 59.1125f);
        pathInstancePath3.lineTo(32.8375f, 59.24375f);
        pathInstancePath3.lineTo(24.025f, 72.8f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
