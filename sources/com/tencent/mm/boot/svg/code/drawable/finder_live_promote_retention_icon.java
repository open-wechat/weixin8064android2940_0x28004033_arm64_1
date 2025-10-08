package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_promote_retention_icon extends c {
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(3.75f, 20.9602f);
                pathInstancePath.lineTo(3.75f, 3.54205f);
                pathInstancePath.cubicTo(3.75f, 2.8284f, 4.30523f, 2.24988f, 4.99014f, 2.24988f);
                pathInstancePath.lineTo(18.5074f, 2.24988f);
                pathInstancePath.cubicTo(19.1923f, 2.24988f, 19.7475f, 2.8284f, 19.7475f, 3.54205f);
                pathInstancePath.lineTo(19.7475f, 9.18185f);
                pathInstancePath.lineTo(13.3402f, 15.5982f);
                pathInstancePath.lineTo(12.0062f, 17.9368f);
                pathInstancePath.cubicTo(11.7502f, 18.3856f, 11.7477f, 18.9357f, 11.9996f, 19.3868f);
                pathInstancePath.cubicTo(12.3966f, 20.0976f, 13.2953f, 20.3529f, 14.007f, 19.9544f);
                pathInstancePath.lineTo(16.367f, 18.6328f);
                pathInstancePath.lineTo(19.7475f, 15.2474f);
                pathInstancePath.lineTo(19.7475f, 20.9602f);
                pathInstancePath.cubicTo(19.7475f, 21.6739f, 19.1923f, 22.2524f, 18.5074f, 22.2524f);
                pathInstancePath.lineTo(4.99013f, 22.2524f);
                pathInstancePath.cubicTo(4.30523f, 22.2524f, 3.75f, 21.6739f, 3.75f, 20.9602f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.37988f, 7.79984f);
                pathInstancePath.lineTo(15.3799f, 7.79984f);
                pathInstancePath.lineTo(15.3799f, 9.19984f);
                pathInstancePath.lineTo(7.37988f, 9.19984f);
                pathInstancePath.lineTo(7.37988f, 7.79984f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.3799f, 11.2001f);
                pathInstancePath.lineTo(7.37988f, 11.2001f);
                pathInstancePath.lineTo(7.37988f, 12.6001f);
                pathInstancePath.lineTo(12.3799f, 12.6001f);
                pathInstancePath.lineTo(12.3799f, 11.2001f);
                pathInstancePath.close();
                pathInstancePath.moveTo(21.8829f, 9.55601f);
                pathInstancePath.cubicTo(21.7417f, 9.41464f, 21.5129f, 9.41464f, 21.3717f, 9.55601f);
                pathInstancePath.lineTo(14.4794f, 16.4581f);
                pathInstancePath.lineTo(13.5286f, 18.125f);
                pathInstancePath.cubicTo(13.4908f, 18.1912f, 13.4905f, 18.2723f, 13.5276f, 18.3388f);
                pathInstancePath.cubicTo(13.5861f, 18.4435f, 13.7182f, 18.4809f, 13.8228f, 18.4223f);
                pathInstancePath.lineTo(15.5018f, 17.482f);
                pathInstancePath.lineTo(22.3941f, 10.5799f);
                pathInstancePath.cubicTo(22.5353f, 10.4385f, 22.5353f, 10.2093f, 22.3941f, 10.0679f);
                pathInstancePath.lineTo(21.8829f, 9.55601f);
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
