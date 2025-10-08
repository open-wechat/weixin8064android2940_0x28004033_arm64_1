package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_menu_ratio_4_3 extends c {
    private final int width = 30;
    private final int height = 30;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 30;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-855638017);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(9.79102f, 20.0f);
            pathInstancePath.lineTo(9.79102f, 18.1885f);
            pathInstancePath.lineTo(4.88281f, 18.1885f);
            pathInstancePath.lineTo(4.88281f, 16.4658f);
            pathInstancePath.lineTo(8.84082f, 10.1357f);
            pathInstancePath.lineTo(11.7529f, 10.1357f);
            pathInstancePath.lineTo(11.7529f, 16.541f);
            pathInstancePath.lineTo(13.0518f, 16.541f);
            pathInstancePath.lineTo(13.0518f, 18.1885f);
            pathInstancePath.lineTo(11.7529f, 18.1885f);
            pathInstancePath.lineTo(11.7529f, 20.0f);
            pathInstancePath.lineTo(9.79102f, 20.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(6.68066f, 16.5957f);
            pathInstancePath.lineTo(9.83203f, 16.5957f);
            pathInstancePath.lineTo(9.83203f, 11.626f);
            pathInstancePath.lineTo(9.78418f, 11.626f);
            pathInstancePath.lineTo(6.68066f, 16.541f);
            pathInstancePath.lineTo(6.68066f, 16.5957f);
            pathInstancePath.close();
            pathInstancePath.moveTo(15.1436f, 13.7383f);
            pathInstancePath.cubicTo(14.5215f, 13.7383f, 14.0361f, 13.2529f, 14.0361f, 12.6309f);
            pathInstancePath.cubicTo(14.0361f, 12.0156f, 14.5215f, 11.5234f, 15.1436f, 11.5234f);
            pathInstancePath.cubicTo(15.7588f, 11.5234f, 16.251f, 12.0156f, 16.251f, 12.6309f);
            pathInstancePath.cubicTo(16.251f, 13.2529f, 15.7588f, 13.7383f, 15.1436f, 13.7383f);
            pathInstancePath.close();
            pathInstancePath.moveTo(15.1436f, 18.6055f);
            pathInstancePath.cubicTo(14.5215f, 18.6055f, 14.0361f, 18.1133f, 14.0361f, 17.498f);
            pathInstancePath.cubicTo(14.0361f, 16.876f, 14.5215f, 16.3906f, 15.1436f, 16.3906f);
            pathInstancePath.cubicTo(15.7588f, 16.3906f, 16.251f, 16.876f, 16.251f, 17.498f);
            pathInstancePath.cubicTo(16.251f, 18.1133f, 15.7588f, 18.6055f, 15.1436f, 18.6055f);
            pathInstancePath.close();
            pathInstancePath.moveTo(21.1592f, 20.1709f);
            pathInstancePath.cubicTo(18.9238f, 20.1709f, 17.4609f, 18.9951f, 17.3242f, 17.293f);
            pathInstancePath.lineTo(17.3174f, 17.2041f);
            pathInstancePath.lineTo(19.2861f, 17.2041f);
            pathInstancePath.lineTo(19.2998f, 17.2793f);
            pathInstancePath.cubicTo(19.3887f, 17.9834f, 20.0859f, 18.5098f, 21.1523f, 18.5098f);
            pathInstancePath.cubicTo(22.2119f, 18.5098f, 22.8955f, 17.9424f, 22.8955f, 17.1357f);
            pathInstancePath.lineTo(22.8955f, 17.1221f);
            pathInstancePath.cubicTo(22.8955f, 16.1787f, 22.1914f, 15.6592f, 21.002f, 15.6592f);
            pathInstancePath.lineTo(19.874f, 15.6592f);
            pathInstancePath.lineTo(19.874f, 14.1895f);
            pathInstancePath.lineTo(20.9746f, 14.1895f);
            pathInstancePath.cubicTo(22.0068f, 14.1895f, 22.6768f, 13.6426f, 22.6768f, 12.8428f);
            pathInstancePath.lineTo(22.6768f, 12.8291f);
            pathInstancePath.cubicTo(22.6768f, 12.0293f, 22.1094f, 11.5508f, 21.1387f, 11.5508f);
            pathInstancePath.cubicTo(20.1748f, 11.5508f, 19.5186f, 12.0498f, 19.4365f, 12.8154f);
            pathInstancePath.lineTo(19.4297f, 12.877f);
            pathInstancePath.lineTo(17.5361f, 12.877f);
            pathInstancePath.lineTo(17.543f, 12.7949f);
            pathInstancePath.cubicTo(17.6797f, 11.0859f, 19.0674f, 9.96484f, 21.1387f, 9.96484f);
            pathInstancePath.cubicTo(23.2646f, 9.96484f, 24.6318f, 11.0039f, 24.6318f, 12.5557f);
            pathInstancePath.lineTo(24.6318f, 12.5693f);
            pathInstancePath.cubicTo(24.6318f, 13.7998f, 23.7295f, 14.5996f, 22.5742f, 14.8389f);
            pathInstancePath.lineTo(22.5742f, 14.8799f);
            pathInstancePath.cubicTo(24.0371f, 15.0166f, 24.9941f, 15.8643f, 24.9941f, 17.2041f);
            pathInstancePath.lineTo(24.9941f, 17.2178f);
            pathInstancePath.cubicTo(24.9941f, 18.9814f, 23.4629f, 20.1709f, 21.1592f, 20.1709f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
