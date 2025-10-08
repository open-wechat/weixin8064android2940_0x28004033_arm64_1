package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_indicator_full_icon extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
        }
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setStrokeWidth(1.0f);
            canvas.saveLayerAlpha(null, 51, 31);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-13421773);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(24.0f, 41.6f);
            pathInstancePath.cubicTo(33.72021f, 41.6f, 41.6f, 33.72021f, 41.6f, 24.0f);
            pathInstancePath.cubicTo(41.6f, 14.279788f, 33.72021f, 6.4f, 24.0f, 6.4f);
            pathInstancePath.cubicTo(14.279788f, 6.4f, 6.4f, 14.279788f, 6.4f, 24.0f);
            pathInstancePath.cubicTo(6.4f, 33.72021f, 14.279788f, 41.6f, 24.0f, 41.6f);
            pathInstancePath.close();
            pathInstancePath.moveTo(24.0f, 44.0f);
            pathInstancePath.cubicTo(12.954305f, 44.0f, 4.0f, 35.045696f, 4.0f, 24.0f);
            pathInstancePath.cubicTo(4.0f, 12.954305f, 12.954305f, 4.0f, 24.0f, 4.0f);
            pathInstancePath.cubicTo(35.045696f, 4.0f, 44.0f, 12.954305f, 44.0f, 24.0f);
            pathInstancePath.cubicTo(44.0f, 35.045696f, 35.045696f, 44.0f, 24.0f, 44.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint5.setColor(-13421773);
            paintInstancePaint5.setStrokeWidth(2.4f);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(24.0f, 11.2f);
            pathInstancePath2.cubicTo(31.069244f, 11.2f, 36.8f, 16.930756f, 36.8f, 24.0f);
            pathInstancePath2.cubicTo(36.8f, 31.069244f, 31.069244f, 36.8f, 24.0f, 36.8f);
            pathInstancePath2.cubicTo(16.930756f, 36.8f, 11.2f, 31.069244f, 11.2f, 24.0f);
            pathInstancePath2.cubicTo(11.2f, 16.930756f, 16.930756f, 11.2f, 24.0f, 11.2f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
