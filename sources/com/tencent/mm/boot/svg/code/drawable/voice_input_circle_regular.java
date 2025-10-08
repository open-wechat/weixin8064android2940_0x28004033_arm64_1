package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voice_input_circle_regular extends c {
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
        pathInstancePath.moveTo(10.4004f, 17.6152f);
        pathInstancePath.lineTo(10.0117f, 18.2881f);
        pathInstancePath.lineTo(8.32422f, 18.7666f);
        pathInstancePath.lineTo(7.89453f, 17.0664f);
        pathInstancePath.lineTo(8.2832f, 16.3936f);
        pathInstancePath.lineTo(10.4004f, 17.6152f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(9.8877f, 8.79395f);
        pathInstancePath2.lineTo(9.14941f, 10.0732f);
        pathInstancePath2.cubicTo(8.0921f, 11.9048f, 8.72025f, 14.2472f, 10.5518f, 15.3047f);
        pathInstancePath2.cubicTo(12.3834f, 16.3621f, 14.7257f, 15.7339f, 15.7832f, 13.9023f);
        pathInstancePath2.lineTo(16.5215f, 12.624f);
        pathInstancePath2.lineTo(17.5605f, 13.2236f);
        pathInstancePath2.lineTo(16.8223f, 14.5029f);
        pathInstancePath2.cubicTo(15.4334f, 16.9084f, 12.3577f, 17.7324f, 9.95215f, 16.3438f);
        pathInstancePath2.cubicTo(7.54656f, 14.9549f, 6.72248f, 11.8792f, 8.11133f, 9.47363f);
        pathInstancePath2.lineTo(8.84961f, 8.19531f);
        pathInstancePath2.lineTo(9.8877f, 8.79395f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(12.4434f, 6.86035f);
        pathInstancePath3.cubicTo(13.1569f, 5.62449f, 14.7378f, 5.20053f, 15.9736f, 5.91406f);
        pathInstancePath3.lineTo(16.1943f, 6.05762f);
        pathInstancePath3.cubicTo(17.2568f, 6.82362f, 17.5879f, 8.28559f, 16.9189f, 9.44434f);
        pathInstancePath3.lineTo(14.7041f, 13.2803f);
        pathInstancePath3.lineTo(14.5605f, 13.502f);
        pathInstancePath3.cubicTo(13.7946f, 14.5641f, 12.3334f, 14.8943f, 11.1748f, 14.2256f);
        pathInstancePath3.lineTo(10.9521f, 14.082f);
        pathInstancePath3.cubicTo(9.961f, 13.367f, 9.60742f, 12.0464f, 10.1084f, 10.9316f);
        pathInstancePath3.lineTo(10.2285f, 10.6963f);
        pathInstancePath3.lineTo(12.4434f, 6.86035f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(15.373f, 6.95312f);
        pathInstancePath3.cubicTo(14.7112f, 6.57109f, 13.8646f, 6.79809f, 13.4824f, 7.45996f);
        pathInstancePath3.lineTo(11.2676f, 11.2959f);
        pathInstancePath3.cubicTo(10.8856f, 11.9578f, 11.1126f, 12.8044f, 11.7744f, 13.1865f);
        pathInstancePath3.cubicTo(12.4363f, 13.5686f, 13.2828f, 13.3414f, 13.665f, 12.6797f);
        pathInstancePath3.lineTo(15.8799f, 8.84375f);
        pathInstancePath3.cubicTo(16.2619f, 8.18188f, 16.0349f, 7.33527f, 15.373f, 6.95312f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(12.2061f, 2.0f);
        pathInstancePath4.cubicTo(17.7289f, 2.0f, 22.2061f, 6.47715f, 22.2061f, 12.0f);
        pathInstancePath4.cubicTo(22.2061f, 17.5228f, 17.7289f, 22.0f, 12.2061f, 22.0f);
        pathInstancePath4.cubicTo(6.68335f, 21.9998f, 2.20605f, 17.5227f, 2.20605f, 12.0f);
        pathInstancePath4.cubicTo(2.20605f, 6.47725f, 6.68335f, 2.00016f, 12.2061f, 2.0f);
        pathInstancePath4.close();
        pathInstancePath4.moveTo(12.2061f, 3.2002f);
        pathInstancePath4.cubicTo(7.34604f, 3.20036f, 3.40625f, 7.14004f, 3.40625f, 12.0f);
        pathInstancePath4.cubicTo(3.40625f, 16.86f, 7.34604f, 20.7996f, 12.2061f, 20.7998f);
        pathInstancePath4.cubicTo(17.0662f, 20.7998f, 21.0059f, 16.8601f, 21.0059f, 12.0f);
        pathInstancePath4.cubicTo(21.0059f, 7.13989f, 17.0662f, 3.2002f, 12.2061f, 3.2002f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
