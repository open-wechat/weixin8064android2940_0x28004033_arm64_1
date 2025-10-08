package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class media_player_btn_cur_status_off extends c {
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
                pathInstancePath.lineTo(32.0f, 0.0f);
                pathInstancePath.lineTo(32.0f, 32.0f);
                pathInstancePath.lineTo(0.0f, 32.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -1.8369701E-16f, -1.0f, 33.0f, 1.0f, -1.8369701E-16f, -1.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(17.83205f, 11.2480755f);
                pathInstancePath2.lineTo(23.963533f, 20.4453f);
                pathInstancePath2.cubicTo(24.269886f, 20.904829f, 24.145712f, 21.525698f, 23.686184f, 21.83205f);
                pathInstancePath2.cubicTo(23.521915f, 21.941563f, 23.328907f, 22.0f, 23.131483f, 22.0f);
                pathInstancePath2.lineTo(10.868517f, 22.0f);
                pathInstancePath2.cubicTo(10.316233f, 22.0f, 9.868517f, 21.552284f, 9.868517f, 21.0f);
                pathInstancePath2.cubicTo(9.868517f, 20.802574f, 9.926955f, 20.609568f, 10.036467f, 20.4453f);
                pathInstancePath2.lineTo(16.16795f, 11.2480755f);
                pathInstancePath2.cubicTo(16.474302f, 10.788547f, 17.095171f, 10.664372f, 17.5547f, 10.970725f);
                pathInstancePath2.cubicTo(17.664553f, 11.043961f, 17.758816f, 11.138224f, 17.83205f, 11.2480755f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
