package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_all_member extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        paintInstancePaint3.setColor(436207615);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 20.0f);
        pathInstancePath.cubicTo(0.0f, 8.954305f, 8.954305f, 0.0f, 20.0f, 0.0f);
        pathInstancePath.lineTo(20.0f, 0.0f);
        pathInstancePath.cubicTo(31.045696f, 0.0f, 40.0f, 8.954305f, 40.0f, 20.0f);
        pathInstancePath.lineTo(40.0f, 20.0f);
        pathInstancePath.cubicTo(40.0f, 31.045696f, 31.045696f, 40.0f, 20.0f, 40.0f);
        pathInstancePath.lineTo(20.0f, 40.0f);
        pathInstancePath.cubicTo(8.954305f, 40.0f, 0.0f, 31.045696f, 0.0f, 20.0f);
        pathInstancePath.lineTo(0.0f, 20.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-855638017);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(23.1111f, 12.0017f);
        pathInstancePath2.cubicTo(24.92f, 12.0597f, 26.3684f, 13.5308f, 26.3684f, 15.3334f);
        pathInstancePath2.lineTo(26.3684f, 16.7584f);
        pathInstancePath2.cubicTo(26.3684f, 17.7076f, 25.8639f, 19.0689f, 25.2468f, 19.7928f);
        pathInstancePath2.lineTo(24.9424f, 20.15f);
        pathInstancePath2.cubicTo(24.4459f, 20.7323f, 24.601f, 21.4735f, 25.2952f, 21.8086f);
        pathInstancePath2.lineTo(30.0618f, 24.1095f);
        pathInstancePath2.cubicTo(30.58f, 24.3596f, 31.0f, 25.0208f, 31.0f, 25.5961f);
        pathInstancePath2.lineTo(31.0f, 26.1678f);
        pathInstancePath2.cubicTo(31.0f, 26.6274f, 30.6203f, 26.9999f, 30.1567f, 26.9999f);
        pathInstancePath2.lineTo(29.4832f, 26.9999f);
        pathInstancePath2.cubicTo(29.3608f, 25.8392f, 28.5814f, 24.6895f, 27.5435f, 24.1833f);
        pathInstancePath2.lineTo(22.1269f, 21.5411f);
        pathInstancePath2.lineTo(22.3146f, 21.3186f);
        pathInstancePath2.cubicTo(23.2765f, 20.1784f, 24.0f, 18.202f, 24.0f, 16.7101f);
        pathInstancePath2.lineTo(24.0f, 15.0001f);
        pathInstancePath2.cubicTo(24.0f, 13.8942f, 23.6733f, 12.8643f, 23.1111f, 12.0017f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(15.8319f, 20.3501f);
        pathInstancePath2.cubicTo(15.0963f, 19.4783f, 14.5f, 17.8495f, 14.5f, 16.7093f);
        pathInstancePath2.lineTo(14.5f, 14.9996f);
        pathInstancePath2.cubicTo(14.5f, 12.7907f, 16.2954f, 11.0f, 18.5f, 11.0f);
        pathInstancePath2.cubicTo(20.7091f, 11.0f, 22.5f, 12.793f, 22.5f, 15.0002f);
        pathInstancePath2.lineTo(22.5f, 16.7102f);
        pathInstancePath2.cubicTo(22.5f, 17.8493f, 21.9009f, 19.4829f, 21.1681f, 20.3516f);
        pathInstancePath2.lineTo(20.8066f, 20.7801f);
        pathInstancePath2.cubicTo(20.217f, 21.479f, 20.4012f, 22.3684f, 21.2255f, 22.7705f);
        pathInstancePath2.lineTo(26.8859f, 25.5316f);
        pathInstancePath2.cubicTo(27.5012f, 25.8317f, 28.0f, 26.6252f, 28.0f, 27.3155f);
        pathInstancePath2.lineTo(28.0f, 28.0016f);
        pathInstancePath2.cubicTo(28.0f, 28.553f, 27.5491f, 29.0f, 26.9986f, 29.0f);
        pathInstancePath2.lineTo(10.0014f, 29.0f);
        pathInstancePath2.cubicTo(9.44836f, 29.0f, 9.0f, 28.5558f, 9.0f, 28.0016f);
        pathInstancePath2.lineTo(9.0f, 27.3155f);
        pathInstancePath2.cubicTo(9.0f, 26.6304f, 9.49815f, 25.8319f, 10.1141f, 25.5313f);
        pathInstancePath2.lineTo(15.7745f, 22.7691f);
        pathInstancePath2.cubicTo(16.5954f, 22.3685f, 16.7863f, 21.4813f, 16.1934f, 20.7786f);
        pathInstancePath2.lineTo(15.8319f, 20.3501f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
