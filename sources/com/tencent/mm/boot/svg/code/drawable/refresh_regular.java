package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class refresh_regular extends c {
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(13.3033f, 5.18198f);
        pathInstancePath.cubicTo(13.4986f, 4.98672f, 13.4986f, 4.67014f, 13.3033f, 4.47487f);
        pathInstancePath.lineTo(10.8284f, 2.0f);
        pathInstancePath.lineTo(9.9799f, 2.84853f);
        pathInstancePath.lineTo(11.1692f, 4.03784f);
        pathInstancePath.cubicTo(6.58809f, 4.45713f, 3.0f, 8.30954f, 3.0f, 13.0f);
        pathInstancePath.cubicTo(3.0f, 17.9706f, 7.02944f, 22.0f, 12.0f, 22.0f);
        pathInstancePath.cubicTo(16.9706f, 22.0f, 21.0f, 17.9706f, 21.0f, 13.0f);
        pathInstancePath.cubicTo(21.0f, 10.5147f, 19.9926f, 8.26472f, 18.364f, 6.63604f);
        pathInstancePath.lineTo(17.5154f, 7.48457f);
        pathInstancePath.cubicTo(18.9696f, 8.93869f, 19.8f, 10.9021f, 19.8f, 13.0f);
        pathInstancePath.cubicTo(19.8f, 17.3078f, 16.3078f, 20.8f, 12.0f, 20.8f);
        pathInstancePath.cubicTo(7.69218f, 20.8f, 4.2f, 17.3078f, 4.2f, 13.0f);
        pathInstancePath.cubicTo(4.2f, 8.83411f, 7.46585f, 5.43101f, 11.5769f, 5.21128f);
        pathInstancePath.lineTo(9.9799f, 6.80833f);
        pathInstancePath.lineTo(10.8284f, 7.65685f);
        pathInstancePath.lineTo(13.3033f, 5.18198f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
