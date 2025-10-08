package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icon_video_playlist extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
        paintInstancePaint3.setColor(-1946157056);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 1.666667f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.666667f, 1.6666666f);
        pathInstancePath.cubicTo(11.403047f, 1.6666666f, 12.0f, 2.2636204f, 12.0f, 3.0f);
        pathInstancePath.lineTo(12.0f, 11.666667f);
        pathInstancePath.cubicTo(12.0f, 12.403047f, 11.403047f, 13.0f, 10.666667f, 13.0f);
        pathInstancePath.lineTo(1.3333334f, 13.0f);
        pathInstancePath.cubicTo(0.5969537f, 13.0f, 0.0f, 12.403047f, 0.0f, 11.666667f);
        pathInstancePath.lineTo(0.0f, 3.0f);
        pathInstancePath.cubicTo(0.0f, 2.2636204f, 0.5969537f, 1.6666666f, 1.3333334f, 1.6666666f);
        pathInstancePath.lineTo(10.666667f, 1.6666666f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.666667f, 2.4666667f);
        pathInstancePath.lineTo(1.3333334f, 2.4666667f);
        pathInstancePath.cubicTo(1.0614393f, 2.4666667f, 0.83706564f, 2.6701255f, 0.8041554f, 2.9330997f);
        pathInstancePath.lineTo(0.8f, 3.0f);
        pathInstancePath.lineTo(0.8f, 11.666667f);
        pathInstancePath.cubicTo(0.8f, 11.9385605f, 1.0034587f, 12.162934f, 1.2664331f, 12.195845f);
        pathInstancePath.lineTo(1.3333334f, 12.2f);
        pathInstancePath.lineTo(10.666667f, 12.2f);
        pathInstancePath.cubicTo(10.9385605f, 12.2f, 11.162934f, 11.996541f, 11.195845f, 11.733567f);
        pathInstancePath.lineTo(11.2f, 11.666667f);
        pathInstancePath.lineTo(11.2f, 3.0f);
        pathInstancePath.cubicTo(11.2f, 2.728106f, 10.996541f, 2.5037322f, 10.733567f, 2.470822f);
        pathInstancePath.lineTo(10.666667f, 2.4666667f);
        pathInstancePath.close();
        pathInstancePath.moveTo(5.0f, 4.9561725f);
        pathInstancePath.cubicTo(5.0658083f, 4.9561725f, 5.130144f, 4.9756517f, 5.1849003f, 5.0121555f);
        pathInstancePath.lineTo(8.250642f, 7.055983f);
        pathInstancePath.cubicTo(8.403818f, 7.1581006f, 8.4452095f, 7.365057f, 8.343092f, 7.5182333f);
        pathInstancePath.cubicTo(8.31868f, 7.554851f, 8.287259f, 7.586272f, 8.250642f, 7.6106834f);
        pathInstancePath.lineTo(5.1849003f, 9.654511f);
        pathInstancePath.cubicTo(5.031724f, 9.756629f, 4.8247676f, 9.715238f, 4.72265f, 9.562061f);
        pathInstancePath.cubicTo(4.686146f, 9.507305f, 4.6666665f, 9.442969f, 4.6666665f, 9.377161f);
        pathInstancePath.lineTo(4.6666665f, 5.2895055f);
        pathInstancePath.cubicTo(4.6666665f, 5.1054106f, 4.815905f, 4.9561725f, 5.0f, 4.9561725f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.266666f, 4.440892E-16f);
        pathInstancePath.cubicTo(10.48758f, 4.440892E-16f, 10.666667f, 0.1790861f, 10.666667f, 0.4f);
        pathInstancePath.cubicTo(10.666667f, 0.6209139f, 10.48758f, 0.8f, 10.266666f, 0.8f);
        pathInstancePath.lineTo(1.7333333f, 0.8f);
        pathInstancePath.cubicTo(1.5124195f, 0.8f, 1.3333334f, 0.6209139f, 1.3333334f, 0.4f);
        pathInstancePath.cubicTo(1.3333334f, 0.1790861f, 1.5124195f, 4.440892E-16f, 1.7333333f, 4.440892E-16f);
        pathInstancePath.lineTo(10.266666f, 4.440892E-16f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
