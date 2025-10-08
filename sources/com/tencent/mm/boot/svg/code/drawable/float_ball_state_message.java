package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_state_message extends c {
    private final int width = 32;
    private final int height = 33;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 32;
        }
        if (i16 == 1) {
            return 33;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -374.0f, 0.0f, 1.0f, -200.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 366.0f, 0.0f, 1.0f, 192.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 8.0f, 0.0f, 1.0f, 8.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16268960);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(16.0f, 0.0f);
        pathInstancePath.cubicTo(24.836555f, 0.0f, 32.0f, 7.1634436f, 32.0f, 16.0f);
        pathInstancePath.cubicTo(32.0f, 24.836555f, 24.836555f, 32.0f, 16.0f, 32.0f);
        pathInstancePath.cubicTo(7.1634436f, 32.0f, 0.0f, 24.836555f, 0.0f, 16.0f);
        pathInstancePath.cubicTo(0.0f, 7.1634436f, 7.1634436f, 0.0f, 16.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(15.833333f, 1.6666666f);
        pathInstancePath2.cubicTo(16.293571f, 1.6666666f, 16.666666f, 2.0397627f, 16.666666f, 2.5f);
        pathInstancePath2.lineTo(16.666666f, 2.5f);
        pathInstancePath2.lineTo(16.666666f, 17.5f);
        pathInstancePath2.cubicTo(16.666666f, 17.960238f, 16.293571f, 18.333334f, 15.833333f, 18.333334f);
        pathInstancePath2.lineTo(15.833333f, 18.333334f);
        pathInstancePath2.lineTo(4.1666665f, 18.333334f);
        pathInstancePath2.cubicTo(3.7064295f, 18.333334f, 3.3333333f, 17.960238f, 3.3333333f, 17.5f);
        pathInstancePath2.lineTo(3.3333333f, 17.5f);
        pathInstancePath2.lineTo(3.3333333f, 2.5f);
        pathInstancePath2.cubicTo(3.3333333f, 2.0397627f, 3.7064295f, 1.6666666f, 4.1666665f, 1.6666666f);
        pathInstancePath2.lineTo(4.1666665f, 1.6666666f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(9.166667f, 13.333333f);
        pathInstancePath2.lineTo(5.8333335f, 13.333333f);
        pathInstancePath2.lineTo(5.8333335f, 14.583333f);
        pathInstancePath2.lineTo(9.166667f, 14.583333f);
        pathInstancePath2.lineTo(9.166667f, 13.333333f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(9.166667f, 10.833333f);
        pathInstancePath2.lineTo(5.8333335f, 10.833333f);
        pathInstancePath2.lineTo(5.8333335f, 12.083333f);
        pathInstancePath2.lineTo(9.166667f, 12.083333f);
        pathInstancePath2.lineTo(9.166667f, 10.833333f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(12.083333f, 8.333333f);
        pathInstancePath2.lineTo(5.8333335f, 8.333333f);
        pathInstancePath2.lineTo(5.8333335f, 9.583333f);
        pathInstancePath2.lineTo(12.083333f, 9.583333f);
        pathInstancePath2.lineTo(12.083333f, 8.333333f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(7.0833335f, 4.1666665f);
        pathInstancePath2.cubicTo(6.392977f, 4.1666665f, 5.8333335f, 4.7263107f, 5.8333335f, 5.4166665f);
        pathInstancePath2.cubicTo(5.8333335f, 6.107023f, 6.392977f, 6.6666665f, 7.0833335f, 6.6666665f);
        pathInstancePath2.cubicTo(7.7736893f, 6.6666665f, 8.333333f, 6.107023f, 8.333333f, 5.4166665f);
        pathInstancePath2.cubicTo(8.333333f, 4.7263107f, 7.7736893f, 4.1666665f, 7.0833335f, 4.1666665f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
