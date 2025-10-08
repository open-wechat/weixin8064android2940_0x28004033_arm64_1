package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class room_manager_icon extends c {
    private final int width = 100;
    private final int height = 100;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 100;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-15028967);
        paintInstancePaint4.setStrokeWidth(1.96f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(49.0f, 0.97999954f);
        pathInstancePath.cubicTo(75.52071f, 0.97999954f, 97.020004f, 22.479284f, 97.020004f, 49.0f);
        pathInstancePath.cubicTo(97.020004f, 75.52071f, 75.52071f, 97.020004f, 49.0f, 97.020004f);
        pathInstancePath.cubicTo(22.479284f, 97.020004f, 0.97999954f, 75.52071f, 0.97999954f, 49.0f);
        pathInstancePath.cubicTo(0.97999954f, 22.479284f, 22.479284f, 0.97999954f, 49.0f, 0.97999954f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-15028967);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(45.596504f, 87.3795f);
        pathInstancePath2.cubicTo(45.311245f, 88.29637f, 45.56067f, 89.657684f, 46.151157f, 90.41694f);
        pathInstancePath2.lineTo(47.928844f, 92.7027f);
        pathInstancePath2.cubicTo(48.520428f, 93.46336f, 49.480667f, 93.46195f, 50.071156f, 92.7027f);
        pathInstancePath2.lineTo(51.848843f, 90.41694f);
        pathInstancePath2.cubicTo(52.440426f, 89.65628f, 52.686527f, 88.28921f, 52.403496f, 87.3795f);
        pathInstancePath2.lineTo(49.516502f, 78.100136f);
        pathInstancePath2.cubicTo(49.231247f, 77.18327f, 48.766525f, 77.19043f, 48.483498f, 78.100136f);
        pathInstancePath2.lineTo(45.596504f, 87.3795f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-15028967);
        paintInstancePaint6.setStrokeWidth(1.96f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(78.48931f, 86.901474f);
        pathInstancePath3.cubicTo(78.21859f, 86.711105f, 77.946815f, 86.55085f, 77.6791f, 86.42441f);
        pathInstancePath3.lineTo(58.566147f, 77.39736f);
        pathInstancePath3.cubicTo(54.962547f, 75.69538f, 54.140015f, 71.74742f, 56.766563f, 68.75442f);
        pathInstancePath3.lineTo(58.378567f, 66.91751f);
        pathInstancePath3.cubicTo(60.96644f, 63.968586f, 63.106014f, 58.298977f, 63.106014f, 54.3906f);
        pathInstancePath3.lineTo(63.106014f, 48.363018f);
        pathInstancePath3.cubicTo(63.106014f, 40.597996f, 56.79056f, 34.3f, 49.000072f, 34.3f);
        pathInstancePath3.cubicTo(41.207775f, 34.3f, 34.894135f, 40.596203f, 34.894135f, 48.363018f);
        pathInstancePath3.lineTo(34.894135f, 54.3906f);
        pathInstancePath3.cubicTo(34.894135f, 58.2991f, 37.033085f, 63.96649f, 39.621418f, 66.91444f);
        pathInstancePath3.lineTo(41.23342f, 68.75041f);
        pathInstancePath3.cubicTo(43.86102f, 71.74308f, 43.038033f, 75.68944f, 39.43416f, 77.39232f);
        pathInstancePath3.lineTo(20.305996f, 86.43065f);
        pathInstancePath3.cubicTo(20.043016f, 86.55491f, 19.775612f, 86.712585f, 19.508852f, 86.90005f);
        pathInstancePath3.cubicTo(27.86791f, 93.41537f, 38.156105f, 97.02f, 49.0f, 97.02f);
        pathInstancePath3.cubicTo(59.84309f, 97.02f, 70.13057f, 93.41591f, 78.48931f, 86.901474f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
