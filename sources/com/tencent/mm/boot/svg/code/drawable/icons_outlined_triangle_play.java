package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_triangle_play extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(7.496139f, 4.8549366f);
                pathInstancePath.lineTo(18.480574f, 11.131757f);
                pathInstancePath.cubicTo(18.960093f, 11.4057665f, 19.126688f, 12.016622f, 18.852678f, 12.496139f);
                pathInstancePath.cubicTo(18.76409f, 12.65117f, 18.635605f, 12.779654f, 18.480574f, 12.868243f);
                pathInstancePath.lineTo(7.496139f, 19.145063f);
                pathInstancePath.cubicTo(7.0166216f, 19.419073f, 6.405767f, 19.252478f, 6.131757f, 18.772959f);
                pathInstancePath.cubicTo(6.0454154f, 18.621862f, 6.0f, 18.450848f, 6.0f, 18.276821f);
                pathInstancePath.lineTo(6.0f, 5.72318f);
                pathInstancePath.cubicTo(6.0f, 5.170895f, 6.4477153f, 4.72318f, 7.0f, 4.72318f);
                pathInstancePath.cubicTo(7.174027f, 4.72318f, 7.3450413f, 4.768595f, 7.496139f, 4.8549366f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.2f, 6.067816f);
                pathInstancePath.lineTo(7.2f, 17.932184f);
                pathInstancePath.lineTo(17.581324f, 12.0f);
                pathInstancePath.lineTo(7.2f, 6.067816f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
