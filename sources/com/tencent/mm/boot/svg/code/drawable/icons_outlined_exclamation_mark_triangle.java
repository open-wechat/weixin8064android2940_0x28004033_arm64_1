package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_exclamation_mark_triangle extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(2.73202f, 21.0542f);
                pathInstancePath.cubicTo(2.17973f, 21.0543f, 1.73198f, 20.6066f, 1.73193f, 20.0543f);
                pathInstancePath.cubicTo(1.73192f, 19.8788f, 1.77811f, 19.7063f, 1.86585f, 19.5543f);
                pathInstancePath.lineTo(11.1323f, 3.50014f);
                pathInstancePath.cubicTo(11.4084f, 3.02182f, 12.0199f, 2.85787f, 12.4983f, 3.13396f);
                pathInstancePath.cubicTo(12.6503f, 3.22172f, 12.7766f, 3.34796f, 12.8644f, 3.49998f);
                pathInstancePath.lineTo(22.1339f, 19.5526f);
                pathInstancePath.cubicTo(22.4101f, 20.0309f, 22.2463f, 20.6425f, 21.768f, 20.9187f);
                pathInstancePath.cubicTo(21.616f, 21.0064f, 21.4435f, 21.0527f, 21.268f, 21.0527f);
                pathInstancePath.lineTo(2.73202f, 21.0542f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.9985f, 4.40009f);
                pathInstancePath.lineTo(3.07837f, 19.8542f);
                pathInstancePath.lineTo(20.9215f, 19.8527f);
                pathInstancePath.lineTo(11.9985f, 4.40009f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.3726f, 9.9541f);
                pathInstancePath.lineTo(12.6274f, 9.9541f);
                pathInstancePath.lineTo(12.5298f, 14.6758f);
                pathInstancePath.lineTo(11.4702f, 14.6758f);
                pathInstancePath.lineTo(11.3726f, 9.9541f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.9976f, 17.0977f);
                pathInstancePath.cubicTo(11.6021f, 17.0977f, 11.2896f, 16.79f, 11.2896f, 16.4043f);
                pathInstancePath.cubicTo(11.2896f, 16.0186f, 11.6021f, 15.7158f, 11.9976f, 15.7158f);
                pathInstancePath.cubicTo(12.3979f, 15.7158f, 12.7104f, 16.0186f, 12.7104f, 16.4043f);
                pathInstancePath.cubicTo(12.7104f, 16.79f, 12.3979f, 17.0977f, 11.9976f, 17.0977f);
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
