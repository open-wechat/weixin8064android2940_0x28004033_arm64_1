package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_health_note extends c {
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
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(19.5f, 12.0f);
        pathInstancePath.lineTo(19.5f, 15.0f);
        pathInstancePath.cubicTo(19.5f, 18.238398f, 22.065575f, 20.877571f, 25.275063f, 20.995861f);
        pathInstancePath.lineTo(25.5f, 21.0f);
        pathInstancePath.lineTo(46.5f, 21.0f);
        pathInstancePath.cubicTo(49.738396f, 21.0f, 52.37757f, 18.434425f, 52.49586f, 15.224938f);
        pathInstancePath.lineTo(52.5f, 15.0f);
        pathInstancePath.lineTo(52.5f, 12.0f);
        pathInstancePath.lineTo(57.0f, 12.0f);
        pathInstancePath.cubicTo(58.656853f, 12.0f, 60.0f, 13.343145f, 60.0f, 15.0f);
        pathInstancePath.lineTo(60.0f, 63.0f);
        pathInstancePath.cubicTo(60.0f, 64.65685f, 58.656853f, 66.0f, 57.0f, 66.0f);
        pathInstancePath.lineTo(15.0f, 66.0f);
        pathInstancePath.cubicTo(13.343145f, 66.0f, 12.0f, 64.65685f, 12.0f, 63.0f);
        pathInstancePath.lineTo(12.0f, 15.0f);
        pathInstancePath.cubicTo(12.0f, 13.343145f, 13.343145f, 12.0f, 15.0f, 12.0f);
        pathInstancePath.lineTo(19.5f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(38.25f, 33.0f);
        pathInstancePath.lineTo(33.75f, 33.0f);
        pathInstancePath.lineTo(33.75f, 39.75f);
        pathInstancePath.lineTo(27.0f, 39.75f);
        pathInstancePath.lineTo(27.0f, 44.25f);
        pathInstancePath.lineTo(33.75f, 44.25f);
        pathInstancePath.lineTo(33.75f, 51.0f);
        pathInstancePath.lineTo(38.25f, 51.0f);
        pathInstancePath.lineTo(38.25f, 44.25f);
        pathInstancePath.lineTo(45.0f, 44.25f);
        pathInstancePath.lineTo(45.0f, 39.75f);
        pathInstancePath.lineTo(38.25f, 39.75f);
        pathInstancePath.lineTo(38.25f, 33.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.5f, 9.0f);
        pathInstancePath.cubicTo(48.156853f, 9.0f, 49.5f, 10.343145f, 49.5f, 12.0f);
        pathInstancePath.lineTo(49.5f, 15.0f);
        pathInstancePath.cubicTo(49.5f, 16.656855f, 48.156853f, 18.0f, 46.5f, 18.0f);
        pathInstancePath.lineTo(25.5f, 18.0f);
        pathInstancePath.cubicTo(23.843145f, 18.0f, 22.5f, 16.656855f, 22.5f, 15.0f);
        pathInstancePath.lineTo(22.5f, 12.0f);
        pathInstancePath.cubicTo(22.5f, 10.343145f, 23.843145f, 9.0f, 25.5f, 9.0f);
        pathInstancePath.lineTo(46.5f, 9.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
