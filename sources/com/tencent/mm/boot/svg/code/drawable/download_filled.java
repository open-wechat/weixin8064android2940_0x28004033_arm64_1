package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class download_filled extends c {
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(5.0f, 7.0f);
        pathInstancePath.cubicTo(4.44772f, 7.0f, 4.0f, 7.44772f, 4.0f, 8.0f);
        pathInstancePath.lineTo(4.0f, 21.0f);
        pathInstancePath.cubicTo(4.0f, 21.5523f, 4.44772f, 22.0f, 5.0f, 22.0f);
        pathInstancePath.lineTo(19.0f, 22.0f);
        pathInstancePath.cubicTo(19.5523f, 22.0f, 20.0f, 21.5523f, 20.0f, 21.0f);
        pathInstancePath.lineTo(20.0f, 8.0f);
        pathInstancePath.cubicTo(20.0f, 7.44772f, 19.5523f, 7.0f, 19.0f, 7.0f);
        pathInstancePath.lineTo(13.0001f, 7.0f);
        pathInstancePath.lineTo(13.0001f, 12.6497f);
        pathInstancePath.lineTo(14.405f, 11.2447f);
        pathInstancePath.lineTo(15.8192f, 12.6589f);
        pathInstancePath.lineTo(12.7128f, 15.7656f);
        pathInstancePath.cubicTo(12.3183f, 16.1601f, 11.6788f, 16.1601f, 11.2844f, 15.7657f);
        pathInstancePath.lineTo(8.17798f, 12.6591f);
        pathInstancePath.lineTo(9.59223f, 11.245f);
        pathInstancePath.lineTo(11.0001f, 12.6529f);
        pathInstancePath.lineTo(11.0001f, 7.0f);
        pathInstancePath.lineTo(5.0f, 7.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(13.0f, 2.0f);
        pathInstancePath2.lineTo(13.0001f, 7.0f);
        pathInstancePath2.lineTo(11.0001f, 7.0f);
        pathInstancePath2.lineTo(11.0f, 2.0f);
        pathInstancePath2.lineTo(13.0f, 2.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
