package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class flip_camera_icon_nor extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 7.0f, 0.0f, 1.0f, 10.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-1);
        paintInstancePaint4.setStrokeWidth(1.2f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.6f, 5.1f);
        pathInstancePath.lineTo(0.6f, 18.9f);
        pathInstancePath.cubicTo(0.6f, 19.452284f, 1.0477153f, 19.9f, 1.6f, 19.9f);
        pathInstancePath.lineTo(24.4f, 19.9f);
        pathInstancePath.cubicTo(24.952284f, 19.9f, 25.4f, 19.452284f, 25.4f, 18.9f);
        pathInstancePath.lineTo(25.4f, 5.1f);
        pathInstancePath.cubicTo(25.4f, 4.547715f, 24.952284f, 4.1f, 24.4f, 4.1f);
        pathInstancePath.lineTo(19.191229f, 4.1f);
        pathInstancePath.lineTo(16.751053f, 0.68375236f);
        pathInstancePath.cubicTo(16.71351f, 0.63119316f, 16.652895f, 0.6f, 16.588306f, 0.6f);
        pathInstancePath.lineTo(9.411695f, 0.6f);
        pathInstancePath.cubicTo(9.347104f, 0.6f, 9.2864895f, 0.63119316f, 9.248947f, 0.68375236f);
        pathInstancePath.lineTo(6.8087707f, 4.1f);
        pathInstancePath.lineTo(1.6f, 4.1f);
        pathInstancePath.cubicTo(1.0477153f, 4.1f, 0.6f, 4.547715f, 0.6f, 5.1f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(2.0f, 0.5f);
        pathInstancePath2.lineTo(5.5f, 0.5f);
        pathInstancePath2.lineTo(5.5f, 2.0f);
        pathInstancePath2.lineTo(2.0f, 2.0f);
        pathInstancePath2.lineTo(2.0f, 0.5f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(7.0f, 11.0f);
        pathInstancePath3.lineTo(5.0f, 11.0f);
        pathInstancePath3.lineTo(7.75f, 8.25f);
        pathInstancePath3.lineTo(10.5f, 11.0f);
        pathInstancePath3.lineTo(8.5f, 11.0f);
        pathInstancePath3.cubicTo(8.5f, 13.485281f, 10.514719f, 15.5f, 13.0f, 15.5f);
        pathInstancePath3.cubicTo(14.264459f, 15.5f, 15.407109f, 14.978478f, 16.224586f, 14.1388f);
        pathInstancePath3.lineTo(17.285318f, 15.199532f);
        pathInstancePath3.cubicTo(16.196331f, 16.310623f, 14.678672f, 17.0f, 13.0f, 17.0f);
        pathInstancePath3.cubicTo(9.686292f, 17.0f, 7.0f, 14.313708f, 7.0f, 11.0f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(19.0f, 11.0f);
        pathInstancePath3.lineTo(21.0f, 11.0f);
        pathInstancePath3.lineTo(18.25f, 13.75f);
        pathInstancePath3.lineTo(15.5f, 11.0f);
        pathInstancePath3.lineTo(17.5f, 11.0f);
        pathInstancePath3.cubicTo(17.5f, 8.514719f, 15.485281f, 6.5f, 13.0f, 6.5f);
        pathInstancePath3.cubicTo(11.735541f, 6.5f, 10.592891f, 7.021522f, 9.7754135f, 7.8612f);
        pathInstancePath3.lineTo(8.714682f, 6.800468f);
        pathInstancePath3.cubicTo(9.803668f, 5.6893764f, 11.321328f, 5.0f, 13.0f, 5.0f);
        pathInstancePath3.cubicTo(16.31371f, 5.0f, 19.0f, 7.6862917f, 19.0f, 11.0f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
