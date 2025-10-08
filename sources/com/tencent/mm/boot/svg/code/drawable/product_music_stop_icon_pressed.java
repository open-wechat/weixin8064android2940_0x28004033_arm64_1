package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class product_music_stop_icon_pressed extends c {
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
        paintInstancePaint3.setColor(-9276814);
        canvas.saveLayerAlpha(null, 128, 31);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(33.94f, 0.0f);
        pathInstancePath.lineTo(37.86f, 0.0f);
        pathInstancePath.cubicTo(45.96f, 0.56f, 53.93f, 3.66f, 59.96f, 9.15f);
        pathInstancePath.cubicTo(67.07f, 15.44f, 71.42f, 24.59f, 72.0f, 34.05f);
        pathInstancePath.lineTo(72.0f, 37.83f);
        pathInstancePath.cubicTo(71.46f, 47.59f, 66.85f, 57.03f, 59.39f, 63.35f);
        pathInstancePath.cubicTo(53.54f, 68.46f, 45.97f, 71.35f, 38.26f, 72.0f);
        pathInstancePath.lineTo(34.11f, 72.0f);
        pathInstancePath.cubicTo(25.1f, 71.45f, 16.32f, 67.55f, 10.09f, 60.97f);
        pathInstancePath.cubicTo(4.16f, 54.9f, 0.65f, 46.69f, 0.0f, 38.25f);
        pathInstancePath.lineTo(0.0f, 34.13f);
        pathInstancePath.cubicTo(0.55f, 24.37f, 5.18f, 14.93f, 12.65f, 8.61f);
        pathInstancePath.cubicTo(18.55f, 3.47f, 26.18f, 0.61f, 33.94f, 0.0f);
        pathInstancePath.lineTo(33.94f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(29.4f, 3.66f);
        pathInstancePath.cubicTo(23.12f, 4.97f, 17.2f, 8.12f, 12.68f, 12.67f);
        pathInstancePath.cubicTo(2.03f, 22.96f, -0.12f, 40.65f, 7.83f, 53.16f);
        pathInstancePath.cubicTo(16.0f, 67.24f, 35.31f, 73.15f, 49.93f, 65.9f);
        pathInstancePath.cubicTo(64.75f, 59.37f, 72.74f, 41.04f, 67.36f, 25.73f);
        pathInstancePath.cubicTo(62.61f, 10.2f, 45.28f, 0.06f, 29.4f, 3.66f);
        pathInstancePath.lineTo(29.4f, 3.66f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(24.0f, 24.0f);
        pathInstancePath2.lineTo(48.0f, 24.0f);
        pathInstancePath2.lineTo(48.0f, 48.0f);
        pathInstancePath2.lineTo(24.0f, 48.0f);
        pathInstancePath2.lineTo(24.0f, 24.0f);
        pathInstancePath2.lineTo(24.0f, 24.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
