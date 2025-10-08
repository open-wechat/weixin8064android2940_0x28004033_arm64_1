package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class video_mute_btn_on extends c {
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
        paintInstancePaint3.setColor(-419430401);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(9.3f, 0.7f);
        pathInstancePath.cubicTo(9.7f, 0.3f, 10.3f, 0.3f, 10.7f, 0.7f);
        pathInstancePath.cubicTo(10.9f, 0.9f, 11.0f, 1.1f, 11.0f, 1.4f);
        pathInstancePath.lineTo(11.0f, 14.6f);
        pathInstancePath.cubicTo(11.0f, 15.2f, 10.6f, 15.6f, 10.0f, 15.6f);
        pathInstancePath.cubicTo(9.7f, 15.6f, 9.5f, 15.5f, 9.3f, 15.3f);
        pathInstancePath.lineTo(5.5f, 11.5f);
        pathInstancePath.lineTo(1.0f, 11.5f);
        pathInstancePath.cubicTo(0.4f, 11.5f, 0.0f, 11.1f, 0.0f, 10.5f);
        pathInstancePath.lineTo(0.0f, 5.5f);
        pathInstancePath.cubicTo(0.0f, 4.9f, 0.4f, 4.5f, 1.0f, 4.5f);
        pathInstancePath.lineTo(5.5f, 4.5f);
        pathInstancePath.lineTo(9.3f, 0.7f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.2f, 13.9f);
        pathInstancePath.lineTo(15.1f, 12.8f);
        pathInstancePath.lineTo(15.2f, 12.7f);
        pathInstancePath.cubicTo(16.5f, 11.4f, 17.1f, 9.8f, 17.1f, 8.0f);
        pathInstancePath.cubicTo(17.1f, 6.2f, 16.4f, 4.6f, 15.2f, 3.3f);
        pathInstancePath.lineTo(15.1f, 3.2f);
        pathInstancePath.lineTo(16.2f, 2.1f);
        pathInstancePath.lineTo(16.3f, 2.2f);
        pathInstancePath.cubicTo(17.8f, 3.7f, 18.7f, 5.8f, 18.7f, 8.0f);
        pathInstancePath.cubicTo(18.7f, 10.2f, 17.9f, 12.2f, 16.3f, 13.8f);
        pathInstancePath.lineTo(16.2f, 13.9f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.2f, 11.9f);
        pathInstancePath.lineTo(13.1f, 10.8f);
        pathInstancePath.lineTo(13.2f, 10.7f);
        pathInstancePath.cubicTo(13.9f, 10.0f, 14.3f, 9.0f, 14.3f, 8.0f);
        pathInstancePath.cubicTo(14.3f, 7.0f, 13.9f, 6.0f, 13.2f, 5.3f);
        pathInstancePath.lineTo(13.1f, 5.2f);
        pathInstancePath.lineTo(14.2f, 4.1f);
        pathInstancePath.lineTo(14.3f, 4.2f);
        pathInstancePath.cubicTo(15.3f, 5.2f, 15.9f, 6.6f, 15.9f, 8.0f);
        pathInstancePath.cubicTo(15.9f, 9.4f, 15.3f, 10.8f, 14.3f, 11.8f);
        pathInstancePath.lineTo(14.2f, 11.9f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
