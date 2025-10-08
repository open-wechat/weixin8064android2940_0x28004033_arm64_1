package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class invite_friends_by_facebook extends c {
    private final int width = 108;
    private final int height = 108;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 108;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-12889439);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(108.0f, 0.0f);
        pathInstancePath.lineTo(108.0f, 108.0f);
        pathInstancePath.lineTo(0.0f, 108.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 37.0f, 0.0f, 1.0f, 20.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(33.02322f, 0.0123782605f);
        pathInstancePath2.lineTo(22.661959f, 0.0123782605f);
        pathInstancePath2.cubicTo(9.465719f, -0.11790832f, 7.7802663f, 7.9406996f, 7.7802663f, 16.662235f);
        pathInstancePath2.lineTo(7.7802663f, 23.004126f);
        pathInstancePath2.lineTo(1.9549693f, 23.004126f);
        pathInstancePath2.cubicTo(0.8093274f, 22.87384f, -0.12272003f, 23.789677f, 0.01320356f, 24.920105f);
        pathInstancePath2.lineTo(0.01320356f, 36.415977f);
        pathInstancePath2.cubicTo(-0.12272003f, 37.546406f, 0.80932754f, 38.462246f, 1.9549693f, 38.33196f);
        pathInstancePath2.lineTo(7.7802663f, 38.33196f);
        pathInstancePath2.lineTo(7.7802663f, 67.07164f);
        pathInstancePath2.cubicTo(7.659877f, 68.20207f, 8.58804f, 69.117905f, 9.733683f, 68.987625f);
        pathInstancePath2.lineTo(21.597872f, 68.987625f);
        pathInstancePath2.cubicTo(22.743513f, 69.117905f, 23.671677f, 68.20207f, 23.306625f, 67.07164f);
        pathInstancePath2.lineTo(23.314392f, 38.33196f);
        pathInstancePath2.lineTo(33.02322f, 38.33196f);
        pathInstancePath2.cubicTo(34.16886f, 38.462246f, 35.10091f, 37.546406f, 34.964985f, 36.415977f);
        pathInstancePath2.lineTo(34.964985f, 24.920105f);
        pathInstancePath2.cubicTo(35.10091f, 23.789677f, 34.16886f, 22.87384f, 33.02322f, 23.004126f);
        pathInstancePath2.lineTo(23.30274f, 23.004126f);
        pathInstancePath2.lineTo(23.314392f, 17.25619f);
        pathInstancePath2.cubicTo(23.691093f, 14.807568f, 23.691093f, 15.206092f, 25.994028f, 15.34021f);
        pathInstancePath2.lineTo(32.941666f, 15.34021f);
        pathInstancePath2.cubicTo(33.481476f, 15.221419f, 34.05624f, 15.286563f, 34.460125f, 14.899535f);
        pathInstancePath2.cubicTo(34.864014f, 14.512507f, 35.097027f, 13.983697f, 34.9611f, 13.424232f);
        pathInstancePath2.lineTo(34.9611f, 1.9283571f);
        pathInstancePath2.cubicTo(35.10091f, 0.7979297f, 34.16886f, -0.11790832f, 33.02322f, 0.0123782605f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(30.94553f, 11.293663f);
        pathInstancePath2.lineTo(26.075583f, 11.109729f);
        pathInstancePath2.cubicTo(20.044458f, 11.109729f, 19.539598f, 14.340069f, 19.539598f, 17.647049f);
        pathInstancePath2.lineTo(19.524065f, 24.912441f);
        pathInstancePath2.cubicTo(19.524065f, 25.45658f, 19.741543f, 25.977726f, 20.129896f, 26.364754f);
        pathInstancePath2.cubicTo(20.51825f, 26.74795f, 21.04641f, 26.962538f, 21.59787f, 26.962538f);
        pathInstancePath2.lineTo(31.081455f, 26.962538f);
        pathInstancePath2.lineTo(31.081455f, 34.365883f);
        pathInstancePath2.lineTo(21.605639f, 34.365883f);
        pathInstancePath2.cubicTo(20.459995f, 34.365883f, 19.531832f, 35.28172f, 19.527948f, 36.412148f);
        pathInstancePath2.lineTo(19.524065f, 65.15566f);
        pathInstancePath2.lineTo(11.663797f, 65.15566f);
        pathInstancePath2.lineTo(11.663797f, 36.415977f);
        pathInstancePath2.cubicTo(11.663797f, 35.285553f, 10.883207f, 34.369713f, 9.733683f, 34.369713f);
        pathInstancePath2.lineTo(3.8967347f, 34.369713f);
        pathInstancePath2.lineTo(3.8967347f, 26.966372f);
        pathInstancePath2.lineTo(9.733683f, 26.966372f);
        pathInstancePath2.cubicTo(10.285144f, 26.966372f, 10.813304f, 26.751781f, 11.201657f, 26.368586f);
        pathInstancePath2.cubicTo(11.590011f, 25.981558f, 11.659914f, 25.460411f, 11.659914f, 24.916273f);
        pathInstancePath2.lineTo(11.659914f, 16.658403f);
        pathInstancePath2.cubicTo(11.659914f, 8.067154f, 13.419154f, 3.9746227f, 22.658075f, 3.9746227f);
        pathInstancePath2.lineTo(30.941647f, 3.9746227f);
        pathInstancePath2.lineTo(30.941647f, 11.293663f);
        pathInstancePath2.lineTo(30.94553f, 11.293663f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
