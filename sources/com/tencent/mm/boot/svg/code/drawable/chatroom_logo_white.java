package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class chatroom_logo_white extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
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
                paintInstancePaint3.setColor(-855638017);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(10.4759f, 6.33203f);
                pathInstancePath.cubicTo(10.4759f, 8.62007f, 8.62105f, 10.4749f, 6.33301f, 10.4749f);
                pathInstancePath.cubicTo(6.07935f, 10.4749f, 5.83101f, 10.4521f, 5.58994f, 10.4084f);
                pathInstancePath.cubicTo(5.54629f, 10.1674f, 5.52348f, 9.91902f, 5.52348f, 9.66536f);
                pathInstancePath.cubicTo(5.52348f, 7.37733f, 7.3783f, 5.52251f, 9.66634f, 5.52251f);
                pathInstancePath.cubicTo(9.92f, 5.52251f, 10.1683f, 5.54531f, 10.4094f, 5.58897f);
                pathInstancePath.cubicTo(10.4531f, 5.83004f, 10.4759f, 6.07837f, 10.4759f, 6.33203f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.1365f, 4.68718f);
                pathInstancePath.cubicTo(9.98172f, 4.67275f, 9.82489f, 4.66536f, 9.66634f, 4.66536f);
                pathInstancePath.cubicTo(6.90492f, 4.66536f, 4.66634f, 6.90394f, 4.66634f, 9.66536f);
                pathInstancePath.cubicTo(4.66634f, 9.82391f, 4.67372f, 9.98074f, 4.68816f, 10.1355f);
                pathInstancePath.cubicTo(3.21842f, 9.49904f, 2.19015f, 8.03562f, 2.19015f, 6.33203f);
                pathInstancePath.cubicTo(2.19015f, 4.04399f, 4.04497f, 2.18917f, 6.33301f, 2.18917f);
                pathInstancePath.cubicTo(8.0366f, 2.18917f, 9.50002f, 3.21744f, 10.1365f, 4.68718f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.1188f, 4.87959f);
                pathInstancePath.cubicTo(10.4965f, 2.82652f, 8.58929f, 1.33203f, 6.33301f, 1.33203f);
                pathInstancePath.cubicTo(3.57158f, 1.33203f, 1.33301f, 3.57061f, 1.33301f, 6.33203f);
                pathInstancePath.cubicTo(1.33301f, 8.58831f, 2.82749f, 10.4955f, 4.88057f, 11.1178f);
                pathInstancePath.cubicTo(5.50284f, 13.1709f, 7.41006f, 14.6654f, 9.66634f, 14.6654f);
                pathInstancePath.cubicTo(12.4278f, 14.6654f, 14.6663f, 12.4268f, 14.6663f, 9.66536f);
                pathInstancePath.cubicTo(14.6663f, 7.40908f, 13.1719f, 5.50186f, 11.1188f, 4.87959f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.3112f, 5.86189f);
                pathInstancePath.cubicTo(11.3256f, 6.01666f, 11.333f, 6.17348f, 11.333f, 6.33203f);
                pathInstancePath.cubicTo(11.333f, 9.09346f, 9.09443f, 11.332f, 6.33301f, 11.332f);
                pathInstancePath.cubicTo(6.17446f, 11.332f, 6.01764f, 11.3247f, 5.86286f, 11.3102f);
                pathInstancePath.cubicTo(6.49933f, 12.78f, 7.96275f, 13.8082f, 9.66634f, 13.8082f);
                pathInstancePath.cubicTo(11.9544f, 13.8082f, 13.8092f, 11.9534f, 13.8092f, 9.66536f);
                pathInstancePath.cubicTo(13.8092f, 7.96178f, 12.7809f, 6.49836f, 11.3112f, 5.86189f);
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
