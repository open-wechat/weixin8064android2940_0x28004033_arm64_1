package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class default_brand_contact extends c {
    private final int width = 192;
    private final int height = 192;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 192;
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-15432210);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(192.0f, 0.0f);
                pathInstancePath.lineTo(192.0f, 192.0f);
                pathInstancePath.lineTo(0.0f, 192.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(56.891357f, 44.8f);
                pathInstancePath2.cubicTo(54.926315f, 44.8f, 53.333332f, 46.40846f, 53.333332f, 48.354576f);
                pathInstancePath2.lineTo(53.333332f, 143.64542f);
                pathInstancePath2.cubicTo(53.333332f, 145.60857f, 54.924335f, 147.2f, 56.891357f, 147.2f);
                pathInstancePath2.lineTo(135.10864f, 147.2f);
                pathInstancePath2.cubicTo(137.07368f, 147.2f, 138.66667f, 145.59154f, 138.66667f, 143.64542f);
                pathInstancePath2.lineTo(138.66667f, 48.354576f);
                pathInstancePath2.cubicTo(138.66667f, 46.391438f, 137.07567f, 44.8f, 135.10864f, 44.8f);
                pathInstancePath2.lineTo(56.891357f, 44.8f);
                pathInstancePath2.lineTo(56.891357f, 44.8f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(64.0f, 76.8f);
                pathInstancePath2.lineTo(64.0f, 83.2f);
                pathInstancePath2.lineTo(108.8f, 83.2f);
                pathInstancePath2.lineTo(108.8f, 76.8f);
                pathInstancePath2.lineTo(64.0f, 76.8f);
                pathInstancePath2.lineTo(64.0f, 76.8f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(64.0f, 89.6f);
                pathInstancePath2.lineTo(64.0f, 96.0f);
                pathInstancePath2.lineTo(87.46667f, 96.0f);
                pathInstancePath2.lineTo(87.46667f, 89.6f);
                pathInstancePath2.lineTo(64.0f, 89.6f);
                pathInstancePath2.lineTo(64.0f, 89.6f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(64.0f, 102.4f);
                pathInstancePath2.lineTo(64.0f, 108.8f);
                pathInstancePath2.lineTo(91.73333f, 108.8f);
                pathInstancePath2.lineTo(91.73333f, 102.4f);
                pathInstancePath2.lineTo(64.0f, 102.4f);
                pathInstancePath2.lineTo(64.0f, 102.4f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(70.4f, 55.466667f);
                pathInstancePath2.cubicTo(73.93463f, 55.466667f, 76.8f, 58.33163f, 76.8f, 61.865753f);
                pathInstancePath2.cubicTo(76.8f, 65.39988f, 73.93463f, 68.26667f, 70.4f, 68.26667f);
                pathInstancePath2.cubicTo(66.86537f, 68.26667f, 64.0f, 65.39988f, 64.0f, 61.865753f);
                pathInstancePath2.cubicTo(64.0f, 58.33163f, 66.86537f, 55.466667f, 70.4f, 55.466667f);
                pathInstancePath2.lineTo(70.4f, 55.466667f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
