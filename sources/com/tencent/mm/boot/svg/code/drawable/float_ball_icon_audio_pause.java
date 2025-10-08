package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_icon_audio_pause extends c {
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
        paintInstancePaint3.setColor(-436207616);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(19.5f, 12.0f);
        pathInstancePath.lineTo(25.5f, 12.0f);
        pathInstancePath.cubicTo(27.156855f, 12.0f, 28.5f, 13.432689f, 28.5f, 15.2f);
        pathInstancePath.lineTo(28.5f, 56.8f);
        pathInstancePath.cubicTo(28.5f, 58.56731f, 27.156855f, 60.0f, 25.5f, 60.0f);
        pathInstancePath.lineTo(19.5f, 60.0f);
        pathInstancePath.cubicTo(17.843145f, 60.0f, 16.5f, 58.56731f, 16.5f, 56.8f);
        pathInstancePath.lineTo(16.5f, 15.2f);
        pathInstancePath.cubicTo(16.5f, 13.432689f, 17.843145f, 12.0f, 19.5f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.5f, 12.0f);
        pathInstancePath.lineTo(52.5f, 12.0f);
        pathInstancePath.cubicTo(54.156853f, 12.0f, 55.5f, 13.432689f, 55.5f, 15.2f);
        pathInstancePath.lineTo(55.5f, 56.8f);
        pathInstancePath.cubicTo(55.5f, 58.56731f, 54.156853f, 60.0f, 52.5f, 60.0f);
        pathInstancePath.lineTo(46.5f, 60.0f);
        pathInstancePath.cubicTo(44.843147f, 60.0f, 43.5f, 58.56731f, 43.5f, 56.8f);
        pathInstancePath.lineTo(43.5f, 15.2f);
        pathInstancePath.cubicTo(43.5f, 13.432689f, 44.843147f, 12.0f, 46.5f, 12.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
