package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_mic_intercom_talking_icon extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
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
                pathInstancePath.moveTo(12.083333f, 8.0f);
                pathInstancePath.cubicTo(12.083333f, 10.73367f, 11.038665f, 13.208544f, 9.349664f, 15.0f);
                pathInstancePath.lineTo(8.359714f, 13.95f);
                pathInstancePath.cubicTo(9.795364f, 12.427262f, 10.683333f, 10.32362f, 10.683333f, 8.0f);
                pathInstancePath.cubicTo(10.683333f, 5.6763806f, 9.795364f, 3.5727377f, 8.359714f, 2.05f);
                pathInstancePath.lineTo(9.349664f, 1.0f);
                pathInstancePath.cubicTo(11.038665f, 2.7914562f, 12.083333f, 5.26633f, 12.083333f, 8.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.816667f, 8.0f);
                pathInstancePath.cubicTo(8.816667f, 9.77663f, 8.137827f, 11.385092f, 7.040253f, 12.5494995f);
                pathInstancePath.lineTo(6.050304f, 11.499499f);
                pathInstancePath.cubicTo(6.894527f, 10.60381f, 7.4166665f, 9.36658f, 7.4166665f, 8.0f);
                pathInstancePath.cubicTo(7.4166665f, 6.6334195f, 6.894527f, 5.396189f, 6.050304f, 4.5005007f);
                pathInstancePath.lineTo(7.040253f, 3.450501f);
                pathInstancePath.cubicTo(8.137827f, 4.6149077f, 8.816667f, 6.223369f, 8.816667f, 8.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(4.730811f, 5.900968f);
                pathInstancePath.cubicTo(5.2369757f, 6.4383283f, 5.55f, 7.1803913f, 5.55f, 8.0f);
                pathInstancePath.cubicTo(5.55f, 8.820101f, 5.2365994f, 9.562563f, 4.729899f, 10.1f);
                pathInstancePath.lineTo(2.75f, 8.0f);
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
