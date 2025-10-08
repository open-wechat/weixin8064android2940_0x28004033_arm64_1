package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class chatting_item_biz_pic_icon extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-1);
            canvas.save();
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 3.5f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(18.55476f, 10.685851f);
            pathInstancePath.lineTo(18.55476f, 1.9568864f);
            pathInstancePath.lineTo(1.4761076f, 1.9568864f);
            pathInstancePath.lineTo(1.4761076f, 10.368928f);
            pathInstancePath.lineTo(6.1992455f, 6.5492587f);
            pathInstancePath.cubicTo(6.661799f, 6.175185f, 7.4046254f, 6.193327f, 7.8504953f, 6.5850835f);
            pathInstancePath.lineTo(12.326923f, 10.518227f);
            pathInstancePath.lineTo(14.609102f, 8.5774975f);
            pathInstancePath.cubicTo(15.071318f, 8.184438f, 15.806723f, 8.192423f, 16.255432f, 8.595083f);
            pathInstancePath.lineTo(18.55476f, 10.685851f);
            pathInstancePath.close();
            pathInstancePath.moveTo(18.55476f, 12.52428f);
            pathInstancePath.lineTo(15.40987f, 9.694547f);
            pathInstancePath.lineTo(13.2216625f, 11.555364f);
            pathInstancePath.lineTo(14.566126f, 12.736655f);
            pathInstancePath.lineTo(12.794854f, 12.736655f);
            pathInstancePath.lineTo(6.9897428f, 7.6767383f);
            pathInstancePath.lineTo(1.4761076f, 12.135694f);
            pathInstancePath.lineTo(1.4761076f, 15.028442f);
            pathInstancePath.lineTo(18.55476f, 15.028442f);
            pathInstancePath.lineTo(18.55476f, 12.52428f);
            pathInstancePath.close();
            pathInstancePath.moveTo(0.9918031f, 0.5f);
            pathInstancePath.lineTo(19.008198f, 0.5f);
            pathInstancePath.cubicTo(19.544695f, 0.5f, 20.0f, 0.981137f, 20.0f, 1.5746496f);
            pathInstancePath.lineTo(20.0f, 15.42535f);
            pathInstancePath.cubicTo(20.0f, 16.021152f, 19.555954f, 16.5f, 19.008198f, 16.5f);
            pathInstancePath.lineTo(0.9918031f, 16.5f);
            pathInstancePath.cubicTo(0.45530558f, 16.5f, 0.0f, 16.018864f, 0.0f, 15.42535f);
            pathInstancePath.lineTo(0.0f, 1.5746496f);
            pathInstancePath.cubicTo(0.0f, 0.9788482f, 0.44404536f, 0.5f, 0.9918031f, 0.5f);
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
