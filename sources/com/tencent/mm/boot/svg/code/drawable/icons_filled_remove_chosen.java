package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_remove_chosen extends c {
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
        paintInstancePaint3.setColor(-855638017);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(13.0016f, 2.17811f);
        pathInstancePath.cubicTo(12.3828f, 1.82084f, 11.6204f, 1.82084f, 11.0016f, 2.17811f);
        pathInstancePath.lineTo(5.99118f, 5.07085f);
        pathInstancePath.lineTo(3.8966f, 2.97627f);
        pathInstancePath.lineTo(2.83594f, 4.03693f);
        pathInstancePath.lineTo(19.9533f, 21.1543f);
        pathInstancePath.lineTo(21.014f, 20.0936f);
        pathInstancePath.lineTo(19.1779f, 18.2575f);
        pathInstancePath.lineTo(20.0082f, 17.7781f);
        pathInstancePath.cubicTo(20.627f, 17.4208f, 21.0082f, 16.7606f, 21.0082f, 16.0461f);
        pathInstancePath.lineTo(21.0082f, 7.95546f);
        pathInstancePath.cubicTo(21.0082f, 7.24092f, 20.627f, 6.58067f, 20.0082f, 6.2234f);
        pathInstancePath.lineTo(13.0016f, 2.17811f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.5194f, 13.5991f);
        pathInstancePath.lineTo(14.3777f, 12.7733f);
        pathInstancePath.lineTo(16.7554f, 10.4557f);
        pathInstancePath.lineTo(13.4696f, 9.9782f);
        pathInstancePath.lineTo(12.0001f, 7.00074f);
        pathInstancePath.lineTo(10.6522f, 9.73188f);
        pathInstancePath.lineTo(14.5194f, 13.5991f);
        pathInstancePath.close();
        pathInstancePath.moveTo(2.9949f, 7.95546f);
        pathInstancePath.cubicTo(2.9949f, 7.47142f, 3.16983f, 7.01229f, 3.47505f, 6.65539f);
        pathInstancePath.lineTo(7.27145f, 10.4518f);
        pathInstancePath.lineTo(7.24482f, 10.4557f);
        pathInstancePath.lineTo(8.45303f, 11.6334f);
        pathInstancePath.lineTo(9.61814f, 12.7985f);
        pathInstancePath.lineTo(9.06118f, 16.0458f);
        pathInstancePath.lineTo(11.5546f, 14.735f);
        pathInstancePath.lineTo(16.5781f, 19.7585f);
        pathInstancePath.lineTo(13.0016f, 21.8234f);
        pathInstancePath.cubicTo(12.3828f, 22.1807f, 11.6204f, 22.1807f, 11.0016f, 21.8234f);
        pathInstancePath.lineTo(3.9949f, 17.7781f);
        pathInstancePath.cubicTo(3.3761f, 17.4208f, 2.9949f, 16.7606f, 2.9949f, 16.0461f);
        pathInstancePath.lineTo(2.9949f, 7.95546f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
