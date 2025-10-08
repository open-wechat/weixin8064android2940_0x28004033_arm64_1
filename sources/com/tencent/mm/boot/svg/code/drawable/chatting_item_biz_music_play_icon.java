package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class chatting_item_biz_music_play_icon extends c {
    private final int width = 115;
    private final int height = 115;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 115;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -91.0f, 0.0f, 1.0f, -386.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 91.0f, 0.0f, 1.0f, 386.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(1275068416);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(57.391304f, 0.0f);
        pathInstancePath.cubicTo(89.08765f, 0.0f, 114.78261f, 25.69496f, 114.78261f, 57.391304f);
        pathInstancePath.cubicTo(114.78261f, 89.08765f, 89.08765f, 114.78261f, 57.391304f, 114.78261f);
        pathInstancePath.cubicTo(25.69496f, 114.78261f, 0.0f, 89.08765f, 0.0f, 57.391304f);
        pathInstancePath.cubicTo(0.0f, 25.69496f, 25.69496f, 0.0f, 57.391304f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-1);
        paintInstancePaint6.setStrokeWidth(6.0f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(57.391304f, 3.0f);
        pathInstancePath2.cubicTo(87.43079f, 3.0f, 111.78261f, 27.351814f, 111.78261f, 57.391304f);
        pathInstancePath2.cubicTo(111.78261f, 87.43079f, 87.43079f, 111.78261f, 57.391304f, 111.78261f);
        pathInstancePath2.cubicTo(27.351814f, 111.78261f, 3.0f, 87.43079f, 3.0f, 57.391304f);
        pathInstancePath2.cubicTo(3.0f, 27.351814f, 27.351814f, 3.0f, 57.391304f, 3.0f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(75.87335f, 59.57144f);
        pathInstancePath3.lineTo(50.798225f, 76.7102f);
        pathInstancePath3.lineTo(50.798225f, 76.7102f);
        pathInstancePath3.cubicTo(49.69112f, 77.4669f, 48.180206f, 77.182846f, 47.423504f, 76.07574f);
        pathInstancePath3.cubicTo(47.147606f, 75.67209f, 47.0f, 75.19454f, 47.0f, 74.70561f);
        pathInstancePath3.lineTo(47.0f, 40.428093f);
        pathInstancePath3.lineTo(47.0f, 40.428093f);
        pathInstancePath3.cubicTo(47.0f, 39.087093f, 48.087093f, 38.0f, 49.428093f, 38.0f);
        pathInstancePath3.cubicTo(49.917027f, 38.0f, 50.39457f, 38.147606f, 50.798225f, 38.423504f);
        pathInstancePath3.lineTo(75.87335f, 55.562263f);
        pathInstancePath3.lineTo(75.87335f, 55.562263f);
        pathInstancePath3.cubicTo(76.98046f, 56.318962f, 77.26452f, 57.829876f, 76.50781f, 58.93698f);
        pathInstancePath3.cubicTo(76.33758f, 59.186047f, 76.12242f, 59.401207f, 75.87335f, 59.57144f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
