package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bubble_setting_regular extends c {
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(20.0f, 6.5f);
        pathInstancePath.cubicTo(20.0f, 5.11929f, 18.8807f, 4.0f, 17.5f, 4.0f);
        pathInstancePath.lineTo(4.5f, 4.0f);
        pathInstancePath.cubicTo(3.11929f, 4.0f, 2.0f, 5.11929f, 2.0f, 6.5f);
        pathInstancePath.lineTo(2.0f, 15.0f);
        pathInstancePath.cubicTo(2.0f, 16.3807f, 3.11929f, 17.5f, 4.5f, 17.5f);
        pathInstancePath.lineTo(7.0f, 17.5f);
        pathInstancePath.lineTo(7.0f, 19.09f);
        pathInstancePath.cubicTo(7.0f, 19.3552f, 7.10536f, 19.6025f, 7.29289f, 19.79f);
        pathInstancePath.cubicTo(7.68342f, 20.1805f, 8.31658f, 20.1805f, 8.70711f, 19.79f);
        pathInstancePath.lineTo(11.0f, 17.5f);
        pathInstancePath.lineTo(12.5f, 17.5f);
        pathInstancePath.lineTo(12.5f, 16.3002f);
        pathInstancePath.lineTo(10.5034f, 16.3f);
        pathInstancePath.lineTo(8.199f, 18.6f);
        pathInstancePath.lineTo(8.2f, 16.3f);
        pathInstancePath.lineTo(4.5f, 16.3f);
        pathInstancePath.lineTo(4.36708f, 16.2933f);
        pathInstancePath.cubicTo(3.71155f, 16.2267f, 3.2f, 15.6731f, 3.2f, 15.0f);
        pathInstancePath.lineTo(3.2f, 6.5f);
        pathInstancePath.lineTo(3.20671f, 6.36708f);
        pathInstancePath.cubicTo(3.27328f, 5.71155f, 3.8269f, 5.2f, 4.5f, 5.2f);
        pathInstancePath.lineTo(17.5f, 5.2f);
        pathInstancePath.lineTo(17.6329f, 5.20671f);
        pathInstancePath.cubicTo(18.2885f, 5.27328f, 18.8f, 5.8269f, 18.8f, 6.5f);
        pathInstancePath.lineTo(18.8f, 11.0626f);
        pathInstancePath.cubicTo(18.8174f, 11.0713f, 18.8347f, 11.0807f, 18.8517f, 11.0905f);
        pathInstancePath.lineTo(20.0005f, 11.7556f);
        pathInstancePath.lineTo(20.0f, 6.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(18.3501f, 19.0f);
        pathInstancePath2.cubicTo(19.1785f, 19.0f, 19.8501f, 18.3284f, 19.8501f, 17.5f);
        pathInstancePath2.cubicTo(19.8501f, 16.6716f, 19.1785f, 16.0f, 18.3501f, 16.0f);
        pathInstancePath2.cubicTo(17.5217f, 16.0f, 16.8501f, 16.6716f, 16.8501f, 17.5f);
        pathInstancePath2.cubicTo(16.8501f, 18.3284f, 17.5217f, 19.0f, 18.3501f, 19.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(18.3501f, 18.0f);
        pathInstancePath2.cubicTo(18.6262f, 18.0f, 18.8501f, 17.7761f, 18.8501f, 17.5f);
        pathInstancePath2.cubicTo(18.8501f, 17.2239f, 18.6262f, 17.0f, 18.3501f, 17.0f);
        pathInstancePath2.cubicTo(18.074f, 17.0f, 17.8501f, 17.2239f, 17.8501f, 17.5f);
        pathInstancePath2.cubicTo(17.8501f, 17.7761f, 18.074f, 18.0f, 18.3501f, 18.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(18.8501f, 12.7887f);
        pathInstancePath3.cubicTo(18.5407f, 12.61f, 18.1595f, 12.61f, 17.8501f, 12.7887f);
        pathInstancePath3.lineTo(14.52f, 14.7113f);
        pathInstancePath3.cubicTo(14.2106f, 14.89f, 14.02f, 15.2201f, 14.02f, 15.5774f);
        pathInstancePath3.lineTo(14.02f, 19.4226f);
        pathInstancePath3.cubicTo(14.02f, 19.7799f, 14.2106f, 20.11f, 14.52f, 20.2887f);
        pathInstancePath3.lineTo(17.8501f, 22.2113f);
        pathInstancePath3.cubicTo(18.1595f, 22.39f, 18.5407f, 22.39f, 18.8501f, 22.2113f);
        pathInstancePath3.lineTo(22.1802f, 20.2887f);
        pathInstancePath3.cubicTo(22.4896f, 20.11f, 22.6802f, 19.7799f, 22.6802f, 19.4226f);
        pathInstancePath3.lineTo(22.6802f, 15.5774f);
        pathInstancePath3.cubicTo(22.6802f, 15.2201f, 22.4896f, 14.89f, 22.1802f, 14.7113f);
        pathInstancePath3.lineTo(18.8501f, 12.7887f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(18.3501f, 13.8856f);
        pathInstancePath3.lineTo(15.22f, 15.6928f);
        pathInstancePath3.lineTo(15.22f, 19.3072f);
        pathInstancePath3.lineTo(18.3501f, 21.1144f);
        pathInstancePath3.lineTo(21.4802f, 19.3072f);
        pathInstancePath3.lineTo(21.4802f, 15.6928f);
        pathInstancePath3.lineTo(18.3501f, 13.8856f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
