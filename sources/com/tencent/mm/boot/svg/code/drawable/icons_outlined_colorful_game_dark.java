package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_colorful_game_dark extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-15624449);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(62.108814f, 34.19998f);
        pathInstancePath.lineTo(37.8f, 9.891169f);
        pathInstancePath.lineTo(37.8f, 23.5276f);
        pathInstancePath.cubicTo(43.318237f, 24.316921f, 47.683064f, 28.681744f, 48.472397f, 34.19998f);
        pathInstancePath.lineTo(44.819965f, 34.19998f);
        pathInstancePath.cubicTo(43.98607f, 30.091959f, 40.35412f, 27.0f, 36.0f, 27.0f);
        pathInstancePath.cubicTo(35.38356f, 27.0f, 34.781597f, 27.061974f, 34.2f, 27.180033f);
        pathInstancePath.lineTo(34.2f, 5.7663255f);
        pathInstancePath.cubicTo(36.269375f, 5.1218004f, 38.62053f, 5.620529f, 40.246616f, 7.2466154f);
        pathInstancePath.lineTo(64.75339f, 31.753386f);
        pathInstancePath.cubicTo(65.46176f, 32.461758f, 65.95476f, 33.304485f, 66.23367f, 34.19998f);
        pathInstancePath.lineTo(62.108814f, 34.19998f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16339370);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(37.80002f, 62.108814f);
        pathInstancePath2.lineTo(62.10883f, 37.8f);
        pathInstancePath2.lineTo(48.4724f, 37.8f);
        pathInstancePath2.cubicTo(47.68308f, 43.318237f, 43.318256f, 47.683064f, 37.80002f, 48.472397f);
        pathInstancePath2.lineTo(37.80002f, 44.819965f);
        pathInstancePath2.cubicTo(41.908043f, 43.98607f, 45.0f, 40.35412f, 45.0f, 36.0f);
        pathInstancePath2.cubicTo(45.0f, 35.38356f, 44.938026f, 34.781597f, 44.819965f, 34.2f);
        pathInstancePath2.lineTo(66.23367f, 34.2f);
        pathInstancePath2.cubicTo(66.8782f, 36.269375f, 66.37947f, 38.62053f, 64.75339f, 40.246616f);
        pathInstancePath2.lineTo(40.246616f, 64.75339f);
        pathInstancePath2.cubicTo(39.538242f, 65.46176f, 38.695515f, 65.95476f, 37.80002f, 66.23367f);
        pathInstancePath2.lineTo(37.80002f, 62.108814f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-2012855);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(9.891187f, 37.80002f);
        pathInstancePath3.lineTo(34.2f, 62.10883f);
        pathInstancePath3.lineTo(34.2f, 48.4724f);
        pathInstancePath3.cubicTo(28.681765f, 47.68308f, 24.316935f, 43.318256f, 23.527603f, 37.80002f);
        pathInstancePath3.lineTo(27.180037f, 37.80002f);
        pathInstancePath3.cubicTo(28.01393f, 41.908043f, 31.645882f, 45.0f, 36.0f, 45.0f);
        pathInstancePath3.cubicTo(36.61644f, 45.0f, 37.218403f, 44.938026f, 37.8f, 44.819965f);
        pathInstancePath3.lineTo(37.8f, 66.23367f);
        pathInstancePath3.cubicTo(35.730625f, 66.8782f, 33.37947f, 66.37947f, 31.753386f, 64.75339f);
        pathInstancePath3.lineTo(7.2466154f, 40.246616f);
        pathInstancePath3.cubicTo(6.5382414f, 39.538242f, 6.045243f, 38.695515f, 5.7663307f, 37.80002f);
        pathInstancePath3.lineTo(9.891187f, 37.80002f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-3367936);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(34.19998f, 9.891187f);
        pathInstancePath4.lineTo(9.891169f, 34.2f);
        pathInstancePath4.lineTo(23.5276f, 34.2f);
        pathInstancePath4.cubicTo(24.316921f, 28.681765f, 28.681744f, 24.316935f, 34.19998f, 23.527603f);
        pathInstancePath4.lineTo(34.19998f, 27.180037f);
        pathInstancePath4.cubicTo(30.091959f, 28.01393f, 27.0f, 31.645882f, 27.0f, 36.0f);
        pathInstancePath4.cubicTo(27.0f, 36.61644f, 27.061974f, 37.218403f, 27.180033f, 37.8f);
        pathInstancePath4.lineTo(5.7663255f, 37.8f);
        pathInstancePath4.cubicTo(5.1218004f, 35.730625f, 5.620529f, 33.37947f, 7.2466154f, 31.753386f);
        pathInstancePath4.lineTo(31.753386f, 7.2466154f);
        pathInstancePath4.cubicTo(32.461758f, 6.5382414f, 33.304485f, 6.045243f, 34.19998f, 5.7663307f);
        pathInstancePath4.lineTo(34.19998f, 9.891187f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
