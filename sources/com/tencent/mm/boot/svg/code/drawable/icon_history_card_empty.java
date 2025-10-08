package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_history_card_empty extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-2565928);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(32.0f, 0.0f);
        pathInstancePath.lineTo(32.0f, 32.0f);
        pathInstancePath.lineTo(0.0f, 32.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.saveLayerAlpha(null, 0, 31);
        canvas.drawPath(pathInstancePath, c.instancePaint(paintInstancePaint3, looper));
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 5.333333f, 0.0f, 1.0f, 2.666667f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(20.0f, 0.0f);
        pathInstancePath2.cubicTo(20.73638f, 0.0f, 21.333334f, 0.5969537f, 21.333334f, 1.3333334f);
        pathInstancePath2.lineTo(21.333334f, 25.333334f);
        pathInstancePath2.cubicTo(21.333334f, 26.069714f, 20.73638f, 26.666666f, 20.0f, 26.666666f);
        pathInstancePath2.lineTo(1.3333334f, 26.666666f);
        pathInstancePath2.cubicTo(0.5969537f, 26.666666f, 0.0f, 26.069714f, 0.0f, 25.333334f);
        pathInstancePath2.lineTo(0.0f, 1.3333334f);
        pathInstancePath2.cubicTo(0.0f, 0.5969537f, 0.5969537f, 0.0f, 1.3333334f, 0.0f);
        pathInstancePath2.lineTo(20.0f, 0.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(19.333334f, 2.0f);
        pathInstancePath2.lineTo(2.0f, 2.0f);
        pathInstancePath2.lineTo(2.0f, 24.666666f);
        pathInstancePath2.lineTo(19.333334f, 24.666666f);
        pathInstancePath2.lineTo(19.333334f, 2.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(9.333333f, 14.666667f);
        pathInstancePath2.lineTo(9.333333f, 16.666666f);
        pathInstancePath2.lineTo(4.0f, 16.666666f);
        pathInstancePath2.lineTo(4.0f, 14.666667f);
        pathInstancePath2.lineTo(9.333333f, 14.666667f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(14.666667f, 10.0f);
        pathInstancePath2.lineTo(14.666667f, 12.0f);
        pathInstancePath2.lineTo(4.0f, 12.0f);
        pathInstancePath2.lineTo(4.0f, 10.0f);
        pathInstancePath2.lineTo(14.666667f, 10.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(14.666667f, 5.3333335f);
        pathInstancePath2.lineTo(14.666667f, 7.3333335f);
        pathInstancePath2.lineTo(4.0f, 7.3333335f);
        pathInstancePath2.lineTo(4.0f, 5.3333335f);
        pathInstancePath2.lineTo(14.666667f, 5.3333335f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
