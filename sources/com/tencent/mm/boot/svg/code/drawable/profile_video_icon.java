package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class profile_video_icon extends c {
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
            paintInstancePaint3.setColor(-15028967);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(3.6f, 8.1f);
            pathInstancePath.lineTo(3.6f, 39.9f);
            pathInstancePath.lineTo(41.4f, 39.9f);
            pathInstancePath.lineTo(41.4f, 8.1f);
            pathInstancePath.lineTo(3.6f, 8.1f);
            pathInstancePath.close();
            pathInstancePath.moveTo(3.0f, 4.5f);
            pathInstancePath.lineTo(42.0f, 4.5f);
            pathInstancePath.cubicTo(43.656853f, 4.5f, 45.0f, 5.843146f, 45.0f, 7.5f);
            pathInstancePath.lineTo(45.0f, 40.5f);
            pathInstancePath.cubicTo(45.0f, 42.156853f, 43.656853f, 43.5f, 42.0f, 43.5f);
            pathInstancePath.lineTo(3.0f, 43.5f);
            pathInstancePath.cubicTo(1.3431457f, 43.5f, 0.0f, 42.156853f, 0.0f, 40.5f);
            pathInstancePath.lineTo(0.0f, 7.5f);
            pathInstancePath.cubicTo(0.0f, 5.843146f, 1.3431457f, 4.5f, 3.0f, 4.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(51.6f, 28.26975f);
            pathInstancePath.lineTo(59.4f, 34.50975f);
            pathInstancePath.lineTo(59.4f, 13.49025f);
            pathInstancePath.lineTo(51.6f, 19.73025f);
            pathInstancePath.lineTo(51.6f, 28.26975f);
            pathInstancePath.close();
            pathInstancePath.moveTo(48.0f, 18.0f);
            pathInstancePath.lineTo(58.125916f, 9.899268f);
            pathInstancePath.cubicTo(59.4197f, 8.86424f, 61.30758f, 9.074003f, 62.342606f, 10.367789f);
            pathInstancePath.cubicTo(62.768158f, 10.899729f, 63.0f, 11.56066f, 63.0f, 12.241875f);
            pathInstancePath.lineTo(63.0f, 35.758125f);
            pathInstancePath.cubicTo(63.0f, 37.414978f, 61.656853f, 38.758125f, 60.0f, 38.758125f);
            pathInstancePath.cubicTo(59.318787f, 38.758125f, 58.657852f, 38.526283f, 58.125916f, 38.10073f);
            pathInstancePath.lineTo(48.0f, 30.0f);
            pathInstancePath.lineTo(48.0f, 18.0f);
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
