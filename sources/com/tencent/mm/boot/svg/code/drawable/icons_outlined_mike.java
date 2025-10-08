package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_mike extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
        if (i16 != 2) {
            return 0;
        }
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
        paintInstancePaint3.setColor(-2565928);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(72.0f, 0.0f);
        pathInstancePath.lineTo(72.0f, 72.0f);
        pathInstancePath.lineTo(0.0f, 72.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.saveLayerAlpha(null, 0, 31);
        canvas.drawPath(pathInstancePath, c.instancePaint(paintInstancePaint3, looper));
        canvas.restore();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(26.1f, 19.5f);
        pathInstancePath2.lineTo(26.1f, 37.5f);
        pathInstancePath2.cubicTo(26.1f, 42.96762f, 30.532381f, 47.4f, 36.0f, 47.4f);
        pathInstancePath2.cubicTo(41.46762f, 47.4f, 45.9f, 42.96762f, 45.9f, 37.5f);
        pathInstancePath2.lineTo(45.9f, 19.5f);
        pathInstancePath2.cubicTo(45.9f, 14.032381f, 41.46762f, 9.6f, 36.0f, 9.6f);
        pathInstancePath2.cubicTo(30.532381f, 9.6f, 26.1f, 14.032381f, 26.1f, 19.5f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(17.1f, 33.0f);
        pathInstancePath2.lineTo(17.1f, 37.5f);
        pathInstancePath2.cubicTo(17.1f, 47.938183f, 25.56182f, 56.4f, 36.0f, 56.4f);
        pathInstancePath2.cubicTo(46.438183f, 56.4f, 54.9f, 47.938183f, 54.9f, 37.5f);
        pathInstancePath2.lineTo(54.9f, 33.0f);
        pathInstancePath2.lineTo(58.5f, 33.0f);
        pathInstancePath2.lineTo(58.5f, 37.5f);
        pathInstancePath2.cubicTo(58.5f, 49.320705f, 49.38451f, 59.01237f, 37.799442f, 59.929092f);
        pathInstancePath2.lineTo(37.8f, 69.0f);
        pathInstancePath2.lineTo(34.2f, 69.0f);
        pathInstancePath2.lineTo(34.19956f, 59.929012f);
        pathInstancePath2.cubicTo(22.614965f, 59.011814f, 13.5f, 49.320366f, 13.5f, 37.5f);
        pathInstancePath2.lineTo(13.5f, 33.0f);
        pathInstancePath2.lineTo(17.1f, 33.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(36.0f, 6.0f);
        pathInstancePath2.cubicTo(43.455845f, 6.0f, 49.5f, 12.044156f, 49.5f, 19.5f);
        pathInstancePath2.lineTo(49.5f, 37.5f);
        pathInstancePath2.cubicTo(49.5f, 44.955845f, 43.455845f, 51.0f, 36.0f, 51.0f);
        pathInstancePath2.cubicTo(28.544155f, 51.0f, 22.5f, 44.955845f, 22.5f, 37.5f);
        pathInstancePath2.lineTo(22.5f, 19.5f);
        pathInstancePath2.cubicTo(22.5f, 12.044156f, 28.544155f, 6.0f, 36.0f, 6.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
