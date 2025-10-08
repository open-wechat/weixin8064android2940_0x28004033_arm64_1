package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_eyes_off_comment extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(17.0f, 12.0f);
        pathInstancePath.cubicTo(19.761423f, 12.0f, 22.0f, 14.238576f, 22.0f, 17.0f);
        pathInstancePath.cubicTo(22.0f, 19.761423f, 19.761423f, 22.0f, 17.0f, 22.0f);
        pathInstancePath.cubicTo(14.238576f, 22.0f, 12.0f, 19.761423f, 12.0f, 17.0f);
        pathInstancePath.cubicTo(12.0f, 14.238576f, 14.238576f, 12.0f, 17.0f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.051692f, 15.113071f);
        pathInstancePath.cubicTo(13.702494f, 15.657558f, 13.5f, 16.305132f, 13.5f, 17.0f);
        pathInstancePath.cubicTo(13.5f, 18.932997f, 15.067003f, 20.5f, 17.0f, 20.5f);
        pathInstancePath.cubicTo(17.694868f, 20.5f, 18.342442f, 20.297506f, 18.886929f, 19.948309f);
        pathInstancePath.lineTo(14.051692f, 15.113071f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.0f, 13.5f);
        pathInstancePath.cubicTo(16.305132f, 13.5f, 15.657558f, 13.702494f, 15.113071f, 14.051692f);
        pathInstancePath.lineTo(19.948309f, 18.886929f);
        pathInstancePath.cubicTo(20.297506f, 18.342442f, 20.5f, 17.694868f, 20.5f, 17.0f);
        pathInstancePath.cubicTo(20.5f, 15.067003f, 18.932997f, 13.5f, 17.0f, 13.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 2.8f);
        pathInstancePath.cubicTo(16.807985f, 2.8f, 20.972399f, 5.647857f, 23.000246f, 9.800502f);
        pathInstancePath.cubicTo(22.59191f, 10.636313f, 22.097034f, 11.419257f, 21.527794f, 12.136749f);
        pathInstancePath.cubicTo(20.356958f, 10.999647f, 18.760185f, 10.3f, 17.0f, 10.3f);
        pathInstancePath.cubicTo(16.459064f, 10.3f, 15.93356f, 10.366077f, 15.431122f, 10.490602f);
        pathInstancePath.cubicTo(15.4765215f, 10.267731f, 15.5f, 10.036607f, 15.5f, 9.8f);
        pathInstancePath.cubicTo(15.5f, 7.8670034f, 13.932997f, 6.3f, 12.0f, 6.3f);
        pathInstancePath.cubicTo(10.067003f, 6.3f, 8.5f, 7.8670034f, 8.5f, 9.8f);
        pathInstancePath.cubicTo(8.5f, 11.577803f, 9.825485f, 13.046021f, 11.542117f, 13.270319f);
        pathInstancePath.cubicTo(10.898822f, 14.260761f, 10.518794f, 15.439152f, 10.500678f, 16.70511f);
        pathInstancePath.cubicTo(6.33763f, 16.184742f, 2.8143306f, 13.514596f, 1.0002397f, 9.80049f);
        pathInstancePath.cubicTo(3.0276008f, 5.647857f, 7.1920156f, 2.8f, 12.0f, 2.8f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
