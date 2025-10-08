package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_volume_off extends c {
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
        pathInstancePath.moveTo(26.545586f, 21.454414f);
        pathInstancePath.lineTo(33.87868f, 14.121321f);
        pathInstancePath.cubicTo(35.05025f, 12.949747f, 36.94975f, 12.949747f, 38.12132f, 14.121321f);
        pathInstancePath.cubicTo(38.68393f, 14.683929f, 39.0f, 15.446991f, 39.0f, 16.242641f);
        pathInstancePath.lineTo(39.0f, 33.90883f);
        pathInstancePath.lineTo(47.590534f, 42.499363f);
        pathInstancePath.cubicTo(48.822994f, 40.591305f, 49.5f, 38.35166f, 49.5f, 36.0f);
        pathInstancePath.cubicTo(49.5f, 32.77088f, 48.22353f, 29.752968f, 45.985283f, 27.514719f);
        pathInstancePath.lineTo(48.530865f, 24.969133f);
        pathInstancePath.cubicTo(51.353912f, 27.79218f, 53.1f, 31.692179f, 53.1f, 36.0f);
        pathInstancePath.cubicTo(53.1f, 39.39122f, 52.01791f, 42.5297f, 50.180176f, 45.08901f);
        pathInstancePath.lineTo(53.609615f, 48.518444f);
        pathInstancePath.cubicTo(56.362686f, 44.983818f, 57.9f, 40.616837f, 57.9f, 36.0f);
        pathInstancePath.cubicTo(57.9f, 30.51273f, 55.728367f, 25.378408f, 51.92498f, 21.575022f);
        pathInstancePath.lineTo(54.470562f, 19.029438f);
        pathInstancePath.cubicTo(58.81371f, 23.372583f, 61.5f, 29.372583f, 61.5f, 36.0f);
        pathInstancePath.cubicTo(61.5f, 41.712715f, 59.504047f, 46.959255f, 56.171463f, 51.080296f);
        pathInstancePath.lineTo(64.27494f, 59.183765f);
        pathInstancePath.lineTo(61.72935f, 61.72935f);
        pathInstancePath.lineTo(11.545586f, 11.545585f);
        pathInstancePath.lineTo(14.09117f, 9.0f);
        pathInstancePath.lineTo(26.545586f, 21.454414f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 30.908829f);
        pathInstancePath.lineTo(36.0f, 16.242641f);
        pathInstancePath.lineTo(28.666906f, 23.575735f);
        pathInstancePath.lineTo(36.0f, 30.908829f);
        pathInstancePath.close();
        pathInstancePath.moveTo(23.408829f, 28.5f);
        pathInstancePath.lineTo(9.0f, 28.5f);
        pathInstancePath.lineTo(9.0f, 43.5f);
        pathInstancePath.lineTo(23.742641f, 43.5f);
        pathInstancePath.lineTo(36.0f, 55.75736f);
        pathInstancePath.lineTo(36.0f, 41.09117f);
        pathInstancePath.lineTo(39.0f, 44.09117f);
        pathInstancePath.lineTo(39.0f, 55.75736f);
        pathInstancePath.cubicTo(39.0f, 57.414215f, 37.656853f, 58.75736f, 36.0f, 58.75736f);
        pathInstancePath.cubicTo(35.20435f, 58.75736f, 34.441288f, 58.441288f, 33.87868f, 57.87868f);
        pathInstancePath.lineTo(22.5f, 46.5f);
        pathInstancePath.lineTo(9.0f, 46.5f);
        pathInstancePath.cubicTo(7.343146f, 46.5f, 6.0f, 45.156853f, 6.0f, 43.5f);
        pathInstancePath.lineTo(6.0f, 28.5f);
        pathInstancePath.cubicTo(6.0f, 26.843145f, 7.343146f, 25.5f, 9.0f, 25.5f);
        pathInstancePath.lineTo(20.408829f, 25.5f);
        pathInstancePath.lineTo(23.408829f, 28.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
