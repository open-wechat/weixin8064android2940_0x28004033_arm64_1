package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_refresh extends c {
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
        pathInstancePath.moveTo(55.091885f, 19.908117f);
        pathInstancePath.cubicTo(59.97792f, 24.794155f, 63.0f, 31.544155f, 63.0f, 39.0f);
        pathInstancePath.cubicTo(63.0f, 53.91169f, 50.91169f, 66.0f, 36.0f, 66.0f);
        pathInstancePath.cubicTo(21.088312f, 66.0f, 9.0f, 53.91169f, 9.0f, 39.0f);
        pathInstancePath.cubicTo(9.0f, 24.088312f, 21.088312f, 12.0f, 36.0f, 12.0f);
        pathInstancePath.lineTo(36.0f, 15.6f);
        pathInstancePath.cubicTo(23.076536f, 15.6f, 12.6f, 26.076536f, 12.6f, 39.0f);
        pathInstancePath.cubicTo(12.6f, 51.923462f, 23.076536f, 62.4f, 36.0f, 62.4f);
        pathInstancePath.cubicTo(48.923462f, 62.4f, 59.4f, 51.923462f, 59.4f, 39.0f);
        pathInstancePath.cubicTo(59.4f, 32.706245f, 56.908665f, 26.816067f, 52.5463f, 22.453701f);
        pathInstancePath.lineTo(55.091885f, 19.908117f);
        pathInstancePath.close();
        pathInstancePath.moveTo(34.730843f, 15.633832f);
        pathInstancePath.cubicTo(22.397545f, 16.293022f, 12.6f, 26.502342f, 12.6f, 39.0f);
        pathInstancePath.cubicTo(12.6f, 51.923462f, 23.076536f, 62.4f, 36.0f, 62.4f);
        pathInstancePath.cubicTo(48.923462f, 62.4f, 59.4f, 51.923462f, 59.4f, 39.0f);
        pathInstancePath.cubicTo(59.4f, 32.706245f, 56.908665f, 26.816067f, 52.5463f, 22.453701f);
        pathInstancePath.lineTo(55.091885f, 19.908117f);
        pathInstancePath.cubicTo(59.97792f, 24.794155f, 63.0f, 31.544155f, 63.0f, 39.0f);
        pathInstancePath.cubicTo(63.0f, 53.91169f, 50.91169f, 66.0f, 36.0f, 66.0f);
        pathInstancePath.cubicTo(21.088312f, 66.0f, 9.0f, 53.91169f, 9.0f, 39.0f);
        pathInstancePath.cubicTo(9.0f, 24.928625f, 19.764284f, 13.371382f, 33.507618f, 12.113505f);
        pathInstancePath.lineTo(29.939697f, 8.545585f);
        pathInstancePath.lineTo(32.485283f, 6.0f);
        pathInstancePath.lineTo(39.909904f, 13.424622f);
        pathInstancePath.cubicTo(40.49569f, 14.010407f, 40.49569f, 14.9601555f, 39.909904f, 15.545941f);
        pathInstancePath.lineTo(38.424976f, 17.030867f);
        pathInstancePath.lineTo(32.485283f, 22.970562f);
        pathInstancePath.lineTo(29.939697f, 20.424978f);
        pathInstancePath.lineTo(34.730843f, 15.633832f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
