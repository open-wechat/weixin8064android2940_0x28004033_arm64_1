package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class finder_live_frame_scale_tips_icon extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
        canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(50.0758f, 44.8216f);
        pathInstancePath.cubicTo(51.691f, 49.5371f, 49.7204f, 54.7381f, 45.3923f, 57.1831f);
        pathInstancePath.cubicTo(44.0522f, 57.9402f, 42.5586f, 58.3823f, 41.0238f, 58.4761f);
        pathInstancePath.lineTo(29.683f, 59.1692f);
        pathInstancePath.cubicTo(27.9609f, 59.2744f, 26.4294f, 60.3043f, 25.6768f, 61.8631f);
        pathInstancePath.cubicTo(24.4665f, 64.3697f, 25.6313f, 67.3807f, 28.2091f, 68.4098f);
        pathInstancePath.lineTo(37.7747f, 72.2285f);
        pathInstancePath.lineTo(60.8294f, 82.6942f);
        pathInstancePath.cubicTo(64.6707f, 84.438f, 69.074f, 84.4351f, 72.913f, 82.6864f);
        pathInstancePath.lineTo(80.0411f, 79.4396f);
        pathInstancePath.cubicTo(85.7622f, 77.305f, 89.0349f, 71.2562f, 87.7049f, 65.2749f);
        pathInstancePath.lineTo(83.8257f, 47.8289f);
        pathInstancePath.cubicTo(82.0755f, 39.9576f, 74.7996f, 34.5978f, 66.797f, 35.2846f);
        pathInstancePath.cubicTo(64.8189f, 35.4543f, 62.9099f, 34.5101f, 61.8383f, 32.8319f);
        pathInstancePath.lineTo(54.6379f, 21.5554f);
        pathInstancePath.lineTo(50.2086f, 15.1826f);
        pathInstancePath.cubicTo(49.1131f, 13.6063f, 47.2284f, 12.782f, 45.3329f, 13.05f);
        pathInstancePath.cubicTo(42.1408f, 13.5012f, 40.1683f, 16.7845f, 41.2595f, 19.8303f);
        pathInstancePath.lineTo(47.0952f, 36.1194f);
        pathInstancePath.lineTo(50.0758f, 44.8216f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(21.6002f, 22.1744f);
        pathInstancePath2.cubicTo(20.6237f, 22.4379f, 20.0449f, 23.4464f, 20.3074f, 24.4269f);
        pathInstancePath2.cubicTo(20.5698f, 25.4074f, 21.5741f, 25.9886f, 22.5506f, 25.7251f);
        pathInstancePath2.lineTo(27.0333f, 24.5152f);
        pathInstancePath2.lineTo(12.8041f, 49.3072f);
        pathInstancePath2.lineTo(11.5992f, 44.8057f);
        pathInstancePath2.cubicTo(11.3368f, 43.8252f, 10.3325f, 43.244f, 9.35601f, 43.5075f);
        pathInstancePath2.cubicTo(8.37957f, 43.771f, 7.80076f, 44.7795f, 8.0632f, 45.76f);
        pathInstancePath2.lineTo(10.1541f, 53.5715f);
        pathInstancePath2.cubicTo(10.5478f, 55.0422f, 12.0543f, 55.914f, 13.5189f, 55.5187f);
        pathInstancePath2.lineTo(21.2982f, 53.4192f);
        pathInstancePath2.cubicTo(22.2746f, 53.1556f, 22.8534f, 52.1472f, 22.591f, 51.1667f);
        pathInstancePath2.cubicTo(22.3285f, 50.1862f, 21.3242f, 49.605f, 20.3478f, 49.8685f);
        pathInstancePath2.lineTo(16.0409f, 51.0309f);
        pathInstancePath2.lineTo(30.1415f, 26.463f);
        pathInstancePath2.lineTo(31.2991f, 30.7879f);
        pathInstancePath2.cubicTo(31.5616f, 31.7684f, 32.5659f, 32.3496f, 33.5423f, 32.0861f);
        pathInstancePath2.cubicTo(34.5188f, 31.8225f, 35.0976f, 30.8141f, 34.8351f, 29.8336f);
        pathInstancePath2.lineTo(32.7442f, 22.0221f);
        pathInstancePath2.cubicTo(32.3506f, 20.5513f, 30.8441f, 19.6795f, 29.3794f, 20.0748f);
        pathInstancePath2.lineTo(21.6002f, 22.1744f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
