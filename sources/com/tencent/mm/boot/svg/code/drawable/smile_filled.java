package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class smile_filled extends c {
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
                pathInstancePath.moveTo(12.0f, 22.0f);
                pathInstancePath.cubicTo(17.5228f, 22.0f, 22.0f, 17.5228f, 22.0f, 12.0f);
                pathInstancePath.cubicTo(22.0f, 6.47715f, 17.5228f, 2.0f, 12.0f, 2.0f);
                pathInstancePath.cubicTo(6.47715f, 2.0f, 2.0f, 6.47715f, 2.0f, 12.0f);
                pathInstancePath.cubicTo(2.0f, 17.5228f, 6.47715f, 22.0f, 12.0f, 22.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.4776f, 13.0f);
                pathInstancePath.cubicTo(17.225f, 15.8033f, 14.869f, 18.0f, 12.0f, 18.0f);
                pathInstancePath.cubicTo(9.13098f, 18.0f, 6.77504f, 15.8033f, 6.52242f, 13.0f);
                pathInstancePath.lineTo(17.4776f, 13.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.0f, 9.0f);
                pathInstancePath.cubicTo(10.0f, 9.82843f, 9.32843f, 10.5f, 8.5f, 10.5f);
                pathInstancePath.cubicTo(7.67157f, 10.5f, 7.0f, 9.82843f, 7.0f, 9.0f);
                pathInstancePath.cubicTo(7.0f, 8.17157f, 7.67157f, 7.5f, 8.5f, 7.5f);
                pathInstancePath.cubicTo(9.32843f, 7.5f, 10.0f, 8.17157f, 10.0f, 9.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.5f, 10.5f);
                pathInstancePath.cubicTo(16.3284f, 10.5f, 17.0f, 9.82843f, 17.0f, 9.0f);
                pathInstancePath.cubicTo(17.0f, 8.17157f, 16.3284f, 7.5f, 15.5f, 7.5f);
                pathInstancePath.cubicTo(14.6716f, 7.5f, 14.0f, 8.17157f, 14.0f, 9.0f);
                pathInstancePath.cubicTo(14.0f, 9.82843f, 14.6716f, 10.5f, 15.5f, 10.5f);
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
