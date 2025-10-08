package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_like extends c {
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(13.606602f, 17.334524f);
            pathInstancePath.cubicTo(19.464466f, 11.47666f, 28.96194f, 11.47666f, 34.819805f, 17.334524f);
            pathInstancePath.cubicTo(35.368225f, 17.882944f, 36.075333f, 18.565023f, 36.941124f, 19.380762f);
            pathInstancePath.cubicTo(37.80692f, 18.565023f, 38.514027f, 17.882944f, 39.062447f, 17.334524f);
            pathInstancePath.cubicTo(44.92031f, 11.47666f, 54.417786f, 11.47666f, 60.27565f, 17.334524f);
            pathInstancePath.cubicTo(66.079025f, 23.137897f, 66.133f, 32.51349f, 60.4376f, 38.38332f);
            pathInstancePath.lineTo(39.062447f, 59.76093f);
            pathInstancePath.cubicTo(37.890934f, 60.932564f, 35.99144f, 60.932663f, 34.819805f, 59.761154f);
            pathInstancePath.cubicTo(34.819767f, 59.761116f, 34.819733f, 59.761078f, 34.819695f, 59.761044f);
            pathInstancePath.lineTo(13.443423f, 38.38455f);
            pathInstancePath.cubicTo(7.749244f, 32.51349f, 7.803227f, 23.137897f, 13.606602f, 17.334524f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
