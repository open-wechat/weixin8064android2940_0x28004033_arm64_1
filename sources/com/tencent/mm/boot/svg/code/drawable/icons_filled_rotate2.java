package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_rotate2 extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 3.0f, 0.0f, 0.0f, 0.0f, 3.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(looper);
        paintInstancePaint3.setFlags(385);
        paintInstancePaint3.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.STROKE);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(1.0f);
        paintInstancePaint4.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint4.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint4.setStrokeMiter(4.0f);
        paintInstancePaint4.setPathEffect(null);
        Path pathInstancePath = c.instancePath(looper);
        c.instancePaint(paintInstancePaint3, looper).setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(18.0f, 0.0f);
        pathInstancePath2.lineTo(18.0f, 18.0f);
        pathInstancePath2.lineTo(0.0f, 18.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        WeChatSVGRenderC2Java.addPath(pathInstancePath, matrixInstanceMatrix, pathInstancePath2, true);
        canvas.clipPath(pathInstancePath);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(8.91888f, 17.9539f);
        pathInstancePath3.lineTo(9.68854f, 19.287f);
        pathInstancePath3.lineTo(8.38951f, 20.037f);
        pathInstancePath3.lineTo(6.34585f, 16.4973f);
        pathInstancePath3.cubicTo(6.2423f, 16.318f, 6.30375f, 16.0886f, 6.48311f, 15.9851f);
        pathInstancePath3.lineTo(10.0228f, 13.9414f);
        pathInstancePath3.lineTo(10.7728f, 15.2404f);
        pathInstancePath3.lineTo(8.96543f, 16.2839f);
        pathInstancePath3.cubicTo(10.9873f, 17.5217f, 13.6656f, 17.2655f, 15.4158f, 15.5154f);
        pathInstancePath3.cubicTo(16.3283f, 14.6028f, 16.8342f, 13.4397f, 16.9347f, 12.2473f);
        pathInstancePath3.lineTo(18.4294f, 12.3733f);
        pathInstancePath3.cubicTo(18.3002f, 13.9056f, 17.6487f, 15.4037f, 16.4764f, 16.576f);
        pathInstancePath3.cubicTo(14.4328f, 18.6196f, 11.4049f, 19.0789f, 8.91888f, 17.9539f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(15.0364f, 7.71241f);
        pathInstancePath3.cubicTo(13.0145f, 6.47462f, 10.3361f, 6.73079f, 8.58594f, 8.48094f);
        pathInstancePath3.cubicTo(7.67337f, 9.39351f, 7.16752f, 10.5566f, 7.06695f, 11.749f);
        pathInstancePath3.lineTo(5.57225f, 11.623f);
        pathInstancePath3.cubicTo(5.70148f, 10.0907f, 6.35297f, 8.59259f, 7.52528f, 7.42028f);
        pathInstancePath3.cubicTo(9.56892f, 5.37664f, 12.597f, 4.91737f, 15.0831f, 6.04248f);
        pathInstancePath3.lineTo(14.3133f, 4.70927f);
        pathInstancePath3.lineTo(15.6124f, 3.95927f);
        pathInstancePath3.lineTo(17.656f, 7.49898f);
        pathInstancePath3.cubicTo(17.7596f, 7.67834f, 17.6981f, 7.90769f, 17.5188f, 8.01124f);
        pathInstancePath3.lineTo(13.9791f, 10.0549f);
        pathInstancePath3.lineTo(13.2291f, 8.75586f);
        pathInstancePath3.lineTo(15.0364f, 7.71241f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-1);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(13.5f, 12.0f);
        pathInstancePath4.cubicTo(13.5f, 12.8284f, 12.8284f, 13.5f, 12.0f, 13.5f);
        pathInstancePath4.cubicTo(11.1716f, 13.5f, 10.5f, 12.8284f, 10.5f, 12.0f);
        pathInstancePath4.cubicTo(10.5f, 11.1716f, 11.1716f, 10.5f, 12.0f, 10.5f);
        pathInstancePath4.cubicTo(12.8284f, 10.5f, 13.5f, 11.1716f, 13.5f, 12.0f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
