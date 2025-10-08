package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_quote_mini_program extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
                paintInstancePaint3.setStrokeWidth(1.0f);
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                paintInstancePaint4.setColor(-16777216);
                paintInstancePaint5.setColor(-16777216);
                paintInstancePaint5.setStrokeWidth(1.5f);
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
                Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(36.0f, 6.0f);
                pathInstancePath.cubicTo(52.568542f, 6.0f, 66.0f, 19.431458f, 66.0f, 36.0f);
                pathInstancePath.cubicTo(66.0f, 52.568542f, 52.568542f, 66.0f, 36.0f, 66.0f);
                pathInstancePath.cubicTo(19.431458f, 66.0f, 6.0f, 52.568542f, 6.0f, 36.0f);
                pathInstancePath.cubicTo(6.0f, 19.431458f, 19.431458f, 6.0f, 36.0f, 6.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.0f, 9.6f);
                pathInstancePath.cubicTo(21.419683f, 9.6f, 9.6f, 21.419683f, 9.6f, 36.0f);
                pathInstancePath.cubicTo(9.6f, 50.58032f, 21.419683f, 62.4f, 36.0f, 62.4f);
                pathInstancePath.cubicTo(50.58032f, 62.4f, 62.4f, 50.58032f, 62.4f, 36.0f);
                pathInstancePath.cubicTo(62.4f, 21.419683f, 50.58032f, 9.6f, 36.0f, 9.6f);
                pathInstancePath.close();
                pathInstancePath.moveTo(43.654545f, 20.7f);
                pathInstancePath.cubicTo(48.830853f, 20.7f, 53.045452f, 24.478607f, 53.045452f, 29.181818f);
                pathInstancePath.cubicTo(53.045452f, 33.34714f, 49.839336f, 36.80201f, 45.43322f, 37.56829f);
                pathInstancePath.lineTo(45.01818f, 37.572727f);
                pathInstancePath.cubicTo(43.807514f, 37.572727f, 43.1058f, 36.723286f, 43.56062f, 35.7f);
                pathInstancePath.cubicTo(43.882267f, 34.949493f, 44.61438f, 34.358173f, 45.493244f, 34.16292f);
                pathInstancePath.cubicTo(48.049187f, 33.545967f, 49.80909f, 31.53819f, 49.80909f, 29.181818f);
                pathInstancePath.cubicTo(49.80909f, 26.344769f, 47.118664f, 24.027273f, 43.745453f, 24.027273f);
                pathInstancePath.cubicTo(40.372242f, 24.027273f, 37.681816f, 26.344769f, 37.681816f, 29.181818f);
                pathInstancePath.lineTo(37.681816f, 42.81818f);
                pathInstancePath.cubicTo(37.681816f, 47.521393f, 33.467216f, 51.3f, 28.290909f, 51.3f);
                pathInstancePath.cubicTo(23.1146f, 51.3f, 18.9f, 47.521393f, 18.9f, 42.81818f);
                pathInstancePath.cubicTo(18.9f, 38.697357f, 22.159544f, 35.184917f, 26.563635f, 34.51818f);
                pathInstancePath.lineTo(26.92727f, 34.51818f);
                pathInstancePath.cubicTo(27.858202f, 34.51818f, 28.499998f, 35.058643f, 28.499998f, 35.81818f);
                pathInstancePath.cubicTo(28.500383f, 35.950336f, 28.497911f, 36.01463f, 28.484554f, 36.094772f);
                pathInstancePath.cubicTo(28.46752f, 36.19698f, 28.434095f, 36.293537f, 28.384832f, 36.390903f);
                pathInstancePath.cubicTo(28.079563f, 37.1032f, 27.287638f, 37.719143f, 26.45221f, 37.92799f);
                pathInstancePath.cubicTo(23.910059f, 38.54161f, 22.136362f, 40.540142f, 22.136362f, 42.81818f);
                pathInstancePath.cubicTo(22.136362f, 45.65523f, 24.82679f, 47.97273f, 28.199999f, 47.97273f);
                pathInstancePath.cubicTo(31.573208f, 47.97273f, 34.263634f, 45.65523f, 34.263634f, 42.81818f);
                pathInstancePath.lineTo(34.263634f, 29.181818f);
                pathInstancePath.cubicTo(34.263634f, 24.478607f, 38.478237f, 20.7f, 43.654545f, 20.7f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint6);
                canvas.drawPath(pathInstancePath, paintInstancePaint7);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
