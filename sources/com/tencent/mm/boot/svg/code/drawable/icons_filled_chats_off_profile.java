package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_chats_off_profile extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -0.2f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.restore();
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(17.0f, 11.0f);
        pathInstancePath2.cubicTo(19.761423f, 11.0f, 22.0f, 13.238576f, 22.0f, 16.0f);
        pathInstancePath2.cubicTo(22.0f, 18.761423f, 19.761423f, 21.0f, 17.0f, 21.0f);
        pathInstancePath2.cubicTo(14.238576f, 21.0f, 12.0f, 18.761423f, 12.0f, 16.0f);
        pathInstancePath2.cubicTo(12.0f, 13.238576f, 14.238576f, 11.0f, 17.0f, 11.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(20.5f, 3.0f);
        pathInstancePath2.cubicTo(21.328426f, 3.0f, 22.0f, 3.671573f, 22.0f, 4.5f);
        pathInstancePath2.lineTo(22.000792f, 12.334314f);
        pathInstancePath2.cubicTo(21.65948f, 11.869475f, 21.254915f, 11.453972f, 20.799784f, 11.100487f);
        pathInstancePath2.lineTo(20.8f, 4.5f);
        pathInstancePath2.cubicTo(20.8f, 4.3343143f, 20.665686f, 4.2f, 20.5f, 4.2f);
        pathInstancePath2.lineTo(3.5f, 4.2f);
        pathInstancePath2.cubicTo(3.3343146f, 4.2f, 3.2f, 4.3343143f, 3.2f, 4.5f);
        pathInstancePath2.lineTo(3.2f, 16.5f);
        pathInstancePath2.cubicTo(3.2f, 16.665686f, 3.3343146f, 16.8f, 3.5f, 16.8f);
        pathInstancePath2.lineTo(8.2f, 16.8f);
        pathInstancePath2.lineTo(8.2f, 19.102943f);
        pathInstancePath2.lineTo(10.502944f, 16.8f);
        pathInstancePath2.lineTo(10.851224f, 16.80068f);
        pathInstancePath2.cubicTo(10.904639f, 17.21495f, 10.998943f, 17.61641f, 11.129957f, 18.00088f);
        pathInstancePath2.lineTo(11.0f, 18.0f);
        pathInstancePath2.lineTo(8.707107f, 20.292892f);
        pathInstancePath2.cubicTo(8.316583f, 20.683418f, 7.6834173f, 20.683418f, 7.2928934f, 20.292892f);
        pathInstancePath2.cubicTo(7.1053567f, 20.105356f, 7.0f, 19.851004f, 7.0f, 19.585787f);
        pathInstancePath2.lineTo(7.0f, 18.0f);
        pathInstancePath2.lineTo(3.5f, 18.0f);
        pathInstancePath2.cubicTo(2.671573f, 18.0f, 2.0f, 17.328426f, 2.0f, 16.5f);
        pathInstancePath2.lineTo(2.0f, 4.5f);
        pathInstancePath2.cubicTo(2.0f, 3.671573f, 2.671573f, 3.0f, 3.5f, 3.0f);
        pathInstancePath2.lineTo(20.5f, 3.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(13.9221945f, 13.770833f);
        pathInstancePath2.cubicTo(13.467889f, 14.397004f, 13.2f, 15.167217f, 13.2f, 16.0f);
        pathInstancePath2.cubicTo(13.2f, 18.098682f, 14.901318f, 19.8f, 17.0f, 19.8f);
        pathInstancePath2.cubicTo(17.832783f, 19.8f, 18.602997f, 19.53211f, 19.229166f, 19.077806f);
        pathInstancePath2.lineTo(13.9221945f, 13.770833f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(17.0f, 12.2f);
        pathInstancePath2.cubicTo(16.167217f, 12.2f, 15.397004f, 12.467889f, 14.770833f, 12.9221945f);
        pathInstancePath2.lineTo(20.077806f, 18.229166f);
        pathInstancePath2.cubicTo(20.53211f, 17.602997f, 20.8f, 16.832783f, 20.8f, 16.0f);
        pathInstancePath2.cubicTo(20.8f, 13.901318f, 19.098682f, 12.2f, 17.0f, 12.2f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
