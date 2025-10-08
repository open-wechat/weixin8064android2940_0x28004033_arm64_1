package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_star_off extends c {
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(5.12124f, 3.0f);
                pathInstancePath.lineTo(9.34126f, 7.22f);
                pathInstancePath.lineTo(11.1032f, 3.65194f);
                pathInstancePath.cubicTo(11.3476f, 3.15669f, 11.9472f, 2.95335f, 12.4425f, 3.19777f);
                pathInstancePath.cubicTo(12.6397f, 3.2951f, 12.7993f, 3.45473f, 12.8967f, 3.65194f);
                pathInstancePath.lineTo(15.2327f, 8.38536f);
                pathInstancePath.lineTo(20.4564f, 9.1444f);
                pathInstancePath.cubicTo(21.0029f, 9.22382f, 21.3816f, 9.73126f, 21.3022f, 10.2778f);
                pathInstancePath.cubicTo(21.2706f, 10.4954f, 21.1681f, 10.6966f, 21.0106f, 10.8501f);
                pathInstancePath.lineTo(17.2307f, 14.5346f);
                pathInstancePath.lineTo(17.3493f, 15.228f);
                pathInstancePath.lineTo(22.0918f, 19.9706f);
                pathInstancePath.lineTo(21.0311f, 21.0312f);
                pathInstancePath.lineTo(4.06058f, 4.06066f);
                pathInstancePath.lineTo(5.12124f, 3.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.894f, 9.0f);
                pathInstancePath.lineTo(18.4031f, 20.5068f);
                pathInstancePath.cubicTo(18.293f, 20.8508f, 17.9998f, 21.1232f, 17.6192f, 21.1885f);
                pathInstancePath.cubicTo(17.4025f, 21.2256f, 17.1795f, 21.1903f, 16.9848f, 21.088f);
                pathInstancePath.lineTo(12.3127f, 18.6317f);
                pathInstancePath.lineTo(7.6405f, 21.088f);
                pathInstancePath.cubicTo(7.15165f, 21.345f, 6.54702f, 21.157f, 6.29002f, 20.6682f);
                pathInstancePath.cubicTo(6.18768f, 20.4735f, 6.15237f, 20.2506f, 6.18955f, 20.0338f);
                pathInstancePath.lineTo(7.08185f, 14.8313f);
                pathInstancePath.lineTo(3.30199f, 11.1468f);
                pathInstancePath.cubicTo(2.90651f, 10.7613f, 2.89841f, 10.1282f, 3.28391f, 9.73271f);
                pathInstancePath.cubicTo(3.43742f, 9.57523f, 3.63857f, 9.47274f, 3.8562f, 9.44112f);
                pathInstancePath.lineTo(6.894f, 9.0f);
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
