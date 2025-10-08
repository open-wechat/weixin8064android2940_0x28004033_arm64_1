package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_bellring_close extends c {
    private final int width = 24;
    private final int height = 25;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 24;
        }
        if (i16 == 1) {
            return 25;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(5.1867065f, 20.000029f);
        pathInstancePath.cubicTo(4.973726f, 20.000029f, 4.766308f, 19.932f, 4.5946674f, 19.8059f);
        pathInstancePath.cubicTo(4.1496005f, 19.478926f, 4.053867f, 18.853064f, 4.3808413f, 18.407995f);
        pathInstancePath.cubicTo(5.460271f, 16.93865f, 6.0f, 15.469325f, 6.0f, 14.0f);
        pathInstancePath.lineTo(6.0f, 10.0f);
        pathInstancePath.cubicTo(6.0f, 7.377336f, 7.682712f, 5.147691f, 10.027397f, 4.3318033f);
        pathInstancePath.cubicTo(10.0093775f, 4.2238827f, 10.0f, 4.1130366f, 10.0f, 4.0f);
        pathInstancePath.cubicTo(10.0f, 2.8954306f, 10.895431f, 2.0f, 12.0f, 2.0f);
        pathInstancePath.cubicTo(13.104569f, 2.0f, 14.0f, 2.8954306f, 14.0f, 4.0f);
        pathInstancePath.cubicTo(14.0f, 4.1130366f, 13.9906225f, 4.2238827f, 13.972603f, 4.3318033f);
        pathInstancePath.cubicTo(16.317287f, 5.147691f, 18.0f, 7.377336f, 18.0f, 10.0f);
        pathInstancePath.lineTo(18.0f, 14.0f);
        pathInstancePath.cubicTo(18.0f, 15.469309f, 18.539717f, 16.938618f, 19.619152f, 18.407927f);
        pathInstancePath.cubicTo(19.745256f, 18.579578f, 19.813261f, 18.787006f, 19.813261f, 19.0f);
        pathInstancePath.cubicTo(19.813261f, 19.5523f, 19.365532f, 20.000029f, 18.813232f, 20.000029f);
        pathInstancePath.lineTo(13.0f, 20.0f);
        pathInstancePath.lineTo(13.0f, 20.2f);
        pathInstancePath.cubicTo(13.0f, 20.752285f, 12.552284f, 21.2f, 12.0f, 21.2f);
        pathInstancePath.cubicTo(11.447716f, 21.2f, 11.0f, 20.752285f, 11.0f, 20.2f);
        pathInstancePath.lineTo(11.0f, 20.0f);
        pathInstancePath.lineTo(5.1867065f, 20.000029f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 3.2f);
        pathInstancePath.cubicTo(11.558172f, 3.2f, 11.2f, 3.5581722f, 11.2f, 4.0f);
        pathInstancePath.cubicTo(11.2f, 4.0457406f, 11.203718f, 4.0904965f, 11.211012f, 4.134177f);
        pathInstancePath.lineTo(11.377702f, 5.132509f);
        pathInstancePath.lineTo(10.42177f, 5.4651475f);
        pathInstancePath.cubicTo(8.508613f, 6.130875f, 7.2f, 7.9408607f, 7.2f, 10.0f);
        pathInstancePath.lineTo(7.2f, 14.0f);
        pathInstancePath.cubicTo(7.2f, 15.630327f, 6.6484923f, 17.235512f, 5.574221f, 18.800026f);
        pathInstancePath.lineTo(18.42583f, 18.800026f);
        pathInstancePath.cubicTo(17.351528f, 17.235563f, 16.8f, 15.630358f, 16.8f, 14.0f);
        pathInstancePath.lineTo(16.8f, 10.0f);
        pathInstancePath.cubicTo(16.8f, 7.9408607f, 15.491387f, 6.130875f, 13.57823f, 5.4651475f);
        pathInstancePath.lineTo(12.622298f, 5.132509f);
        pathInstancePath.lineTo(12.788988f, 4.134177f);
        pathInstancePath.cubicTo(12.796282f, 4.0904965f, 12.8f, 4.0457406f, 12.8f, 4.0f);
        pathInstancePath.cubicTo(12.8f, 3.5581722f, 12.441828f, 3.2f, 12.0f, 3.2f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
