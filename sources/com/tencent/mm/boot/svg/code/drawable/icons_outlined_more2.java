package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_more2 extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(36.0f, 66.0f);
                pathInstancePath.cubicTo(19.431458f, 66.0f, 6.0f, 52.568542f, 6.0f, 36.0f);
                pathInstancePath.cubicTo(6.0f, 19.431458f, 19.431458f, 6.0f, 36.0f, 6.0f);
                pathInstancePath.cubicTo(52.568542f, 6.0f, 66.0f, 19.431458f, 66.0f, 36.0f);
                pathInstancePath.cubicTo(66.0f, 52.568542f, 52.568542f, 66.0f, 36.0f, 66.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.0f, 62.4f);
                pathInstancePath.cubicTo(50.58032f, 62.4f, 62.4f, 50.58032f, 62.4f, 36.0f);
                pathInstancePath.cubicTo(62.4f, 21.419683f, 50.58032f, 9.6f, 36.0f, 9.6f);
                pathInstancePath.cubicTo(21.419683f, 9.6f, 9.6f, 21.419683f, 9.6f, 36.0f);
                pathInstancePath.cubicTo(9.6f, 50.58032f, 21.419683f, 62.4f, 36.0f, 62.4f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(36.0f, 39.0f);
                pathInstancePath2.cubicTo(34.343147f, 39.0f, 33.0f, 37.656853f, 33.0f, 36.0f);
                pathInstancePath2.cubicTo(33.0f, 34.343147f, 34.343147f, 33.0f, 36.0f, 33.0f);
                pathInstancePath2.cubicTo(37.656853f, 33.0f, 39.0f, 34.343147f, 39.0f, 36.0f);
                pathInstancePath2.cubicTo(39.0f, 37.656853f, 37.656853f, 39.0f, 36.0f, 39.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(48.0f, 39.0f);
                pathInstancePath2.cubicTo(46.343147f, 39.0f, 45.0f, 37.656853f, 45.0f, 36.0f);
                pathInstancePath2.cubicTo(45.0f, 34.343147f, 46.343147f, 33.0f, 48.0f, 33.0f);
                pathInstancePath2.cubicTo(49.656853f, 33.0f, 51.0f, 34.343147f, 51.0f, 36.0f);
                pathInstancePath2.cubicTo(51.0f, 37.656853f, 49.656853f, 39.0f, 48.0f, 39.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(24.0f, 39.0f);
                pathInstancePath2.cubicTo(22.343145f, 39.0f, 21.0f, 37.656853f, 21.0f, 36.0f);
                pathInstancePath2.cubicTo(21.0f, 34.343147f, 22.343145f, 33.0f, 24.0f, 33.0f);
                pathInstancePath2.cubicTo(25.656855f, 33.0f, 27.0f, 34.343147f, 27.0f, 36.0f);
                pathInstancePath2.cubicTo(27.0f, 37.656853f, 25.656855f, 39.0f, 24.0f, 39.0f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
