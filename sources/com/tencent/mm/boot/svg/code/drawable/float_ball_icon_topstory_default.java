package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_icon_topstory_default extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-15616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 5.333333f, 0.0f, 1.0f, 5.333333f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(11.393916f, 15.901952f);
        pathInstancePath2.lineTo(6.2608156f, 18.81208f);
        pathInstancePath2.lineTo(4.5386353f, 12.446175f);
        pathInstancePath2.cubicTo(4.254392f, 11.387946f, 4.8897595f, 10.296648f, 5.959852f, 10.015556f);
        pathInstancePath2.lineTo(12.380408f, 8.3124695f);
        pathInstancePath2.lineTo(12.397128f, 14.165795f);
        pathInstancePath2.cubicTo(12.397128f, 14.876793f, 12.012564f, 15.538185f, 11.393916f, 15.901952f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(12.397128f, 23.44183f);
        pathInstancePath2.lineTo(12.380408f, 29.295155f);
        pathInstancePath2.lineTo(5.959852f, 27.592068f);
        pathInstancePath2.cubicTo(4.8897595f, 27.310976f, 4.254392f, 26.219679f, 4.5386353f, 25.16145f);
        pathInstancePath2.lineTo(6.2608156f, 18.81208f);
        pathInstancePath2.lineTo(11.393916f, 21.722208f);
        pathInstancePath2.cubicTo(12.012564f, 22.069439f, 12.397128f, 22.730831f, 12.397128f, 23.44183f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(19.519934f, 26.351957f);
        pathInstancePath2.lineTo(24.636312f, 29.295155f);
        pathInstancePath2.lineTo(19.921217f, 33.941437f);
        pathInstancePath2.cubicTo(19.135368f, 34.718575f, 17.864634f, 34.718575f, 17.078783f, 33.941437f);
        pathInstancePath2.lineTo(12.380408f, 29.295155f);
        pathInstancePath2.lineTo(17.496788f, 26.351957f);
        pathInstancePath2.cubicTo(18.115437f, 25.988192f, 18.884565f, 25.988192f, 19.519934f, 26.351957f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(25.606085f, 21.705673f);
        pathInstancePath2.lineTo(30.739185f, 18.795546f);
        pathInstancePath2.lineTo(32.461365f, 25.144915f);
        pathInstancePath2.cubicTo(32.74561f, 26.203144f, 32.11024f, 27.294441f, 31.04015f, 27.575533f);
        pathInstancePath2.lineTo(24.619593f, 29.27862f);
        pathInstancePath2.lineTo(24.602873f, 23.425295f);
        pathInstancePath2.cubicTo(24.602873f, 22.730831f, 24.987438f, 22.069439f, 25.606085f, 21.705673f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(24.602873f, 14.165795f);
        pathInstancePath2.lineTo(24.619593f, 8.3124695f);
        pathInstancePath2.lineTo(31.04015f, 10.015556f);
        pathInstancePath2.cubicTo(32.11024f, 10.296648f, 32.74561f, 11.387946f, 32.461365f, 12.446175f);
        pathInstancePath2.lineTo(30.739185f, 18.795546f);
        pathInstancePath2.lineTo(25.606085f, 15.885417f);
        pathInstancePath2.cubicTo(24.987438f, 15.538185f, 24.602873f, 14.876793f, 24.602873f, 14.165795f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(17.496788f, 11.255668f);
        pathInstancePath2.lineTo(12.380408f, 8.3124695f);
        pathInstancePath2.lineTo(17.078783f, 3.6661856f);
        pathInstancePath2.cubicTo(17.864634f, 2.8890493f, 19.135368f, 2.8890493f, 19.921217f, 3.6661856f);
        pathInstancePath2.lineTo(24.619593f, 8.3124695f);
        pathInstancePath2.lineTo(19.503212f, 11.255668f);
        pathInstancePath2.cubicTo(18.884565f, 11.619433f, 18.115437f, 11.619433f, 17.496788f, 11.255668f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
