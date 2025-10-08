package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_edited extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(8.04675f, 5.39871f);
        pathInstancePath.lineTo(10.9449f, 6.3884f);
        pathInstancePath.lineTo(11.9346f, 9.28658f);
        pathInstancePath.cubicTo(11.9559f, 9.34892f, 12.0441f, 9.34892f, 12.0654f, 9.28658f);
        pathInstancePath.lineTo(13.0551f, 6.3884f);
        pathInstancePath.lineTo(15.9532f, 5.39871f);
        pathInstancePath.cubicTo(16.0156f, 5.37742f, 16.0156f, 5.28925f, 15.9532f, 5.26796f);
        pathInstancePath.lineTo(13.0551f, 4.27827f);
        pathInstancePath.lineTo(12.0654f, 1.38009f);
        pathInstancePath.cubicTo(12.0441f, 1.31775f, 11.9559f, 1.31775f, 11.9346f, 1.38009f);
        pathInstancePath.lineTo(10.9449f, 4.27827f);
        pathInstancePath.lineTo(8.04675f, 5.26796f);
        pathInstancePath.cubicTo(7.98442f, 5.28925f, 7.98442f, 5.37742f, 8.04675f, 5.39871f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(10.6373f, 8.58206f);
        pathInstancePath2.lineTo(10.9882f, 9.60974f);
        pathInstancePath2.cubicTo(11.3177f, 10.5745f, 12.6822f, 10.5745f, 13.0117f, 9.60975f);
        pathInstancePath2.lineTo(13.789f, 7.33334f);
        pathInstancePath2.lineTo(14.0f, 7.33334f);
        pathInstancePath2.lineTo(14.0f, 13.2836f);
        pathInstancePath2.cubicTo(14.0f, 13.6808f, 13.7039f, 14.0f, 13.3388f, 14.0f);
        pathInstancePath2.lineTo(1.32783f, 14.0f);
        pathInstancePath2.cubicTo(0.970163f, 14.0f, 0.666626f, 13.6792f, 0.666626f, 13.2836f);
        pathInstancePath2.lineTo(0.666626f, 4.04977f);
        pathInstancePath2.cubicTo(0.666626f, 3.65257f, 0.962656f, 3.33334f, 1.32783f, 3.33334f);
        pathInstancePath2.lineTo(10.2109f, 3.33334f);
        pathInstancePath2.lineTo(10.1572f, 3.49056f);
        pathInstancePath2.lineTo(7.72355f, 4.32162f);
        pathInstancePath2.cubicTo(7.5116f, 4.394f, 7.34621f, 4.51633f, 7.22738f, 4.66667f);
        pathInstancePath2.lineTo(1.99996f, 4.66667f);
        pathInstancePath2.lineTo(1.99996f, 9.63017f);
        pathInstancePath2.lineTo(4.79946f, 7.36618f);
        pathInstancePath2.cubicTo(5.10782f, 7.11679f, 5.60304f, 7.12889f, 5.90029f, 7.39006f);
        pathInstancePath2.lineTo(8.88457f, 10.0122f);
        pathInstancePath2.lineTo(10.406f, 8.71833f);
        pathInstancePath2.cubicTo(10.4753f, 8.6594f, 10.5538f, 8.614f, 10.6373f, 8.58206f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
