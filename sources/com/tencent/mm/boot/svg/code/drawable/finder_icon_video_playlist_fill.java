package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icon_video_playlist_fill extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-352965);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 1.333333f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(1.5786515f, 2.001095f);
                pathInstancePath.lineTo(10.290743f, 2.0f);
                pathInstancePath.cubicTo(10.885089f, 2.0f, 11.100614f, 2.0618837f, 11.317897f, 2.1780884f);
                pathInstancePath.cubicTo(11.535181f, 2.2942932f, 11.705707f, 2.464819f, 11.821912f, 2.682103f);
                pathInstancePath.cubicTo(11.938116f, 2.899387f, 12.0f, 3.114911f, 12.0f, 3.709257f);
                pathInstancePath.lineTo(12.0f, 11.624077f);
                pathInstancePath.cubicTo(12.0f, 12.218422f, 11.938116f, 12.433947f, 11.821912f, 12.651231f);
                pathInstancePath.cubicTo(11.705707f, 12.868514f, 11.535181f, 13.039041f, 11.317897f, 13.155245f);
                pathInstancePath.cubicTo(11.100614f, 13.27145f, 10.885089f, 13.333333f, 10.290743f, 13.333333f);
                pathInstancePath.lineTo(1.7092568f, 13.333333f);
                pathInstancePath.cubicTo(1.114911f, 13.333333f, 0.8993868f, 13.27145f, 0.68210286f, 13.155245f);
                pathInstancePath.cubicTo(0.46481892f, 13.039041f, 0.2942932f, 12.868514f, 0.17808847f, 12.651231f);
                pathInstancePath.cubicTo(0.07082257f, 12.450661f, 0.009842002f, 12.251591f, 0.0010950856f, 11.754682f);
                pathInstancePath.lineTo(0.0f, 3.709257f);
                pathInstancePath.cubicTo(0.0f, 3.114911f, 0.06188374f, 2.899387f, 0.17808847f, 2.682103f);
                pathInstancePath.cubicTo(0.2942932f, 2.464819f, 0.46481892f, 2.2942932f, 0.68210286f, 2.1780884f);
                pathInstancePath.cubicTo(0.88267267f, 2.0708225f, 1.081743f, 2.009842f, 1.5786515f, 2.001095f);
                pathInstancePath.close();
                pathInstancePath.moveTo(5.0f, 5.2895055f);
                pathInstancePath.cubicTo(4.83636f, 5.2895055f, 4.700261f, 5.4074225f, 4.672037f, 5.562922f);
                pathInstancePath.lineTo(4.6666665f, 5.622839f);
                pathInstancePath.lineTo(4.6666665f, 9.710494f);
                pathInstancePath.cubicTo(4.6666665f, 9.776302f, 4.686146f, 9.840638f, 4.72265f, 9.895394f);
                pathInstancePath.cubicTo(4.813421f, 10.031551f, 4.9870276f, 10.079384f, 5.132067f, 10.016612f);
                pathInstancePath.lineTo(5.1849003f, 9.987844f);
                pathInstancePath.lineTo(8.250642f, 7.944017f);
                pathInstancePath.cubicTo(8.287259f, 7.9196053f, 8.31868f, 7.888184f, 8.343092f, 7.851567f);
                pathInstancePath.cubicTo(8.433863f, 7.71541f, 8.411244f, 7.5367603f, 8.297517f, 7.427021f);
                pathInstancePath.lineTo(8.250642f, 7.3893166f);
                pathInstancePath.lineTo(5.1849003f, 5.345489f);
                pathInstancePath.cubicTo(5.130144f, 5.308985f, 5.0658083f, 5.2895055f, 5.0f, 5.2895055f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.333333f, 0.0f);
                pathInstancePath.cubicTo(10.036242f, 0.0f, 10.61211f, 0.54391855f, 10.66301f, 1.2338251f);
                pathInstancePath.lineTo(10.666667f, 1.3333334f);
                pathInstancePath.lineTo(1.3333334f, 1.3333334f);
                pathInstancePath.cubicTo(1.3333334f, 0.5969537f, 1.930287f, 0.0f, 2.6666667f, 0.0f);
                pathInstancePath.lineTo(9.333333f, 0.0f);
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
