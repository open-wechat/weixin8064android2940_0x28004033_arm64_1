package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class aa_entrance_icon extends c {
    private final int width = 192;
    private final int height = 192;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 192;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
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
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 39.0f, 0.0f, 1.0f, 24.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16268960);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(142.4f, 92.48429f);
                pathInstancePath.lineTo(142.4f, 33.6f);
                pathInstancePath.lineTo(49.6f, 33.6f);
                pathInstancePath.lineTo(49.6f, 158.4f);
                pathInstancePath.lineTo(142.4f, 158.4f);
                pathInstancePath.lineTo(142.4f, 102.69538f);
                pathInstancePath.lineTo(105.799934f, 141.4712f);
                pathInstancePath.cubicTo(105.63241f, 141.6487f, 105.457054f, 141.81863f, 105.2744f, 141.9805f);
                pathInstancePath.cubicTo(101.87888f, 144.98962f, 96.6869f, 144.67639f, 93.67777f, 141.28088f);
                pathInstancePath.lineTo(72.0f, 116.81955f);
                pathInstancePath.lineTo(76.605804f, 112.29486f);
                pathInstancePath.lineTo(99.63481f, 130.88316f);
                pathInstancePath.lineTo(142.4f, 92.48429f);
                pathInstancePath.close();
                pathInstancePath.moveTo(48.0f, 24.0f);
                pathInstancePath.lineTo(144.0f, 24.0f);
                pathInstancePath.cubicTo(148.41827f, 24.0f, 152.0f, 27.581722f, 152.0f, 32.0f);
                pathInstancePath.lineTo(152.0f, 160.0f);
                pathInstancePath.cubicTo(152.0f, 164.41827f, 148.41827f, 168.0f, 144.0f, 168.0f);
                pathInstancePath.lineTo(48.0f, 168.0f);
                pathInstancePath.cubicTo(43.581722f, 168.0f, 40.0f, 164.41827f, 40.0f, 160.0f);
                pathInstancePath.lineTo(40.0f, 32.0f);
                pathInstancePath.cubicTo(40.0f, 27.581722f, 43.581722f, 24.0f, 48.0f, 24.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(60.0f, 48.0f);
                pathInstancePath.lineTo(108.0f, 48.0f);
                pathInstancePath.lineTo(108.0f, 57.600002f);
                pathInstancePath.lineTo(60.0f, 57.600002f);
                pathInstancePath.lineTo(60.0f, 48.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(60.0f, 72.0f);
                pathInstancePath.lineTo(108.0f, 72.0f);
                pathInstancePath.lineTo(108.0f, 81.6f);
                pathInstancePath.lineTo(60.0f, 81.6f);
                pathInstancePath.lineTo(60.0f, 72.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
