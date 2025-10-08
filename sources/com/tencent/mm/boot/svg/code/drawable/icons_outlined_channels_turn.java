package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_channels_turn extends c {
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
            pathInstancePath.moveTo(38.484375f, 18.009768f);
            pathInstancePath.cubicTo(40.426003f, 18.009768f, 42.0f, 19.520807f, 42.0f, 21.384768f);
            pathInstancePath.lineTo(42.0f, 59.635456f);
            pathInstancePath.cubicTo(42.0f, 61.499416f, 40.426003f, 63.010456f, 38.484375f, 63.010456f);
            pathInstancePath.lineTo(15.515625f, 63.010456f);
            pathInstancePath.cubicTo(13.573998f, 63.010456f, 12.0f, 61.499416f, 12.0f, 59.635456f);
            pathInstancePath.lineTo(12.0f, 21.384768f);
            pathInstancePath.cubicTo(12.0f, 19.520807f, 13.573998f, 18.009768f, 15.515625f, 18.009768f);
            pathInstancePath.lineTo(38.484375f, 18.009768f);
            pathInstancePath.close();
            pathInstancePath.moveTo(38.403f, 21.611223f);
            pathInstancePath.lineTo(15.603f, 21.611223f);
            pathInstancePath.lineTo(15.603f, 59.411224f);
            pathInstancePath.lineTo(38.403f, 59.411224f);
            pathInstancePath.lineTo(38.403f, 21.611223f);
            pathInstancePath.close();
            pathInstancePath.moveTo(39.09f, 6.0f);
            pathInstancePath.cubicTo(49.792572f, 6.0f, 58.511837f, 14.491551f, 58.878025f, 25.104883f);
            pathInstancePath.lineTo(58.89493f, 27.675732f);
            pathInstancePath.lineTo(63.46284f, 23.113476f);
            pathInstancePath.lineTo(66.00348f, 25.654112f);
            pathInstancePath.lineTo(59.215252f, 32.442337f);
            pathInstancePath.cubicTo(58.04368f, 33.61391f, 56.144184f, 33.61391f, 54.97261f, 32.442337f);
            pathInstancePath.lineTo(48.184387f, 25.654112f);
            pathInstancePath.lineTo(50.722286f, 23.11621f);
            pathInstancePath.lineTo(55.29293f, 27.684216f);
            pathInstancePath.lineTo(55.29f, 25.8f);
            pathInstancePath.cubicTo(55.29f, 17.071207f, 48.3865f, 9.954812f, 39.741554f, 9.612864f);
            pathInstancePath.lineTo(39.09f, 9.6f);
            pathInstancePath.lineTo(39.09f, 6.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
