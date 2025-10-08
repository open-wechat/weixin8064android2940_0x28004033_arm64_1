package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_picture_regular extends c {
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
                pathInstancePath.lineTo(22.0f, 15.5f);
                pathInstancePath.lineTo(22.0f, 18.9254f);
                pathInstancePath.cubicTo(22.0f, 19.5212f, 21.556f, 20.0f, 21.0082f, 20.0f);
                pathInstancePath.lineTo(2.9918f, 20.0f);
                pathInstancePath.cubicTo(2.45531f, 20.0f, 2.0f, 19.5189f, 2.0f, 18.9254f);
                pathInstancePath.lineTo(2.0f, 5.07465f);
                pathInstancePath.cubicTo(2.0f, 4.47885f, 2.44405f, 4.0f, 2.9918f, 4.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.8f, 14.4088f);
                pathInstancePath.lineTo(20.8f, 5.2f);
                pathInstancePath.lineTo(3.2f, 5.2f);
                pathInstancePath.lineTo(3.2f, 14.0922f);
                pathInstancePath.lineTo(8.19925f, 10.0493f);
                pathInstancePath.cubicTo(8.6618f, 9.67518f, 9.40463f, 9.69333f, 9.8505f, 10.0851f);
                pathInstancePath.lineTo(14.3269f, 14.0182f);
                pathInstancePath.lineTo(16.6091f, 12.0775f);
                pathInstancePath.cubicTo(17.0713f, 11.6844f, 17.8067f, 11.6924f, 18.2554f, 12.0951f);
                pathInstancePath.lineTo(20.8f, 14.4088f);
                pathInstancePath.close();
                pathInstancePath.moveTo(3.2f, 15.6355f);
                pathInstancePath.lineTo(9.00606f, 10.9401f);
                pathInstancePath.lineTo(14.8112f, 16.0f);
                pathInstancePath.lineTo(16.5824f, 16.0f);
                pathInstancePath.lineTo(15.238f, 14.8187f);
                pathInstancePath.lineTo(17.4262f, 12.9579f);
                pathInstancePath.lineTo(20.8f, 15.9936f);
                pathInstancePath.lineTo(20.8f, 18.8f);
                pathInstancePath.lineTo(3.2f, 18.8f);
                pathInstancePath.lineTo(3.2f, 15.6355f);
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
