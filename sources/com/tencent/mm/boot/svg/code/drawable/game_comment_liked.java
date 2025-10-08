package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_comment_liked extends c {
    private final int width = 11;
    private final int height = 12;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 11;
        }
        if (i16 == 1) {
            return 12;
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
            paintInstancePaint3.setColor(-9578023);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(7.48831f, 3.55906f);
            pathInstancePath.cubicTo(7.48831f, 2.39232f, 7.39243f, 1.83733f, 7.03533f, 1.31129f);
            pathInstancePath.cubicTo(6.69848f, 0.814971f, 5.84834f, 0.525282f, 5.13666f, 0.855816f);
            pathInstancePath.cubicTo(4.60416f, 1.1031f, 4.50221f, 1.44568f, 4.46811f, 2.40718f);
            pathInstancePath.cubicTo(4.46059f, 2.61919f, 4.45948f, 2.64858f, 4.45506f, 2.74197f);
            pathInstancePath.cubicTo(4.42169f, 3.44731f, 4.39054f, 3.68569f, 4.29879f, 3.92868f);
            pathInstancePath.cubicTo(4.13651f, 4.35778f, 3.92034f, 4.60188f, 3.55349f, 4.81696f);
            pathInstancePath.cubicTo(3.42706f, 4.89109f, 3.32288f, 4.94925f, 3.23028f, 4.99544f);
            pathInstancePath.lineTo(3.23028f, 11.2838f);
            pathInstancePath.cubicTo(5.34359f, 11.2933f, 6.55521f, 11.2899f, 6.84967f, 11.2658f);
            pathInstancePath.cubicTo(6.97794f, 11.2553f, 7.11427f, 11.2487f, 7.25342f, 11.2419f);
            pathInstancePath.cubicTo(7.79272f, 11.2157f, 8.37451f, 11.1874f, 8.69477f, 10.9236f);
            pathInstancePath.cubicTo(10.0376f, 9.81825f, 10.7554f, 6.37982f, 10.1836f, 5.10581f);
            pathInstancePath.cubicTo(10.0235f, 4.74888f, 9.70838f, 4.51042f, 9.29756f, 4.36213f);
            pathInstancePath.cubicTo(8.96675f, 4.24271f, 7.75612f, 4.16143f, 7.517f, 4.15752f);
            pathInstancePath.cubicTo(7.44303f, 4.02702f, 7.45309f, 3.94783f, 7.4692f, 3.821f);
            pathInstancePath.cubicTo(7.47788f, 3.75267f, 7.48831f, 3.67052f, 7.48831f, 3.55906f);
            pathInstancePath.close();
            pathInstancePath.moveTo(2.53028f, 11.2803f);
            pathInstancePath.lineTo(2.53028f, 5.19658f);
            pathInstancePath.cubicTo(2.34959f, 5.22256f, 2.17985f, 5.23338f, 2.00263f, 5.23338f);
            pathInstancePath.lineTo(0.909074f, 5.23338f);
            pathInstancePath.cubicTo(0.410414f, 5.23338f, 0.00390625f, 5.63283f, 0.00390625f, 6.12855f);
            pathInstancePath.lineTo(0.00390625f, 10.3755f);
            pathInstancePath.cubicTo(0.00390625f, 10.8691f, 0.405923f, 11.2677f, 0.902313f, 11.2707f);
            pathInstancePath.cubicTo(1.48731f, 11.2744f, 2.03001f, 11.2776f, 2.53028f, 11.2803f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
