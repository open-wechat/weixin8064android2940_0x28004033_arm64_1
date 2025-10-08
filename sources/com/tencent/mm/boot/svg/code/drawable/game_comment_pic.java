package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_comment_pic extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 32;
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(3.98909f, 5.33336f);
                pathInstancePath.lineTo(28.011f, 5.33336f);
                pathInstancePath.cubicTo(28.7263f, 5.33336f, 29.3334f, 5.97487f, 29.3334f, 6.76622f);
                pathInstancePath.lineTo(29.3334f, 20.6666f);
                pathInstancePath.lineTo(29.3334f, 20.6667f);
                pathInstancePath.lineTo(29.3334f, 20.6667f);
                pathInstancePath.lineTo(29.3334f, 25.2338f);
                pathInstancePath.cubicTo(29.3334f, 26.0282f, 28.7413f, 26.6667f, 28.011f, 26.6667f);
                pathInstancePath.lineTo(3.98909f, 26.6667f);
                pathInstancePath.cubicTo(3.27376f, 26.6667f, 2.66669f, 26.0252f, 2.66669f, 25.2338f);
                pathInstancePath.lineTo(2.66669f, 6.76622f);
                pathInstancePath.cubicTo(2.66669f, 5.97182f, 3.25875f, 5.33336f, 3.98909f, 5.33336f);
                pathInstancePath.close();
                pathInstancePath.moveTo(27.7333f, 19.2117f);
                pathInstancePath.lineTo(27.7333f, 6.93336f);
                pathInstancePath.lineTo(4.26662f, 6.93336f);
                pathInstancePath.lineTo(4.26662f, 18.7897f);
                pathInstancePath.lineTo(10.9324f, 13.399f);
                pathInstancePath.cubicTo(11.5491f, 12.9002f, 12.5396f, 12.9244f, 13.1341f, 13.4468f);
                pathInstancePath.lineTo(19.1026f, 18.691f);
                pathInstancePath.lineTo(22.1455f, 16.1033f);
                pathInstancePath.cubicTo(22.7618f, 15.5793f, 23.7424f, 15.5899f, 24.3407f, 16.1268f);
                pathInstancePath.lineTo(27.7333f, 19.2117f);
                pathInstancePath.close();
                pathInstancePath.moveTo(4.26662f, 20.8475f);
                pathInstancePath.lineTo(12.0082f, 14.5868f);
                pathInstancePath.lineTo(19.7483f, 21.3333f);
                pathInstancePath.lineTo(22.11f, 21.3333f);
                pathInstancePath.lineTo(20.3174f, 19.7583f);
                pathInstancePath.lineTo(23.235f, 17.2772f);
                pathInstancePath.lineTo(27.7333f, 21.3247f);
                pathInstancePath.lineTo(27.7333f, 25.0667f);
                pathInstancePath.lineTo(4.26662f, 25.0667f);
                pathInstancePath.lineTo(4.26662f, 20.8475f);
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
