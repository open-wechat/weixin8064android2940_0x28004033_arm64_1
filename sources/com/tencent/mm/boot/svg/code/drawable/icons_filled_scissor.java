package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_scissor extends c {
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
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.176471f, 28.852942f);
                pathInstancePath.cubicTo(18.90135f, 28.852942f, 24.352942f, 34.30453f, 24.352942f, 41.02941f);
                pathInstancePath.cubicTo(24.352942f, 47.75429f, 18.90135f, 53.205883f, 12.176471f, 53.205883f);
                pathInstancePath.cubicTo(5.4515915f, 53.205883f, 0.0f, 47.75429f, 0.0f, 41.02941f);
                pathInstancePath.cubicTo(0.0f, 34.30453f, 5.4515915f, 28.852942f, 12.176471f, 28.852942f);
                pathInstancePath.close();
                pathInstancePath.moveTo(41.82353f, 28.852942f);
                pathInstancePath.cubicTo(48.54841f, 28.852942f, 54.0f, 34.30453f, 54.0f, 41.02941f);
                pathInstancePath.cubicTo(54.0f, 47.75429f, 48.54841f, 53.205883f, 41.82353f, 53.205883f);
                pathInstancePath.cubicTo(35.09865f, 53.205883f, 29.647058f, 47.75429f, 29.647058f, 41.02941f);
                pathInstancePath.cubicTo(29.647058f, 34.30453f, 35.09865f, 28.852942f, 41.82353f, 28.852942f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.176471f, 34.67647f);
                pathInstancePath.cubicTo(8.667838f, 34.67647f, 5.8235292f, 37.52078f, 5.8235292f, 41.02941f);
                pathInstancePath.cubicTo(5.8235292f, 44.538044f, 8.667838f, 47.382355f, 12.176471f, 47.382355f);
                pathInstancePath.cubicTo(15.685103f, 47.382355f, 18.529411f, 44.538044f, 18.529411f, 41.02941f);
                pathInstancePath.cubicTo(18.529411f, 37.52078f, 15.685103f, 34.67647f, 12.176471f, 34.67647f);
                pathInstancePath.close();
                pathInstancePath.moveTo(41.82353f, 34.67647f);
                pathInstancePath.cubicTo(38.314896f, 34.67647f, 35.47059f, 37.52078f, 35.47059f, 41.02941f);
                pathInstancePath.cubicTo(35.47059f, 44.538044f, 38.314896f, 47.382355f, 41.82353f, 47.382355f);
                pathInstancePath.cubicTo(45.33216f, 47.382355f, 48.17647f, 44.538044f, 48.17647f, 41.02941f);
                pathInstancePath.cubicTo(48.17647f, 37.52078f, 45.33216f, 34.67647f, 41.82353f, 34.67647f);
                pathInstancePath.close();
                pathInstancePath.moveTo(46.466427f, 0.13723381f);
                pathInstancePath.lineTo(46.873055f, 0.5711756f);
                pathInstancePath.cubicTo(49.730167f, 3.8268163f, 49.84112f, 8.65159f, 47.205925f, 12.029105f);
                pathInstancePath.lineTo(46.829556f, 12.480422f);
                pathInstancePath.lineTo(46.466427f, 12.865156f);
                pathInstancePath.lineTo(26.99898f, 32.330177f);
                pathInstancePath.lineTo(7.533961f, 12.865156f);
                pathInstancePath.lineTo(7.170833f, 12.480422f);
                pathInstancePath.cubicTo(4.154855f, 9.093448f, 4.140355f, 3.9748f, 7.1273336f, 0.5711756f);
                pathInstancePath.lineTo(7.533961f, 0.13723381f);
                pathInstancePath.lineTo(26.998922f, 19.604235f);
                pathInstancePath.lineTo(46.466427f, 0.13723381f);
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
