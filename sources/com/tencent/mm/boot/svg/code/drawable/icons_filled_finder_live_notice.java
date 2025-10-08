package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_finder_live_notice extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 20;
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
                pathInstancePath.moveTo(5.57857f, 3.21429f);
                pathInstancePath.lineTo(6.82857f, 3.21429f);
                pathInstancePath.lineTo(6.82857f, 4.41484f);
                pathInstancePath.lineTo(13.1714f, 4.41484f);
                pathInstancePath.lineTo(13.1714f, 3.21429f);
                pathInstancePath.lineTo(14.4214f, 3.21429f);
                pathInstancePath.lineTo(14.4214f, 4.41484f);
                pathInstancePath.lineTo(16.5495f, 4.41484f);
                pathInstancePath.cubicTo(16.9514f, 4.41484f, 17.2772f, 4.74064f, 17.2772f, 5.14254f);
                pathInstancePath.lineTo(17.2772f, 16.058f);
                pathInstancePath.cubicTo(17.2772f, 16.4599f, 16.9514f, 16.7857f, 16.5495f, 16.7857f);
                pathInstancePath.lineTo(3.45091f, 16.7857f);
                pathInstancePath.cubicTo(3.04901f, 16.7857f, 2.72321f, 16.4599f, 2.72321f, 16.058f);
                pathInstancePath.lineTo(2.72321f, 5.14254f);
                pathInstancePath.cubicTo(2.72321f, 4.74064f, 3.04901f, 4.41484f, 3.45091f, 4.41484f);
                pathInstancePath.lineTo(5.57857f, 4.41484f);
                pathInstancePath.lineTo(5.57857f, 3.21429f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.0268f, 5.66432f);
                pathInstancePath.lineTo(3.97321f, 5.66432f);
                pathInstancePath.lineTo(3.97321f, 7.80718f);
                pathInstancePath.lineTo(16.0268f, 7.80718f);
                pathInstancePath.lineTo(16.0268f, 5.66432f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.6939f, 10.4451f);
                pathInstancePath.lineTo(9.77916f, 14.3599f);
                pathInstancePath.cubicTo(9.38039f, 14.7586f, 8.73387f, 14.7586f, 8.33511f, 14.3599f);
                pathInstancePath.lineTo(6.31126f, 12.336f);
                pathInstancePath.lineTo(7.11351f, 11.5338f);
                pathInstancePath.lineTo(9.05713f, 13.4774f);
                pathInstancePath.lineTo(12.8917f, 9.64285f);
                pathInstancePath.lineTo(13.6939f, 10.4451f);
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
