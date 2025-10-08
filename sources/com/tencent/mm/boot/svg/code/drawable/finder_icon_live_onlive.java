package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icon_live_onlive extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 10.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.5f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(25.65f, 0.0f);
        pathInstancePath.cubicTo(27.647215f, 0.0f, 29.279764f, 1.3271298f, 29.393654f, 3.0004983f);
        pathInstancePath.lineTo(29.4f, 3.0f);
        pathInstancePath.lineTo(29.4f, 42.0f);
        pathInstancePath.cubicTo(29.397865f, 42.062374f, 29.4f, 42.124725f, 29.4f, 42.1875f);
        pathInstancePath.cubicTo(29.4f, 43.947906f, 27.721067f, 45.375f, 25.65f, 45.375f);
        pathInstancePath.cubicTo(23.578932f, 45.375f, 21.9f, 43.947906f, 21.9f, 42.1875f);
        pathInstancePath.cubicTo(21.9f, 42.124725f, 21.902136f, 42.062374f, 21.906345f, 42.0005f);
        pathInstancePath.lineTo(21.9f, 42.0f);
        pathInstancePath.lineTo(21.9f, 3.0f);
        pathInstancePath.cubicTo(22.020237f, 1.3271298f, 23.652784f, 0.0f, 25.65f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(45.75f, 6.0f);
        pathInstancePath2.cubicTo(47.747215f, 6.0f, 49.379765f, 7.32713f, 49.493652f, 9.000499f);
        pathInstancePath2.lineTo(49.5f, 9.0f);
        pathInstancePath2.lineTo(49.5f, 36.0f);
        pathInstancePath2.cubicTo(49.497864f, 36.062374f, 49.5f, 36.124725f, 49.5f, 36.1875f);
        pathInstancePath2.cubicTo(49.5f, 37.947906f, 47.821068f, 39.375f, 45.75f, 39.375f);
        pathInstancePath2.cubicTo(43.678932f, 39.375f, 42.0f, 37.947906f, 42.0f, 36.1875f);
        pathInstancePath2.cubicTo(42.0f, 36.124725f, 42.002136f, 36.062374f, 42.006348f, 36.0005f);
        pathInstancePath2.lineTo(42.0f, 36.0f);
        pathInstancePath2.lineTo(42.0f, 9.0f);
        pathInstancePath2.cubicTo(42.120235f, 7.32713f, 43.752785f, 6.0f, 45.75f, 6.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(5.25f, 6.0f);
        pathInstancePath3.cubicTo(7.2472157f, 6.0f, 8.879764f, 7.32713f, 8.993653f, 9.000499f);
        pathInstancePath3.lineTo(9.0f, 9.0f);
        pathInstancePath3.lineTo(9.0f, 36.0f);
        pathInstancePath3.cubicTo(8.997865f, 36.062374f, 9.0f, 36.124725f, 9.0f, 36.1875f);
        pathInstancePath3.cubicTo(9.0f, 37.947906f, 7.321068f, 39.375f, 5.25f, 39.375f);
        pathInstancePath3.cubicTo(3.1789322f, 39.375f, 1.5f, 37.947906f, 1.5f, 36.1875f);
        pathInstancePath3.cubicTo(1.5f, 36.124725f, 1.5021349f, 36.062374f, 1.5063462f, 36.0005f);
        pathInstancePath3.lineTo(1.5f, 36.0f);
        pathInstancePath3.lineTo(1.5f, 9.0f);
        pathInstancePath3.cubicTo(1.6202364f, 7.32713f, 3.2527843f, 6.0f, 5.25f, 6.0f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(5.25f, 48.0f);
        pathInstancePath4.cubicTo(8.149495f, 48.0f, 10.5f, 49.997932f, 10.5f, 52.4625f);
        pathInstancePath4.cubicTo(10.5f, 54.92707f, 8.149495f, 56.925003f, 5.25f, 56.925003f);
        pathInstancePath4.cubicTo(2.3505049f, 56.925003f, 0.0f, 54.92707f, 0.0f, 52.4625f);
        pathInstancePath4.cubicTo(0.0f, 49.997932f, 2.3505049f, 48.0f, 5.25f, 48.0f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
