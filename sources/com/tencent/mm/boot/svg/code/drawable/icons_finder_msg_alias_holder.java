package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_finder_msg_alias_holder extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -16.0f, 0.0f, 1.0f, -99.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 16.0f, 0.0f, 1.0f, 99.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-352965);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 4.0f);
        pathInstancePath.cubicTo(0.0f, 1.7908609f, 1.7908609f, 0.0f, 4.0f, 0.0f);
        pathInstancePath.lineTo(44.0f, 0.0f);
        pathInstancePath.cubicTo(46.20914f, 0.0f, 48.0f, 1.7908609f, 48.0f, 4.0f);
        pathInstancePath.lineTo(48.0f, 44.0f);
        pathInstancePath.cubicTo(48.0f, 46.20914f, 46.20914f, 48.0f, 44.0f, 48.0f);
        pathInstancePath.lineTo(4.0f, 48.0f);
        pathInstancePath.cubicTo(1.7908609f, 48.0f, 0.0f, 46.20914f, 0.0f, 44.0f);
        pathInstancePath.lineTo(0.0f, 4.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 10.0f, 0.0f, 1.0f, 10.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(23.683332f, 23.1f);
        pathInstancePath2.lineTo(23.683332f, 22.534708f);
        pathInstancePath2.cubicTo(23.683332f, 22.267069f, 23.408792f, 21.828356f, 23.169777f, 21.71177f);
        pathInstancePath2.lineTo(16.566032f, 18.490547f);
        pathInstancePath2.cubicTo(14.78502f, 17.621792f, 14.344835f, 15.520065f, 15.620893f, 14.00743f);
        pathInstancePath2.lineTo(16.04268f, 13.507443f);
        pathInstancePath2.cubicTo(16.685894f, 12.74498f, 17.266666f, 11.158456f, 17.266666f, 10.161883f);
        pathInstancePath2.lineTo(17.266666f, 8.166908f);
        pathInstancePath2.cubicTo(17.266666f, 6.3640666f, 15.803188f, 4.9f, 14.0f, 4.9f);
        pathInstancePath2.cubicTo(12.199027f, 4.9f, 10.733334f, 6.3644032f, 10.733334f, 8.166177f);
        pathInstancePath2.lineTo(10.733334f, 10.160839f);
        pathInstancePath2.cubicTo(10.733334f, 11.159942f, 11.311705f, 12.740564f, 11.957258f, 13.505697f);
        pathInstancePath2.lineTo(12.379046f, 14.005615f);
        pathInstancePath2.cubicTo(13.6577425f, 15.521171f, 13.21275f, 17.620926f, 11.434173f, 18.488852f);
        pathInstancePath2.lineTo(4.830427f, 21.711407f);
        pathInstancePath2.cubicTo(4.5931864f, 21.827177f, 4.3166666f, 22.270123f, 4.3166666f, 22.534708f);
        pathInstancePath2.lineTo(4.3166666f, 23.1f);
        pathInstancePath2.lineTo(23.683332f, 23.1f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(2.9166667f, 23.333334f);
        pathInstancePath2.lineTo(2.9166667f, 22.534708f);
        pathInstancePath2.cubicTo(2.9166667f, 21.735437f, 3.4978428f, 20.803892f, 4.2164474f, 20.453222f);
        pathInstancePath2.lineTo(10.820192f, 17.230667f);
        pathInstancePath2.cubicTo(11.77794f, 16.763296f, 12.000635f, 15.72814f, 11.309019f, 14.908412f);
        pathInstancePath2.lineTo(10.887232f, 14.408494f);
        pathInstancePath2.cubicTo(10.029037f, 13.391333f, 9.333333f, 11.491079f, 9.333333f, 10.160839f);
        pathInstancePath2.lineTo(9.333333f, 8.166177f);
        pathInstancePath2.cubicTo(9.333333f, 5.5891185f, 11.427916f, 3.5f, 14.0f, 3.5f);
        pathInstancePath2.cubicTo(16.57733f, 3.5f, 18.666666f, 5.59181f, 18.666666f, 8.166908f);
        pathInstancePath2.lineTo(18.666666f, 10.161883f);
        pathInstancePath2.cubicTo(18.666666f, 11.490846f, 17.967754f, 13.39667f, 17.112768f, 14.410169f);
        pathInstancePath2.lineTo(16.69098f, 14.910155f);
        pathInstancePath2.cubicTo(16.003204f, 15.725443f, 16.218052f, 16.76313f, 17.179808f, 17.232262f);
        pathInstancePath2.lineTo(23.783552f, 20.453484f);
        pathInstancePath2.cubicTo(24.501402f, 20.80364f, 25.083334f, 21.729364f, 25.083334f, 22.534708f);
        pathInstancePath2.lineTo(25.083334f, 23.333334f);
        pathInstancePath2.cubicTo(25.083334f, 23.977665f, 24.560999f, 24.5f, 23.916666f, 24.5f);
        pathInstancePath2.lineTo(4.0833335f, 24.5f);
        pathInstancePath2.cubicTo(3.439001f, 24.5f, 2.9166667f, 23.977665f, 2.9166667f, 23.333334f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
