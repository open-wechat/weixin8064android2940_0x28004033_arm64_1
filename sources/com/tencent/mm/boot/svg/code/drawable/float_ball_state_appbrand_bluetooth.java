package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_state_appbrand_bluetooth extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16268960);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(8.889356f, 1.4676479f);
                pathInstancePath2.lineTo(12.712133f, 5.287867f);
                pathInstancePath2.cubicTo(13.005328f, 5.5804577f, 13.005487f, 6.0553317f, 12.712692f, 6.348323f);
                pathInstancePath2.cubicTo(12.712625f, 6.348391f, 12.712556f, 6.348459f, 12.712284f, 6.348323f);
                pathInstancePath2.lineTo(10.060529f, 8.99981f);
                pathInstancePath2.lineTo(10.060529f, 8.99981f);
                pathInstancePath2.lineTo(12.712316f, 11.651646f);
                pathInstancePath2.cubicTo(13.005169f, 11.944557f, 13.005177f, 12.419411f, 12.712333f, 12.712333f);
                pathInstancePath2.lineTo(8.889455f, 16.535522f);
                pathInstancePath2.cubicTo(8.743014f, 16.681974f, 8.505578f, 16.681984f, 8.359125f, 16.535543f);
                pathInstancePath2.cubicTo(8.288793f, 16.465216f, 8.249279f, 16.36983f, 8.249279f, 16.270367f);
                pathInstancePath2.lineTo(8.249279f, 10.811061f);
                pathInstancePath2.lineTo(8.249279f, 10.811061f);
                pathInstancePath2.lineTo(5.287689f, 13.772971f);
                pathInstancePath2.lineTo(4.2270293f, 12.712311f);
                pathInstancePath2.lineTo(7.9387794f, 8.99981f);
                pathInstancePath2.lineTo(4.2270293f, 5.287689f);
                pathInstancePath2.lineTo(5.287689f, 4.2270293f);
                pathInstancePath2.lineTo(8.249279f, 7.1885605f);
                pathInstancePath2.lineTo(8.249279f, 1.7329017f);
                pathInstancePath2.cubicTo(8.249279f, 1.5257949f, 8.417172f, 1.3579017f, 8.624279f, 1.3579017f);
                pathInstancePath2.cubicTo(8.723692f, 1.3579017f, 8.8190365f, 1.3973761f, 8.889356f, 1.4676479f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(9.749279f, 10.81031f);
                pathInstancePath2.lineTo(9.749279f, 13.554561f);
                pathInstancePath2.lineTo(11.121779f, 12.18206f);
                pathInstancePath2.lineTo(9.749279f, 10.81031f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(9.749279f, 4.4488106f);
                pathInstancePath2.lineTo(9.749279f, 7.1893106f);
                pathInstancePath2.lineTo(11.119529f, 5.819061f);
                pathInstancePath2.lineTo(9.749279f, 4.4488106f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
