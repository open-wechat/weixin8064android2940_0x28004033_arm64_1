package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class paper_pencil_filled extends c {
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(3.0f, 4.03607f);
                pathInstancePath.cubicTo(3.0f, 3.46386f, 3.47491f, 3.0f, 4.06075f, 3.0f);
                pathInstancePath.lineTo(16.7898f, 3.0f);
                pathInstancePath.cubicTo(17.3756f, 3.0f, 17.8505f, 3.46386f, 17.8505f, 4.03606f);
                pathInstancePath.lineTo(17.8505f, 12.3246f);
                pathInstancePath.lineTo(8.30376f, 21.6492f);
                pathInstancePath.lineTo(4.06075f, 21.6492f);
                pathInstancePath.cubicTo(3.47492f, 21.6492f, 3.0f, 21.1853f, 3.0f, 20.6131f);
                pathInstancePath.lineTo(3.0f, 4.03607f);
                pathInstancePath.close();
                pathInstancePath.moveTo(5.65188f, 6.02529f);
                pathInstancePath.lineTo(12.0164f, 6.02529f);
                pathInstancePath.lineTo(12.0164f, 7.57939f);
                pathInstancePath.lineTo(5.65188f, 7.57939f);
                pathInstancePath.lineTo(5.65188f, 6.02529f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.0164f, 9.15423f);
                pathInstancePath.lineTo(5.65188f, 9.15423f);
                pathInstancePath.lineTo(5.65188f, 10.7083f);
                pathInstancePath.lineTo(12.0164f, 10.7083f);
                pathInstancePath.lineTo(12.0164f, 9.15423f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.5536f, 13.0578f);
                pathInstancePath.cubicTo(19.7481f, 12.8836f, 20.0503f, 12.8964f, 20.2286f, 13.0864f);
                pathInstancePath.lineTo(20.8744f, 13.7743f);
                pathInstancePath.cubicTo(21.0527f, 13.9643f, 21.0396f, 14.2595f, 20.8451f, 14.4336f);
                pathInstancePath.lineTo(14.1847f, 20.853f);
                pathInstancePath.lineTo(11.9138f, 21.97f);
                pathInstancePath.cubicTo(11.7724f, 22.0396f, 11.6f, 21.984f, 11.5288f, 21.8459f);
                pathInstancePath.cubicTo(11.4836f, 21.7582f, 11.4887f, 21.6537f, 11.5423f, 21.5707f);
                pathInstancePath.lineTo(12.8933f, 19.477f);
                pathInstancePath.lineTo(19.5536f, 13.0578f);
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
