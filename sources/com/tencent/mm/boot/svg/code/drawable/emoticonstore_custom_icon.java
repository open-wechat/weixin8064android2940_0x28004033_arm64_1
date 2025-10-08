package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class emoticonstore_custom_icon extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 15.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(48.853916f, 22.935286f);
                pathInstancePath.cubicTo(53.186268f, 18.470255f, 53.135693f, 11.344611f, 48.730064f, 6.9389825f);
                pathInstancePath.cubicTo(44.278088f, 2.4870057f, 37.06001f, 2.4870057f, 32.60803f, 6.9389825f);
                pathInstancePath.cubicTo(32.031235f, 7.515777f, 31.29962f, 8.221499f, 30.409842f, 9.059835f);
                pathInstancePath.lineTo(27.941126f, 11.385826f);
                pathInstancePath.lineTo(25.47241f, 9.059835f);
                pathInstancePath.cubicTo(24.582632f, 8.221499f, 23.851015f, 7.515777f, 23.274221f, 6.9389825f);
                pathInstancePath.cubicTo(18.822245f, 2.4870057f, 11.604163f, 2.4870057f, 7.152186f, 6.9389825f);
                pathInstancePath.cubicTo(2.7466114f, 11.344558f, 2.6957495f, 18.470612f, 6.989021f, 22.897852f);
                pathInstancePath.lineTo(27.940998f, 43.850048f);
                pathInstancePath.lineTo(48.853916f, 22.935286f);
                pathInstancePath.close();
                pathInstancePath.moveTo(4.6066017f, 4.3933983f);
                pathInstancePath.cubicTo(10.464466f, -1.4644661f, 19.96194f, -1.4644661f, 25.819805f, 4.3933983f);
                pathInstancePath.cubicTo(26.368225f, 4.941818f, 27.075333f, 5.623898f, 27.941126f, 6.4396367f);
                pathInstancePath.cubicTo(28.80692f, 5.623898f, 29.514027f, 4.941818f, 30.062447f, 4.3933983f);
                pathInstancePath.cubicTo(35.92031f, -1.4644661f, 45.417786f, -1.4644661f, 51.27565f, 4.3933983f);
                pathInstancePath.cubicTo(57.079025f, 10.196773f, 57.133007f, 19.572361f, 51.4376f, 25.442194f);
                pathInstancePath.lineTo(30.062447f, 46.819805f);
                pathInstancePath.cubicTo(28.890934f, 47.99144f, 26.99144f, 47.99154f, 25.819805f, 46.820026f);
                pathInstancePath.lineTo(4.4434233f, 25.443422f);
                pathInstancePath.cubicTo(-1.2507558f, 19.572361f, -1.1967729f, 10.196773f, 4.6066017f, 4.3933983f);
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
