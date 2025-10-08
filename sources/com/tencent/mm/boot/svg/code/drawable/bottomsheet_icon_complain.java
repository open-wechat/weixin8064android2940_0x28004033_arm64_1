package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bottomsheet_icon_complain extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 96;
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
                paintInstancePaint3.setColor(-8617851);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(88.0f, 74.0f);
                pathInstancePath.lineTo(88.0f, 74.0f);
                pathInstancePath.lineTo(56.0f, 15.0f);
                pathInstancePath.lineTo(56.0f, 15.0f);
                pathInstancePath.cubicTo(54.97f, 11.577649f, 51.78977f, 9.0f, 48.0f, 9.0f);
                pathInstancePath.cubicTo(44.21023f, 9.0f, 41.029545f, 11.577649f, 40.0f, 15.0f);
                pathInstancePath.lineTo(40.0f, 15.0f);
                pathInstancePath.lineTo(8.0f, 74.0f);
                pathInstancePath.lineTo(8.0f, 74.0f);
                pathInstancePath.cubicTo(7.5070333f, 75.54358f, 7.0f, 77.10677f, 7.0f, 79.0f);
                pathInstancePath.cubicTo(7.0f, 83.32397f, 10.671322f, 87.0f, 15.0f, 87.0f);
                pathInstancePath.cubicTo(15.497933f, 87.0f, 15.791311f, 86.98221f, 16.0f, 87.0f);
                pathInstancePath.lineTo(16.0f, 87.0f);
                pathInstancePath.lineTo(48.0f, 87.0f);
                pathInstancePath.lineTo(48.0f, 79.0f);
                pathInstancePath.lineTo(44.0f, 79.0f);
                pathInstancePath.lineTo(44.0f, 71.0f);
                pathInstancePath.lineTo(48.0f, 71.0f);
                pathInstancePath.lineTo(48.0f, 62.0f);
                pathInstancePath.lineTo(44.0f, 62.0f);
                pathInstancePath.lineTo(42.0f, 34.0f);
                pathInstancePath.lineTo(48.0f, 34.0f);
                pathInstancePath.lineTo(48.0f, 25.0f);
                pathInstancePath.lineTo(48.0f, 25.0f);
                pathInstancePath.lineTo(48.0f, 25.0f);
                pathInstancePath.lineTo(48.0f, 34.0f);
                pathInstancePath.lineTo(54.0f, 34.0f);
                pathInstancePath.lineTo(52.0f, 62.0f);
                pathInstancePath.lineTo(48.0f, 62.0f);
                pathInstancePath.lineTo(48.0f, 71.0f);
                pathInstancePath.lineTo(52.0f, 71.0f);
                pathInstancePath.lineTo(52.0f, 79.0f);
                pathInstancePath.lineTo(48.0f, 79.0f);
                pathInstancePath.lineTo(48.0f, 87.0f);
                pathInstancePath.lineTo(80.0f, 87.0f);
                pathInstancePath.lineTo(80.0f, 87.0f);
                pathInstancePath.cubicTo(80.20824f, 86.98221f, 80.50207f, 87.0f, 81.0f, 87.0f);
                pathInstancePath.cubicTo(85.328674f, 87.0f, 89.0f, 83.32397f, 89.0f, 79.0f);
                pathInstancePath.cubicTo(89.0f, 77.10677f, 88.49251f, 75.54358f, 88.0f, 74.0f);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
