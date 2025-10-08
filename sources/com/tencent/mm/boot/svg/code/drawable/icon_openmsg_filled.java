package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_openmsg_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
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
                pathInstancePath.moveTo(4.92893f, 4.92892f);
                pathInstancePath.cubicTo(8.83418f, 1.02367f, 15.1658f, 1.02367f, 19.0711f, 4.92892f);
                pathInstancePath.cubicTo(22.9763f, 8.83416f, 22.9763f, 15.1658f, 19.0711f, 19.0711f);
                pathInstancePath.cubicTo(15.1658f, 22.9763f, 8.83417f, 22.9763f, 4.92893f, 19.0711f);
                pathInstancePath.cubicTo(1.02369f, 15.1658f, 1.02369f, 8.83416f, 4.92893f, 4.92892f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.9854f, 14.7658f);
                pathInstancePath.lineTo(14.0332f, 11.3126f);
                pathInstancePath.lineTo(8.88947f, 16.4564f);
                pathInstancePath.lineTo(7.54597f, 15.1129f);
                pathInstancePath.lineTo(12.6931f, 9.9657f);
                pathInstancePath.lineTo(9.18628f, 9.96571f);
                pathInstancePath.lineTo(9.18628f, 8.06581f);
                pathInstancePath.lineTo(14.5363f, 8.06581f);
                pathInstancePath.cubicTo(15.2819f, 8.06581f, 15.8863f, 8.67023f, 15.8863f, 9.41581f);
                pathInstancePath.lineTo(15.8863f, 14.7658f);
                pathInstancePath.lineTo(13.9854f, 14.7658f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
