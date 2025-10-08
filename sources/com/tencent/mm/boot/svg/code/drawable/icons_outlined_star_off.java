package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_star_off extends c {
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
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(26.5105f, 13.9183f);
        pathInstancePath.lineTo(21.2553f, 19.0409f);
        pathInstancePath.lineTo(21.9897f, 23.3231f);
        pathInstancePath.lineTo(23.9492f, 25.2825f);
        pathInstancePath.lineTo(22.9744f, 19.5995f);
        pathInstancePath.lineTo(28.0142f, 14.6868f);
        pathInstancePath.cubicTo(28.2242f, 14.4822f, 28.3609f, 14.214f, 28.403f, 13.9238f);
        pathInstancePath.cubicTo(28.5089f, 13.1951f, 28.004f, 12.5185f, 27.2753f, 12.4126f);
        pathInstancePath.lineTo(20.3104f, 11.4005f);
        pathInstancePath.lineTo(17.1957f, 5.08931f);
        pathInstancePath.cubicTo(17.0659f, 4.82636f, 16.8531f, 4.61352f, 16.5901f, 4.48375f);
        pathInstancePath.cubicTo(15.9298f, 4.15785f, 15.1303f, 4.42897f, 14.8044f, 5.08931f);
        pathInstancePath.lineTo(11.6896f, 11.4005f);
        pathInstancePath.lineTo(10.273f, 11.6064f);
        pathInstancePath.lineTo(11.6847f, 13.0181f);
        pathInstancePath.lineTo(12.7521f, 12.8629f);
        pathInstancePath.lineTo(16.0f, 6.28194f);
        pathInstancePath.lineTo(19.2479f, 12.8629f);
        pathInstancePath.lineTo(26.5105f, 13.9183f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.70902f, 13.3051f);
        pathInstancePath.lineTo(8.29734f, 11.8935f);
        pathInstancePath.lineTo(4.72473f, 12.4126f);
        pathInstancePath.cubicTo(4.43455f, 12.4548f, 4.16636f, 12.5914f, 3.96168f, 12.8014f);
        pathInstancePath.cubicTo(3.44768f, 13.3287f, 3.45847f, 14.1728f, 3.98578f, 14.6868f);
        pathInstancePath.lineTo(9.0256f, 19.5995f);
        pathInstancePath.lineTo(7.83586f, 26.5362f);
        pathInstancePath.cubicTo(7.78629f, 26.8252f, 7.83337f, 27.1225f, 7.96983f, 27.382f);
        pathInstancePath.cubicTo(8.31249f, 28.0338f, 9.11866f, 28.2844f, 9.77046f, 27.9417f);
        pathInstancePath.lineTo(16.0f, 24.6667f);
        pathInstancePath.lineTo(22.2296f, 27.9417f);
        pathInstancePath.cubicTo(22.4891f, 28.0782f, 22.7864f, 28.1253f, 23.0754f, 28.0757f);
        pathInstancePath.cubicTo(23.4375f, 28.0136f, 23.7402f, 27.811f, 23.9373f, 27.5334f);
        pathInstancePath.lineTo(22.4582f, 26.0543f);
        pathInstancePath.lineTo(22.4959f, 26.2741f);
        pathInstancePath.lineTo(16.0f, 22.859f);
        pathInstancePath.lineTo(9.50417f, 26.2741f);
        pathInstancePath.lineTo(10.7448f, 19.0409f);
        pathInstancePath.lineTo(5.48952f, 13.9183f);
        pathInstancePath.lineTo(9.70902f, 13.3051f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(5.13135f, 6.46471f);
        pathInstancePath2.lineTo(6.26272f, 5.33334f);
        pathInstancePath2.lineTo(28.5666f, 27.6372f);
        pathInstancePath2.lineTo(27.4352f, 28.7686f);
        pathInstancePath2.lineTo(5.13135f, 6.46471f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
