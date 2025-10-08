package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_add_emoji extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 2.333333f, 0.0f, 1.0f, 2.333333f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(11.666667f, 21.933332f);
        pathInstancePath.cubicTo(17.33679f, 21.933332f, 21.933332f, 17.33679f, 21.933332f, 11.666667f);
        pathInstancePath.cubicTo(21.933332f, 5.9965434f, 17.33679f, 1.4f, 11.666667f, 1.4f);
        pathInstancePath.cubicTo(5.9965434f, 1.4f, 1.4f, 5.9965434f, 1.4f, 11.666667f);
        pathInstancePath.cubicTo(1.4f, 17.33679f, 5.9965434f, 21.933332f, 11.666667f, 21.933332f);
        pathInstancePath.close();
        pathInstancePath.moveTo(11.666667f, 23.333334f);
        pathInstancePath.cubicTo(5.223345f, 23.333334f, 0.0f, 18.10999f, 0.0f, 11.666667f);
        pathInstancePath.cubicTo(0.0f, 5.223345f, 5.223345f, 0.0f, 11.666667f, 0.0f);
        pathInstancePath.cubicTo(18.10999f, 0.0f, 23.333334f, 5.223345f, 23.333334f, 11.666667f);
        pathInstancePath.cubicTo(23.333334f, 18.10999f, 18.10999f, 23.333334f, 11.666667f, 23.333334f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(11.666667f, 17.85f);
        pathInstancePath2.cubicTo(14.276042f, 17.85f, 16.468582f, 16.065317f, 17.090242f, 13.65f);
        pathInstancePath2.lineTo(6.243091f, 13.65f);
        pathInstancePath2.cubicTo(6.864751f, 16.065317f, 9.057291f, 17.85f, 11.666667f, 17.85f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(4.6666665f, 12.25f);
        pathInstancePath2.lineTo(18.666666f, 12.25f);
        pathInstancePath2.cubicTo(18.666666f, 16.115993f, 15.53266f, 19.25f, 11.666667f, 19.25f);
        pathInstancePath2.cubicTo(7.8006735f, 19.25f, 4.6666665f, 16.115993f, 4.6666665f, 12.25f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(7.5833335f, 9.916667f);
        pathInstancePath3.cubicTo(6.616835f, 9.916667f, 5.8333335f, 9.133165f, 5.8333335f, 8.166667f);
        pathInstancePath3.cubicTo(5.8333335f, 7.200168f, 6.616835f, 6.4166665f, 7.5833335f, 6.4166665f);
        pathInstancePath3.cubicTo(8.549831f, 6.4166665f, 9.333333f, 7.200168f, 9.333333f, 8.166667f);
        pathInstancePath3.cubicTo(9.333333f, 9.133165f, 8.549831f, 9.916667f, 7.5833335f, 9.916667f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(15.75f, 9.916667f);
        pathInstancePath3.cubicTo(14.783502f, 9.916667f, 14.0f, 9.133165f, 14.0f, 8.166667f);
        pathInstancePath3.cubicTo(14.0f, 7.200168f, 14.783502f, 6.4166665f, 15.75f, 6.4166665f);
        pathInstancePath3.cubicTo(16.716497f, 6.4166665f, 17.5f, 7.200168f, 17.5f, 8.166667f);
        pathInstancePath3.cubicTo(17.5f, 9.133165f, 16.716497f, 9.916667f, 15.75f, 9.916667f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
