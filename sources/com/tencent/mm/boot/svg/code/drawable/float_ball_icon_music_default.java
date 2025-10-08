package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_icon_music_default extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 120;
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
                paintInstancePaint3.setColor(-10197008);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(120.0f, 0.0f);
                pathInstancePath.lineTo(120.0f, 120.0f);
                pathInstancePath.lineTo(0.0f, 120.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-1);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 33.0f, 0.0f, 1.0f, 30.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(45.0f, 6.9265385f);
                pathInstancePath2.lineTo(15.0f, 13.503461f);
                pathInstancePath2.lineTo(15.0f, 48.587288f);
                pathInstancePath2.lineTo(15.0f, 51.603806f);
                pathInstancePath2.cubicTo(15.0f, 54.412968f, 13.118741f, 57.15209f, 10.588413f, 58.332195f);
                pathInstancePath2.cubicTo(10.118035f, 58.551575f, 7.146579f, 59.215725f, 6.758582f, 59.29378f);
                pathInstancePath2.cubicTo(3.030496f, 60.043785f, 0.1660346f, 56.850475f, 0.00828486f, 53.62134f);
                pathInstancePath2.cubicTo(-0.14946488f, 50.39221f, 1.9681898f, 47.699585f, 4.425209f, 47.205288f);
                pathInstancePath2.lineTo(8.218742f, 46.253464f);
                pathInstancePath2.cubicTo(9.559703f, 45.917004f, 10.5f, 44.711636f, 10.5f, 43.32911f);
                pathInstancePath2.lineTo(10.5f, 12.935236f);
                pathInstancePath2.lineTo(10.5f, 11.881246f);
                pathInstancePath2.cubicTo(10.5f, 10.471695f, 11.481296f, 9.252241f, 12.858213f, 8.950698f);
                pathInstancePath2.lineTo(47.679108f, 1.3249646f);
                pathInstancePath2.cubicTo(48.488354f, 1.1477402f, 49.288048f, 1.6600969f, 49.465275f, 2.4693453f);
                pathInstancePath2.cubicTo(49.488358f, 2.5747495f, 49.5f, 2.6823366f, 49.5f, 2.7902386f);
                pathInstancePath2.lineTo(49.5f, 4.4621887f);
                pathInstancePath2.lineTo(49.5f, 40.601345f);
                pathInstancePath2.lineTo(49.5f, 43.617863f);
                pathInstancePath2.cubicTo(49.5f, 46.427025f, 47.602406f, 49.166145f, 45.050106f, 50.346252f);
                pathInstancePath2.cubicTo(44.575645f, 50.56563f, 41.57839f, 51.229782f, 41.187023f, 51.30784f);
                pathInstancePath2.cubicTo(37.426563f, 52.057846f, 34.53723f, 48.864536f, 34.37811f, 45.635403f);
                pathInstancePath2.cubicTo(34.21899f, 42.40627f, 36.355034f, 39.713642f, 38.833385f, 39.219345f);
                pathInstancePath2.lineTo(42.70845f, 38.261543f);
                pathInstancePath2.cubicTo(44.054424f, 37.928856f, 45.0f, 36.721104f, 45.0f, 35.334625f);
                pathInstancePath2.lineTo(45.0f, 6.9265385f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
