package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class dot_3_filled extends c {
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(7.0f, 12.0f);
                pathInstancePath.cubicTo(7.0f, 13.1044f, 6.1044f, 14.0f, 5.0f, 14.0f);
                pathInstancePath.cubicTo(3.8956f, 14.0f, 3.0f, 13.1044f, 3.0f, 12.0f);
                pathInstancePath.cubicTo(3.0f, 10.8952f, 3.8956f, 10.0f, 5.0f, 10.0f);
                pathInstancePath.cubicTo(6.1044f, 10.0f, 7.0f, 10.8952f, 7.0f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.0f, 10.0f);
                pathInstancePath.cubicTo(13.1044f, 10.0f, 14.0f, 10.8952f, 14.0f, 12.0f);
                pathInstancePath.cubicTo(14.0f, 13.1044f, 13.1044f, 14.0f, 12.0f, 14.0f);
                pathInstancePath.cubicTo(10.8956f, 14.0f, 10.0f, 13.1044f, 10.0f, 12.0f);
                pathInstancePath.cubicTo(10.0f, 10.8952f, 10.8956f, 10.0f, 12.0f, 10.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.0f, 10.0f);
                pathInstancePath.cubicTo(20.1044f, 10.0f, 21.0f, 10.8952f, 21.0f, 12.0f);
                pathInstancePath.cubicTo(21.0f, 13.1044f, 20.1044f, 14.0f, 19.0f, 14.0f);
                pathInstancePath.cubicTo(17.8956f, 14.0f, 17.0f, 13.1044f, 17.0f, 12.0f);
                pathInstancePath.cubicTo(17.0f, 10.8952f, 17.8956f, 10.0f, 19.0f, 10.0f);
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
