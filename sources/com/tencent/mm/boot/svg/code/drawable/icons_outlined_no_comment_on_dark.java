package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_no_comment_on_dark extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-855638017);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(27.333334f, 4.3333335f);
        pathInstancePath.cubicTo(28.437902f, 4.3333335f, 29.333334f, 5.228764f, 29.333334f, 6.3333335f);
        pathInstancePath.lineTo(29.333944f, 16.654404f);
        pathInstancePath.cubicTo(28.860207f, 16.142212f, 28.322437f, 15.690112f, 27.733355f, 15.310819f);
        pathInstancePath.lineTo(27.733334f, 6.3333335f);
        pathInstancePath.cubicTo(27.733334f, 6.1124196f, 27.554247f, 5.9333334f, 27.333334f, 5.9333334f);
        pathInstancePath.lineTo(4.6666665f, 5.9333334f);
        pathInstancePath.cubicTo(4.4457526f, 5.9333334f, 4.266667f, 6.1124196f, 4.266667f, 6.3333335f);
        pathInstancePath.lineTo(4.266667f, 22.333334f);
        pathInstancePath.cubicTo(4.266667f, 22.554247f, 4.4457526f, 22.733334f, 4.6666665f, 22.733334f);
        pathInstancePath.lineTo(10.933333f, 22.733334f);
        pathInstancePath.lineTo(10.933333f, 25.803925f);
        pathInstancePath.lineTo(14.003925f, 22.733334f);
        pathInstancePath.lineTo(15.0130625f, 22.733625f);
        pathInstancePath.cubicTo(15.043781f, 23.283205f, 15.128194f, 23.818445f, 15.261141f, 24.334188f);
        pathInstancePath.lineTo(14.666667f, 24.333334f);
        pathInstancePath.lineTo(11.609476f, 27.390524f);
        pathInstancePath.cubicTo(11.088777f, 27.911222f, 10.244556f, 27.911222f, 9.723858f, 27.390524f);
        pathInstancePath.cubicTo(9.473809f, 27.140476f, 9.333333f, 26.801336f, 9.333333f, 26.447716f);
        pathInstancePath.lineTo(9.333333f, 24.333334f);
        pathInstancePath.lineTo(4.6666665f, 24.333334f);
        pathInstancePath.cubicTo(3.562097f, 24.333334f, 2.6666667f, 23.437902f, 2.6666667f, 22.333334f);
        pathInstancePath.lineTo(2.6666667f, 6.3333335f);
        pathInstancePath.cubicTo(2.6666667f, 5.228764f, 3.562097f, 4.3333335f, 4.6666665f, 4.3333335f);
        pathInstancePath.lineTo(27.333334f, 4.3333335f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-372399);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(23.1667f, 15.33301f);
        pathInstancePath2.cubicTo(26.8486f, 15.33301f, 29.8333f, 18.31781f, 29.8333f, 21.99971f);
        pathInstancePath2.cubicTo(29.8333f, 25.68161f, 26.8486f, 28.66631f, 23.1667f, 28.66631f);
        pathInstancePath2.cubicTo(19.4848f, 28.66631f, 16.5f, 25.68161f, 16.5f, 21.99971f);
        pathInstancePath2.cubicTo(16.5f, 18.31781f, 19.4848f, 15.33301f, 23.1667f, 15.33301f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(19.063f, 19.02741f);
        pathInstancePath2.cubicTo(18.4572f, 19.86231f, 18.1f, 20.88931f, 18.1f, 21.99971f);
        pathInstancePath2.cubicTo(18.1f, 24.79791f, 20.3684f, 27.06631f, 23.1667f, 27.06631f);
        pathInstancePath2.cubicTo(24.2771f, 27.06631f, 25.3041f, 26.70911f, 26.139f, 26.10331f);
        pathInstancePath2.lineTo(19.063f, 19.02741f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(20.1944f, 17.89601f);
        pathInstancePath2.lineTo(27.2703f, 24.97201f);
        pathInstancePath2.cubicTo(27.8761f, 24.13711f, 28.2333f, 23.11011f, 28.2333f, 21.99971f);
        pathInstancePath2.cubicTo(28.2333f, 19.20141f, 25.9649f, 16.93301f, 23.1667f, 16.93301f);
        pathInstancePath2.cubicTo(22.0563f, 16.93301f, 21.0293f, 17.29021f, 20.1944f, 17.89601f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
