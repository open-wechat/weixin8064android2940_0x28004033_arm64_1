package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_anchor_seek extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(65.25f, 16.5f);
        pathInstancePath.cubicTo(66.4926f, 16.5f, 67.5f, 17.5074f, 67.5f, 18.75f);
        pathInstancePath.lineTo(67.5f, 53.25f);
        pathInstancePath.cubicTo(67.5f, 54.4926f, 66.4926f, 55.5f, 65.25f, 55.5f);
        pathInstancePath.lineTo(63.75f, 55.5f);
        pathInstancePath.cubicTo(62.5074f, 55.5f, 61.5f, 54.4926f, 61.5f, 53.25f);
        pathInstancePath.lineTo(61.5f, 18.75f);
        pathInstancePath.cubicTo(61.5f, 17.5074f, 62.5074f, 16.5f, 63.75f, 16.5f);
        pathInstancePath.lineTo(65.25f, 16.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(57.9883f, 38.4575f);
        pathInstancePath2.cubicTo(59.6944f, 37.2632f, 59.6944f, 34.7364f, 57.9883f, 33.5421f);
        pathInstancePath2.lineTo(36.2197f, 18.3042f);
        pathInstancePath2.cubicTo(34.2313f, 16.9124f, 31.4993f, 18.3349f, 31.4993f, 20.7619f);
        pathInstancePath2.lineTo(31.4993f, 33.992f);
        pathInstancePath2.cubicTo(31.3505f, 33.8277f, 31.1802f, 33.6765f, 30.9883f, 33.5421f);
        pathInstancePath2.lineTo(9.21965f, 18.3042f);
        pathInstancePath2.cubicTo(7.23132f, 16.9124f, 4.49927f, 18.3349f, 4.49927f, 20.7619f);
        pathInstancePath2.lineTo(4.49927f, 51.238f);
        pathInstancePath2.cubicTo(4.49927f, 53.6651f, 7.23133f, 55.0875f, 9.21966f, 53.6957f);
        pathInstancePath2.lineTo(30.9883f, 38.4575f);
        pathInstancePath2.cubicTo(31.1802f, 38.3232f, 31.3505f, 38.172f, 31.4993f, 38.0077f);
        pathInstancePath2.lineTo(31.4993f, 51.238f);
        pathInstancePath2.cubicTo(31.4993f, 53.6651f, 34.2313f, 55.0875f, 36.2197f, 53.6957f);
        pathInstancePath2.lineTo(57.9883f, 38.4575f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
