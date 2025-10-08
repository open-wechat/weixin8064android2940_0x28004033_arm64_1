package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class default_servicebrand_contact extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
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
        paintInstancePaint3.setColor(-40634);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 10.0f);
        pathInstancePath.cubicTo(0.0f, 4.4771523f, 4.4771523f, 0.0f, 10.0f, 0.0f);
        pathInstancePath.lineTo(110.0f, 0.0f);
        pathInstancePath.cubicTo(115.52285f, 0.0f, 120.0f, 4.4771523f, 120.0f, 10.0f);
        pathInstancePath.lineTo(120.0f, 110.0f);
        pathInstancePath.cubicTo(120.0f, 115.52285f, 115.52285f, 120.0f, 110.0f, 120.0f);
        pathInstancePath.lineTo(10.0f, 120.0f);
        pathInstancePath.cubicTo(4.4771523f, 120.0f, 0.0f, 115.52285f, 0.0f, 110.0f);
        pathInstancePath.lineTo(0.0f, 10.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(87.5069f, 42.8262f);
        pathInstancePath2.lineTo(72.0313f, 42.8262f);
        pathInstancePath2.lineTo(72.0313f, 56.4455f);
        pathInstancePath2.lineTo(83.6981f, 56.4455f);
        pathInstancePath2.lineTo(83.6981f, 59.0237f);
        pathInstancePath2.lineTo(83.6981f, 61.6018f);
        pathInstancePath2.lineTo(72.0313f, 61.6018f);
        pathInstancePath2.lineTo(72.0313f, 67.2187f);
        pathInstancePath2.lineTo(80.5494f, 67.2187f);
        pathInstancePath2.lineTo(80.5494f, 72.3749f);
        pathInstancePath2.lineTo(72.0313f, 72.3749f);
        pathInstancePath2.lineTo(72.0313f, 73.7499f);
        pathInstancePath2.cubicTo(72.0313f, 75.173f, 71.6806f, 76.5068f, 71.0688f, 77.6893f);
        pathInstancePath2.cubicTo(71.0688f, 77.6893f, 70.9931f, 77.8405f, 70.9931f, 77.8474f);
        pathInstancePath2.lineTo(65.6719f, 87.3693f);
        pathInstancePath2.cubicTo(64.7781f, 88.9712f, 65.9331f, 90.9512f, 67.7756f, 90.9512f);
        pathInstancePath2.lineTo(87.5069f, 90.9512f);
        pathInstancePath2.cubicTo(89.4044f, 90.9512f, 90.9444f, 89.4112f, 90.9444f, 87.5137f);
        pathInstancePath2.lineTo(90.9444f, 46.2637f);
        pathInstancePath2.cubicTo(90.9444f, 44.3662f, 89.4044f, 42.8262f, 87.5069f, 42.8262f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(63.4375f, 29.0625f);
        pathInstancePath3.lineTo(32.5f, 29.0625f);
        pathInstancePath3.cubicTo(30.6025f, 29.0625f, 29.0625f, 30.6025f, 29.0625f, 32.5f);
        pathInstancePath3.lineTo(29.0625f, 73.75f);
        pathInstancePath3.cubicTo(29.0625f, 75.6475f, 30.6025f, 77.1875f, 32.5f, 77.1875f);
        pathInstancePath3.lineTo(63.4375f, 77.1875f);
        pathInstancePath3.cubicTo(65.335f, 77.1875f, 66.875f, 75.6475f, 66.875f, 73.75f);
        pathInstancePath3.lineTo(66.875f, 32.5f);
        pathInstancePath3.cubicTo(66.875f, 30.6025f, 65.335f, 29.0625f, 63.4375f, 29.0625f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(59.4844f, 40.0075f);
        pathInstancePath3.cubicTo(59.4844f, 40.0075f, 59.4844f, 40.0625f, 59.4844f, 40.09f);
        pathInstancePath3.cubicTo(59.3812f, 43.2869f, 57.9719f, 46.3806f, 55.6069f, 48.5806f);
        pathInstancePath3.cubicTo(53.5169f, 50.5263f, 50.925f, 51.585f, 48.2781f, 51.585f);
        pathInstancePath3.cubicTo(48.1613f, 51.585f, 48.0444f, 51.585f, 47.9206f, 51.585f);
        pathInstancePath3.cubicTo(41.5956f, 51.5575f, 36.46f, 46.3806f, 36.46f, 40.0213f);
        pathInstancePath3.lineTo(36.46f, 38.2475f);
        pathInstancePath3.lineTo(41.6162f, 38.2475f);
        pathInstancePath3.lineTo(41.6162f, 40.0213f);
        pathInstancePath3.cubicTo(41.6162f, 43.555f, 44.4694f, 46.4288f, 47.9756f, 46.4288f);
        pathInstancePath3.cubicTo(48.01f, 46.4288f, 48.0444f, 46.4288f, 48.0787f, 46.4288f);
        pathInstancePath3.cubicTo(49.4812f, 46.4906f, 50.9112f, 45.9131f, 52.0938f, 44.8131f);
        pathInstancePath3.cubicTo(53.4481f, 43.555f, 54.2662f, 41.7881f, 54.3281f, 39.9731f);
        pathInstancePath3.lineTo(54.3281f, 38.2475f);
        pathInstancePath3.lineTo(59.4844f, 38.2475f);
        pathInstancePath3.lineTo(59.4844f, 40.0213f);
        pathInstancePath3.lineTo(59.4844f, 40.0075f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
