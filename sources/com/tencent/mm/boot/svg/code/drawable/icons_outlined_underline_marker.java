package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_underline_marker extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
            paintInstancePaint3.setColor(-436207616);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(23.6937f, 4.45401f);
            pathInstancePath.cubicTo(23.9956f, 4.15223f, 24.4584f, 4.12528f, 24.7269f, 4.39346f);
            pathInstancePath.lineTo(27.6429f, 7.31045f);
            pathInstancePath.cubicTo(27.911f, 7.57889f, 27.8841f, 8.04077f, 27.5823f, 8.34268f);
            pathInstancePath.lineTo(11.9534f, 24.453f);
            pathInstancePath.cubicTo(11.8358f, 24.574f, 11.6953f, 24.6712f, 11.5413f, 24.7401f);
            pathInstancePath.lineTo(8.51106f, 26.0985f);
            pathInstancePath.cubicTo(8.25888f, 26.2113f, 7.96334f, 26.156f, 7.76789f, 25.9608f);
            pathInstancePath.lineTo(7.74446f, 25.9374f);
            pathInstancePath.lineTo(6.07551f, 27.6064f);
            pathInstancePath.cubicTo(5.56517f, 28.1166f, 4.39679f, 28.1494f, 4.14387f, 27.8974f);
            pathInstancePath.cubicTo(3.89162f, 27.6448f, 3.85292f, 26.5478f, 4.43489f, 25.9657f);
            pathInstancePath.cubicTo(4.81154f, 25.589f, 5.59652f, 24.8041f, 6.10383f, 24.2968f);
            pathInstancePath.lineTo(6.06184f, 24.2548f);
            pathInstancePath.cubicTo(5.86573f, 24.0585f, 5.81158f, 23.7614f, 5.9261f, 23.5087f);
            pathInstancePath.lineTo(7.29621f, 20.4911f);
            pathInstancePath.cubicTo(7.36494f, 20.3398f, 7.46128f, 20.2027f, 7.58039f, 20.0868f);
            pathInstancePath.lineTo(23.6937f, 4.45401f);
            pathInstancePath.close();
            pathInstancePath.moveTo(29.3333f, 27.7333f);
            pathInstancePath.lineTo(11.6126f, 27.7333f);
            pathInstancePath.lineTo(15.3333f, 26.1337f);
            pathInstancePath.lineTo(29.3333f, 26.1337f);
            pathInstancePath.lineTo(29.3333f, 27.7333f);
            pathInstancePath.close();
            pathInstancePath.moveTo(8.73176f, 21.1991f);
            pathInstancePath.lineTo(7.65071f, 23.581f);
            pathInstancePath.lineTo(8.44368f, 24.3749f);
            pathInstancePath.lineTo(10.8411f, 23.3017f);
            pathInstancePath.lineTo(25.8743f, 7.80362f);
            pathInstancePath.lineTo(24.2327f, 6.16202f);
            pathInstancePath.lineTo(8.73176f, 21.1991f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
