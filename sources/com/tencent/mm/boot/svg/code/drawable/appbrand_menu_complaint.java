package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class appbrand_menu_complaint extends c {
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
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 5.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(30.995142f, 4.200261f);
                pathInstancePath.lineTo(4.2348604f, 50.562687f);
                pathInstancePath.lineTo(57.764397f, 50.5582f);
                pathInstancePath.lineTo(30.995142f, 4.200261f);
                pathInstancePath.close();
                pathInstancePath.moveTo(3.1959684f, 54.162773f);
                pathInstancePath.cubicTo(1.5391141f, 54.162773f, 0.19571695f, 52.819878f, 0.19571695f, 51.163025f);
                pathInstancePath.cubicTo(0.19571695f, 50.636444f, 0.33423185f, 50.11913f, 0.59746903f, 49.66307f);
                pathInstancePath.lineTo(28.396782f, 1.5005151f);
                pathInstancePath.cubicTo(29.225044f, 0.06554246f, 31.05976f, -0.42629305f, 32.49473f, 0.40196982f);
                pathInstancePath.cubicTo(32.950855f, 0.6652439f, 33.32964f, 1.0439538f, 33.593f, 1.5000292f);
                pathInstancePath.lineTo(61.40163f, 49.657925f);
                pathInstancePath.cubicTo(62.230164f, 51.092743f, 61.73867f, 52.927547f, 60.303852f, 53.75608f);
                pathInstancePath.cubicTo(59.847824f, 54.019413f, 59.330513f, 54.15807f, 58.803913f, 54.15811f);
                pathInstancePath.lineTo(3.1959684f, 54.162773f);
                pathInstancePath.close();
                pathInstancePath.moveTo(29.117676f, 20.862305f);
                pathInstancePath.lineTo(32.882324f, 20.862305f);
                pathInstancePath.lineTo(32.589355f, 35.027344f);
                pathInstancePath.lineTo(29.410645f, 35.027344f);
                pathInstancePath.lineTo(29.117676f, 20.862305f);
                pathInstancePath.close();
                pathInstancePath.moveTo(30.992676f, 42.29297f);
                pathInstancePath.cubicTo(29.806152f, 42.29297f, 28.868652f, 41.370117f, 28.868652f, 40.21289f);
                pathInstancePath.cubicTo(28.868652f, 39.055664f, 29.806152f, 38.14746f, 30.992676f, 38.14746f);
                pathInstancePath.cubicTo(32.193848f, 38.14746f, 33.131348f, 39.055664f, 33.131348f, 40.21289f);
                pathInstancePath.cubicTo(33.131348f, 41.370117f, 32.193848f, 42.29297f, 30.992676f, 42.29297f);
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
