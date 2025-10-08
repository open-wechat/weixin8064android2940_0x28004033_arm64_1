package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class scan_open_camera_error extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(22.8874f, 6.66663f);
        pathInstancePath.cubicTo(23.166f, 6.66663f, 23.4262f, 6.80588f, 23.5807f, 7.03771f);
        pathInstancePath.lineTo(26.6667f, 11.6666f);
        pathInstancePath.lineTo(33.3333f, 11.6666f);
        pathInstancePath.cubicTo(34.2538f, 11.6666f, 35.0f, 12.4128f, 35.0f, 13.3333f);
        pathInstancePath.lineTo(35.0f, 18.2503f);
        pathInstancePath.cubicTo(34.3753f, 17.8568f, 33.7054f, 17.5283f, 33.0f, 17.2744f);
        pathInstancePath.lineTo(33.0f, 13.6666f);
        pathInstancePath.lineTo(25.5963f, 13.6666f);
        pathInstancePath.lineTo(22.263f, 8.66663f);
        pathInstancePath.lineTo(14.4037f, 8.66663f);
        pathInstancePath.lineTo(11.0704f, 13.6666f);
        pathInstancePath.lineTo(3.66667f, 13.6666f);
        pathInstancePath.lineTo(3.66667f, 31.3333f);
        pathInstancePath.lineTo(20.1164f, 31.3333f);
        pathInstancePath.cubicTo(20.447f, 32.0479f, 20.8567f, 32.7183f, 21.3344f, 33.3333f);
        pathInstancePath.lineTo(3.33334f, 33.3333f);
        pathInstancePath.cubicTo(2.41286f, 33.3333f, 1.66667f, 32.5871f, 1.66667f, 31.6666f);
        pathInstancePath.lineTo(1.66667f, 13.3333f);
        pathInstancePath.cubicTo(1.66667f, 12.4128f, 2.41286f, 11.6666f, 3.33334f, 11.6666f);
        pathInstancePath.lineTo(10.0f, 11.6666f);
        pathInstancePath.lineTo(13.0859f, 7.03771f);
        pathInstancePath.cubicTo(13.2405f, 6.80588f, 13.5007f, 6.66663f, 13.7793f, 6.66663f);
        pathInstancePath.lineTo(22.8874f, 6.66663f);
        pathInstancePath.close();
        pathInstancePath.moveTo(24.0431f, 18.2233f);
        pathInstancePath.cubicTo(22.8756f, 16.2915f, 20.7553f, 15.0f, 18.3333f, 15.0f);
        pathInstancePath.cubicTo(14.6514f, 15.0f, 11.6667f, 17.9847f, 11.6667f, 21.6666f);
        pathInstancePath.cubicTo(11.6667f, 25.3485f, 14.6514f, 28.3333f, 18.3333f, 28.3333f);
        pathInstancePath.cubicTo(18.6423f, 28.3333f, 18.9464f, 28.3123f, 19.2441f, 28.2716f);
        pathInstancePath.cubicTo(19.193f, 27.8549f, 19.1667f, 27.4305f, 19.1667f, 27.0f);
        pathInstancePath.cubicTo(19.1667f, 26.7492f, 19.1756f, 26.5005f, 19.1932f, 26.2542f);
        pathInstancePath.cubicTo(18.9145f, 26.3062f, 18.6271f, 26.3333f, 18.3333f, 26.3333f);
        pathInstancePath.cubicTo(15.756f, 26.3333f, 13.6667f, 24.244f, 13.6667f, 21.6666f);
        pathInstancePath.cubicTo(13.6667f, 19.0893f, 15.756f, 17.0f, 18.3333f, 17.0f);
        pathInstancePath.cubicTo(20.1094f, 17.0f, 21.6537f, 17.9921f, 22.4422f, 19.4523f);
        pathInstancePath.cubicTo(22.9334f, 18.9929f, 23.4695f, 18.5808f, 24.0431f, 18.2233f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint4.setColor(-1);
        paintInstancePaint4.setStrokeWidth(2.0f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(29.5f, 19.58337f);
        pathInstancePath2.cubicTo(33.550087f, 19.58337f, 36.83333f, 22.866613f, 36.83333f, 26.9167f);
        pathInstancePath2.cubicTo(36.83333f, 30.966787f, 33.550087f, 34.25003f, 29.5f, 34.25003f);
        pathInstancePath2.cubicTo(25.449913f, 34.25003f, 22.16667f, 30.966787f, 22.16667f, 26.9167f);
        pathInstancePath2.cubicTo(22.16667f, 22.866613f, 25.449913f, 19.58337f, 29.5f, 19.58337f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(30.6569f, 22.5f);
        pathInstancePath3.lineTo(30.5104f, 28.1667f);
        pathInstancePath3.lineTo(28.6061f, 28.1667f);
        pathInstancePath3.lineTo(28.4596f, 22.5f);
        pathInstancePath3.lineTo(30.6569f, 22.5f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-1);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(28.1667f, 30.5119f);
        pathInstancePath4.cubicTo(28.1667f, 31.2931f, 28.777f, 31.9035f, 29.5583f, 31.9035f);
        pathInstancePath4.cubicTo(30.3517f, 31.9035f, 30.9499f, 31.2931f, 30.9499f, 30.5119f);
        pathInstancePath4.cubicTo(30.9499f, 29.7184f, 30.3517f, 29.1203f, 29.5583f, 29.1203f);
        pathInstancePath4.cubicTo(28.777f, 29.1203f, 28.1667f, 29.7184f, 28.1667f, 30.5119f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
