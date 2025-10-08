package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_icon_epub extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 24.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-9061376);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(48.705883f, 0.0f);
        pathInstancePath.lineTo(72.0f, 23.466667f);
        pathInstancePath.lineTo(72.0f, 92.8f);
        pathInstancePath.cubicTo(72.0f, 94.567314f, 70.57784f, 96.0f, 68.82353f, 96.0f);
        pathInstancePath.lineTo(3.1764705f, 96.0f);
        pathInstancePath.cubicTo(1.4221543f, 96.0f, 0.0f, 94.567314f, 0.0f, 92.8f);
        pathInstancePath.lineTo(0.0f, 3.2f);
        pathInstancePath.cubicTo(0.0f, 1.4326888f, 1.4221543f, 0.0f, 3.1764705f, 0.0f);
        pathInstancePath.lineTo(48.705883f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-10643968);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(72.0f, 23.466667f);
        pathInstancePath2.lineTo(51.88235f, 23.466667f);
        pathInstancePath2.cubicTo(50.128036f, 23.466667f, 48.705883f, 22.033978f, 48.705883f, 20.266666f);
        pathInstancePath2.lineTo(48.705883f, 0.0f);
        pathInstancePath2.lineTo(72.0f, 23.466667f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(47.085407f, 52.03281f);
        pathInstancePath3.lineTo(39.05294f, 43.94084f);
        pathInstancePath3.cubicTo(37.365738f, 42.241146f, 34.62499f, 42.241474f, 32.934345f, 43.94464f);
        pathInstancePath3.lineTo(20.328278f, 56.644085f);
        pathInstancePath3.cubicTo(18.636656f, 58.34824f, 18.635946f, 61.106934f, 20.324509f, 62.808002f);
        pathInstancePath3.lineTo(32.94706f, 75.524055f);
        pathInstancePath3.cubicTo(34.634262f, 77.223755f, 37.37501f, 77.22343f, 39.065655f, 75.520256f);
        pathInstancePath3.lineTo(51.671722f, 62.820812f);
        pathInstancePath3.cubicTo(53.363346f, 61.116657f, 53.36405f, 58.357964f, 51.67549f, 56.656895f);
        pathInstancePath3.lineTo(51.291756f, 56.270317f);
        pathInstancePath3.lineTo(36.00365f, 71.67167f);
        pathInstancePath3.lineTo(33.900475f, 69.55291f);
        pathInstancePath3.lineTo(26.252567f, 61.84835f);
        pathInstancePath3.lineTo(24.149393f, 59.7296f);
        pathInstancePath3.lineTo(35.997993f, 47.793232f);
        pathInstancePath3.lineTo(40.20434f, 52.03074f);
        pathInstancePath3.lineTo(32.560085f, 59.73162f);
        pathInstancePath3.lineTo(36.001644f, 63.198673f);
        pathInstancePath3.lineTo(47.085407f, 52.03281f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
