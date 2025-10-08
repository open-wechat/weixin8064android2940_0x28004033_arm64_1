package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class video_emoji_trim_thumb extends c {
    private final int width = 16;
    private final int height = 56;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 16;
        }
        if (i16 == 1) {
            return 56;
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
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(12.0f, 0.0f);
        pathInstancePath.cubicTo(14.2091f, 0.0f, 16.0f, 1.79086f, 16.0f, 4.0f);
        pathInstancePath.lineTo(16.0f, 52.0f);
        pathInstancePath.cubicTo(16.0f, 54.2091f, 14.2091f, 56.0f, 12.0f, 56.0f);
        pathInstancePath.lineTo(0.0f, 56.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(1275068416);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(5.0f, 24.0f);
        pathInstancePath2.cubicTo(5.0f, 23.447716f, 5.4477153f, 23.0f, 6.0f, 23.0f);
        pathInstancePath2.lineTo(6.0f, 23.0f);
        pathInstancePath2.cubicTo(6.5522847f, 23.0f, 7.0f, 23.447716f, 7.0f, 24.0f);
        pathInstancePath2.lineTo(7.0f, 32.0f);
        pathInstancePath2.cubicTo(7.0f, 32.552284f, 6.5522847f, 33.0f, 6.0f, 33.0f);
        pathInstancePath2.lineTo(6.0f, 33.0f);
        pathInstancePath2.cubicTo(5.4477153f, 33.0f, 5.0f, 32.552284f, 5.0f, 32.0f);
        pathInstancePath2.lineTo(5.0f, 24.0f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(1275068416);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(9.0f, 24.0f);
        pathInstancePath3.cubicTo(9.0f, 23.447716f, 9.447715f, 23.0f, 10.0f, 23.0f);
        pathInstancePath3.lineTo(10.0f, 23.0f);
        pathInstancePath3.cubicTo(10.552285f, 23.0f, 11.0f, 23.447716f, 11.0f, 24.0f);
        pathInstancePath3.lineTo(11.0f, 32.0f);
        pathInstancePath3.cubicTo(11.0f, 32.552284f, 10.552285f, 33.0f, 10.0f, 33.0f);
        pathInstancePath3.lineTo(10.0f, 33.0f);
        pathInstancePath3.cubicTo(9.447715f, 33.0f, 9.0f, 32.552284f, 9.0f, 32.0f);
        pathInstancePath3.lineTo(9.0f, 24.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
