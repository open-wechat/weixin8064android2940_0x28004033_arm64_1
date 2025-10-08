package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_download_checkmark extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(8.75f, 1.0f);
        pathInstancePath.lineTo(10.25f, 1.0f);
        pathInstancePath.lineTo(10.25f, 4.0f);
        pathInstancePath.lineTo(16.0f, 4.0f);
        pathInstancePath.cubicTo(16.5523f, 4.0f, 17.0f, 4.44772f, 17.0f, 5.0f);
        pathInstancePath.lineTo(17.0f, 9.5f);
        pathInstancePath.cubicTo(12.8579f, 9.5f, 9.5f, 12.8579f, 9.5f, 17.0f);
        pathInstancePath.cubicTo(9.5f, 17.6926f, 9.59388f, 18.3633f, 9.76962f, 19.0f);
        pathInstancePath.lineTo(3.0f, 19.0f);
        pathInstancePath.cubicTo(2.44772f, 19.0f, 2.0f, 18.5523f, 2.0f, 18.0f);
        pathInstancePath.lineTo(2.0f, 5.0f);
        pathInstancePath.cubicTo(2.0f, 4.44772f, 2.44772f, 4.0f, 3.0f, 4.0f);
        pathInstancePath.lineTo(8.75f, 4.0f);
        pathInstancePath.lineTo(8.75f, 1.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.96967f, 11.5303f);
        pathInstancePath.lineTo(5.96967f, 8.53033f);
        pathInstancePath.lineTo(7.03033f, 7.46967f);
        pathInstancePath.lineTo(8.75f, 9.18934f);
        pathInstancePath.lineTo(8.75f, 4.25f);
        pathInstancePath.lineTo(10.25f, 4.25f);
        pathInstancePath.lineTo(10.25f, 9.18934f);
        pathInstancePath.lineTo(11.9697f, 7.46967f);
        pathInstancePath.lineTo(13.0303f, 8.53033f);
        pathInstancePath.lineTo(10.0303f, 11.5303f);
        pathInstancePath.lineTo(9.5f, 12.0607f);
        pathInstancePath.lineTo(8.96967f, 11.5303f);
        pathInstancePath.close();
        pathInstancePath.moveTo(23.0f, 17.0f);
        pathInstancePath.cubicTo(23.0f, 20.3137f, 20.3137f, 23.0f, 17.0f, 23.0f);
        pathInstancePath.cubicTo(13.6863f, 23.0f, 11.0f, 20.3137f, 11.0f, 17.0f);
        pathInstancePath.cubicTo(11.0f, 13.6863f, 13.6863f, 11.0f, 17.0f, 11.0f);
        pathInstancePath.cubicTo(20.3137f, 11.0f, 23.0f, 13.6863f, 23.0f, 17.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.9303f, 15.5303f);
        pathInstancePath.lineTo(16.8294f, 19.6313f);
        pathInstancePath.cubicTo(16.4818f, 19.9789f, 15.9183f, 19.9789f, 15.5708f, 19.6313f);
        pathInstancePath.lineTo(13.4697f, 17.5303f);
        pathInstancePath.lineTo(14.5303f, 16.4697f);
        pathInstancePath.lineTo(16.2001f, 18.1393f);
        pathInstancePath.lineTo(19.8696f, 14.4697f);
        pathInstancePath.lineTo(20.9303f, 15.5303f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
