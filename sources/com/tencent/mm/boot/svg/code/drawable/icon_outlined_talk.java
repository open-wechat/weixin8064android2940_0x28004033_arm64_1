package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_outlined_talk extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(5.716416f, 2.6669786f);
                pathInstancePath.cubicTo(5.709353f, 2.6500275f, 5.701709f, 2.6333249f, 5.693496f, 2.6169f);
                pathInstancePath.cubicTo(5.495905f, 2.2217171f, 5.0153666f, 2.0615377f, 4.6201835f, 2.259129f);
                pathInstancePath.lineTo(1.2f, 3.9692209f);
                pathInstancePath.lineTo(1.2f, 15.436305f);
                pathInstancePath.lineTo(5.1309285f, 17.120989f);
                pathInstancePath.cubicTo(5.189761f, 17.146202f, 5.251407f, 17.164265f, 5.3145447f, 17.174788f);
                pathInstancePath.cubicTo(5.750361f, 17.247423f, 6.162543f, 16.953009f, 6.235179f, 16.51719f);
                pathInstancePath.lineTo(6.9351053f, 12.317634f);
                pathInstancePath.lineTo(9.395764f, 11.497415f);
                pathInstancePath.lineTo(5.716416f, 2.6669786f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.979364f, 12.567792f);
                pathInstancePath.lineTo(8.0f, 13.22758f);
                pathInstancePath.lineTo(7.418852f, 16.71447f);
                pathInstancePath.cubicTo(7.237262f, 17.80401f, 6.2068067f, 18.54005f, 5.1172657f, 18.35846f);
                pathInstancePath.cubicTo(4.9594226f, 18.332153f, 4.8053074f, 18.286997f, 4.658225f, 18.223963f);
                pathInstancePath.lineTo(0.6060807f, 16.48733f);
                pathInstancePath.cubicTo(0.23839685f, 16.32975f, -2.1826096E-11f, 15.968212f, -2.1826096E-11f, 15.568184f);
                pathInstancePath.lineTo(-2.1827873E-11f, 3.845614f);
                pathInstancePath.cubicTo(-2.1827873E-11f, 3.466842f, 0.21400237f, 3.120579f, 0.5527864f, 2.951187f);
                pathInstancePath.lineTo(4.083527f, 1.1858164f);
                pathInstancePath.cubicTo(5.071484f, 0.69183797f, 6.2728305f, 1.0922866f, 6.766809f, 2.0802436f);
                pathInstancePath.cubicTo(6.7873397f, 2.1213057f, 6.806451f, 2.1630626f, 6.824108f, 2.20544f);
                pathInstancePath.lineTo(10.586214f, 11.234493f);
                pathInstancePath.cubicTo(10.798631f, 11.744294f, 10.557553f, 12.329768f, 10.047752f, 12.542186f);
                pathInstancePath.cubicTo(10.025275f, 12.551551f, 10.002464f, 12.560092f, 9.979364f, 12.567792f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.808326f, 15.808326f);
                pathInstancePath.cubicTo(15.076121f, 14.54053f, 15.8f, 12.82909f, 15.8f, 11.0f);
                pathInstancePath.cubicTo(15.8f, 9.17091f, 15.076121f, 7.45947f, 13.808326f, 6.1916738f);
                pathInstancePath.lineTo(14.656855f, 5.343146f);
                pathInstancePath.cubicTo(16.10457f, 6.790861f, 17.0f, 8.790861f, 17.0f, 11.0f);
                pathInstancePath.cubicTo(17.0f, 13.209139f, 16.10457f, 15.209139f, 14.656855f, 16.656855f);
                pathInstancePath.lineTo(13.808326f, 15.808326f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.828427f, 13.828427f);
                pathInstancePath.cubicTo(12.57451f, 13.082344f, 13.0f, 12.076373f, 13.0f, 11.0f);
                pathInstancePath.cubicTo(13.0f, 9.923627f, 12.57451f, 8.917656f, 11.828427f, 8.171573f);
                pathInstancePath.lineTo(12.676955f, 7.323045f);
                pathInstancePath.cubicTo(13.61797f, 8.26406f, 14.2f, 9.564059f, 14.2f, 11.0f);
                pathInstancePath.cubicTo(14.2f, 12.435941f, 13.61797f, 13.73594f, 12.676955f, 14.676955f);
                pathInstancePath.lineTo(11.828427f, 13.828427f);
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
