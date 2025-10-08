package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_outlined_copy_id extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(49.5f, 63.0f);
        pathInstancePath.cubicTo(49.5f, 64.65685f, 48.156853f, 66.0f, 46.5f, 66.0f);
        pathInstancePath.lineTo(16.5f, 66.0f);
        pathInstancePath.cubicTo(14.843145f, 66.0f, 13.5f, 64.65685f, 13.5f, 63.0f);
        pathInstancePath.lineTo(13.5f, 21.0f);
        pathInstancePath.cubicTo(13.5f, 19.343145f, 14.843145f, 18.0f, 16.5f, 18.0f);
        pathInstancePath.lineTo(25.5f, 18.0f);
        pathInstancePath.lineTo(25.5f, 9.0f);
        pathInstancePath.cubicTo(25.5f, 7.343146f, 26.843145f, 6.0f, 28.5f, 6.0f);
        pathInstancePath.lineTo(49.8f, 6.0f);
        pathInstancePath.lineTo(49.799f, 6.112f);
        pathInstancePath.lineTo(61.379f, 17.7f);
        pathInstancePath.lineTo(61.5f, 17.7f);
        pathInstancePath.lineTo(61.499f, 17.82f);
        pathInstancePath.lineTo(61.5f, 17.821234f);
        pathInstancePath.lineTo(61.5f, 51.0f);
        pathInstancePath.cubicTo(61.5f, 52.656853f, 60.156853f, 54.0f, 58.5f, 54.0f);
        pathInstancePath.lineTo(49.5f, 54.0f);
        pathInstancePath.lineTo(49.5f, 63.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.2f, 9.6f);
        pathInstancePath.lineTo(29.1f, 9.6f);
        pathInstancePath.lineTo(29.1f, 50.4f);
        pathInstancePath.lineTo(57.9f, 50.4f);
        pathInstancePath.lineTo(57.9f, 21.3f);
        pathInstancePath.lineTo(51.0f, 21.3f);
        pathInstancePath.cubicTo(48.349033f, 21.3f, 46.2f, 19.150967f, 46.2f, 16.5f);
        pathInstancePath.lineTo(46.2f, 9.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(49.799f, 11.205f);
        pathInstancePath.lineTo(49.8f, 16.5f);
        pathInstancePath.cubicTo(49.8f, 17.162743f, 50.337257f, 17.7f, 51.0f, 17.7f);
        pathInstancePath.lineTo(56.291f, 17.7f);
        pathInstancePath.lineTo(49.799f, 11.205f);
        pathInstancePath.close();
        pathInstancePath.moveTo(28.5f, 54.0f);
        pathInstancePath.cubicTo(26.843145f, 54.0f, 25.5f, 52.656853f, 25.5f, 51.0f);
        pathInstancePath.lineTo(25.5f, 21.599f);
        pathInstancePath.lineTo(17.1f, 21.6f);
        pathInstancePath.lineTo(17.1f, 62.4f);
        pathInstancePath.lineTo(45.9f, 62.4f);
        pathInstancePath.lineTo(45.9f, 54.0f);
        pathInstancePath.lineTo(28.5f, 54.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
