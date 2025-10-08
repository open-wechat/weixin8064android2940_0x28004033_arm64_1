package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ofm_add_icon extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
        paintInstancePaint3.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 10.0f, 0.0f, 1.0f, 20.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(23.0f, 1.0f);
        pathInstancePath.cubicTo(28.777954f, -1.1186252f, 35.400658f, 0.56103134f, 39.0f, 5.0f);
        pathInstancePath.cubicTo(41.067303f, 8.92932f, 40.778492f, 13.488388f, 41.0f, 18.0f);
        pathInstancePath.cubicTo(40.1212f, 22.556534f, 36.277046f, 26.055819f, 35.0f, 30.0f);
        pathInstancePath.cubicTo(33.618004f, 32.64447f, 35.0023f, 34.973995f, 37.0f, 36.0f);
        pathInstancePath.cubicTo(42.451595f, 39.88299f, 48.875122f, 42.39248f, 54.0f, 47.0f);
        pathInstancePath.cubicTo(56.603268f, 49.061115f, 57.0813f, 55.329834f, 53.0f, 56.0f);
        pathInstancePath.cubicTo(36.585773f, 56.069683f, 20.273008f, 55.959705f, 4.0f, 56.0f);
        pathInstancePath.cubicTo(-0.89972633f, 56.339626f, -0.93956214f, 49.261074f, 2.0f, 47.0f);
        pathInstancePath.cubicTo(7.226779f, 42.172523f, 14.028744f, 39.73302f, 20.0f, 36.0f);
        pathInstancePath.cubicTo(21.796728f, 34.26414f, 22.314592f, 31.33474f, 21.0f, 29.0f);
        pathInstancePath.cubicTo(18.45052f, 24.816072f, 14.805542f, 20.506954f, 15.0f, 15.0f);
        pathInstancePath.cubicTo(14.566527f, 9.139277f, 17.364994f, 2.430649f, 23.0f, 1.0f);
        pathInstancePath.lineTo(23.0f, 1.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(59.0f, 14.0f);
        pathInstancePath2.cubicTo(59.550797f, 11.291986f, 64.49609f, 11.311896f, 65.0f, 14.0f);
        pathInstancePath2.cubicTo(65.09821f, 17.404175f, 64.91067f, 20.709135f, 65.0f, 24.0f);
        pathInstancePath2.cubicTo(68.60236f, 24.073826f, 72.244705f, 23.884686f, 76.0f, 24.0f);
        pathInstancePath2.cubicTo(77.397285f, 25.348026f, 77.338066f, 28.59326f, 76.0f, 30.0f);
        pathInstancePath2.cubicTo(72.26445f, 30.11633f, 68.612236f, 29.92719f, 65.0f, 30.0f);
        pathInstancePath2.cubicTo(64.91067f, 33.321743f, 65.108086f, 36.65657f, 65.0f, 40.0f);
        pathInstancePath2.cubicTo(64.357895f, 42.699074f, 59.540924f, 42.66921f, 59.0f, 40.0f);
        pathInstancePath2.cubicTo(58.89932f, 36.606796f, 59.106606f, 33.291878f, 59.0f, 30.0f);
        pathInstancePath2.cubicTo(55.40504f, 29.92719f, 51.762695f, 30.11633f, 48.0f, 30.0f);
        pathInstancePath2.cubicTo(46.659466f, 28.662943f, 46.56076f, 25.20866f, 48.0f, 24.0f);
        pathInstancePath2.cubicTo(51.81205f, 23.874731f, 55.43465f, 24.073826f, 59.0f, 24.0f);
        pathInstancePath2.cubicTo(59.106606f, 20.709135f, 58.90919f, 17.39422f, 59.0f, 14.0f);
        pathInstancePath2.lineTo(59.0f, 14.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
