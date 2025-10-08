package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class picture_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(2.9918f, 4.0f);
                pathInstancePath.lineTo(21.0082f, 4.0f);
                pathInstancePath.cubicTo(21.5447f, 4.0f, 22.0f, 4.48114f, 22.0f, 5.07465f);
                pathInstancePath.lineTo(22.0f, 18.9254f);
                pathInstancePath.cubicTo(22.0f, 19.5212f, 21.556f, 20.0f, 21.0082f, 20.0f);
                pathInstancePath.lineTo(2.9918f, 20.0f);
                pathInstancePath.cubicTo(2.45531f, 20.0f, 2.0f, 19.5189f, 2.0f, 18.9254f);
                pathInstancePath.lineTo(2.0f, 5.07465f);
                pathInstancePath.cubicTo(2.0f, 4.47885f, 2.44405f, 4.0f, 2.9918f, 4.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.0f, 13.6814f);
                pathInstancePath.lineTo(18.2554f, 12.0951f);
                pathInstancePath.cubicTo(17.8067f, 11.6924f, 17.0713f, 11.6844f, 16.6091f, 12.0775f);
                pathInstancePath.lineTo(14.3269f, 14.0182f);
                pathInstancePath.lineTo(9.8505f, 10.0851f);
                pathInstancePath.cubicTo(9.40463f, 9.69333f, 8.6618f, 9.67518f, 8.19925f, 10.0493f);
                pathInstancePath.lineTo(4.0f, 13.4452f);
                pathInstancePath.lineTo(4.0f, 6.0f);
                pathInstancePath.lineTo(20.0f, 6.0f);
                pathInstancePath.lineTo(20.0f, 13.6814f);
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
