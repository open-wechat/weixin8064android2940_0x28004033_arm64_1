package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_chats_on_profile extends c {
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
        pathInstancePath2.moveTo(20.5f, 3.0f);
        pathInstancePath2.cubicTo(21.328426f, 3.0f, 22.0f, 3.687391f, 22.0f, 4.535331f);
        pathInstancePath2.lineTo(22.0f, 16.817978f);
        pathInstancePath2.cubicTo(22.0f, 17.665916f, 21.328426f, 18.353308f, 20.5f, 18.353308f);
        pathInstancePath2.lineTo(11.0f, 18.353308f);
        pathInstancePath2.lineTo(8.707107f, 20.700209f);
        pathInstancePath2.cubicTo(8.316583f, 21.09993f, 7.6834173f, 21.09993f, 7.2928934f, 20.700209f);
        pathInstancePath2.cubicTo(7.1053567f, 20.508255f, 7.0f, 20.24791f, 7.0f, 19.976446f);
        pathInstancePath2.lineTo(7.0f, 18.353308f);
        pathInstancePath2.lineTo(3.5f, 18.353308f);
        pathInstancePath2.cubicTo(2.671573f, 18.353308f, 2.0f, 17.665916f, 2.0f, 16.817978f);
        pathInstancePath2.lineTo(2.0f, 4.535331f);
        pathInstancePath2.cubicTo(2.0f, 3.687391f, 2.671573f, 3.0f, 3.5f, 3.0f);
        pathInstancePath2.lineTo(20.5f, 3.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(20.5f, 4.228265f);
        pathInstancePath2.lineTo(3.5f, 4.228265f);
        pathInstancePath2.cubicTo(3.3343146f, 4.228265f, 3.2f, 4.3657427f, 3.2f, 4.535331f);
        pathInstancePath2.lineTo(3.2f, 16.817978f);
        pathInstancePath2.cubicTo(3.2f, 16.987566f, 3.3343146f, 17.125044f, 3.5f, 17.125044f);
        pathInstancePath2.lineTo(8.2f, 17.125044f);
        pathInstancePath2.lineTo(8.2f, 19.482231f);
        pathInstancePath2.lineTo(10.502944f, 17.125044f);
        pathInstancePath2.lineTo(20.5f, 17.125044f);
        pathInstancePath2.cubicTo(20.665686f, 17.125044f, 20.8f, 16.987566f, 20.8f, 16.817978f);
        pathInstancePath2.lineTo(20.8f, 4.535331f);
        pathInstancePath2.cubicTo(20.8f, 4.3657427f, 20.665686f, 4.228265f, 20.5f, 4.228265f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
