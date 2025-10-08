package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class picture extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(2.0f, 5.0f);
                pathInstancePath.cubicTo(2.0f, 4.44772f, 2.44772f, 4.0f, 3.0f, 4.0f);
                pathInstancePath.lineTo(21.0f, 4.0f);
                pathInstancePath.cubicTo(21.5523f, 4.0f, 22.0f, 4.44772f, 22.0f, 5.0f);
                pathInstancePath.lineTo(22.0f, 19.0f);
                pathInstancePath.cubicTo(22.0f, 19.5523f, 21.5523f, 20.0f, 21.0f, 20.0f);
                pathInstancePath.lineTo(3.0f, 20.0f);
                pathInstancePath.cubicTo(2.44772f, 20.0f, 2.0f, 19.5523f, 2.0f, 19.0f);
                pathInstancePath.lineTo(2.0f, 5.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(3.5f, 5.5f);
                pathInstancePath.lineTo(20.5f, 5.5f);
                pathInstancePath.lineTo(20.5f, 13.9008f);
                pathInstancePath.lineTo(18.2381f, 11.9308f);
                pathInstancePath.cubicTo(17.7785f, 11.5305f, 17.0973f, 11.52f, 16.6256f, 11.9059f);
                pathInstancePath.lineTo(14.3182f, 13.7938f);
                pathInstancePath.lineTo(9.81086f, 9.86805f);
                pathInstancePath.cubicTo(9.35128f, 9.46778f, 8.67002f, 9.45728f, 8.19833f, 9.84321f);
                pathInstancePath.lineTo(3.5f, 13.6873f);
                pathInstancePath.lineTo(3.5f, 5.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(3.5f, 15.6254f);
                pathInstancePath.lineTo(3.5f, 18.5f);
                pathInstancePath.lineTo(20.5f, 18.5f);
                pathInstancePath.lineTo(20.5f, 15.89f);
                pathInstancePath.lineTo(17.4121f, 13.2005f);
                pathInstancePath.lineTo(15.4656f, 14.7931f);
                pathInstancePath.lineTo(16.8516f, 16.0003f);
                pathInstancePath.lineTo(14.5677f, 16.0003f);
                pathInstancePath.lineTo(8.98484f, 11.1378f);
                pathInstancePath.lineTo(3.5f, 15.6254f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
