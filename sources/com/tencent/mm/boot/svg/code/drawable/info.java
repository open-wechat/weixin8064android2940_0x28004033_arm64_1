package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class info extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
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
                canvas.saveLayerAlpha(null, 140, 31);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 1.333333f, 0.0f, 1.0f, 1.333333f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(6.6666665f, 0.0f);
                pathInstancePath.cubicTo(10.348565f, 0.0f, 13.333333f, 2.9847684f, 13.333333f, 6.6666665f);
                pathInstancePath.cubicTo(13.333333f, 10.348565f, 10.348565f, 13.333333f, 6.6666665f, 13.333333f);
                pathInstancePath.cubicTo(2.9847684f, 13.333333f, 0.0f, 10.348565f, 0.0f, 6.6666665f);
                pathInstancePath.cubicTo(0.0f, 2.9847684f, 2.9847684f, 0.0f, 6.6666665f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.6666665f, 0.8f);
                pathInstancePath.cubicTo(3.4265962f, 0.8f, 0.8f, 3.4265962f, 0.8f, 6.6666665f);
                pathInstancePath.cubicTo(0.8f, 9.906737f, 3.4265962f, 12.533333f, 6.6666665f, 12.533333f);
                pathInstancePath.cubicTo(9.906737f, 12.533333f, 12.533333f, 9.906737f, 12.533333f, 6.6666665f);
                pathInstancePath.cubicTo(12.533333f, 3.4265962f, 9.906737f, 0.8f, 6.6666665f, 0.8f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.0666666f, 5.3333335f);
                pathInstancePath.lineTo(7.0666666f, 10.0f);
                pathInstancePath.lineTo(6.2666664f, 10.0f);
                pathInstancePath.lineTo(6.2666664f, 5.3333335f);
                pathInstancePath.lineTo(7.0666666f, 5.3333335f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.6666665f, 3.3333333f);
                pathInstancePath.cubicTo(7.0348563f, 3.3333333f, 7.3333335f, 3.6318102f, 7.3333335f, 4.0f);
                pathInstancePath.cubicTo(7.3333335f, 4.36819f, 7.0348563f, 4.6666665f, 6.6666665f, 4.6666665f);
                pathInstancePath.cubicTo(6.2984767f, 4.6666665f, 6.0f, 4.36819f, 6.0f, 4.0f);
                pathInstancePath.cubicTo(6.0f, 3.6318102f, 6.2984767f, 3.3333333f, 6.6666665f, 3.3333333f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
