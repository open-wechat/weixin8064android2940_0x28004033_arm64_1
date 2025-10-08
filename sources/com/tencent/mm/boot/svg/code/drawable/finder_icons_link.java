package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_link extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.70710677f, 0.70710677f, 0.2911098f, -0.70710677f, 0.70710677f, 45.54594f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(26.0f, 0.5f);
        pathInstancePath.cubicTo(28.485281f, 0.5f, 30.5f, 2.5147185f, 30.5f, 5.0f);
        pathInstancePath.cubicTo(30.5f, 7.3390884f, 28.715336f, 9.261346f, 26.43338f, 9.479401f);
        pathInstancePath.lineTo(26.0f, 9.5f);
        pathInstancePath.lineTo(18.112997f, 9.5f);
        pathInstancePath.cubicTo(13.385933f, 9.5f, 9.5f, 13.500617f, 9.5f, 18.5f);
        pathInstancePath.cubicTo(9.5f, 23.320833f, 13.113322f, 27.212967f, 17.609884f, 27.484829f);
        pathInstancePath.lineTo(18.112997f, 27.5f);
        pathInstancePath.lineTo(26.0f, 27.5f);
        pathInstancePath.cubicTo(28.485281f, 27.5f, 30.5f, 29.514719f, 30.5f, 32.0f);
        pathInstancePath.cubicTo(30.5f, 34.33909f, 28.715336f, 36.261345f, 26.43338f, 36.4794f);
        pathInstancePath.lineTo(26.0f, 36.5f);
        pathInstancePath.lineTo(18.112997f, 36.5f);
        pathInstancePath.cubicTo(8.355845f, 36.5f, 0.5f, 28.412306f, 0.5f, 18.5f);
        pathInstancePath.cubicTo(0.5f, 8.812974f, 8.002819f, 0.8685649f, 17.450754f, 0.51245904f);
        pathInstancePath.lineTo(18.112997f, 0.5f);
        pathInstancePath.lineTo(26.0f, 0.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(45.887f, 0.5f);
        pathInstancePath.cubicTo(55.644154f, 0.5f, 63.5f, 8.587694f, 63.5f, 18.5f);
        pathInstancePath.cubicTo(63.5f, 28.187027f, 55.99718f, 36.131435f, 46.549248f, 36.48754f);
        pathInstancePath.lineTo(45.887f, 36.5f);
        pathInstancePath.lineTo(38.0f, 36.5f);
        pathInstancePath.cubicTo(35.514717f, 36.5f, 33.5f, 34.485283f, 33.5f, 32.0f);
        pathInstancePath.cubicTo(33.5f, 29.660912f, 35.284664f, 27.738653f, 37.56662f, 27.5206f);
        pathInstancePath.lineTo(38.0f, 27.5f);
        pathInstancePath.lineTo(45.887f, 27.5f);
        pathInstancePath.cubicTo(50.614067f, 27.5f, 54.5f, 23.499382f, 54.5f, 18.5f);
        pathInstancePath.cubicTo(54.5f, 13.679167f, 50.886677f, 9.787032f, 46.390118f, 9.515172f);
        pathInstancePath.lineTo(45.887f, 9.5f);
        pathInstancePath.lineTo(38.0f, 9.5f);
        pathInstancePath.cubicTo(35.514717f, 9.5f, 33.5f, 7.4852815f, 33.5f, 5.0f);
        pathInstancePath.cubicTo(33.5f, 2.6609116f, 35.284664f, 0.73865396f, 37.56662f, 0.5205997f);
        pathInstancePath.lineTo(38.0f, 0.5f);
        pathInstancePath.lineTo(45.887f, 0.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(45.5f, 14.0f);
        pathInstancePath.cubicTo(47.985283f, 14.0f, 50.0f, 16.014719f, 50.0f, 18.5f);
        pathInstancePath.cubicTo(50.0f, 20.839088f, 48.215336f, 22.761347f, 45.93338f, 22.9794f);
        pathInstancePath.lineTo(45.5f, 23.0f);
        pathInstancePath.lineTo(18.5f, 23.0f);
        pathInstancePath.cubicTo(16.014719f, 23.0f, 14.0f, 20.985281f, 14.0f, 18.5f);
        pathInstancePath.cubicTo(14.0f, 16.160912f, 15.784664f, 14.238654f, 18.06662f, 14.020599f);
        pathInstancePath.lineTo(18.5f, 14.0f);
        pathInstancePath.lineTo(45.5f, 14.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
