package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_product_gift extends c {
    private final int width = 25;
    private final int height = 25;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 25;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(6.5f, 6.155f);
        pathInstancePath.cubicTo(6.5f, 5.31f, 7.185f, 4.625f, 8.03f, 4.625f);
        pathInstancePath.lineTo(16.97f, 4.625f);
        pathInstancePath.cubicTo(17.815f, 4.625f, 18.5f, 5.31f, 18.5f, 6.155f);
        pathInstancePath.lineTo(18.5f, 18.845f);
        pathInstancePath.cubicTo(18.5f, 19.69f, 17.815f, 20.375f, 16.97f, 20.375f);
        pathInstancePath.lineTo(8.03f, 20.375f);
        pathInstancePath.cubicTo(7.185f, 20.375f, 6.5f, 19.69f, 6.5f, 18.845f);
        pathInstancePath.lineTo(6.5f, 6.155f);
        pathInstancePath.close();
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint5 = c.instancePaint(looper);
        paintInstancePaint5.setFlags(385);
        paintInstancePaint5.setStyle(Paint.Style.STROKE);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.0f);
        paintInstancePaint5.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint5.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint5.setStrokeMiter(4.0f);
        paintInstancePaint5.setPathEffect(null);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 12.5f, 3.76367f, 15.0009f, 21.1849f, new int[]{-15252862, -15583896}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-2112620);
        paintInstancePaint6.setColor(-2112620);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(15.0656f, 11.8624f);
        pathInstancePath2.cubicTo(15.0656f, 12.2476f, 14.7452f, 12.5356f, 14.4572f, 12.5356f);
        pathInstancePath2.lineTo(13.124f, 12.5356f);
        pathInstancePath2.cubicTo(13.5236f, 11.8696f, 14.0024f, 11.1904f, 14.4572f, 11.1904f);
        pathInstancePath2.cubicTo(14.744f, 11.1904f, 15.0656f, 11.4784f, 15.0656f, 11.8636f);
        pathInstancePath2.lineTo(15.0656f, 11.8624f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(10.5416f, 11.1892f);
        pathInstancePath2.cubicTo(10.2548f, 11.1892f, 9.9332f, 11.4772f, 9.9332f, 11.8624f);
        pathInstancePath2.cubicTo(9.9332f, 12.2476f, 10.2536f, 12.5356f, 10.5416f, 12.5356f);
        pathInstancePath2.lineTo(11.8748f, 12.5356f);
        pathInstancePath2.cubicTo(11.4752f, 11.8696f, 10.9964f, 11.1904f, 10.5416f, 11.1904f);
        pathInstancePath2.lineTo(10.5416f, 11.1892f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(6.5f, 13.2544f);
        pathInstancePath2.lineTo(9.32f, 13.2544f);
        pathInstancePath2.cubicTo(9.0524f, 13.0684f, 8.8244f, 12.8212f, 8.6732f, 12.5344f);
        pathInstancePath2.lineTo(6.5f, 12.5344f);
        pathInstancePath2.lineTo(6.5f, 13.2544f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(18.5f, 12.5344f);
        pathInstancePath2.lineTo(16.3268f, 12.5344f);
        pathInstancePath2.cubicTo(16.1756f, 12.8212f, 15.9476f, 13.0684f, 15.68f, 13.2544f);
        pathInstancePath2.lineTo(18.5f, 13.2544f);
        pathInstancePath2.lineTo(18.5f, 12.5344f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(15.7856f, 11.8624f);
        pathInstancePath2.cubicTo(15.7856f, 11.1076f, 15.1772f, 10.4692f, 14.4572f, 10.4692f);
        pathInstancePath2.cubicTo(13.6244f, 10.4692f, 13.0208f, 11.3008f, 12.4988f, 12.178f);
        pathInstancePath2.cubicTo(11.9768f, 11.3008f, 11.3732f, 10.4692f, 10.5404f, 10.4692f);
        pathInstancePath2.cubicTo(9.8204f, 10.4692f, 9.212f, 11.1076f, 9.212f, 11.8624f);
        pathInstancePath2.cubicTo(9.212f, 12.6172f, 9.8204f, 13.2556f, 10.5404f, 13.2556f);
        pathInstancePath2.lineTo(11.858f, 13.2556f);
        pathInstancePath2.cubicTo(11.246f, 14.182f, 10.4468f, 14.9704f, 9.5156f, 15.5548f);
        pathInstancePath2.lineTo(9.8984f, 16.1644f);
        pathInstancePath2.cubicTo(10.9364f, 15.5128f, 11.8256f, 14.6308f, 12.5f, 13.594f);
        pathInstancePath2.cubicTo(13.1732f, 14.6308f, 14.0624f, 15.5128f, 15.1016f, 16.1644f);
        pathInstancePath2.lineTo(15.4844f, 15.5548f);
        pathInstancePath2.cubicTo(14.5532f, 14.9704f, 13.754f, 14.1808f, 13.142f, 13.2556f);
        pathInstancePath2.lineTo(14.4584f, 13.2556f);
        pathInstancePath2.cubicTo(15.1784f, 13.2556f, 15.7868f, 12.6172f, 15.7868f, 11.8624f);
        pathInstancePath2.lineTo(15.7856f, 11.8624f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
