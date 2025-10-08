package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class checkbox_selected_round extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(11.0f, 3.0f);
                pathInstancePath.cubicTo(15.970563f, 3.0f, 20.0f, 7.029437f, 20.0f, 12.0f);
                pathInstancePath.cubicTo(20.0f, 16.970562f, 15.970563f, 21.0f, 11.0f, 21.0f);
                pathInstancePath.cubicTo(6.029437f, 21.0f, 2.0f, 16.970562f, 2.0f, 12.0f);
                pathInstancePath.cubicTo(2.0f, 7.029437f, 6.029437f, 3.0f, 11.0f, 3.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16268960);
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(12.0f, 22.0f);
                pathInstancePath2.cubicTo(6.4771523f, 22.0f, 2.0f, 17.522848f, 2.0f, 12.0f);
                pathInstancePath2.cubicTo(2.0f, 6.4771523f, 6.4771523f, 2.0f, 12.0f, 2.0f);
                pathInstancePath2.cubicTo(17.522848f, 2.0f, 22.0f, 6.4771523f, 22.0f, 12.0f);
                pathInstancePath2.cubicTo(22.0f, 17.522848f, 17.522848f, 22.0f, 12.0f, 22.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(10.823438f, 14.139317f);
                pathInstancePath2.lineTo(8.057538f, 11.373417f);
                pathInstancePath2.lineTo(7.0f, 12.430955f);
                pathInstancePath2.lineTo(10.1187f, 15.552128f);
                pathInstancePath2.cubicTo(10.118736f, 15.552164f, 10.1187725f, 15.5522f, 10.118809f, 15.552237f);
                pathInstancePath2.cubicTo(10.509253f, 15.9428425f, 11.142417f, 15.942974f, 11.533023f, 15.55253f);
                pathInstancePath2.lineTo(17.485281f, 9.602528f);
                pathInstancePath2.lineTo(16.422754f, 8.54f);
                pathInstancePath2.lineTo(10.823438f, 14.139317f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
