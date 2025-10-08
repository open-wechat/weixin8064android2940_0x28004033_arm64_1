package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_music_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
            paintInstancePaint3.setColor(-16268960);
            paintInstancePaint3.setColor(-16268960);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(17.4146f, 7.07289f);
            pathInstancePath.cubicTo(15.8348f, 5.78533f, 14.255f, 5.95883f, 13.0771f, 4.72606f);
            pathInstancePath.cubicTo(12.7392f, 4.36079f, 12.5566f, 3.9316f, 12.5018f, 3.47502f);
            pathInstancePath.cubicTo(12.4013f, 2.91799f, 11.8169f, 2.80841f, 11.4425f, 3.0367f);
            pathInstancePath.cubicTo(11.4151f, 3.05497f, 11.3968f, 3.07323f, 11.3694f, 3.09149f);
            pathInstancePath.cubicTo(11.3147f, 3.13715f, 11.269f, 3.19194f, 11.2325f, 3.24673f);
            pathInstancePath.cubicTo(11.0407f, 3.51155f, 10.9129f, 3.90421f, 10.9129f, 4.45211f);
            pathInstancePath.lineTo(10.9129f, 11.7392f);
            pathInstancePath.cubicTo(10.8672f, 14.0586f, 10.4745f, 13.9947f, 8.45645f, 14.506f);
            pathInstancePath.cubicTo(6.87667f, 14.9078f, 5.56172f, 15.9671f, 5.57085f, 17.5925f);
            pathInstancePath.cubicTo(5.57998f, 19.218f, 7.01365f, 20.5695f, 8.67561f, 20.5238f);
            pathInstancePath.cubicTo(12.794f, 20.4142f, 12.7392f, 16.1315f, 12.7301f, 14.3599f);
            pathInstancePath.lineTo(12.7301f, 7.88561f);
            pathInstancePath.cubicTo(12.7301f, 6.97244f, 13.351f, 7.20073f, 14.5199f, 7.62992f);
            pathInstancePath.lineTo(14.5107f, 7.62992f);
            pathInstancePath.cubicTo(14.6842f, 7.68471f, 14.8577f, 7.74863f, 15.0312f, 7.79429f);
            pathInstancePath.cubicTo(15.8531f, 8.12303f, 16.7936f, 8.51569f, 17.095f, 9.31927f);
            pathInstancePath.cubicTo(17.4785f, 10.5338f, 16.6658f, 11.6387f, 15.4787f, 12.1957f);
            pathInstancePath.cubicTo(15.3052f, 12.2779f, 15.3691f, 12.5427f, 15.5609f, 12.5427f);
            pathInstancePath.cubicTo(18.2273f, 12.5336f, 19.8801f, 8.99054f, 17.4055f, 7.07289f);
            pathInstancePath.lineTo(17.4146f, 7.07289f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
