package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fav_note_toolbar_voice extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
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
            pathInstancePath.moveTo(26.1f, 19.5f);
            pathInstancePath.lineTo(26.1f, 37.5f);
            pathInstancePath.cubicTo(26.1f, 42.96762f, 30.532381f, 47.4f, 36.0f, 47.4f);
            pathInstancePath.cubicTo(41.46762f, 47.4f, 45.9f, 42.96762f, 45.9f, 37.5f);
            pathInstancePath.lineTo(45.9f, 19.5f);
            pathInstancePath.cubicTo(45.9f, 14.032381f, 41.46762f, 9.6f, 36.0f, 9.6f);
            pathInstancePath.cubicTo(30.532381f, 9.6f, 26.1f, 14.032381f, 26.1f, 19.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(37.8f, 59.92905f);
            pathInstancePath.lineTo(37.8f, 69.0f);
            pathInstancePath.lineTo(34.2f, 69.0f);
            pathInstancePath.lineTo(34.2f, 59.929047f);
            pathInstancePath.cubicTo(22.615196f, 59.012062f, 13.5f, 49.320515f, 13.5f, 37.5f);
            pathInstancePath.lineTo(13.5f, 33.0f);
            pathInstancePath.lineTo(17.1f, 33.0f);
            pathInstancePath.lineTo(17.1f, 37.5f);
            pathInstancePath.cubicTo(17.1f, 47.938183f, 25.56182f, 56.4f, 36.0f, 56.4f);
            pathInstancePath.cubicTo(46.438183f, 56.4f, 54.9f, 47.938183f, 54.9f, 37.5f);
            pathInstancePath.lineTo(54.9f, 33.0f);
            pathInstancePath.lineTo(58.5f, 33.0f);
            pathInstancePath.lineTo(58.5f, 37.5f);
            pathInstancePath.cubicTo(58.5f, 49.320515f, 49.384804f, 59.012062f, 37.8f, 59.92905f);
            pathInstancePath.close();
            pathInstancePath.moveTo(22.5f, 19.5f);
            pathInstancePath.cubicTo(22.5f, 12.044156f, 28.544155f, 6.0f, 36.0f, 6.0f);
            pathInstancePath.cubicTo(43.455845f, 6.0f, 49.5f, 12.044156f, 49.5f, 19.5f);
            pathInstancePath.lineTo(49.5f, 37.5f);
            pathInstancePath.cubicTo(49.5f, 44.955845f, 43.455845f, 51.0f, 36.0f, 51.0f);
            pathInstancePath.cubicTo(28.544155f, 51.0f, 22.5f, 44.955845f, 22.5f, 37.5f);
            pathInstancePath.lineTo(22.5f, 19.5f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
