package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class search_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(11.3433f, 7.34475f);
                pathInstancePath.lineTo(12.8955f, 4.12087f);
                pathInstancePath.cubicTo(13.0746f, 3.73281f, 13.0746f, 3.34475f, 12.9254f, 2.98654f);
                pathInstancePath.cubicTo(12.7761f, 2.62833f, 12.4776f, 2.35967f, 12.0597f, 2.21042f);
                pathInstancePath.lineTo(11.7313f, 2.09102f);
                pathInstancePath.cubicTo(11.5821f, 2.03132f, 11.4328f, 2.00146f, 11.2836f, 2.00146f);
                pathInstancePath.cubicTo(10.6269f, 2.00146f, 10.0896f, 2.44923f, 9.9403f, 3.10594f);
                pathInstancePath.lineTo(9.25373f, 6.59848f);
                pathInstancePath.cubicTo(9.07463f, 7.4343f, 9.34328f, 8.21042f, 9.8209f, 8.38952f);
                pathInstancePath.cubicTo(9.8806f, 8.41938f, 9.9403f, 8.41938f, 10.0299f, 8.41938f);
                pathInstancePath.cubicTo(10.4776f, 8.44923f, 11.0149f, 8.00146f, 11.3433f, 7.34475f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.67164f, 9.61341f);
                pathInstancePath.cubicTo(7.73134f, 9.10594f, 7.10448f, 8.56863f, 6.26866f, 8.38952f);
                pathInstancePath.lineTo(3.70149f, 7.76266f);
                pathInstancePath.cubicTo(3.58209f, 7.73281f, 3.46269f, 7.73281f, 3.34328f, 7.73281f);
                pathInstancePath.cubicTo(2.65672f, 7.73281f, 2.08955f, 8.24027f, 2.02985f, 8.92684f);
                pathInstancePath.lineTo(2.0f, 9.28505f);
                pathInstancePath.cubicTo(2.0f, 9.70296f, 2.14925f, 10.091f, 2.41791f, 10.3597f);
                pathInstancePath.cubicTo(2.65672f, 10.5985f, 2.98507f, 10.7179f, 3.34328f, 10.7179f);
                pathInstancePath.cubicTo(4.24705f, 10.7179f, 5.15682f, 10.6395f, 6.0597f, 10.5985f);
                pathInstancePath.cubicTo(6.92537f, 10.5089f, 7.61194f, 10.091f, 7.67164f, 9.61341f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.26866f, 12.4815f);
                pathInstancePath.cubicTo(7.76119f, 12.3323f, 7.07463f, 12.8099f, 6.74627f, 13.586f);
                pathInstancePath.lineTo(4.23881f, 19.0785f);
                pathInstancePath.cubicTo(4.0597f, 19.4666f, 4.0597f, 19.8547f, 4.23881f, 20.2129f);
                pathInstancePath.cubicTo(4.41791f, 20.5711f, 4.89172f, 20.8709f, 5.13433f, 20.9591f);
                pathInstancePath.cubicTo(5.32349f, 21.0279f, 5.58507f, 21.0785f, 5.67164f, 21.0785f);
                pathInstancePath.cubicTo(6.38806f, 21.0785f, 7.19403f, 20.7502f, 7.37314f, 20.0636f);
                pathInstancePath.lineTo(8.83582f, 14.2129f);
                pathInstancePath.cubicTo(8.98507f, 13.4069f, 8.77612f, 12.6308f, 8.26866f, 12.4815f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.6567f, 13.1382f);
                pathInstancePath.cubicTo(12.2687f, 12.7203f, 11.7612f, 12.4517f, 11.3433f, 12.4517f);
                pathInstancePath.cubicTo(11.1642f, 12.4517f, 11.0149f, 12.5114f, 10.8955f, 12.6009f);
                pathInstancePath.cubicTo(10.5075f, 12.9293f, 10.5672f, 13.7352f, 11.0746f, 14.4517f);
                pathInstancePath.lineTo(15.8209f, 21.377f);
                pathInstancePath.cubicTo(16.0896f, 21.7949f, 16.5373f, 22.0039f, 16.9851f, 22.0039f);
                pathInstancePath.cubicTo(17.3134f, 22.0039f, 17.6418f, 21.8845f, 17.9104f, 21.6755f);
                pathInstancePath.lineTo(18.1791f, 21.4666f);
                pathInstancePath.cubicTo(18.5075f, 21.1979f, 18.6866f, 20.8397f, 18.7164f, 20.4218f);
                pathInstancePath.cubicTo(18.7463f, 20.0039f, 18.597f, 19.6158f, 18.3284f, 19.3173f);
                pathInstancePath.lineTo(12.6567f, 13.1382f);
                pathInstancePath.close();
                pathInstancePath.moveTo(21.9701f, 9.3746f);
                pathInstancePath.cubicTo(21.9104f, 8.50893f, 21.194f, 7.88206f, 20.3284f, 8.00146f);
                pathInstancePath.lineTo(13.2836f, 9.04624f);
                pathInstancePath.cubicTo(12.4478f, 9.16564f, 11.791f, 9.67311f, 11.8209f, 10.2104f);
                pathInstancePath.cubicTo(11.8507f, 10.7477f, 12.5373f, 11.1656f, 13.403f, 11.1656f);
                pathInstancePath.lineTo(20.3582f, 11.2552f);
                pathInstancePath.lineTo(20.3881f, 11.2552f);
                pathInstancePath.cubicTo(20.8358f, 11.2552f, 21.2836f, 11.0462f, 21.6119f, 10.7179f);
                pathInstancePath.cubicTo(21.8806f, 10.4194f, 22.0f, 10.0612f, 22.0f, 9.70296f);
                pathInstancePath.lineTo(21.9701f, 9.3746f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
