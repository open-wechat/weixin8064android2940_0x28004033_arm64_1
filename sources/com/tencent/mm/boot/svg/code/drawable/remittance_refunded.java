package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class remittance_refunded extends c {
    private final int width = 270;
    private final int height = 270;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 270;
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
                paintInstancePaint3.setColor(-1202386);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(130.84f, 0.0f);
                pathInstancePath.lineTo(137.49f, 0.0f);
                pathInstancePath.cubicTo(169.21f, 0.52f, 200.58f, 12.66f, 224.28f, 33.78f);
                pathInstancePath.cubicTo(252.31f, 58.19f, 269.23f, 94.64f, 270.0f, 131.79f);
                pathInstancePath.lineTo(270.0f, 137.24f);
                pathInstancePath.cubicTo(269.55f, 165.21f, 260.21f, 192.96f, 243.45f, 215.38f);
                pathInstancePath.cubicTo(219.22f, 248.49f, 179.23f, 269.26f, 138.21f, 270.0f);
                pathInstancePath.lineTo(131.99f, 270.0f);
                pathInstancePath.cubicTo(100.68f, 269.36f, 69.79f, 257.4f, 46.26f, 236.73f);
                pathInstancePath.cubicTo(17.95f, 212.27f, 0.75f, 175.62f, 0.0f, 138.21f);
                pathInstancePath.lineTo(0.0f, 132.68f);
                pathInstancePath.cubicTo(0.48f, 94.98f, 17.71f, 57.93f, 46.25f, 33.31f);
                pathInstancePath.cubicTo(69.47f, 12.83f, 99.93f, 0.99f, 130.84f, 0.0f);
                pathInstancePath.lineTo(130.84f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(71.0f, 135.0f);
                pathInstancePath.cubicTo(85.65116f, 149.34f, 100.32233f, 163.67f, 114.98349f, 178.0f);
                pathInstancePath.cubicTo(115.003494f, 166.66f, 114.98349f, 155.33f, 114.99349f, 144.0f);
                pathInstancePath.cubicTo(142.32567f, 143.99f, 169.66783f, 144.0f, 197.0f, 144.0f);
                pathInstancePath.lineTo(197.0f, 127.0f);
                pathInstancePath.lineTo(114.99349f, 127.0f);
                pathInstancePath.cubicTo(114.98349f, 115.33f, 115.003494f, 103.67f, 114.98349f, 92.0f);
                pathInstancePath.cubicTo(100.33233f, 106.34f, 85.65116f, 120.66f, 71.0f, 135.0f);
                pathInstancePath.lineTo(71.0f, 135.0f);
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
