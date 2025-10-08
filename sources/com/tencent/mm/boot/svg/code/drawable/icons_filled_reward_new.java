package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_reward_new extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(17.125824f, 22.215218f);
            pathInstancePath.cubicTo(23.146244f, 22.99172f, 28.474106f, 24.881105f, 32.877087f, 27.526522f);
            pathInstancePath.cubicTo(30.966658f, 29.089598f, 29.277954f, 30.8048f, 27.835758f, 32.636482f);
            pathInstancePath.lineTo(27.835758f, 32.636482f);
            pathInstancePath.lineTo(30.664242f, 34.863518f);
            pathInstancePath.lineTo(31.13953f, 34.276737f);
            pathInstancePath.cubicTo(32.52694f, 32.61116f, 34.15383f, 31.05592f, 36.001335f, 29.645966f);
            pathInstancePath.cubicTo(38.059605f, 31.21876f, 39.848797f, 32.97498f, 41.33576f, 34.863518f);
            pathInstancePath.lineTo(41.33576f, 34.863518f);
            pathInstancePath.lineTo(44.16424f, 32.636482f);
            pathInstancePath.lineTo(43.66493f, 32.01885f);
            pathInstancePath.cubicTo(42.336803f, 30.41835f, 40.81704f, 28.912622f, 39.12109f, 27.527876f);
            pathInstancePath.cubicTo(43.51424f, 24.888115f, 48.825695f, 23.00168f, 54.826622f, 22.221376f);
            pathInstancePath.cubicTo(60.30647f, 26.486378f, 63.604507f, 31.839163f, 64.53269f, 38.002533f);
            pathInstancePath.cubicTo(64.66999f, 38.91423f, 64.75544f, 39.843662f, 64.788414f, 40.789936f);
            pathInstancePath.cubicTo(64.80248f, 41.18679f, 64.80298f, 41.57904f, 64.789955f, 41.96661f);
            pathInstancePath.cubicTo(64.79936f, 57.49941f, 51.60173f, 65.039925f, 36.06872f, 65.039925f);
            pathInstancePath.cubicTo(20.691042f, 65.039925f, 7.4118032f, 57.649464f, 7.1477566f, 42.429993f);
            pathInstancePath.lineTo(7.14375f, 41.9664f);
            pathInstancePath.cubicTo(7.140127f, 41.57904f, 7.1406283f, 41.18679f, 7.154694f, 40.789936f);
            pathInstancePath.cubicTo(7.4070816f, 33.54789f, 10.732542f, 27.292068f, 16.856752f, 22.425255f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.32625f, 5.625f);
            pathInstancePath.cubicTo(39.95397f, 5.625f, 43.080387f, 7.7713532f, 44.50487f, 10.863438f);
            pathInstancePath.cubicTo(45.42551f, 10.391221f, 46.46979f, 10.125f, 47.57625f, 10.125f);
            pathInstancePath.cubicTo(51.304173f, 10.125f, 54.32625f, 13.147078f, 54.32625f, 16.875f);
            pathInstancePath.cubicTo(54.32625f, 17.503834f, 54.24026f, 18.112585f, 54.0794f, 18.690134f);
            pathInstancePath.cubicTo(47.119686f, 19.635084f, 40.987972f, 21.97058f, 36.002697f, 25.240389f);
            pathInstancePath.cubicTo(31.106855f, 22.031912f, 25.108948f, 19.722368f, 18.309086f, 18.743448f);
            pathInstancePath.cubicTo(18.136559f, 18.151379f, 18.045f, 17.523882f, 18.045f, 16.875f);
            pathInstancePath.cubicTo(18.045f, 13.147078f, 21.067078f, 10.125f, 24.795f, 10.125f);
            pathInstancePath.cubicTo(25.993025f, 10.125f, 27.118153f, 10.437107f, 28.09351f, 10.984447f);
            pathInstancePath.cubicTo(29.49035f, 7.827913f, 32.651043f, 5.625f, 36.32625f, 5.625f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
