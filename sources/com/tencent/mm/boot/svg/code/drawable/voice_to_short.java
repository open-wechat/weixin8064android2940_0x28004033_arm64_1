package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voice_to_short extends c {
    private final int width = 80;
    private final int height = 80;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 80;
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
                paintInstancePaint3.setColor(-1);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(40.0f, 73.333336f);
                pathInstancePath.cubicTo(21.590508f, 73.333336f, 6.6666665f, 58.409492f, 6.6666665f, 40.0f);
                pathInstancePath.cubicTo(6.6666665f, 21.590508f, 21.590508f, 6.6666665f, 40.0f, 6.6666665f);
                pathInstancePath.cubicTo(58.409492f, 6.6666665f, 73.333336f, 21.590508f, 73.333336f, 40.0f);
                pathInstancePath.cubicTo(73.333336f, 58.409492f, 58.409492f, 73.333336f, 40.0f, 73.333336f);
                pathInstancePath.close();
                pathInstancePath.moveTo(37.45573f, 20.452475f);
                pathInstancePath.lineTo(37.820312f, 45.77474f);
                pathInstancePath.lineTo(42.172527f, 45.77474f);
                pathInstancePath.lineTo(42.53711f, 20.452475f);
                pathInstancePath.lineTo(37.45573f, 20.452475f);
                pathInstancePath.close();
                pathInstancePath.moveTo(39.985027f, 57.008465f);
                pathInstancePath.cubicTo(41.69401f, 57.008465f, 42.99284f, 55.73242f, 42.99284f, 54.06901f);
                pathInstancePath.cubicTo(42.99284f, 52.405598f, 41.69401f, 51.12956f, 39.985027f, 51.12956f);
                pathInstancePath.cubicTo(38.321617f, 51.12956f, 37.0f, 52.405598f, 37.0f, 54.06901f);
                pathInstancePath.cubicTo(37.0f, 55.73242f, 38.321617f, 57.008465f, 39.985027f, 57.008465f);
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
