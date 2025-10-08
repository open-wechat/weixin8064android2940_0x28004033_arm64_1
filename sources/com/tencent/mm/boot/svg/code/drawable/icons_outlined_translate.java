package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_translate extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(3.6f, 27.6f);
        pathInstancePath.lineTo(3.6f, 56.4f);
        pathInstancePath.lineTo(32.4f, 56.4f);
        pathInstancePath.lineTo(32.4f, 27.6f);
        pathInstancePath.lineTo(3.6f, 27.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(24.0f, 24.0f);
        pathInstancePath.lineTo(24.0f, 3.0074198f);
        pathInstancePath.cubicTo(24.0f, 1.3672829f, 25.346468f, 0.0f, 27.00742f, 0.0f);
        pathInstancePath.lineTo(56.99258f, 0.0f);
        pathInstancePath.cubicTo(58.632717f, 0.0f, 60.0f, 1.3464677f, 60.0f, 3.0074198f);
        pathInstancePath.lineTo(60.0f, 32.99258f);
        pathInstancePath.cubicTo(60.0f, 34.632717f, 58.653534f, 36.0f, 56.99258f, 36.0f);
        pathInstancePath.lineTo(36.0f, 36.0f);
        pathInstancePath.lineTo(36.0f, 56.99258f);
        pathInstancePath.cubicTo(36.0f, 58.632717f, 34.653534f, 60.0f, 32.99258f, 60.0f);
        pathInstancePath.lineTo(3.0074198f, 60.0f);
        pathInstancePath.cubicTo(1.3672829f, 60.0f, 0.0f, 58.653534f, 0.0f, 56.99258f);
        pathInstancePath.lineTo(0.0f, 27.00742f);
        pathInstancePath.cubicTo(0.0f, 25.367283f, 1.3464677f, 24.0f, 3.0074198f, 24.0f);
        pathInstancePath.lineTo(24.0f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(27.6f, 24.0f);
        pathInstancePath.lineTo(32.99258f, 24.0f);
        pathInstancePath.cubicTo(34.632717f, 24.0f, 36.0f, 25.346468f, 36.0f, 27.00742f);
        pathInstancePath.lineTo(36.0f, 32.4f);
        pathInstancePath.lineTo(56.4f, 32.4f);
        pathInstancePath.lineTo(56.4f, 3.6f);
        pathInstancePath.lineTo(27.6f, 3.6f);
        pathInstancePath.lineTo(27.6f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.83499f, 38.09066f);
        pathInstancePath.lineTo(14.341711f, 38.09066f);
        pathInstancePath.cubicTo(15.188661f, 40.08859f, 16.339643f, 41.869354f, 17.794659f, 43.41124f);
        pathInstancePath.cubicTo(19.075941f, 41.934505f, 20.096622f, 40.175457f, 20.83499f, 38.09066f);
        pathInstancePath.close();
        pathInstancePath.moveTo(27.675734f, 38.09066f);
        pathInstancePath.lineTo(24.396519f, 38.09066f);
        pathInstancePath.cubicTo(23.375837f, 41.044125f, 21.985971f, 43.498104f, 20.205206f, 45.517754f);
        pathInstancePath.cubicTo(22.376871f, 47.081352f, 25.004585f, 48.232334f, 28.1535f, 48.927265f);
        pathInstancePath.cubicTo(27.436852f, 49.6222f, 26.503035f, 51.012066f, 26.025269f, 51.88073f);
        pathInstancePath.cubicTo(22.680904f, 51.012066f, 19.966324f, 49.665634f, 17.729507f, 47.86315f);
        pathInstancePath.cubicTo(15.362393f, 49.73078f, 12.495796f, 51.09893f, 9.064565f, 52.054462f);
        pathInstancePath.cubicTo(8.717099f, 51.29438f, 7.761566f, 49.81765f, 7.1535f, 49.079285f);
        pathInstancePath.cubicTo(10.476148f, 48.340916f, 13.190728f, 47.21165f, 15.38411f, 45.604618f);
        pathInstancePath.cubicTo(13.581628f, 43.51982f, 12.191763f, 41.022408f, 11.062497f, 38.09066f);
        pathInstancePath.lineTo(7.631266f, 38.09066f);
        pathInstancePath.lineTo(7.631266f, 35.006893f);
        pathInstancePath.lineTo(16.578526f, 35.006893f);
        pathInstancePath.cubicTo(16.361359f, 34.13823f, 15.97046f, 33.030678f, 15.557843f, 32.162014f);
        pathInstancePath.lineTo(18.94564f, 31.163048f);
        pathInstancePath.cubicTo(19.488558f, 32.18373f, 20.096622f, 33.55188f, 20.31379f, 34.463978f);
        pathInstancePath.lineTo(18.55474f, 35.006893f);
        pathInstancePath.lineTo(27.675734f, 35.006893f);
        pathInstancePath.lineTo(27.675734f, 38.09066f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.652344f, 25.910156f);
        pathInstancePath.lineTo(45.36328f, 21.808594f);
        pathInstancePath.lineTo(39.421875f, 21.808594f);
        pathInstancePath.lineTo(38.132812f, 25.910156f);
        pathInstancePath.lineTo(34.5f, 25.910156f);
        pathInstancePath.lineTo(40.371094f, 9.0f);
        pathInstancePath.lineTo(44.53125f, 9.0f);
        pathInstancePath.lineTo(50.414062f, 25.910156f);
        pathInstancePath.lineTo(46.652344f, 25.910156f);
        pathInstancePath.close();
        pathInstancePath.moveTo(42.351562f, 12.234375f);
        pathInstancePath.lineTo(40.183594f, 19.160156f);
        pathInstancePath.lineTo(44.601562f, 19.160156f);
        pathInstancePath.lineTo(42.433594f, 12.234375f);
        pathInstancePath.lineTo(42.351562f, 12.234375f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
