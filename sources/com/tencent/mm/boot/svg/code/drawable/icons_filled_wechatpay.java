package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_wechatpay extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(21.820826f, 34.15849f);
            pathInstancePath.cubicTo(21.549904f, 34.29667f, 21.24491f, 34.378048f, 20.921633f, 34.378048f);
            pathInstancePath.cubicTo(20.171196f, 34.378048f, 19.518824f, 33.956734f, 19.176432f, 33.334515f);
            pathInstancePath.lineTo(19.045958f, 33.042904f);
            pathInstancePath.lineTo(13.583479f, 20.817225f);
            pathInstancePath.cubicTo(13.524474f, 20.684134f, 13.487908f, 20.533241f, 13.487908f, 20.386587f);
            pathInstancePath.cubicTo(13.487908f, 19.823708f, 13.935843f, 19.36764f, 14.4876585f, 19.36764f);
            pathInstancePath.cubicTo(14.713704f, 19.36764f, 14.918973f, 19.443087f, 15.086844f, 19.570242f);
            pathInstancePath.lineTo(21.531622f, 24.250452f);
            pathInstancePath.cubicTo(22.001163f, 24.564104f, 22.565445f, 24.748905f, 23.170448f, 24.748905f);
            pathInstancePath.cubicTo(23.530293f, 24.748905f, 23.875177f, 24.681087f, 24.19513f, 24.561562f);
            pathInstancePath.lineTo(54.50428f, 10.802374f);
            pathInstancePath.cubicTo(49.07172f, 4.2699175f, 40.123825f, 0.0f, 29.999168f, 0.0f);
            pathInstancePath.cubicTo(13.429735f, 0.0f, 0.0f, 11.417811f, 0.0f, 25.50252f);
            pathInstancePath.cubicTo(0.0f, 33.186165f, 4.039724f, 40.104332f, 10.36483f, 44.779453f);
            pathInstancePath.cubicTo(10.872601f, 45.14821f, 11.204188f, 45.754322f, 11.204188f, 46.440968f);
            pathInstancePath.cubicTo(11.204188f, 46.66815f, 11.158481f, 46.8733f, 11.098645f, 47.090313f);
            pathInstancePath.cubicTo(10.594199f, 49.01292f, 9.785589f, 52.090107f, 9.748193f, 52.235065f);
            pathInstancePath.cubicTo(9.685033f, 52.474968f, 9.586138f, 52.727585f, 9.586138f, 52.981052f);
            pathInstancePath.cubicTo(9.586138f, 53.543083f, 10.033242f, 54.0f, 10.587551f, 54.0f);
            pathInstancePath.cubicTo(10.803623f, 54.0f, 10.980637f, 53.91777f, 11.164298f, 53.81096f);
            pathInstancePath.lineTo(17.73207f, 49.94201f);
            pathInstancePath.cubicTo(18.225712f, 49.651245f, 18.748442f, 49.47153f, 19.32519f, 49.47153f);
            pathInstancePath.cubicTo(19.631845f, 49.47153f, 19.92853f, 49.51985f, 20.20693f, 49.607166f);
            pathInstancePath.cubicTo(23.271006f, 50.505737f, 26.576914f, 51.00504f, 29.999168f, 51.00504f);
            pathInstancePath.cubicTo(46.567772f, 51.00504f, 60.0f, 39.587227f, 60.0f, 25.50252f);
            pathInstancePath.cubicTo(60.0f, 21.237688f, 58.760906f, 17.219542f, 56.5819f, 13.686284f);
            pathInstancePath.lineTo(22.040222f, 34.02879f);
            pathInstancePath.lineTo(21.820826f, 34.15849f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
