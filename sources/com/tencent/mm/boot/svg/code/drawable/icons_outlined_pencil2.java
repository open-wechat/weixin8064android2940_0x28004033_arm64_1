package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pencil2 extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 32;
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
                paintInstancePaint3.setColor(-436207616);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(10.1009f, 26.8294f);
                pathInstancePath.lineTo(5.56561f, 27.6297f);
                pathInstancePath.cubicTo(4.65409f, 27.7905f, 3.85999f, 26.9964f, 4.02085f, 26.0849f);
                pathInstancePath.lineTo(4.8212f, 21.5497f);
                pathInstancePath.lineTo(21.9769f, 4.38836f);
                pathInstancePath.cubicTo(22.4976f, 3.86751f, 23.3419f, 3.86745f, 23.8627f, 4.38821f);
                pathInstancePath.lineTo(27.2568f, 7.78232f);
                pathInstancePath.cubicTo(27.7774f, 8.30296f, 27.7775f, 9.14706f, 27.2569f, 9.66778f);
                pathInstancePath.lineTo(24.7894f, 12.1361f);
                pathInstancePath.lineTo(24.7926f, 12.1393f);
                pathInstancePath.lineTo(23.6612f, 13.2707f);
                pathInstancePath.lineTo(23.6582f, 13.2676f);
                pathInstancePath.lineTo(10.1009f, 26.8294f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.5269f, 12.1363f);
                pathInstancePath.lineTo(9.32606f, 25.3414f);
                pathInstancePath.lineTo(5.66271f, 25.9878f);
                pathInstancePath.lineTo(6.30923f, 22.3243f);
                pathInstancePath.lineTo(19.5099f, 9.11929f);
                pathInstancePath.lineTo(22.5269f, 12.1363f);
                pathInstancePath.close();
                pathInstancePath.moveTo(23.658f, 11.0047f);
                pathInstancePath.lineTo(25.9369f, 8.72516f);
                pathInstancePath.lineTo(22.9199f, 5.70817f);
                pathInstancePath.lineTo(20.6411f, 7.98773f);
                pathInstancePath.lineTo(23.658f, 11.0047f);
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
