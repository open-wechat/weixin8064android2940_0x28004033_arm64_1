package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_litegame_option_bold extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(1711276032);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(2.0f, 20.0f);
        pathInstancePath.cubicTo(2.0f, 10.058874f, 10.058874f, 2.0f, 20.0f, 2.0f);
        pathInstancePath.lineTo(20.0f, 2.0f);
        pathInstancePath.cubicTo(29.941126f, 2.0f, 38.0f, 10.058874f, 38.0f, 20.0f);
        pathInstancePath.lineTo(38.0f, 20.0f);
        pathInstancePath.cubicTo(38.0f, 29.941126f, 29.941126f, 38.0f, 20.0f, 38.0f);
        pathInstancePath.lineTo(20.0f, 38.0f);
        pathInstancePath.cubicTo(10.058874f, 38.0f, 2.0f, 29.941126f, 2.0f, 20.0f);
        pathInstancePath.lineTo(2.0f, 20.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.saveLayerAlpha(null, 128, 31);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(19.9997f, 18.542f);
        pathInstancePath2.cubicTo(20.805f, 18.542f, 21.458f, 19.1947f, 21.458f, 20.0003f);
        pathInstancePath2.cubicTo(21.458f, 20.8056f, 20.805f, 21.4587f, 19.9997f, 21.4587f);
        pathInstancePath2.cubicTo(19.1944f, 21.4587f, 18.5413f, 20.8056f, 18.5413f, 20.0003f);
        pathInstancePath2.cubicTo(18.5413f, 19.1947f, 19.1944f, 18.542f, 19.9997f, 18.542f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(15.6247f, 20.0003f);
        pathInstancePath2.cubicTo(15.6247f, 20.8056f, 14.9716f, 21.4587f, 14.1663f, 21.4587f);
        pathInstancePath2.cubicTo(13.361f, 21.4587f, 12.708f, 20.8056f, 12.708f, 20.0003f);
        pathInstancePath2.cubicTo(12.708f, 19.1948f, 13.361f, 18.542f, 14.1663f, 18.542f);
        pathInstancePath2.cubicTo(14.9716f, 18.542f, 15.6247f, 19.1948f, 15.6247f, 20.0003f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(27.2913f, 20.0003f);
        pathInstancePath2.cubicTo(27.2913f, 19.1947f, 26.6383f, 18.542f, 25.833f, 18.542f);
        pathInstancePath2.cubicTo(25.0277f, 18.542f, 24.3747f, 19.1947f, 24.3747f, 20.0003f);
        pathInstancePath2.cubicTo(24.3747f, 20.8056f, 25.0277f, 21.4587f, 25.833f, 21.4587f);
        pathInstancePath2.cubicTo(26.6383f, 21.4587f, 27.2913f, 20.8056f, 27.2913f, 20.0003f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
