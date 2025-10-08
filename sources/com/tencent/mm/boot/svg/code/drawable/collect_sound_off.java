package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class collect_sound_off extends c {
    private final int width = 62;
    private final int height = 62;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 62;
        }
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setStrokeWidth(1.0f);
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setStrokeWidth(3.0f);
            canvas.save();
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 11.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
            paintInstancePaint5.setColor(-11711155);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(11.007507f, 11.458933f);
            pathInstancePath.cubicTo(12.887484f, 9.4437065f, 15.622662f, 7.9247327f, 18.017488f, 7.3999724f);
            pathInstancePath.lineTo(20.244202f, 6.9120493f);
            pathInstancePath.lineTo(18.915043f, 5.060115f);
            pathInstancePath.cubicTo(18.642044f, 4.679744f, 18.492981f, 4.2231226f, 18.492981f, 3.7391305f);
            pathInstancePath.cubicTo(18.492981f, 2.4983008f, 19.479156f, 1.5f, 20.686369f, 1.5f);
            pathInstancePath.cubicTo(21.893581f, 1.5f, 22.879757f, 2.4983008f, 22.879757f, 3.7391305f);
            pathInstancePath.cubicTo(22.879757f, 4.2231226f, 22.730694f, 4.679744f, 22.457695f, 5.060115f);
            pathInstancePath.lineTo(21.128536f, 6.9120493f);
            pathInstancePath.lineTo(23.355251f, 7.3999724f);
            pathInstancePath.cubicTo(29.377106f, 8.719497f, 33.48841f, 13.843313f, 33.95838f, 24.302568f);
            pathInstancePath.cubicTo(33.769905f, 28.412003f, 34.089592f, 31.934727f, 34.821133f, 34.91406f);
            pathInstancePath.lineTo(28.334389f, 28.619492f);
            pathInstancePath.cubicTo(28.294184f, 28.580555f, 28.294184f, 28.580555f, 28.10701f, 28.399086f);
            pathInstancePath.cubicTo(27.850748f, 28.150501f, 27.707758f, 28.011713f, 27.466179f, 27.777033f);
            pathInstancePath.cubicTo(26.775806f, 27.106375f, 26.006472f, 26.357574f, 25.177935f, 25.549345f);
            pathInstancePath.cubicTo(22.810862f, 23.240292f, 20.44387f, 20.917908f, 18.235228f, 18.732124f);
            pathInstancePath.cubicTo(18.06544f, 18.564066f, 18.06544f, 18.564066f, 17.895714f, 18.39596f);
            pathInstancePath.cubicTo(15.029206f, 15.556324f, 12.680043f, 13.193508f, 11.007507f, 11.458933f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
            paintInstancePaint6.setColor(-11711155);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(1.5f, 42.5f);
            pathInstancePath2.lineTo(1.5f, 41.82444f);
            pathInstancePath2.cubicTo(1.6038995f, 41.74702f, 1.7123853f, 41.662033f, 1.8249147f, 41.56911f);
            pathInstancePath2.cubicTo(2.5979338f, 40.930805f, 3.3558638f, 40.07715f, 4.0502887f, 38.98194f);
            pathInstancePath2.cubicTo(6.195145f, 35.59919f, 7.3330913f, 30.618256f, 7.0150514f, 23.757542f);
            pathInstancePath2.cubicTo(7.107518f, 21.681265f, 7.2452464f, 20.08475f, 7.466496f, 18.886692f);
            pathInstancePath2.cubicTo(14.1708975f, 26.23253f, 20.274372f, 32.6139f, 25.684317f, 38.023556f);
            pathInstancePath2.cubicTo(27.371628f, 39.710777f, 28.891684f, 41.203136f, 30.23632f, 42.5f);
            pathInstancePath2.lineTo(1.5f, 42.5f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint6);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint4, looper);
            paintInstancePaint7.setColor(-11776948);
            paintInstancePaint7.setStrokeCap(Paint.Cap.ROUND);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(5.3454547f, 6.3454547f);
            pathInstancePath3.lineTo(42.115005f, 43.115005f);
            canvas.drawPath(pathInstancePath3, paintInstancePaint7);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
