package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_multiple_volume extends c {
    private final int width = 36;
    private final int height = 36;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 36;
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
        pathInstancePath.moveTo(28.9893f, 25.6569f);
        pathInstancePath.lineTo(27.2247f, 23.8922f);
        pathInstancePath.lineTo(27.3851f, 23.7318f);
        pathInstancePath.cubicTo(29.4706f, 21.6463f, 30.4332f, 19.0794f, 30.4332f, 16.1918f);
        pathInstancePath.cubicTo(30.4332f, 13.3041f, 29.3102f, 10.7372f, 27.3851f, 8.65169f);
        pathInstancePath.lineTo(27.2247f, 8.49126f);
        pathInstancePath.lineTo(28.9893f, 6.72656f);
        pathInstancePath.lineTo(29.1498f, 6.88699f);
        pathInstancePath.cubicTo(31.5562f, 9.29339f, 33.0f, 12.6624f, 33.0f, 16.1918f);
        pathInstancePath.cubicTo(33.0f, 19.7211f, 31.7166f, 22.9297f, 29.1498f, 25.4965f);
        pathInstancePath.lineTo(28.9893f, 25.6569f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.7808f, 22.4484f);
        pathInstancePath.lineTo(24.0161f, 20.6837f);
        pathInstancePath.lineTo(24.1765f, 20.5233f);
        pathInstancePath.cubicTo(25.2995f, 19.4003f, 25.9412f, 17.796f, 25.9412f, 16.1918f);
        pathInstancePath.cubicTo(25.9412f, 14.5875f, 25.2995f, 12.9832f, 24.1765f, 11.8602f);
        pathInstancePath.lineTo(24.0161f, 11.6998f);
        pathInstancePath.lineTo(25.7808f, 9.9351f);
        pathInstancePath.lineTo(25.9412f, 10.0955f);
        pathInstancePath.cubicTo(27.5455f, 11.6998f, 28.5081f, 13.9458f, 28.5081f, 16.1918f);
        pathInstancePath.cubicTo(28.5081f, 18.4377f, 27.5455f, 20.6837f, 25.9412f, 22.288f);
        pathInstancePath.lineTo(25.7808f, 22.4484f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(11.8235f, 10.5775f);
        pathInstancePath2.lineTo(17.9197f, 4.48128f);
        pathInstancePath2.cubicTo(18.5614f, 3.83957f, 19.524f, 3.83957f, 20.1657f, 4.48128f);
        pathInstancePath2.cubicTo(20.4865f, 4.80213f, 20.647f, 5.12299f, 20.647f, 5.60427f);
        pathInstancePath2.lineTo(20.647f, 26.7806f);
        pathInstancePath2.cubicTo(20.647f, 27.7432f, 20.0053f, 28.3849f, 19.0427f, 28.3849f);
        pathInstancePath2.cubicTo(18.5614f, 28.3849f, 18.2406f, 28.2245f, 17.9197f, 27.9036f);
        pathInstancePath2.lineTo(15.9584f, 25.9423f);
        pathInstancePath2.cubicTo(15.5545f, 22.0417f, 12.2575f, 19.0f, 8.25f, 19.0f);
        pathInstancePath2.cubicTo(6.29274f, 19.0f, 4.50495f, 19.7256f, 3.14091f, 20.9224f);
        pathInstancePath2.cubicTo(3.04924f, 20.7118f, 3.0f, 20.4698f, 3.0f, 20.2031f);
        pathInstancePath2.lineTo(3.0f, 12.1818f);
        pathInstancePath2.cubicTo(3.0f, 11.2192f, 3.64171f, 10.5775f, 4.60427f, 10.5775f);
        pathInstancePath2.lineTo(11.8235f, 10.5775f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-436207616);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(2.0f, 26.75f);
        pathInstancePath3.cubicTo(2.0f, 30.2018f, 4.79822f, 33.0f, 8.25f, 33.0f);
        pathInstancePath3.cubicTo(11.7018f, 33.0f, 14.5f, 30.2018f, 14.5f, 26.75f);
        pathInstancePath3.cubicTo(14.5f, 23.2982f, 11.7018f, 20.5f, 8.25f, 20.5f);
        pathInstancePath3.cubicTo(4.79822f, 20.5f, 2.0f, 23.2982f, 2.0f, 26.75f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(8.24994f, 27.688f);
        pathInstancePath3.cubicTo(8.76771f, 27.688f, 9.18744f, 27.2683f, 9.18744f, 26.7505f);
        pathInstancePath3.cubicTo(9.18744f, 26.2327f, 8.76771f, 25.813f, 8.24994f, 25.813f);
        pathInstancePath3.cubicTo(7.73217f, 25.813f, 7.31244f, 26.2327f, 7.31244f, 26.7505f);
        pathInstancePath3.cubicTo(7.31244f, 27.2683f, 7.73217f, 27.688f, 8.24994f, 27.688f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(11.9999f, 26.7505f);
        pathInstancePath3.cubicTo(11.9999f, 27.2683f, 11.5802f, 27.688f, 11.0624f, 27.688f);
        pathInstancePath3.cubicTo(10.5447f, 27.688f, 10.1249f, 27.2683f, 10.1249f, 26.7505f);
        pathInstancePath3.cubicTo(10.1249f, 26.2327f, 10.5447f, 25.813f, 11.0624f, 25.813f);
        pathInstancePath3.cubicTo(11.5802f, 25.813f, 11.9999f, 26.2327f, 11.9999f, 26.7505f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(5.43744f, 27.688f);
        pathInstancePath3.cubicTo(5.95521f, 27.688f, 6.37494f, 27.2683f, 6.37494f, 26.7505f);
        pathInstancePath3.cubicTo(6.37494f, 26.2327f, 5.95521f, 25.813f, 5.43744f, 25.813f);
        pathInstancePath3.cubicTo(4.91967f, 25.813f, 4.49994f, 26.2327f, 4.49994f, 26.7505f);
        pathInstancePath3.cubicTo(4.49994f, 27.2683f, 4.91967f, 27.688f, 5.43744f, 27.688f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
