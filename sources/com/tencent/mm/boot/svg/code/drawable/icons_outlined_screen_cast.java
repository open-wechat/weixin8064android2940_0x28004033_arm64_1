package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_screen_cast extends c {
    private final int width = 28;
    private final int height = 28;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 28;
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
                paintInstancePaint3.setColor(-419430401);
                paintInstancePaint3.setColor(-419430401);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(24.4999f, 3.5f);
                pathInstancePath.cubicTo(25.1443f, 3.5f, 25.6666f, 4.02233f, 25.6666f, 4.66667f);
                pathInstancePath.lineTo(25.6666f, 17.5f);
                pathInstancePath.cubicTo(25.6666f, 18.1443f, 25.1443f, 18.6667f, 24.4999f, 18.6667f);
                pathInstancePath.lineTo(18.5931f, 18.6667f);
                pathInstancePath.lineTo(21.9321f, 24.4477f);
                pathInstancePath.lineTo(20.4166f, 25.3227f);
                pathInstancePath.lineTo(18.7284f, 22.4f);
                pathInstancePath.lineTo(9.26909f, 22.4f);
                pathInstancePath.lineTo(7.58213f, 25.3227f);
                pathInstancePath.lineTo(6.06659f, 24.4477f);
                pathInstancePath.lineTo(9.40209f, 18.6667f);
                pathInstancePath.lineTo(3.49992f, 18.6667f);
                pathInstancePath.cubicTo(2.85559f, 18.6667f, 2.33325f, 18.1443f, 2.33325f, 17.5f);
                pathInstancePath.lineTo(2.33325f, 4.66667f);
                pathInstancePath.cubicTo(2.33325f, 4.02233f, 2.85559f, 3.5f, 3.49992f, 3.5f);
                pathInstancePath.lineTo(24.4999f, 3.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.5724f, 18.6667f);
                pathInstancePath.lineTo(11.4239f, 18.6667f);
                pathInstancePath.lineTo(10.0764f, 21.0f);
                pathInstancePath.lineTo(17.9199f, 21.0f);
                pathInstancePath.lineTo(16.5724f, 18.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(24.2666f, 4.9f);
                pathInstancePath.lineTo(3.73325f, 4.9f);
                pathInstancePath.lineTo(3.73325f, 17.2667f);
                pathInstancePath.lineTo(24.2666f, 17.2667f);
                pathInstancePath.lineTo(24.2666f, 4.9f);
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
