package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_microphone_mute_on_light extends c {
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
        Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
        float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.5f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.0f, 0.0f);
        pathInstancePath.cubicTo(6.6863f, 0.0f, 4.0f, 2.68629f, 4.0f, 6.0f);
        pathInstancePath.lineTo(4.0f, 14.0f);
        pathInstancePath.cubicTo(4.0f, 16.76061f, 5.8644f, 19.08581f, 8.4027f, 19.78511f);
        pathInstancePath.cubicTo(8.4168f, 19.23271f, 8.4851f, 18.69371f, 8.6025f, 18.17341f);
        pathInstancePath.cubicTo(6.8575f, 17.58931f, 5.6f, 15.94151f, 5.6f, 14.0f);
        pathInstancePath.lineTo(5.6f, 6.0f);
        pathInstancePath.cubicTo(5.6f, 3.56995f, 7.5699f, 1.6f, 10.0f, 1.6f);
        pathInstancePath.cubicTo(12.4301f, 1.6f, 14.4f, 3.56995f, 14.4f, 6.0f);
        pathInstancePath.lineTo(14.4f, 12.04791f);
        pathInstancePath.cubicTo(14.9146f, 11.90151f, 15.4497f, 11.80371f, 16.0f, 11.75981f);
        pathInstancePath.lineTo(16.0f, 6.0f);
        pathInstancePath.cubicTo(16.0f, 2.68629f, 13.3137f, 0.0f, 10.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.7253f, 22.30391f);
        pathInstancePath.cubicTo(9.1153f, 23.65061f, 9.8386f, 24.85571f, 10.8f, 25.82411f);
        pathInstancePath.lineTo(10.8f, 28.00001f);
        pathInstancePath.lineTo(9.2f, 28.00001f);
        pathInstancePath.lineTo(9.2f, 23.96851f);
        pathInstancePath.cubicTo(4.0512f, 23.56091f, 0.0f, 19.25361f, 0.0f, 14.00001f);
        pathInstancePath.lineTo(0.0f, 12.00001f);
        pathInstancePath.lineTo(1.6f, 12.00001f);
        pathInstancePath.lineTo(1.6f, 14.00001f);
        pathInstancePath.cubicTo(1.6f, 18.20581f, 4.691f, 21.68971f, 8.7253f, 22.30391f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-372399);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(16.6667f, 13.33301f);
        pathInstancePath2.cubicTo(20.3486f, 13.33301f, 23.3333f, 16.31781f, 23.3333f, 19.99971f);
        pathInstancePath2.cubicTo(23.3333f, 23.68161f, 20.3486f, 26.66631f, 16.6667f, 26.66631f);
        pathInstancePath2.cubicTo(12.9848f, 26.66631f, 10.0f, 23.68161f, 10.0f, 19.99971f);
        pathInstancePath2.cubicTo(10.0f, 16.31781f, 12.9848f, 13.33301f, 16.6667f, 13.33301f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(12.563f, 17.02741f);
        pathInstancePath2.cubicTo(11.9572f, 17.86231f, 11.6f, 18.88931f, 11.6f, 19.99971f);
        pathInstancePath2.cubicTo(11.6f, 22.79791f, 13.8684f, 25.06631f, 16.6667f, 25.06631f);
        pathInstancePath2.cubicTo(17.7771f, 25.06631f, 18.8041f, 24.70911f, 19.639f, 24.10331f);
        pathInstancePath2.lineTo(12.563f, 17.02741f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(13.6944f, 15.89601f);
        pathInstancePath2.lineTo(20.7703f, 22.97201f);
        pathInstancePath2.cubicTo(21.3761f, 22.13711f, 21.7333f, 21.11011f, 21.7333f, 19.99971f);
        pathInstancePath2.cubicTo(21.7333f, 17.20141f, 19.4649f, 14.93301f, 16.6667f, 14.93301f);
        pathInstancePath2.cubicTo(15.5563f, 14.93301f, 14.5293f, 15.29021f, 13.6944f, 15.89601f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
