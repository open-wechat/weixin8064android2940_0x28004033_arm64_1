package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_template_loading extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        paintInstancePaint3.setColor(-855638017);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 12.0f);
        pathInstancePath.cubicTo(0.0f, 5.3725824f, 5.3725824f, 0.0f, 12.0f, 0.0f);
        pathInstancePath.lineTo(36.0f, 0.0f);
        pathInstancePath.cubicTo(42.62742f, 0.0f, 48.0f, 5.3725824f, 48.0f, 12.0f);
        pathInstancePath.lineTo(48.0f, 36.0f);
        pathInstancePath.cubicTo(48.0f, 42.62742f, 42.62742f, 48.0f, 36.0f, 48.0f);
        pathInstancePath.lineTo(12.0f, 48.0f);
        pathInstancePath.cubicTo(5.3725824f, 48.0f, 0.0f, 42.62742f, 0.0f, 36.0f);
        pathInstancePath.lineTo(0.0f, 12.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(419430400);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(31.029f, 27.9995f);
        pathInstancePath2.lineTo(31.7862f, 30.2133f);
        pathInstancePath2.lineTo(34.0f, 30.9705f);
        pathInstancePath2.lineTo(31.7862f, 31.7278f);
        pathInstancePath2.lineTo(31.029f, 33.9995f);
        pathInstancePath2.lineTo(30.2717f, 31.7278f);
        pathInstancePath2.lineTo(28.0f, 30.9705f);
        pathInstancePath2.lineTo(30.2717f, 30.2133f);
        pathInstancePath2.lineTo(31.029f, 27.9995f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(21.8928f, 24.6925f);
        pathInstancePath2.lineTo(23.3072f, 26.1066f);
        pathInstancePath2.lineTo(15.7085f, 33.7066f);
        pathInstancePath2.lineTo(14.2942f, 32.2925f);
        pathInstancePath2.lineTo(21.8928f, 24.6925f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(24.1436f, 12.9957f);
        pathInstancePath2.lineTo(24.2258f, 13.048f);
        pathInstancePath2.lineTo(28.1624f, 16.001f);
        pathInstancePath2.lineTo(32.7618f, 14.4803f);
        pathInstancePath2.cubicTo(33.23f, 14.3255f, 33.6747f, 14.7702f, 33.5199f, 15.2384f);
        pathInstancePath2.lineTo(31.9984f, 19.8371f);
        pathInstancePath2.lineTo(34.9522f, 23.7744f);
        pathInstancePath2.cubicTo(35.2326f, 24.1482f, 34.9959f, 24.6702f, 34.5562f, 24.7291f);
        pathInstancePath2.lineTo(34.4589f, 24.7344f);
        pathInstancePath2.lineTo(29.5915f, 24.6256f);
        pathInstancePath2.lineTo(26.8193f, 28.572f);
        pathInstancePath2.cubicTo(26.552f, 28.9525f, 25.9846f, 28.8921f, 25.7904f, 28.4937f);
        pathInstancePath2.lineTo(25.7568f, 28.4096f);
        pathInstancePath2.lineTo(24.2641f, 23.7346f);
        pathInstancePath2.lineTo(19.5906f, 22.2434f);
        pathInstancePath2.cubicTo(19.1476f, 22.1019f, 19.0357f, 21.5425f, 19.358f, 21.2381f);
        pathInstancePath2.lineTo(19.4282f, 21.1809f);
        pathInstancePath2.lineTo(23.3739f, 18.408f);
        pathInstancePath2.lineTo(23.2658f, 13.5412f);
        pathInstancePath2.cubicTo(23.2554f, 13.0741f, 23.7518f, 12.7875f, 24.1436f, 12.9957f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(16.0391f, 13.9995f);
        pathInstancePath2.lineTo(16.5086f, 15.4909f);
        pathInstancePath2.lineTo(18.0f, 16.0386f);
        pathInstancePath2.lineTo(16.5086f, 16.5081f);
        pathInstancePath2.lineTo(16.0391f, 17.9995f);
        pathInstancePath2.lineTo(15.4914f, 16.5081f);
        pathInstancePath2.lineTo(14.0f, 16.0386f);
        pathInstancePath2.lineTo(15.4914f, 15.4909f);
        pathInstancePath2.lineTo(16.0391f, 13.9995f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
