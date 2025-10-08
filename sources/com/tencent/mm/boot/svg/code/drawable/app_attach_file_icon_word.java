package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_icon_word extends c {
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(120.0f, 0.0f);
        pathInstancePath.lineTo(120.0f, 120.0f);
        pathInstancePath.lineTo(0.0f, 120.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 24.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-13871462);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(48.0f, 0.0f);
        pathInstancePath2.lineTo(72.0f, 24.0f);
        pathInstancePath2.lineTo(72.0f, 3.1482964f);
        pathInstancePath2.cubicTo(72.0f, 3.1654983f, 72.0f, 3.1827333f, 72.0f, 3.2f);
        pathInstancePath2.lineTo(72.0f, 92.8f);
        pathInstancePath2.cubicTo(72.0f, 94.567314f, 70.567314f, 96.0f, 68.8f, 96.0f);
        pathInstancePath2.lineTo(3.2f, 96.0f);
        pathInstancePath2.cubicTo(1.4326888f, 96.0f, 0.0f, 94.567314f, 0.0f, 92.8f);
        pathInstancePath2.lineTo(0.0f, 3.2f);
        pathInstancePath2.cubicTo(0.0f, 1.4326888f, 1.4326888f, 0.0f, 3.2f, 0.0f);
        pathInstancePath2.lineTo(48.0f, 0.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint3);
        canvas.restore();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(72.0f, 24.0f);
        pathInstancePath3.lineTo(51.2f, 24.0f);
        pathInstancePath3.cubicTo(49.43269f, 24.0f, 48.0f, 22.56731f, 48.0f, 20.8f);
        pathInstancePath3.lineTo(48.0f, 0.0f);
        pathInstancePath3.lineTo(48.0f, 0.0f);
        pathInstancePath3.lineTo(72.0f, 24.0f);
        pathInstancePath3.close();
        canvas.saveLayerAlpha(null, 51, 31);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-1);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(30.21875f, 72.8f);
        pathInstancePath4.lineTo(35.75f, 53.225f);
        pathInstancePath4.lineTo(35.9375f, 53.225f);
        pathInstancePath4.lineTo(41.46875f, 72.8f);
        pathInstancePath4.lineTo(46.025f, 72.8f);
        pathInstancePath4.lineTo(53.28125f, 45.74375f);
        pathInstancePath4.lineTo(48.25625f, 45.74375f);
        pathInstancePath4.lineTo(43.56875f, 66.2375f);
        pathInstancePath4.lineTo(43.41875f, 66.2375f);
        pathInstancePath4.lineTo(37.98125f, 45.74375f);
        pathInstancePath4.lineTo(33.70625f, 45.74375f);
        pathInstancePath4.lineTo(28.26875f, 66.2375f);
        pathInstancePath4.lineTo(28.11875f, 66.2375f);
        pathInstancePath4.lineTo(23.43125f, 45.74375f);
        pathInstancePath4.lineTo(18.40625f, 45.74375f);
        pathInstancePath4.lineTo(25.6625f, 72.8f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
