package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class caption_regular extends c {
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
        pathInstancePath.moveTo(2.39844f, 6.9999f);
        pathInstancePath.cubicTo(2.39844f, 5.56396f, 3.5625f, 4.3999f, 4.99844f, 4.3999f);
        pathInstancePath.lineTo(18.9984f, 4.3999f);
        pathInstancePath.cubicTo(20.4344f, 4.3999f, 21.5984f, 5.56396f, 21.5984f, 6.9999f);
        pathInstancePath.lineTo(21.5984f, 16.9999f);
        pathInstancePath.cubicTo(21.5984f, 18.4358f, 20.4344f, 19.5999f, 18.9984f, 19.5999f);
        pathInstancePath.lineTo(4.99844f, 19.5999f);
        pathInstancePath.cubicTo(3.5625f, 19.5999f, 2.39844f, 18.4358f, 2.39844f, 16.9999f);
        pathInstancePath.lineTo(2.39844f, 6.9999f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.99844f, 5.5999f);
        pathInstancePath.cubicTo(4.22524f, 5.5999f, 3.59844f, 6.2267f, 3.59844f, 6.9999f);
        pathInstancePath.lineTo(3.59844f, 16.9999f);
        pathInstancePath.cubicTo(3.59844f, 17.7731f, 4.22524f, 18.3999f, 4.99844f, 18.3999f);
        pathInstancePath.lineTo(18.9984f, 18.3999f);
        pathInstancePath.cubicTo(19.7716f, 18.3999f, 20.3984f, 17.7731f, 20.3984f, 16.9999f);
        pathInstancePath.lineTo(20.3984f, 6.9999f);
        pathInstancePath.cubicTo(20.3984f, 6.2267f, 19.7716f, 5.5999f, 18.9984f, 5.5999f);
        pathInstancePath.lineTo(4.99844f, 5.5999f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.9984f, 15.5999f);
        pathInstancePath.lineTo(11.9984f, 15.5999f);
        pathInstancePath.cubicTo(11.6671f, 15.5999f, 11.3984f, 15.3313f, 11.3984f, 14.9999f);
        pathInstancePath.cubicTo(11.3984f, 14.6685f, 11.6671f, 14.3999f, 11.9984f, 14.3999f);
        pathInstancePath.lineTo(16.9984f, 14.3999f);
        pathInstancePath.cubicTo(17.3298f, 14.3999f, 17.5984f, 14.6685f, 17.5984f, 14.9999f);
        pathInstancePath.cubicTo(17.5984f, 15.3313f, 17.3298f, 15.5999f, 16.9984f, 15.5999f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.99844f, 14.3999f);
        pathInstancePath.cubicTo(6.66707f, 14.3999f, 6.39844f, 14.6685f, 6.39844f, 14.9999f);
        pathInstancePath.cubicTo(6.39844f, 15.3313f, 6.66707f, 15.5999f, 6.99844f, 15.5999f);
        pathInstancePath.lineTo(8.99844f, 15.5999f);
        pathInstancePath.cubicTo(9.32981f, 15.5999f, 9.59844f, 15.3313f, 9.59844f, 14.9999f);
        pathInstancePath.cubicTo(9.59844f, 14.6685f, 9.32981f, 14.3999f, 8.99844f, 14.3999f);
        pathInstancePath.lineTo(6.99844f, 14.3999f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
