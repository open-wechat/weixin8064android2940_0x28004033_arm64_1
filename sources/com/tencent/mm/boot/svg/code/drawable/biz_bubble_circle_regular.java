package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_bubble_circle_regular extends c {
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
                pathInstancePath.moveTo(8.66745f, 18.2678f);
                pathInstancePath.lineTo(9.10724f, 18.3952f);
                pathInstancePath.cubicTo(10.0285f, 18.662f, 11.0022f, 18.8f, 12.0f, 18.8f);
                pathInstancePath.cubicTo(16.8994f, 18.8f, 20.8f, 15.4845f, 20.8f, 11.5f);
                pathInstancePath.cubicTo(20.8f, 7.51548f, 16.8994f, 4.2f, 12.0f, 4.2f);
                pathInstancePath.cubicTo(7.10057f, 4.2f, 3.2f, 7.51548f, 3.2f, 11.5f);
                pathInstancePath.cubicTo(3.2f, 13.5759f, 4.25693f, 15.5261f, 6.10059f, 16.9114f);
                pathInstancePath.lineTo(6.65126f, 17.3251f);
                pathInstancePath.lineTo(6.41619f, 19.3473f);
                pathInstancePath.lineTo(8.66745f, 18.2678f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.0f, 20.0f);
                pathInstancePath.cubicTo(10.871f, 20.0f, 9.78573f, 19.841f, 8.77345f, 19.5478f);
                pathInstancePath.lineTo(5.7905f, 20.9782f);
                pathInstancePath.cubicTo(5.70535f, 21.019f, 5.61038f, 21.0349f, 5.51658f, 21.024f);
                pathInstancePath.cubicTo(5.24229f, 20.9921f, 5.04577f, 20.7439f, 5.07766f, 20.4696f);
                pathInstancePath.lineTo(5.37976f, 17.8707f);
                pathInstancePath.cubicTo(3.307f, 16.3133f, 2.0f, 14.0364f, 2.0f, 11.5f);
                pathInstancePath.cubicTo(2.0f, 6.80558f, 6.47715f, 3.0f, 12.0f, 3.0f);
                pathInstancePath.cubicTo(17.5228f, 3.0f, 22.0f, 6.80558f, 22.0f, 11.5f);
                pathInstancePath.cubicTo(22.0f, 16.1944f, 17.5228f, 20.0f, 12.0f, 20.0f);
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
