package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_improve_camera_expo_sun extends c {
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
        paintInstancePaint3.setColor(-1);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(38.16f, 61.2f);
        pathInstancePath.lineTo(38.16f, 72.0f);
        pathInstancePath.lineTo(33.84f, 72.0f);
        pathInstancePath.lineTo(33.84f, 61.2f);
        pathInstancePath.lineTo(38.16f, 61.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.6536f, 52.2917f);
        pathInstancePath.lineTo(19.7083f, 55.3464f);
        pathInstancePath.lineTo(12.0715f, 62.9832f);
        pathInstancePath.lineTo(9.01681f, 59.9285f);
        pathInstancePath.lineTo(16.6536f, 52.2917f);
        pathInstancePath.close();
        pathInstancePath.moveTo(55.3464f, 52.2917f);
        pathInstancePath.lineTo(62.9832f, 59.9285f);
        pathInstancePath.lineTo(59.9285f, 62.9832f);
        pathInstancePath.lineTo(52.2917f, 55.3464f);
        pathInstancePath.lineTo(55.3464f, 52.2917f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 18.0f);
        pathInstancePath.cubicTo(45.9411f, 18.0f, 54.0f, 26.0589f, 54.0f, 36.0f);
        pathInstancePath.cubicTo(54.0f, 45.9411f, 45.9411f, 54.0f, 36.0f, 54.0f);
        pathInstancePath.cubicTo(26.0589f, 54.0f, 18.0f, 45.9411f, 18.0f, 36.0f);
        pathInstancePath.cubicTo(18.0f, 26.0589f, 26.0589f, 18.0f, 36.0f, 18.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 22.32f);
        pathInstancePath.cubicTo(28.4447f, 22.32f, 22.32f, 28.4447f, 22.32f, 36.0f);
        pathInstancePath.cubicTo(22.32f, 43.5553f, 28.4447f, 49.68f, 36.0f, 49.68f);
        pathInstancePath.cubicTo(43.5553f, 49.68f, 49.68f, 43.5553f, 49.68f, 36.0f);
        pathInstancePath.cubicTo(49.68f, 28.4447f, 43.5553f, 22.32f, 36.0f, 22.32f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.8f, 33.84f);
        pathInstancePath.lineTo(10.8f, 38.16f);
        pathInstancePath.lineTo(0.0f, 38.16f);
        pathInstancePath.lineTo(0.0f, 33.84f);
        pathInstancePath.lineTo(10.8f, 33.84f);
        pathInstancePath.close();
        pathInstancePath.moveTo(72.0f, 33.84f);
        pathInstancePath.lineTo(72.0f, 38.16f);
        pathInstancePath.lineTo(61.2f, 38.16f);
        pathInstancePath.lineTo(61.2f, 33.84f);
        pathInstancePath.lineTo(72.0f, 33.84f);
        pathInstancePath.close();
        pathInstancePath.moveTo(59.9285f, 9.01681f);
        pathInstancePath.lineTo(62.9832f, 12.0715f);
        pathInstancePath.lineTo(55.3464f, 19.7083f);
        pathInstancePath.lineTo(52.2917f, 16.6536f);
        pathInstancePath.lineTo(59.9285f, 9.01681f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0715f, 9.01681f);
        pathInstancePath.lineTo(19.7083f, 16.6536f);
        pathInstancePath.lineTo(16.6536f, 19.7083f);
        pathInstancePath.lineTo(9.01681f, 12.0715f);
        pathInstancePath.lineTo(12.0715f, 9.01681f);
        pathInstancePath.close();
        pathInstancePath.moveTo(38.16f, 0.0f);
        pathInstancePath.lineTo(38.16f, 10.8f);
        pathInstancePath.lineTo(33.84f, 10.8f);
        pathInstancePath.lineTo(33.84f, 0.0f);
        pathInstancePath.lineTo(38.16f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(36.0f, 21.600098f);
        pathInstancePath2.cubicTo(44.947014f, 21.600098f, 52.2f, 28.853085f, 52.2f, 37.8001f);
        pathInstancePath2.cubicTo(52.2f, 46.747112f, 44.947014f, 54.0001f, 36.0f, 54.0001f);
        pathInstancePath2.cubicTo(27.052986f, 54.0001f, 19.8f, 46.747112f, 19.8f, 37.8001f);
        pathInstancePath2.cubicTo(19.8f, 28.853085f, 27.052986f, 21.600098f, 36.0f, 21.600098f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
