package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_no_comment_on_light extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(27.333334f, 5.3333335f);
        pathInstancePath.cubicTo(28.437902f, 5.3333335f, 29.333334f, 6.228764f, 29.333334f, 7.3333335f);
        pathInstancePath.lineTo(29.333944f, 17.654404f);
        pathInstancePath.cubicTo(28.860207f, 17.142212f, 28.322437f, 16.690111f, 27.733355f, 16.310818f);
        pathInstancePath.lineTo(27.733334f, 7.3333335f);
        pathInstancePath.cubicTo(27.733334f, 7.1124196f, 27.554247f, 6.9333334f, 27.333334f, 6.9333334f);
        pathInstancePath.lineTo(4.6666665f, 6.9333334f);
        pathInstancePath.cubicTo(4.4457526f, 6.9333334f, 4.266667f, 7.1124196f, 4.266667f, 7.3333335f);
        pathInstancePath.lineTo(4.266667f, 23.333334f);
        pathInstancePath.cubicTo(4.266667f, 23.554247f, 4.4457526f, 23.733334f, 4.6666665f, 23.733334f);
        pathInstancePath.lineTo(10.933333f, 23.733334f);
        pathInstancePath.lineTo(10.933333f, 26.803925f);
        pathInstancePath.lineTo(14.003925f, 23.733334f);
        pathInstancePath.lineTo(15.0130625f, 23.733625f);
        pathInstancePath.cubicTo(15.043781f, 24.283205f, 15.128194f, 24.818445f, 15.261141f, 25.334188f);
        pathInstancePath.lineTo(14.666667f, 25.333334f);
        pathInstancePath.lineTo(11.609476f, 28.390524f);
        pathInstancePath.cubicTo(11.088777f, 28.911222f, 10.244556f, 28.911222f, 9.723858f, 28.390524f);
        pathInstancePath.cubicTo(9.473809f, 28.140476f, 9.333333f, 27.801336f, 9.333333f, 27.447716f);
        pathInstancePath.lineTo(9.333333f, 25.333334f);
        pathInstancePath.lineTo(4.6666665f, 25.333334f);
        pathInstancePath.cubicTo(3.562097f, 25.333334f, 2.6666667f, 24.437902f, 2.6666667f, 23.333334f);
        pathInstancePath.lineTo(2.6666667f, 7.3333335f);
        pathInstancePath.cubicTo(2.6666667f, 6.228764f, 3.562097f, 5.3333335f, 4.6666665f, 5.3333335f);
        pathInstancePath.lineTo(27.333334f, 5.3333335f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-372399);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(23.1667f, 16.33301f);
        pathInstancePath2.cubicTo(26.8486f, 16.33301f, 29.8333f, 19.31781f, 29.8333f, 22.99971f);
        pathInstancePath2.cubicTo(29.8333f, 26.68161f, 26.8486f, 29.66631f, 23.1667f, 29.66631f);
        pathInstancePath2.cubicTo(19.4848f, 29.66631f, 16.5f, 26.68161f, 16.5f, 22.99971f);
        pathInstancePath2.cubicTo(16.5f, 19.31781f, 19.4848f, 16.33301f, 23.1667f, 16.33301f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(19.063f, 20.02741f);
        pathInstancePath2.cubicTo(18.4572f, 20.86231f, 18.1f, 21.88931f, 18.1f, 22.99971f);
        pathInstancePath2.cubicTo(18.1f, 25.79791f, 20.3684f, 28.06631f, 23.1667f, 28.06631f);
        pathInstancePath2.cubicTo(24.2771f, 28.06631f, 25.3041f, 27.70911f, 26.139f, 27.10331f);
        pathInstancePath2.lineTo(19.063f, 20.02741f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(20.1944f, 18.89601f);
        pathInstancePath2.lineTo(27.2703f, 25.97201f);
        pathInstancePath2.cubicTo(27.8761f, 25.13711f, 28.2333f, 24.11011f, 28.2333f, 22.99971f);
        pathInstancePath2.cubicTo(28.2333f, 20.20141f, 25.9649f, 17.93301f, 23.1667f, 17.93301f);
        pathInstancePath2.cubicTo(22.0563f, 17.93301f, 21.0293f, 18.29021f, 20.1944f, 18.89601f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
