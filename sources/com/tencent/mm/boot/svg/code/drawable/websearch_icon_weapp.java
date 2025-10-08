package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class websearch_icon_weapp extends c {
    private final int width = 16;
    private final int height = 14;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 16;
        }
        if (i16 == 1) {
            return 14;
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
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-5066062);
        paintInstancePaint5.setColor(-5066062);
        paintInstancePaint5.setStrokeWidth(0.5f);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -330.0f, 0.0f, 1.0f, -672.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 66.0f, 0.0f, 1.0f, 602.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 263.0f, 0.0f, 1.0f, 68.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(3.6499178f, 12.45301f);
        pathInstancePath.cubicTo(1.6374226f, 12.45301f, 0.0f, 10.992746f, 0.0f, 9.19892f);
        pathInstancePath.cubicTo(0.0f, 7.617091f, 1.2467835f, 6.2798753f, 2.9635198f, 6.019696f);
        pathInstancePath.cubicTo(2.9635198f, 6.019696f, 3.25409f, 5.993011f, 3.3000476f, 6.226505f);
        pathInstancePath.cubicTo(3.357865f, 6.519299f, 2.9731562f, 6.577858f, 2.7404034f, 6.6356754f);
        pathInstancePath.cubicTo(1.4365437f, 6.9499655f, 0.5218404f, 8.0047655f, 0.5218404f, 9.19892f);
        pathInstancePath.cubicTo(0.5218404f, 10.683645f, 1.9072378f, 11.891142f, 3.6106317f, 11.891142f);
        pathInstancePath.cubicTo(5.3140254f, 11.891142f, 6.699423f, 10.683645f, 6.699423f, 9.19892f);
        pathInstancePath.lineTo(6.699423f, 3.2533488f);
        pathInstancePath.cubicTo(6.699423f, 1.4587811f, 8.336845f, 0.0f, 10.34934f, 0.0f);
        pathInstancePath.cubicTo(12.361836f, 0.0f, 14.0f, 1.4587811f, 14.0f, 3.2533488f);
        pathInstancePath.cubicTo(14.0f, 4.8462963f, 12.805845f, 6.1449676f, 11.04834f, 6.4711175f);
        pathInstancePath.cubicTo(10.7644415f, 6.5237465f, 10.430879f, 6.110129f, 11.246995f, 5.859586f);
        pathInstancePath.cubicTo(12.561974f, 5.4556046f, 13.477418f, 4.490496f, 13.477418f, 3.2533488f);
        pathInstancePath.cubicTo(13.477418f, 1.768624f, 12.092762f, 0.5611267f, 10.389368f, 0.5611267f);
        pathInstancePath.cubicTo(8.685974f, 0.5611267f, 7.301318f, 1.768624f, 7.301318f, 3.2533488f);
        pathInstancePath.lineTo(7.301318f, 9.19892f);
        pathInstancePath.cubicTo(7.301318f, 10.992746f, 5.6638956f, 12.45301f, 3.6499178f, 12.45301f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint6);
        canvas.drawPath(pathInstancePath, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
