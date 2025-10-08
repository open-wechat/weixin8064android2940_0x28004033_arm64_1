package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class clock_outlined extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 20;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
                Canvas canvas = (Canvas) objArr[0];
                Looper looper = (Looper) objArr[1];
                c.instanceMatrix(looper);
                c.instanceMatrixArray(looper);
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(10.0f, 18.3334f);
                pathInstancePath.cubicTo(5.39765f, 18.3334f, 1.66669f, 14.6024f, 1.66669f, 10.0f);
                pathInstancePath.cubicTo(1.66669f, 5.39765f, 5.39765f, 1.66669f, 10.0f, 1.66669f);
                pathInstancePath.cubicTo(14.6024f, 1.66669f, 18.3334f, 5.39765f, 18.3334f, 10.0f);
                pathInstancePath.cubicTo(18.3334f, 14.6024f, 14.6024f, 18.3334f, 10.0f, 18.3334f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.0f, 17.3334f);
                pathInstancePath.cubicTo(14.0501f, 17.3334f, 17.3334f, 14.0501f, 17.3334f, 10.0f);
                pathInstancePath.cubicTo(17.3334f, 5.94993f, 14.0501f, 2.66669f, 10.0f, 2.66669f);
                pathInstancePath.cubicTo(5.94993f, 2.66669f, 2.66669f, 5.94993f, 2.66669f, 10.0f);
                pathInstancePath.cubicTo(2.66669f, 14.0501f, 5.94993f, 17.3334f, 10.0f, 17.3334f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.50004f, 5.00002f);
                pathInstancePath.lineTo(10.5f, 5.00002f);
                pathInstancePath.lineTo(10.5f, 9.58578f);
                pathInstancePath.lineTo(13.7427f, 12.8285f);
                pathInstancePath.lineTo(13.0356f, 13.5356f);
                pathInstancePath.lineTo(9.50007f, 10.0f);
                pathInstancePath.lineTo(9.50004f, 10.0f);
                pathInstancePath.lineTo(9.50004f, 5.00002f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
