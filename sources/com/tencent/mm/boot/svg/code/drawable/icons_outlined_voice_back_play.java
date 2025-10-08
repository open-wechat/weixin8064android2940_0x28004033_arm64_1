package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_voice_back_play extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(16.8918f, 13.2513f);
        pathInstancePath.lineTo(14.5f, 15.643f);
        pathInstancePath.lineTo(16.8918f, 18.0349f);
        pathInstancePath.cubicTo(17.2795f, 17.3244f, 17.4999f, 16.5095f, 17.4999f, 15.6431f);
        pathInstancePath.cubicTo(17.4999f, 14.7767f, 17.2795f, 13.9617f, 16.8918f, 13.2513f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.3482f, 19.4913f);
        pathInstancePath.lineTo(20.1431f, 21.2861f);
        pathInstancePath.cubicTo(21.31f, 19.7083f, 22.0f, 17.7563f, 22.0f, 15.6431f);
        pathInstancePath.cubicTo(22.0f, 13.5299f, 21.31f, 11.5779f, 20.143f, 10.0f);
        pathInstancePath.lineTo(18.3482f, 11.7949f);
        pathInstancePath.cubicTo(19.0762f, 12.899f, 19.5f, 14.2216f, 19.5f, 15.6431f);
        pathInstancePath.cubicTo(19.5f, 17.0646f, 19.0762f, 18.3871f, 18.3482f, 19.4913f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(14.6144f, 20.0f);
        pathInstancePath2.lineTo(7.2f, 20.0f);
        pathInstancePath2.cubicTo(6.60695f, 20.0f, 6.28244f, 19.9984f, 6.04927f, 19.9794f);
        pathInstancePath2.lineTo(6.0229f, 19.9771f);
        pathInstancePath2.lineTo(6.02061f, 19.9507f);
        pathInstancePath2.cubicTo(6.00156f, 19.7176f, 6.0f, 19.3931f, 6.0f, 18.8f);
        pathInstancePath2.lineTo(6.0f, 5.2f);
        pathInstancePath2.cubicTo(6.0f, 4.60695f, 6.00156f, 4.28244f, 6.02061f, 4.04927f);
        pathInstancePath2.lineTo(6.0229f, 4.0229f);
        pathInstancePath2.lineTo(6.04927f, 4.02061f);
        pathInstancePath2.cubicTo(6.28244f, 4.00156f, 6.60695f, 4.0f, 7.2f, 4.0f);
        pathInstancePath2.lineTo(14.8f, 4.0f);
        pathInstancePath2.cubicTo(15.3931f, 4.0f, 15.7176f, 4.00156f, 15.9507f, 4.02061f);
        pathInstancePath2.lineTo(15.9771f, 4.0229f);
        pathInstancePath2.lineTo(15.9794f, 4.04927f);
        pathInstancePath2.cubicTo(15.9984f, 4.28244f, 16.0f, 4.60695f, 16.0f, 5.2f);
        pathInstancePath2.lineTo(16.0f, 9.90029f);
        pathInstancePath2.lineTo(18.0f, 7.90029f);
        pathInstancePath2.lineTo(18.0f, 5.2f);
        pathInstancePath2.cubicTo(18.0f, 4.0799f, 18.0f, 3.51984f, 17.782f, 3.09202f);
        pathInstancePath2.cubicTo(17.5903f, 2.71569f, 17.2843f, 2.40973f, 16.908f, 2.21799f);
        pathInstancePath2.cubicTo(16.4802f, 2.0f, 15.9201f, 2.0f, 14.8f, 2.0f);
        pathInstancePath2.lineTo(7.2f, 2.0f);
        pathInstancePath2.cubicTo(6.0799f, 2.0f, 5.51984f, 2.0f, 5.09202f, 2.21799f);
        pathInstancePath2.cubicTo(4.71569f, 2.40973f, 4.40973f, 2.71569f, 4.21799f, 3.09202f);
        pathInstancePath2.cubicTo(4.0f, 3.51984f, 4.0f, 4.0799f, 4.0f, 5.2f);
        pathInstancePath2.lineTo(4.0f, 18.8f);
        pathInstancePath2.cubicTo(4.0f, 19.9201f, 4.0f, 20.4802f, 4.21799f, 20.908f);
        pathInstancePath2.cubicTo(4.40973f, 21.2843f, 4.71569f, 21.5903f, 5.09202f, 21.782f);
        pathInstancePath2.cubicTo(5.51984f, 22.0f, 6.0799f, 22.0f, 7.2f, 22.0f);
        pathInstancePath2.lineTo(14.8f, 22.0f);
        pathInstancePath2.cubicTo(15.6208f, 22.0f, 16.1409f, 22.0f, 16.5286f, 21.9142f);
        pathInstancePath2.lineTo(14.6144f, 20.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
