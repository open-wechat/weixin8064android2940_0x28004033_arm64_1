package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_help extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(36.0f, 66.0f);
                pathInstancePath.cubicTo(19.431458f, 66.0f, 6.0f, 52.568542f, 6.0f, 36.0f);
                pathInstancePath.cubicTo(6.0f, 19.431458f, 19.431458f, 6.0f, 36.0f, 6.0f);
                pathInstancePath.cubicTo(52.568542f, 6.0f, 66.0f, 19.431458f, 66.0f, 36.0f);
                pathInstancePath.cubicTo(66.0f, 52.568542f, 52.568542f, 66.0f, 36.0f, 66.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(27.0f, 29.34668f);
                pathInstancePath.lineTo(31.819336f, 29.34668f);
                pathInstancePath.cubicTo(31.983398f, 26.80371f, 33.685547f, 25.183594f, 36.331055f, 25.183594f);
                pathInstancePath.cubicTo(38.91504f, 25.183594f, 40.637695f, 26.762695f, 40.637695f, 28.936523f);
                pathInstancePath.cubicTo(40.637695f, 30.966797f, 39.776367f, 32.07422f, 37.2334f, 33.612305f);
                pathInstancePath.cubicTo(34.40332f, 35.273438f, 33.213867f, 37.11914f, 33.398438f, 40.154297f);
                pathInstancePath.lineTo(33.418945f, 41.61035f);
                pathInstancePath.lineTo(38.176758f, 41.61035f);
                pathInstancePath.lineTo(38.176758f, 40.4209f);
                pathInstancePath.cubicTo(38.176758f, 38.370117f, 38.935547f, 37.30371f, 41.62207f, 35.745117f);
                pathInstancePath.cubicTo(44.411133f, 34.083984f, 45.969727f, 31.889648f, 45.969727f, 28.751953f);
                pathInstancePath.cubicTo(45.969727f, 24.240234f, 42.216797f, 21.0f, 36.597656f, 21.0f);
                pathInstancePath.cubicTo(30.506836f, 21.0f, 27.164062f, 24.527344f, 27.0f, 29.34668f);
                pathInstancePath.close();
                pathInstancePath.moveTo(35.859375f, 51.249023f);
                pathInstancePath.cubicTo(37.520508f, 51.249023f, 38.833008f, 49.95703f, 38.833008f, 48.336914f);
                pathInstancePath.cubicTo(38.833008f, 46.716797f, 37.520508f, 45.445312f, 35.859375f, 45.445312f);
                pathInstancePath.cubicTo(34.198242f, 45.445312f, 32.865234f, 46.716797f, 32.865234f, 48.336914f);
                pathInstancePath.cubicTo(32.865234f, 49.95703f, 34.198242f, 51.249023f, 35.859375f, 51.249023f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
