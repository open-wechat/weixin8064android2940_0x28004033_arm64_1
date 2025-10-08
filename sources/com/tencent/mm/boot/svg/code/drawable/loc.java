package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class loc extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(1275068416);
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(24.19557f, 57.7295f);
                pathInstancePath.cubicTo(24.18903f, 57.723602f, 24.182568f, 57.717976f, 24.176184f, 57.712605f);
                pathInstancePath.lineTo(24.19557f, 57.7295f);
                pathInstancePath.close();
                pathInstancePath.moveTo(24.74051f, 56.90582f);
                pathInstancePath.cubicTo(25.4488f, 56.267334f, 26.24197f, 55.523434f, 27.098534f, 54.683678f);
                pathInstancePath.cubicTo(29.5519f, 52.278442f, 32.006676f, 49.60057f, 34.290497f, 46.73064f);
                pathInstancePath.cubicTo(40.408028f, 39.04313f, 44.13418f, 31.461306f, 44.38646f, 24.719046f);
                pathInstancePath.cubicTo(44.39548f, 24.477993f, 44.4f, 24.23831f, 44.4f, 24.0f);
                pathInstancePath.cubicTo(44.4f, 12.733391f, 35.26661f, 3.6f, 24.0f, 3.6f);
                pathInstancePath.cubicTo(12.733391f, 3.6f, 3.6f, 12.733391f, 3.6f, 24.0f);
                pathInstancePath.cubicTo(3.6f, 24.23831f, 3.6045203f, 24.477993f, 3.6135402f, 24.719046f);
                pathInstancePath.cubicTo(3.8658228f, 31.461306f, 7.591971f, 39.04313f, 13.709501f, 46.73064f);
                pathInstancePath.cubicTo(15.993323f, 49.60057f, 18.4481f, 52.278442f, 20.901466f, 54.683678f);
                pathInstancePath.cubicTo(21.75803f, 55.523434f, 22.5512f, 56.267334f, 23.25949f, 56.90582f);
                pathInstancePath.cubicTo(23.590477f, 57.20419f, 23.840916f, 57.424175f, 24.0f, 57.561043f);
                pathInstancePath.cubicTo(24.159084f, 57.424175f, 24.409523f, 57.20419f, 24.74051f, 56.90582f);
                pathInstancePath.close();
                pathInstancePath.moveTo(21.785156f, 60.40343f);
                pathInstancePath.cubicTo(21.785156f, 60.40343f, 0.0f, 42.054832f, 0.0f, 24.0f);
                pathInstancePath.cubicTo(0.0f, 10.745166f, 10.745166f, 0.0f, 24.0f, 0.0f);
                pathInstancePath.cubicTo(37.254833f, 0.0f, 48.0f, 10.745166f, 48.0f, 24.0f);
                pathInstancePath.cubicTo(48.0f, 42.054832f, 26.214844f, 60.40343f, 26.214844f, 60.40343f);
                pathInstancePath.cubicTo(25.000694f, 61.51806f, 23.00838f, 61.506104f, 21.785156f, 60.40343f);
                pathInstancePath.close();
                pathInstancePath.moveTo(24.0f, 32.4f);
                pathInstancePath.cubicTo(28.639193f, 32.4f, 32.4f, 28.639193f, 32.4f, 24.0f);
                pathInstancePath.cubicTo(32.4f, 19.360807f, 28.639193f, 15.6f, 24.0f, 15.6f);
                pathInstancePath.cubicTo(19.360807f, 15.6f, 15.6f, 19.360807f, 15.6f, 24.0f);
                pathInstancePath.cubicTo(15.6f, 28.639193f, 19.360807f, 32.4f, 24.0f, 32.4f);
                pathInstancePath.close();
                pathInstancePath.moveTo(24.0f, 36.0f);
                pathInstancePath.cubicTo(17.372583f, 36.0f, 12.0f, 30.627417f, 12.0f, 24.0f);
                pathInstancePath.cubicTo(12.0f, 17.372583f, 17.372583f, 12.0f, 24.0f, 12.0f);
                pathInstancePath.cubicTo(30.627417f, 12.0f, 36.0f, 17.372583f, 36.0f, 24.0f);
                pathInstancePath.cubicTo(36.0f, 30.627417f, 30.627417f, 36.0f, 24.0f, 36.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
