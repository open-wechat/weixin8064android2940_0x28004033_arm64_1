package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_recommend_group extends c {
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
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(5.14874f, 20.7875f);
        pathInstancePath.cubicTo(5.43047f, 17.3729f, 7.21756f, 14.3837f, 9.84752f, 12.4864f);
        pathInstancePath.lineTo(9.14544f, 11.5132f);
        pathInstancePath.cubicTo(6.24157f, 13.6082f, 4.26444f, 16.9116f, 3.9528f, 20.6888f);
        pathInstancePath.lineTo(5.14874f, 20.7875f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(11.4626f, 16.3013f);
        pathInstancePath2.lineTo(11.7641f, 15.7825f);
        pathInstancePath2.lineTo(10.7267f, 15.1795f);
        pathInstancePath2.lineTo(10.4251f, 15.6982f);
        pathInstancePath2.cubicTo(9.68687f, 16.9682f, 9.20472f, 18.4058f, 9.04964f, 19.9396f);
        pathInstancePath2.lineTo(8.98928f, 20.5366f);
        pathInstancePath2.lineTo(10.1832f, 20.6573f);
        pathInstancePath2.lineTo(10.2435f, 20.0604f);
        pathInstancePath2.cubicTo(10.381f, 18.7006f, 10.8082f, 17.427f, 11.4626f, 16.3013f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-436207616);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(9.88494f, 7.09258f);
        pathInstancePath3.lineTo(13.2318f, 6.22182f);
        pathInstancePath3.lineTo(13.9852f, 2.8466f);
        pathInstancePath3.cubicTo(14.179f, 1.97846f, 15.3248f, 1.77643f, 15.8038f, 2.52593f);
        pathInstancePath3.lineTo(17.6662f, 5.43991f);
        pathInstancePath3.lineTo(21.1091f, 5.11347f);
        pathInstancePath3.cubicTo(21.9946f, 5.0295f, 22.5408f, 6.05677f, 21.976f, 6.74395f);
        pathInstancePath3.lineTo(19.7802f, 9.41566f);
        pathInstancePath3.lineTo(21.1545f, 12.5891f);
        pathInstancePath3.cubicTo(21.508f, 13.4054f, 20.6998f, 14.2423f, 19.8717f, 13.9175f);
        pathInstancePath3.lineTo(16.6522f, 12.6547f);
        pathInstancePath3.lineTo(14.0588f, 14.9425f);
        pathInstancePath3.cubicTo(13.3917f, 15.5309f, 12.346f, 15.0209f, 12.3991f, 14.133f);
        pathInstancePath3.lineTo(12.6051f, 10.6808f);
        pathInstancePath3.lineTo(9.62794f, 8.92125f);
        pathInstancePath3.cubicTo(8.86218f, 8.46868f, 9.0241f, 7.31655f, 9.88494f, 7.09258f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(15.0517f, 3.57734f);
        pathInstancePath3.lineTo(17.0498f, 6.70374f);
        pathInstancePath3.lineTo(20.7436f, 6.3535f);
        pathInstancePath3.lineTo(18.3877f, 9.21997f);
        pathInstancePath3.lineTo(19.8623f, 12.6248f);
        pathInstancePath3.lineTo(16.4081f, 11.2699f);
        pathInstancePath3.lineTo(13.6256f, 13.7245f);
        pathInstancePath3.lineTo(13.8467f, 10.0207f);
        pathInstancePath3.lineTo(10.6525f, 8.13285f);
        pathInstancePath3.lineTo(14.2433f, 7.1986f);
        pathInstancePath3.lineTo(15.0517f, 3.57734f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-436207616);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(7.44693f, 10.5497f);
        pathInstancePath4.cubicTo(5.6817f, 11.3216f, 4.14894f, 12.5282f, 2.98459f, 14.0346f);
        pathInstancePath4.lineTo(2.03516f, 13.3007f);
        pathInstancePath4.cubicTo(3.32106f, 11.6371f, 5.01423f, 10.3038f, 6.96615f, 9.45023f);
        pathInstancePath4.lineTo(7.44693f, 10.5497f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
