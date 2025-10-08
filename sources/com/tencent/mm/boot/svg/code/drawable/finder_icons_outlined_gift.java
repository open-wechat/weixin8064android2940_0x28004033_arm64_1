package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_outlined_gift extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        pathInstancePath.moveTo(11.4167f, 3.33334f);
        pathInstancePath.cubicTo(13.6068f, 3.33334f, 15.4871f, 4.8345f, 16.0012f, 6.92335f);
        pathInstancePath.cubicTo(16.4932f, 4.91441f, 18.2514f, 3.44899f, 20.3335f, 3.33988f);
        pathInstancePath.lineTo(20.6667f, 3.33334f);
        pathInstancePath.cubicTo(22.8758f, 3.33334f, 24.6667f, 5.1242f, 24.6667f, 7.33334f);
        pathInstancePath.cubicTo(24.6667f, 8.06231f, 24.4717f, 8.74574f, 24.131f, 9.33431f);
        pathInstancePath.lineTo(26.6667f, 9.33334f);
        pathInstancePath.cubicTo(27.403f, 9.33334f, 28.0f, 9.9303f, 28.0f, 10.6667f);
        pathInstancePath.lineTo(28.0f, 17.3333f);
        pathInstancePath.lineTo(26.6667f, 17.3333f);
        pathInstancePath.lineTo(26.6667f, 26.6667f);
        pathInstancePath.cubicTo(26.6667f, 27.4031f, 26.0697f, 28.0f, 25.3333f, 28.0f);
        pathInstancePath.lineTo(6.66667f, 28.0f);
        pathInstancePath.cubicTo(5.93029f, 28.0f, 5.33333f, 27.4031f, 5.33333f, 26.6667f);
        pathInstancePath.lineTo(5.33333f, 17.3333f);
        pathInstancePath.lineTo(4.0f, 17.3333f);
        pathInstancePath.lineTo(4.0f, 10.6667f);
        pathInstancePath.cubicTo(4.0f, 9.9303f, 4.59695f, 9.33334f, 5.33333f, 9.33334f);
        pathInstancePath.lineTo(7.86902f, 9.33431f);
        pathInstancePath.cubicTo(7.52833f, 8.74574f, 7.33333f, 8.06231f, 7.33333f, 7.33334f);
        pathInstancePath.cubicTo(7.33333f, 5.1242f, 9.12419f, 3.33334f, 11.3333f, 3.33334f);
        pathInstancePath.lineTo(11.4167f, 3.33334f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.1987f, 17.3333f);
        pathInstancePath.lineTo(6.93333f, 17.3333f);
        pathInstancePath.lineTo(6.93333f, 26.3987f);
        pathInstancePath.lineTo(15.1987f, 26.3973f);
        pathInstancePath.lineTo(15.1987f, 17.3333f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.0667f, 17.3333f);
        pathInstancePath.lineTo(16.7987f, 17.3333f);
        pathInstancePath.lineTo(16.7987f, 26.3973f);
        pathInstancePath.lineTo(25.0667f, 26.3987f);
        pathInstancePath.lineTo(25.0667f, 17.3333f);
        pathInstancePath.close();
        pathInstancePath.moveTo(26.4f, 10.9333f);
        pathInstancePath.lineTo(5.6f, 10.9333f);
        pathInstancePath.lineTo(5.6f, 15.7333f);
        pathInstancePath.lineTo(26.4f, 15.7333f);
        pathInstancePath.lineTo(26.4f, 10.9333f);
        pathInstancePath.close();
        pathInstancePath.moveTo(11.4167f, 4.93334f);
        pathInstancePath.lineTo(11.3333f, 4.93334f);
        pathInstancePath.cubicTo(10.0079f, 4.93334f, 8.93333f, 6.00786f, 8.93333f, 7.33334f);
        pathInstancePath.cubicTo(8.93333f, 8.16867f, 9.36008f, 8.90432f, 10.0075f, 9.33417f);
        pathInstancePath.lineTo(14.7573f, 9.33334f);
        pathInstancePath.lineTo(14.506f, 7.60483f);
        pathInstancePath.cubicTo(14.3042f, 6.22078f, 13.2136f, 5.1595f, 11.8637f, 4.96525f);
        pathInstancePath.lineTo(11.6364f, 4.941f);
        pathInstancePath.lineTo(11.4167f, 4.93334f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.6667f, 4.93334f);
        pathInstancePath.lineTo(20.5833f, 4.93334f);
        pathInstancePath.cubicTo(19.1069f, 4.93334f, 17.8435f, 5.96509f, 17.5333f, 7.38846f);
        pathInstancePath.lineTo(17.494f, 7.60483f);
        pathInstancePath.lineTo(17.2413f, 9.33334f);
        pathInstancePath.lineTo(21.9928f, 9.33398f);
        pathInstancePath.cubicTo(22.5887f, 8.93822f, 22.9976f, 8.28336f, 23.0587f, 7.53018f);
        pathInstancePath.lineTo(23.0667f, 7.33334f);
        pathInstancePath.cubicTo(23.0667f, 6.07413f, 22.0969f, 5.04142f, 20.8635f, 4.9413f);
        pathInstancePath.lineTo(20.6667f, 4.93334f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
