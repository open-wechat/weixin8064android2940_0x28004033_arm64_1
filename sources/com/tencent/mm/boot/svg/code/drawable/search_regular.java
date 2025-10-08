package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class search_regular extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        pathInstancePath.moveTo(9.89213f, 7.99999f);
        pathInstancePath.cubicTo(9.66575f, 7.90944f, 9.53769f, 7.66882f, 9.58903f, 7.43048f);
        pathInstancePath.lineTo(10.7811f, 1.89591f);
        pathInstancePath.cubicTo(10.8443f, 1.60225f, 11.1504f, 1.43025f, 11.4341f, 1.52894f);
        pathInstancePath.lineTo(12.6875f, 1.96489f);
        pathInstancePath.cubicTo(12.9636f, 2.06091f, 13.0988f, 2.37224f, 12.9805f, 2.63951f);
        pathInstancePath.lineTo(10.6953f, 7.80224f);
        pathInstancePath.cubicTo(10.5864f, 8.04831f, 10.3023f, 8.16405f, 10.0524f, 8.06411f);
        pathInstancePath.lineTo(9.89213f, 7.99999f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.1219f, 10.041f);
        pathInstancePath2.cubicTo(12.1219f, 9.78902f, 12.3093f, 9.57644f, 12.5593f, 9.54489f);
        pathInstancePath2.lineTo(21.8824f, 8.3682f);
        pathInstancePath2.cubicTo(22.1727f, 8.33155f, 22.4324f, 8.55103f, 22.4445f, 8.84344f);
        pathInstancePath2.lineTo(22.5f, 10.1742f);
        pathInstancePath2.cubicTo(22.5119f, 10.4602f, 22.2818f, 10.6978f, 21.9956f, 10.695f);
        pathInstancePath2.lineTo(12.6171f, 10.6049f);
        pathInstancePath2.cubicTo(12.3428f, 10.6022f, 12.1219f, 10.3791f, 12.1219f, 10.1049f);
        pathInstancePath2.lineTo(12.1219f, 10.041f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(6.70737f, 10.6079f);
        pathInstancePath3.cubicTo(6.96085f, 10.6034f, 7.17089f, 10.41f, 7.19612f, 10.1577f);
        pathInstancePath3.lineTo(7.20739f, 10.0451f);
        pathInstancePath3.cubicTo(7.23272f, 9.79169f, 7.06361f, 9.55975f, 6.81463f, 9.5064f);
        pathInstancePath3.lineTo(2.2057f, 8.51877f);
        pathInstancePath3.cubicTo(1.91163f, 8.45576f, 1.62887f, 8.66474f, 1.60281f, 8.96436f);
        pathInstancePath3.lineTo(1.49997f, 10.1471f);
        pathInstancePath3.cubicTo(1.47426f, 10.4427f, 1.71017f, 10.6956f, 2.00686f, 10.6904f);
        pathInstancePath3.lineTo(6.70737f, 10.6079f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(8.43629f, 13.2634f);
        pathInstancePath4.cubicTo(8.69262f, 13.3403f, 8.84295f, 13.6054f, 8.77738f, 13.8649f);
        pathInstancePath4.lineTo(6.72833f, 21.972f);
        pathInstancePath4.cubicTo(6.65645f, 22.2563f, 6.35635f, 22.418f, 6.07931f, 22.3217f);
        pathInstancePath4.lineTo(4.79696f, 21.8756f);
        pathInstancePath4.cubicTo(4.52469f, 21.7809f, 4.38869f, 21.4762f, 4.5f, 21.2103f);
        pathInstancePath4.lineTo(7.72084f, 13.5161f);
        pathInstancePath4.cubicTo(7.81964f, 13.2801f, 8.08067f, 13.1567f, 8.32574f, 13.2303f);
        pathInstancePath4.lineTo(8.43629f, 13.2634f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16777216);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(12.1006f, 12.9641f);
        pathInstancePath5.cubicTo(11.9272f, 12.7729f, 11.6368f, 12.7451f, 11.4303f, 12.9f);
        pathInstancePath5.lineTo(11.3858f, 12.9333f);
        pathInstancePath5.cubicTo(11.1684f, 13.0964f, 11.121f, 13.4033f, 11.2793f, 13.6243f);
        pathInstancePath5.lineTo(17.4814f, 22.2891f);
        pathInstancePath5.cubicTo(17.6505f, 22.5254f, 17.9848f, 22.5682f, 18.2081f, 22.3822f);
        pathInstancePath5.lineTo(19.1941f, 21.5605f);
        pathInstancePath5.cubicTo(19.4125f, 21.3785f, 19.4354f, 21.0511f, 19.2443f, 20.8405f);
        pathInstancePath5.lineTo(12.1006f, 12.9641f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 1);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
