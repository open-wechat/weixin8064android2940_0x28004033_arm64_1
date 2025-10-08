package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class kinda_wcpay_done extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16268960);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(96.0f, 176.0f);
                pathInstancePath.cubicTo(51.81722f, 176.0f, 16.0f, 140.18279f, 16.0f, 96.0f);
                pathInstancePath.cubicTo(16.0f, 51.81722f, 51.81722f, 16.0f, 96.0f, 16.0f);
                pathInstancePath.cubicTo(140.18279f, 16.0f, 176.0f, 51.81722f, 176.0f, 96.0f);
                pathInstancePath.cubicTo(176.0f, 140.18279f, 140.18279f, 176.0f, 96.0f, 176.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(86.5875f, 113.11453f);
                pathInstancePath.lineTo(64.460304f, 90.987335f);
                pathInstancePath.lineTo(56.0f, 99.44764f);
                pathInstancePath.lineTo(80.95047f, 124.41615f);
                pathInstancePath.cubicTo(80.94989f, 124.41731f, 80.95018f, 124.4176f, 80.95047f, 124.41789f);
                pathInstancePath.cubicTo(84.07402f, 127.54274f, 89.139336f, 127.54379f, 92.26331f, 124.41937f);
                pathInstancePath.lineTo(139.88225f, 76.82022f);
                pathInstancePath.lineTo(131.38203f, 68.32f);
                pathInstancePath.lineTo(86.5875f, 113.11453f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
