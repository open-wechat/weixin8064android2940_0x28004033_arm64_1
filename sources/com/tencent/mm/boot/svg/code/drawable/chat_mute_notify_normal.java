package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class chat_mute_notify_normal extends c {
    private final int width = 48;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 48;
        }
        if (i16 == 1) {
            return 60;
        }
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-2565928);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(41.408173f, 42.897102f);
            pathInstancePath.cubicTo(41.20714f, 42.543682f, 40.927578f, 42.21132f, 40.650383f, 42.022015f);
            pathInstancePath.lineTo(40.28045f, 41.76938f);
            pathInstancePath.lineTo(38.0f, 39.48893f);
            pathInstancePath.lineTo(38.0f, 27.0f);
            pathInstancePath.lineTo(37.967194f, 27.0f);
            pathInstancePath.lineTo(37.967194f, 27.0f);
            pathInstancePath.cubicTo(37.54229f, 20.544485f, 33.03346f, 15.204463f, 27.0f, 13.539232f);
            pathInstancePath.lineTo(27.0f, 13.539232f);
            pathInstancePath.lineTo(27.0f, 12.001665f);
            pathInstancePath.cubicTo(27.0f, 10.33902f, 25.656855f, 9.0f, 24.0f, 9.0f);
            pathInstancePath.cubicTo(22.346518f, 9.0f, 21.0f, 10.343891f, 21.0f, 12.001665f);
            pathInstancePath.lineTo(21.0f, 13.132172f);
            pathInstancePath.cubicTo(18.522533f, 13.46226f, 16.236237f, 14.397065f, 14.294383f, 15.783313f);
            pathInstancePath.lineTo(5.9233284f, 7.4122577f);
            pathInstancePath.cubicTo(5.1494994f, 6.638429f, 3.8807518f, 6.6303186f, 3.1032145f, 7.407856f);
            pathInstancePath.lineTo(2.407856f, 8.103214f);
            pathInstancePath.cubicTo(1.627709f, 8.883362f, 1.6322894f, 10.14336f, 2.412258f, 10.923328f);
            pathInstancePath.lineTo(42.400352f, 50.911423f);
            pathInstancePath.cubicTo(43.17418f, 51.68525f, 44.44293f, 51.69336f, 45.220467f, 50.915825f);
            pathInstancePath.lineTo(45.915825f, 50.220467f);
            pathInstancePath.cubicTo(46.695972f, 49.44032f, 46.69139f, 48.18032f, 45.911423f, 47.400352f);
            pathInstancePath.lineTo(41.408173f, 42.897102f);
            pathInstancePath.close();
            pathInstancePath.moveTo(31.48893f, 47.0f);
            pathInstancePath.lineTo(18.014584f, 47.0f);
            pathInstancePath.lineTo(8.999534f, 47.0f);
            pathInstancePath.lineTo(8.999534f, 47.0f);
            pathInstancePath.lineTo(6.606894f, 47.0f);
            pathInstancePath.cubicTo(5.497854f, 47.0f, 4.788665f, 46.126583f, 5.0140424f, 45.049168f);
            pathInstancePath.lineTo(5.3250933f, 43.56219f);
            pathInstancePath.cubicTo(5.4382153f, 43.021416f, 5.897074f, 42.33107f, 6.349618f, 42.022015f);
            pathInstancePath.lineTo(8.0f, 40.894924f);
            pathInstancePath.lineTo(8.0f, 27.0f);
            pathInstancePath.lineTo(8.0328045f, 27.0f);
            pathInstancePath.cubicTo(8.099805f, 25.982077f, 8.268347f, 24.991888f, 8.528398f, 24.039469f);
            pathInstancePath.lineTo(31.48893f, 47.0f);
            pathInstancePath.lineTo(31.48893f, 47.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(29.0f, 49.0f);
            pathInstancePath.cubicTo(29.0f, 51.761425f, 26.761423f, 54.0f, 24.0f, 54.0f);
            pathInstancePath.cubicTo(21.238577f, 54.0f, 19.0f, 51.761425f, 19.0f, 49.0f);
            pathInstancePath.lineTo(29.0f, 49.0f);
            pathInstancePath.lineTo(29.0f, 49.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
