package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class audio_panel_taskbar_icon_music_new extends c {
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-43177);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(49.2112f, 26.0954f);
            pathInstancePath.cubicTo(49.2112f, 26.089f, 49.2084f, 26.0829f, 49.2035f, 26.0788f);
            pathInstancePath.cubicTo(45.4936f, 22.9739f, 39.1763f, 23.0116f, 38.5792f, 17.9873f);
            pathInstancePath.lineTo(38.5792f, 17.9048f);
            pathInstancePath.cubicTo(38.5792f, 17.1218f, 38.0228f, 16.4212f, 37.2398f, 16.3182f);
            pathInstancePath.cubicTo(36.292f, 16.1946f, 35.4884f, 16.9364f, 35.4884f, 17.843f);
            pathInstancePath.lineTo(35.4884f, 35.7288f);
            pathInstancePath.cubicTo(35.4884f, 42.9201f, 34.0667f, 41.3953f, 29.5337f, 42.5286f);
            pathInstancePath.cubicTo(26.1957f, 43.3735f, 23.4141f, 45.6195f, 23.4141f, 49.0812f);
            pathInstancePath.cubicTo(23.4141f, 52.543f, 26.4224f, 55.3248f, 29.9046f, 55.2629f);
            pathInstancePath.cubicTo(38.3525f, 55.0775f, 38.5792f, 46.6498f, 38.5792f, 42.6729f);
            pathInstancePath.lineTo(38.5792f, 27.4247f);
            pathInstancePath.cubicTo(38.6822f, 25.2817f, 39.733f, 25.055f, 41.9583f, 25.735f);
            pathInstancePath.cubicTo(44.9048f, 26.9095f, 48.3252f, 27.3835f, 49.5615f, 30.4949f);
            pathInstancePath.cubicTo(50.3857f, 33.3591f, 48.4488f, 35.976f, 45.7702f, 37.1299f);
            pathInstancePath.cubicTo(45.4405f, 37.2742f, 45.5848f, 37.7481f, 45.9351f, 37.7069f);
            pathInstancePath.cubicTo(51.1451f, 36.842f, 54.2147f, 30.0492f, 49.2197f, 26.1125f);
            pathInstancePath.cubicTo(49.2144f, 26.1084f, 49.2112f, 26.102f, 49.2112f, 26.0954f);
            pathInstancePath.lineTo(49.2112f, 26.0954f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
