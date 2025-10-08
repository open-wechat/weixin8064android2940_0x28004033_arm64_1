package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class album_group_icon_normal extends c {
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(60.898438f, 59.398438f);
        pathInstancePath.lineTo(60.898438f, 57.945312f);
        pathInstancePath.cubicTo(60.898438f, 57.257812f, 60.195312f, 56.128906f, 59.578125f, 55.83203f);
        pathInstancePath.lineTo(42.597656f, 47.546875f);
        pathInstancePath.cubicTo(38.01953f, 45.3125f, 36.88672f, 39.910156f, 40.16797f, 36.01953f);
        pathInstancePath.lineTo(41.253906f, 34.734375f);
        pathInstancePath.cubicTo(42.90625f, 32.773438f, 44.398438f, 28.691406f, 44.398438f, 26.128906f);
        pathInstancePath.lineTo(44.398438f, 21.0f);
        pathInstancePath.cubicTo(44.398438f, 16.363281f, 40.63672f, 12.601562f, 36.0f, 12.601562f);
        pathInstancePath.cubicTo(31.367188f, 12.601562f, 27.601562f, 16.367188f, 27.601562f, 21.0f);
        pathInstancePath.lineTo(27.601562f, 26.128906f);
        pathInstancePath.cubicTo(27.601562f, 28.695312f, 29.085938f, 32.76172f, 30.746094f, 34.73047f);
        pathInstancePath.lineTo(31.832031f, 36.015625f);
        pathInstancePath.cubicTo(35.121094f, 39.910156f, 33.976562f, 45.3125f, 29.402344f, 47.54297f);
        pathInstancePath.lineTo(12.421875f, 55.828125f);
        pathInstancePath.cubicTo(11.8125f, 56.128906f, 11.101562f, 57.265625f, 11.101562f, 57.945312f);
        pathInstancePath.lineTo(11.101562f, 59.398438f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.5f, 60.0f);
        pathInstancePath.lineTo(7.5f, 57.945312f);
        pathInstancePath.cubicTo(7.5f, 55.890625f, 8.996094f, 53.496094f, 10.84375f, 52.59375f);
        pathInstancePath.lineTo(27.824219f, 44.308594f);
        pathInstancePath.cubicTo(30.285156f, 43.10547f, 30.859375f, 40.445312f, 29.082031f, 38.335938f);
        pathInstancePath.lineTo(27.996094f, 37.05078f);
        pathInstancePath.cubicTo(25.789062f, 34.433594f, 24.0f, 29.546875f, 24.0f, 26.128906f);
        pathInstancePath.lineTo(24.0f, 21.0f);
        pathInstancePath.cubicTo(24.0f, 14.371094f, 29.386719f, 9.0f, 36.0f, 9.0f);
        pathInstancePath.cubicTo(42.628906f, 9.0f, 48.0f, 14.378906f, 48.0f, 21.0f);
        pathInstancePath.lineTo(48.0f, 26.128906f);
        pathInstancePath.cubicTo(48.0f, 29.546875f, 46.203125f, 34.44922f, 44.003906f, 37.054688f);
        pathInstancePath.lineTo(42.91797f, 38.339844f);
        pathInstancePath.cubicTo(41.152344f, 40.4375f, 41.703125f, 43.10547f, 44.17578f, 44.3125f);
        pathInstancePath.lineTo(61.15625f, 52.59375f);
        pathInstancePath.cubicTo(63.003906f, 53.496094f, 64.5f, 55.875f, 64.5f, 57.945312f);
        pathInstancePath.lineTo(64.5f, 60.0f);
        pathInstancePath.cubicTo(64.5f, 61.65625f, 63.15625f, 63.0f, 61.5f, 63.0f);
        pathInstancePath.lineTo(10.5f, 63.0f);
        pathInstancePath.cubicTo(8.84375f, 63.0f, 7.5f, 61.65625f, 7.5f, 60.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.5f, 60.0f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
