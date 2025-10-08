package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_icon_specialplay_regular extends c {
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
                paintInstancePaint3.setColor(-16777216);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(7.11314f, 4.14485f);
                pathInstancePath.lineTo(18.9566f, 11.0454f);
                pathInstancePath.cubicTo(19.4736f, 11.3466f, 19.6532f, 12.0182f, 19.3578f, 12.5453f);
                pathInstancePath.cubicTo(19.2622f, 12.7158f, 19.1237f, 12.857f, 18.9566f, 12.9544f);
                pathInstancePath.lineTo(7.11314f, 19.855f);
                pathInstancePath.cubicTo(6.59612f, 20.1562f, 5.9375f, 19.973f, 5.64206f, 19.4459f);
                pathInstancePath.cubicTo(5.54897f, 19.2798f, 5.5f, 19.0918f, 5.5f, 18.9004f);
                pathInstancePath.lineTo(5.5f, 5.09937f);
                pathInstancePath.cubicTo(5.5f, 4.4922f, 5.98273f, 4.0f, 6.5782f, 4.0f);
                pathInstancePath.cubicTo(6.76584f, 4.0f, 6.95022f, 4.04993f, 7.11314f, 4.14485f);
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
