package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bluetooth_logo extends c {
    private final int width = 245;
    private final int height = 242;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 245;
        }
        if (i16 == 1) {
            return 242;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-3552823);
            paintInstancePaint4.setStrokeWidth(4.0f);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(123.0f, 7.0f);
            pathInstancePath.cubicTo(185.96046f, 7.0f, 237.0f, 58.039536f, 237.0f, 121.0f);
            pathInstancePath.cubicTo(237.0f, 183.96046f, 185.96046f, 235.0f, 123.0f, 235.0f);
            pathInstancePath.cubicTo(60.039536f, 235.0f, 9.0f, 183.96046f, 9.0f, 121.0f);
            pathInstancePath.cubicTo(9.0f, 58.039536f, 60.039536f, 7.0f, 123.0f, 7.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(-3552823);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(117.133484f, 111.829056f);
            pathInstancePath2.lineTo(94.750854f, 89.44642f);
            pathInstancePath2.lineTo(94.750854f, 100.31056f);
            pathInstancePath2.lineTo(116.18076f, 121.74048f);
            pathInstancePath2.lineTo(94.750854f, 143.17038f);
            pathInstancePath2.lineTo(94.750854f, 154.18599f);
            pathInstancePath2.lineTo(117.133484f, 131.80336f);
            pathInstancePath2.lineTo(117.133484f, 165.4863f);
            pathInstancePath2.lineTo(116.812836f, 165.80695f);
            pathInstancePath2.lineTo(117.133484f, 165.80695f);
            pathInstancePath2.lineTo(117.133484f, 176.5019f);
            pathInstancePath2.lineTo(149.46358f, 144.17183f);
            pathInstancePath2.lineTo(148.58734f, 143.2956f);
            pathInstancePath2.lineTo(148.59369f, 143.28926f);
            pathInstancePath2.lineTo(127.12064f, 121.81621f);
            pathInstancePath2.lineTo(148.28012f, 100.65672f);
            pathInstancePath2.lineTo(148.23923f, 100.61583f);
            pathInstancePath2.lineTo(150.24332f, 98.61174f);
            pathInstancePath2.lineTo(117.133484f, 65.501915f);
            pathInstancePath2.lineTo(117.133484f, 75.7257f);
            pathInstancePath2.lineTo(117.133484f, 111.829056f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(124.9227f, 112.99854f);
            pathInstancePath2.lineTo(139.2686f, 98.65264f);
            pathInstancePath2.lineTo(124.9227f, 84.30673f);
            pathInstancePath2.lineTo(124.9227f, 112.99854f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(124.9227f, 157.6971f);
            pathInstancePath2.lineTo(138.53004f, 144.08975f);
            pathInstancePath2.lineTo(124.9227f, 130.4824f);
            pathInstancePath2.lineTo(124.9227f, 157.6971f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
