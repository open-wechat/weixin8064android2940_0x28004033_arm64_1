package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wcpay_security_icon extends c {
    private final int width = 192;
    private final int height = 192;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 192;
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
            paintInstancePaint3.setColor(-16268960);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(160.0f, 74.91667f);
            pathInstancePath.cubicTo(160.0f, 74.91667f, 160.0f, 74.91667f, 160.0f, 74.91667f);
            pathInstancePath.lineTo(160.0f, 90.03031f);
            pathInstancePath.cubicTo(160.0f, 128.80115f, 133.61324f, 162.5967f, 96.0f, 172.0f);
            pathInstancePath.cubicTo(58.38676f, 162.5967f, 32.0f, 128.80115f, 32.0f, 90.03031f);
            pathInstancePath.lineTo(32.0f, 44.0f);
            pathInstancePath.lineTo(96.0f, 20.0f);
            pathInstancePath.lineTo(160.0f, 44.0f);
            pathInstancePath.lineTo(160.0f, 74.91667f);
            pathInstancePath.close();
            pathInstancePath.moveTo(150.4f, 74.05694f);
            pathInstancePath.lineTo(150.4f, 51.495453f);
            pathInstancePath.lineTo(96.0f, 29.895454f);
            pathInstancePath.lineTo(41.6f, 51.495453f);
            pathInstancePath.lineTo(41.6f, 90.03031f);
            pathInstancePath.cubicTo(41.6f, 123.590324f, 63.904877f, 152.94469f, 96.0f, 162.06497f);
            pathInstancePath.cubicTo(128.09512f, 152.94469f, 150.4f, 123.590324f, 150.4f, 90.03031f);
            pathInstancePath.lineTo(150.4f, 82.61542f);
            pathInstancePath.lineTo(82.631294f, 119.29995f);
            pathInstancePath.lineTo(82.153336f, 119.55992f);
            pathInstancePath.cubicTo(81.563126f, 119.83688f, 80.8987f, 120.0f, 80.194435f, 120.0f);
            pathInstancePath.cubicTo(78.5596f, 120.0f, 77.1384f, 119.15552f, 76.392494f, 117.90834f);
            pathInstancePath.lineTo(76.10826f, 117.32383f);
            pathInstancePath.lineTo(64.2082f, 92.81863f);
            pathInstancePath.cubicTo(64.07966f, 92.551865f, 64.0f, 92.24941f, 64.0f, 91.95546f);
            pathInstancePath.cubicTo(64.0f, 90.82722f, 64.97583f, 89.91308f, 66.17796f, 89.91308f);
            pathInstancePath.cubicTo(66.67041f, 89.91308f, 67.117584f, 90.0643f, 67.4833f, 90.319176f);
            pathInstancePath.lineTo(81.5233f, 99.7002f);
            pathInstancePath.cubicTo(82.5462f, 100.32889f, 83.77549f, 100.69931f, 85.0935f, 100.69931f);
            pathInstancePath.cubicTo(85.87742f, 100.69931f, 86.62875f, 100.56338f, 87.325775f, 100.32379f);
            pathInstancePath.cubicTo(87.325775f, 100.32379f, 132.81609f, 81.36927f, 150.4f, 74.05694f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
