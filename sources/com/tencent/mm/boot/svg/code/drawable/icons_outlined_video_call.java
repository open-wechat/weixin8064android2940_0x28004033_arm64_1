package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_video_call extends c {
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(9.6f, 20.1f);
            pathInstancePath.lineTo(9.6f, 51.9f);
            pathInstancePath.lineTo(47.4f, 51.9f);
            pathInstancePath.lineTo(47.4f, 20.1f);
            pathInstancePath.lineTo(9.6f, 20.1f);
            pathInstancePath.close();
            pathInstancePath.moveTo(9.0f, 16.5f);
            pathInstancePath.lineTo(48.0f, 16.5f);
            pathInstancePath.cubicTo(49.656853f, 16.5f, 51.0f, 17.843145f, 51.0f, 19.5f);
            pathInstancePath.lineTo(51.0f, 52.5f);
            pathInstancePath.cubicTo(51.0f, 54.156853f, 49.656853f, 55.5f, 48.0f, 55.5f);
            pathInstancePath.lineTo(9.0f, 55.5f);
            pathInstancePath.cubicTo(7.343146f, 55.5f, 6.0f, 54.156853f, 6.0f, 52.5f);
            pathInstancePath.lineTo(6.0f, 19.5f);
            pathInstancePath.cubicTo(6.0f, 17.843145f, 7.343146f, 16.5f, 9.0f, 16.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(57.6f, 40.26975f);
            pathInstancePath.lineTo(65.4f, 46.50975f);
            pathInstancePath.lineTo(65.4f, 25.49025f);
            pathInstancePath.lineTo(57.6f, 31.73025f);
            pathInstancePath.lineTo(57.6f, 40.26975f);
            pathInstancePath.close();
            pathInstancePath.moveTo(54.0f, 30.0f);
            pathInstancePath.lineTo(64.125916f, 21.899267f);
            pathInstancePath.cubicTo(65.4197f, 20.864239f, 67.30758f, 21.074003f, 68.342606f, 22.36779f);
            pathInstancePath.cubicTo(68.76816f, 22.899729f, 69.0f, 23.56066f, 69.0f, 24.241875f);
            pathInstancePath.lineTo(69.0f, 47.758125f);
            pathInstancePath.cubicTo(69.0f, 49.414978f, 67.65685f, 50.758125f, 66.0f, 50.758125f);
            pathInstancePath.cubicTo(65.31879f, 50.758125f, 64.65785f, 50.526283f, 64.125916f, 50.10073f);
            pathInstancePath.lineTo(54.0f, 42.0f);
            pathInstancePath.lineTo(54.0f, 30.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
