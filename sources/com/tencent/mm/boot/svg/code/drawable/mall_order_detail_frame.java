package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mall_order_detail_frame extends c {
    private final int width = e0.CTRL_INDEX;
    private final int height = e0.CTRL_INDEX;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = e0.CTRL_INDEX;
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
                canvas.saveLayerAlpha(null, 23, 31);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(69.69f, 0.0f);
                pathInstancePath.lineTo(89.35f, 0.0f);
                pathInstancePath.cubicTo(106.27f, 2.71f, 122.64f, 9.98f, 134.93f, 22.1f);
                pathInstancePath.cubicTo(148.15f, 34.62f, 156.22f, 51.83f, 159.0f, 69.7f);
                pathInstancePath.lineTo(159.0f, 89.29f);
                pathInstancePath.cubicTo(156.38f, 106.0f, 149.23f, 122.14f, 137.43f, 134.4f);
                pathInstancePath.cubicTo(124.86f, 147.9f, 107.45f, 156.17f, 89.34f, 159.0f);
                pathInstancePath.lineTo(69.67f, 159.0f);
                pathInstancePath.cubicTo(54.38f, 156.5f, 39.5f, 150.47f, 27.73f, 140.23f);
                pathInstancePath.cubicTo(12.48f, 127.48f, 2.96f, 108.82f, 0.0f, 89.29f);
                pathInstancePath.lineTo(0.0f, 69.66f);
                pathInstancePath.cubicTo(2.74f, 52.26f, 10.43f, 35.46f, 23.1f, 23.05f);
                pathInstancePath.cubicTo(35.51f, 10.39f, 52.3f, 2.75f, 69.69f, 0.0f);
                pathInstancePath.lineTo(69.69f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(72.39f, 1.64f);
                pathInstancePath.cubicTo(50.03f, 3.41f, 29.01f, 15.72f, 16.0f, 33.9f);
                pathInstancePath.cubicTo(5.98f, 47.41f, 1.2f, 64.29f, 1.1f, 80.99f);
                pathInstancePath.cubicTo(1.79f, 91.02f, 3.49f, 101.11f, 7.59f, 110.36f);
                pathInstancePath.cubicTo(16.56f, 131.17f, 34.91f, 147.82f, 56.67f, 154.32f);
                pathInstancePath.cubicTo(67.11f, 157.23f, 78.17f, 158.89f, 88.95f, 157.08f);
                pathInstancePath.cubicTo(109.53f, 154.89f, 128.7f, 143.65f, 141.32f, 127.36f);
                pathInstancePath.cubicTo(157.73f, 106.72f, 162.16f, 77.57f, 153.09f, 52.87f);
                pathInstancePath.cubicTo(144.96f, 30.37f, 125.99f, 12.03f, 103.11f, 4.91f);
                pathInstancePath.cubicTo(93.2f, 2.07f, 82.69f, 0.28f, 72.39f, 1.64f);
                pathInstancePath.lineTo(72.39f, 1.64f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
