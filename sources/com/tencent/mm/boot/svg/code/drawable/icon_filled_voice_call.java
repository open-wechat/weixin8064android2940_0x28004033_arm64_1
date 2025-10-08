package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_filled_voice_call extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(6.05493f, 2.50028f);
            pathInstancePath.lineTo(6.03827f, 2.5f);
            pathInstancePath.cubicTo(5.99203f, 2.5f, 5.94529f, 2.50274f, 5.89785f, 2.50785f);
            pathInstancePath.cubicTo(5.80045f, 2.51834f, 5.70298f, 2.53831f, 5.60436f, 2.56515f);
            pathInstancePath.lineTo(5.43288f, 2.61821f);
            pathInstancePath.cubicTo(3.67781f, 3.26275f, 2.5f, 4.9059f, 2.5f, 6.77892f);
            pathInstancePath.cubicTo(2.5f, 7.03517f, 2.52875f, 7.29131f, 2.57845f, 7.56135f);
            pathInstancePath.lineTo(2.64383f, 7.88304f);
            pathInstancePath.cubicTo(3.40018f, 11.2001f, 5.06832f, 14.1818f, 7.44288f, 16.5566f);
            pathInstancePath.cubicTo(9.81745f, 18.9314f, 12.7989f, 20.5997f, 16.075f, 21.3486f);
            pathInstancePath.cubicTo(16.3388f, 21.4247f, 16.7903f, 21.5f, 17.2197f, 21.5f);
            pathInstancePath.cubicTo(19.0926f, 21.5f, 20.7356f, 20.3221f, 21.3751f, 18.5811f);
            pathInstancePath.lineTo(21.4292f, 18.4256f);
            pathInstancePath.cubicTo(21.4648f, 18.3113f, 21.489f, 18.1992f, 21.4972f, 18.0836f);
            pathInstancePath.cubicTo(21.501f, 18.0286f, 21.5011f, 17.9741f, 21.4965f, 17.9199f);
            pathInstancePath.cubicTo(21.454f, 17.2805f, 21.0774f, 16.7277f, 20.4991f, 16.483f);
            pathInstancePath.lineTo(16.9948f, 15.1644f);
            pathInstancePath.cubicTo(16.658f, 15.0518f, 16.4514f, 15.0893f, 16.1474f, 15.2551f);
            pathInstancePath.lineTo(14.7733f, 16.0066f);
            pathInstancePath.lineTo(13.9145f, 16.4671f);
            pathInstancePath.lineTo(13.4421f, 16.7156f);
            pathInstancePath.cubicTo(13.2974f, 16.7935f, 13.1622f, 16.829f, 13.0093f, 16.829f);
            pathInstancePath.cubicTo(12.8554f, 16.829f, 12.7135f, 16.7865f, 12.5774f, 16.7027f);
            pathInstancePath.cubicTo(11.3897f, 16.0029f, 10.3942f, 15.2544f, 9.57187f, 14.4181f);
            pathInstancePath.cubicTo(8.7407f, 13.5868f, 7.99117f, 12.5849f, 7.30192f, 11.4146f);
            pathInstancePath.cubicTo(7.21695f, 11.2764f, 7.1706f, 11.1193f, 7.1706f, 10.9743f);
            pathInstancePath.cubicTo(7.1706f, 10.8303f, 7.20948f, 10.68f, 7.28049f, 10.5481f);
            pathInstancePath.lineTo(7.65273f, 9.83456f);
            pathInstancePath.lineTo(8.23995f, 8.74369f);
            pathInstancePath.lineTo(8.73954f, 7.84445f);
            pathInstancePath.cubicTo(8.91011f, 7.5319f, 8.95017f, 7.30491f, 8.837f, 6.99367f);
            pathInstancePath.lineTo(7.52417f, 3.50266f);
            pathInstancePath.cubicTo(7.26912f, 2.89872f, 6.70722f, 2.52202f, 6.05493f, 2.50028f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
