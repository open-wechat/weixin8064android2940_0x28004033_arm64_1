package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class dot_3_circle_regular extends c {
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
                pathInstancePath.moveTo(12.0f, 22.0f);
                pathInstancePath.cubicTo(6.47715f, 22.0f, 2.0f, 17.5228f, 2.0f, 12.0f);
                pathInstancePath.cubicTo(2.0f, 6.47715f, 6.47715f, 2.0f, 12.0f, 2.0f);
                pathInstancePath.cubicTo(17.5228f, 2.0f, 22.0f, 6.47715f, 22.0f, 12.0f);
                pathInstancePath.cubicTo(22.0f, 17.5228f, 17.5228f, 22.0f, 12.0f, 22.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.0f, 20.8f);
                pathInstancePath.cubicTo(16.8601f, 20.8f, 20.8f, 16.8601f, 20.8f, 12.0f);
                pathInstancePath.cubicTo(20.8f, 7.13989f, 16.8601f, 3.2f, 12.0f, 3.2f);
                pathInstancePath.cubicTo(7.13989f, 3.2f, 3.2f, 7.13989f, 3.2f, 12.0f);
                pathInstancePath.cubicTo(3.2f, 16.8601f, 7.13989f, 20.8f, 12.0f, 20.8f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.0f, 12.0f);
                pathInstancePath.cubicTo(9.0f, 12.5523f, 8.55228f, 13.0f, 8.0f, 13.0f);
                pathInstancePath.cubicTo(7.44772f, 13.0f, 7.0f, 12.5523f, 7.0f, 12.0f);
                pathInstancePath.cubicTo(7.0f, 11.4477f, 7.44772f, 11.0f, 8.0f, 11.0f);
                pathInstancePath.cubicTo(8.55228f, 11.0f, 9.0f, 11.4477f, 9.0f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.0f, 13.0f);
                pathInstancePath.cubicTo(12.5523f, 13.0f, 13.0f, 12.5523f, 13.0f, 12.0f);
                pathInstancePath.cubicTo(13.0f, 11.4477f, 12.5523f, 11.0f, 12.0f, 11.0f);
                pathInstancePath.cubicTo(11.4477f, 11.0f, 11.0f, 11.4477f, 11.0f, 12.0f);
                pathInstancePath.cubicTo(11.0f, 12.5523f, 11.4477f, 13.0f, 12.0f, 13.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.0f, 13.0f);
                pathInstancePath.cubicTo(16.5523f, 13.0f, 17.0f, 12.5523f, 17.0f, 12.0f);
                pathInstancePath.cubicTo(17.0f, 11.4477f, 16.5523f, 11.0f, 16.0f, 11.0f);
                pathInstancePath.cubicTo(15.4477f, 11.0f, 15.0f, 11.4477f, 15.0f, 12.0f);
                pathInstancePath.cubicTo(15.0f, 12.5523f, 15.4477f, 13.0f, 16.0f, 13.0f);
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
