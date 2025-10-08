package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_microphone_mute_on_dark extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-855638017);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(14.5f, 2.0f);
                pathInstancePath.cubicTo(11.1863f, 2.0f, 8.5f, 4.68629f, 8.5f, 8.0f);
                pathInstancePath.lineTo(8.5f, 16.0f);
                pathInstancePath.cubicTo(8.5f, 18.76061f, 10.3644f, 21.08581f, 12.9027f, 21.78511f);
                pathInstancePath.cubicTo(12.9168f, 21.23271f, 12.9851f, 20.69371f, 13.1025f, 20.17341f);
                pathInstancePath.cubicTo(11.3575f, 19.58931f, 10.1f, 17.94151f, 10.1f, 16.0f);
                pathInstancePath.lineTo(10.1f, 8.0f);
                pathInstancePath.cubicTo(10.1f, 5.56995f, 12.0699f, 3.6f, 14.5f, 3.6f);
                pathInstancePath.cubicTo(16.9301f, 3.6f, 18.9f, 5.56995f, 18.9f, 8.0f);
                pathInstancePath.lineTo(18.9f, 14.04791f);
                pathInstancePath.cubicTo(19.4146f, 13.90151f, 19.9497f, 13.80371f, 20.5f, 13.75981f);
                pathInstancePath.lineTo(20.5f, 8.0f);
                pathInstancePath.cubicTo(20.5f, 4.68629f, 17.8137f, 2.0f, 14.5f, 2.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.2253f, 24.30391f);
                pathInstancePath.cubicTo(13.6153f, 25.65061f, 14.3386f, 26.85571f, 15.3f, 27.82411f);
                pathInstancePath.lineTo(15.3f, 30.00001f);
                pathInstancePath.lineTo(13.7f, 30.00001f);
                pathInstancePath.lineTo(13.7f, 25.96851f);
                pathInstancePath.cubicTo(8.5512f, 25.56091f, 4.5f, 21.25361f, 4.5f, 16.00001f);
                pathInstancePath.lineTo(4.5f, 14.00001f);
                pathInstancePath.lineTo(6.1f, 14.00001f);
                pathInstancePath.lineTo(6.1f, 16.00001f);
                pathInstancePath.cubicTo(6.1f, 20.20581f, 9.191f, 23.68971f, 13.2253f, 24.30391f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-372399);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(21.1667f, 15.33301f);
                pathInstancePath2.cubicTo(24.8486f, 15.33301f, 27.8333f, 18.31781f, 27.8333f, 21.99971f);
                pathInstancePath2.cubicTo(27.8333f, 25.68161f, 24.8486f, 28.66631f, 21.1667f, 28.66631f);
                pathInstancePath2.cubicTo(17.4848f, 28.66631f, 14.5f, 25.68161f, 14.5f, 21.99971f);
                pathInstancePath2.cubicTo(14.5f, 18.31781f, 17.4848f, 15.33301f, 21.1667f, 15.33301f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(17.063f, 19.02741f);
                pathInstancePath2.cubicTo(16.4572f, 19.86231f, 16.1f, 20.88931f, 16.1f, 21.99971f);
                pathInstancePath2.cubicTo(16.1f, 24.79791f, 18.3684f, 27.06631f, 21.1667f, 27.06631f);
                pathInstancePath2.cubicTo(22.2771f, 27.06631f, 23.3041f, 26.70911f, 24.139f, 26.10331f);
                pathInstancePath2.lineTo(17.063f, 19.02741f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(18.1944f, 17.89601f);
                pathInstancePath2.lineTo(25.2703f, 24.97201f);
                pathInstancePath2.cubicTo(25.8761f, 24.13711f, 26.2333f, 23.11011f, 26.2333f, 21.99971f);
                pathInstancePath2.cubicTo(26.2333f, 19.20141f, 23.9649f, 16.93301f, 21.1667f, 16.93301f);
                pathInstancePath2.cubicTo(20.0563f, 16.93301f, 19.0293f, 17.29021f, 18.1944f, 17.89601f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
