package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_filters extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(16.764002f, 11.250007f);
        pathInstancePath.cubicTo(17.243593f, 10.420647f, 17.5f, 9.477839f, 17.5f, 8.5f);
        pathInstancePath.cubicTo(17.5f, 5.462434f, 15.037566f, 3.0f, 12.0f, 3.0f);
        pathInstancePath.cubicTo(8.962434f, 3.0f, 6.5f, 5.462434f, 6.5f, 8.5f);
        pathInstancePath.cubicTo(6.5f, 11.537566f, 8.962434f, 14.0f, 12.0f, 14.0f);
        pathInstancePath.lineTo(12.0f, 12.0f);
        pathInstancePath.cubicTo(10.067003f, 12.0f, 8.5f, 10.432997f, 8.5f, 8.5f);
        pathInstancePath.cubicTo(8.5f, 6.5670033f, 10.067003f, 5.0f, 12.0f, 5.0f);
        pathInstancePath.cubicTo(13.932997f, 5.0f, 15.5f, 6.5670033f, 15.5f, 8.5f);
        pathInstancePath.cubicTo(15.5f, 9.123929f, 15.337409f, 9.721776f, 15.032639f, 10.2488165f);
        pathInstancePath.lineTo(16.764002f, 11.250007f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -0.5f, 0.8660254f, -1.052558f, -0.8660254f, -0.5f, 29.892305f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.778858f, 18.146908f);
        pathInstancePath2.cubicTo(13.314517f, 17.283787f, 13.602885f, 16.286898f, 13.602885f, 15.25f);
        pathInstancePath2.cubicTo(13.602885f, 12.212434f, 11.140451f, 9.75f, 8.102885f, 9.75f);
        pathInstancePath2.cubicTo(5.0653195f, 9.75f, 2.6028857f, 12.212434f, 2.6028857f, 15.25f);
        pathInstancePath2.cubicTo(2.6028857f, 18.287565f, 5.0653195f, 20.75f, 8.102885f, 20.75f);
        pathInstancePath2.lineTo(8.102885f, 18.75f);
        pathInstancePath2.cubicTo(6.169889f, 18.75f, 4.6028857f, 17.182997f, 4.6028857f, 15.25f);
        pathInstancePath2.cubicTo(4.6028857f, 13.317003f, 6.169889f, 11.75f, 8.102885f, 11.75f);
        pathInstancePath2.cubicTo(10.035882f, 11.75f, 11.602885f, 13.317003f, 11.602885f, 15.25f);
        pathInstancePath2.cubicTo(11.602885f, 15.911496f, 11.420044f, 16.543581f, 11.0795145f, 17.092283f);
        pathInstancePath2.lineTo(12.778858f, 18.146908f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, -0.5f, -0.8660254f, 37.05256f, 0.8660254f, -0.5f, 9.107696f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(20.71245f, 17.90926f);
        pathInstancePath3.cubicTo(21.159218f, 17.101671f, 21.397114f, 16.191933f, 21.397114f, 15.25f);
        pathInstancePath3.cubicTo(21.397114f, 12.212434f, 18.93468f, 9.75f, 15.897115f, 9.75f);
        pathInstancePath3.cubicTo(12.859549f, 9.75f, 10.397115f, 12.212434f, 10.397115f, 15.25f);
        pathInstancePath3.cubicTo(10.397115f, 18.287565f, 12.859549f, 20.75f, 15.897115f, 20.75f);
        pathInstancePath3.lineTo(15.897115f, 18.75f);
        pathInstancePath3.cubicTo(13.964118f, 18.75f, 12.397115f, 17.182997f, 12.397115f, 15.25f);
        pathInstancePath3.cubicTo(12.397115f, 13.317003f, 13.964118f, 11.75f, 15.897115f, 11.75f);
        pathInstancePath3.cubicTo(17.83011f, 11.75f, 19.397114f, 13.317003f, 19.397114f, 15.25f);
        pathInstancePath3.cubicTo(19.397114f, 15.851086f, 19.246248f, 16.428015f, 18.962397f, 16.941109f);
        pathInstancePath3.lineTo(20.71245f, 17.90926f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
