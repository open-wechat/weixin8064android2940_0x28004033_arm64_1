package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_note_order extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(2.4013672f, 11.508789f);
                pathInstancePath.lineTo(2.4013672f, 11.520508f);
                pathInstancePath.lineTo(3.1103516f, 11.520508f);
                pathInstancePath.lineTo(3.1103516f, 11.508789f);
                pathInstancePath.cubicTo(3.1103516f, 11.078125f, 3.4091797f, 10.788086f, 3.8515625f, 10.788086f);
                pathInstancePath.cubicTo(4.267578f, 10.788086f, 4.5722656f, 11.057617f, 4.5722656f, 11.4296875f);
                pathInstancePath.cubicTo(4.5722656f, 11.728516f, 4.428711f, 11.948242f, 3.8515625f, 12.53418f);
                pathInstancePath.lineTo(2.4423828f, 13.975586f);
                pathInstancePath.lineTo(2.4423828f, 14.5f);
                pathInstancePath.lineTo(5.3779297f, 14.5f);
                pathInstancePath.lineTo(5.3779297f, 13.858398f);
                pathInstancePath.lineTo(3.4794922f, 13.858398f);
                pathInstancePath.lineTo(3.4794922f, 13.808594f);
                pathInstancePath.lineTo(4.364258f, 12.920898f);
                pathInstancePath.cubicTo(5.0820312f, 12.211914f, 5.3134766f, 11.836914f, 5.3134766f, 11.3828125f);
                pathInstancePath.cubicTo(5.3134766f, 10.676758f, 4.709961f, 10.166992f, 3.875f, 10.166992f);
                pathInstancePath.cubicTo(3.0078125f, 10.166992f, 2.4013672f, 10.717773f, 2.4013672f, 11.508789f);
                pathInstancePath.close();
                pathInstancePath.moveTo(3.4121094f, 19.125f);
                pathInstancePath.lineTo(3.9423828f, 19.125f);
                pathInstancePath.cubicTo(4.463867f, 19.125f, 4.783203f, 19.379883f, 4.783203f, 19.792969f);
                pathInstancePath.cubicTo(4.783203f, 20.191406f, 4.4433594f, 20.469727f, 3.959961f, 20.469727f);
                pathInstancePath.cubicTo(3.4736328f, 20.469727f, 3.1396484f, 20.220703f, 3.1074219f, 19.828125f);
                pathInstancePath.lineTo(2.383789f, 19.828125f);
                pathInstancePath.cubicTo(2.421875f, 20.601562f, 3.0429688f, 21.105469f, 3.9541016f, 21.105469f);
                pathInstancePath.cubicTo(4.8740234f, 21.105469f, 5.553711f, 20.566406f, 5.553711f, 19.839844f);
                pathInstancePath.cubicTo(5.553711f, 19.277344f, 5.196289f, 18.884766f, 4.6191406f, 18.817383f);
                pathInstancePath.lineTo(4.6191406f, 18.767578f);
                pathInstancePath.cubicTo(5.0878906f, 18.667969f, 5.383789f, 18.29004f, 5.383789f, 17.794922f);
                pathInstancePath.cubicTo(5.383789f, 17.14746f, 4.7714844f, 16.666992f, 3.9511719f, 16.666992f);
                pathInstancePath.cubicTo(3.0722656f, 16.666992f, 2.5039062f, 17.15039f, 2.4658203f, 17.926758f);
                pathInstancePath.lineTo(3.171875f, 17.926758f);
                pathInstancePath.cubicTo(3.2011719f, 17.52832f, 3.491211f, 17.282227f, 3.9277344f, 17.282227f);
                pathInstancePath.cubicTo(4.370117f, 17.282227f, 4.654297f, 17.52539f, 4.654297f, 17.90039f);
                pathInstancePath.cubicTo(4.654297f, 18.27832f, 4.3583984f, 18.539062f, 3.9277344f, 18.539062f);
                pathInstancePath.lineTo(3.4121094f, 18.539062f);
                pathInstancePath.lineTo(3.4121094f, 19.125f);
                pathInstancePath.close();
                pathInstancePath.moveTo(3.593927f, 8.0f);
                pathInstancePath.lineTo(4.3497863f, 8.0f);
                pathInstancePath.lineTo(4.3497863f, 3.772461f);
                pathInstancePath.lineTo(3.5968566f, 3.772461f);
                pathInstancePath.lineTo(2.4923644f, 4.5458984f);
                pathInstancePath.lineTo(2.4923644f, 5.272461f);
                pathInstancePath.lineTo(3.5441222f, 4.5341797f);
                pathInstancePath.lineTo(3.593927f, 4.5341797f);
                pathInstancePath.lineTo(3.593927f, 8.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.8f, 5.2f);
                pathInstancePath.lineTo(20.8f, 5.2f);
                pathInstancePath.lineTo(20.8f, 6.4f);
                pathInstancePath.lineTo(7.8f, 6.4f);
                pathInstancePath.lineTo(7.8f, 5.2f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.8f, 18.8f);
                pathInstancePath.lineTo(20.8f, 18.8f);
                pathInstancePath.lineTo(20.8f, 20.0f);
                pathInstancePath.lineTo(7.8f, 20.0f);
                pathInstancePath.lineTo(7.8f, 18.8f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.8f, 12.0f);
                pathInstancePath.lineTo(20.8f, 12.0f);
                pathInstancePath.lineTo(20.8f, 13.2f);
                pathInstancePath.lineTo(7.8f, 13.2f);
                pathInstancePath.lineTo(7.8f, 12.0f);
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
