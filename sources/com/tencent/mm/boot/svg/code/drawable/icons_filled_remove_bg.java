package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_remove_bg extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(4.8703823f, 23.2f);
        pathInstancePath.lineTo(1.8181819f, 23.2f);
        pathInstancePath.cubicTo(1.2558556f, 23.2f, 0.8f, 22.744144f, 0.8f, 22.181818f);
        pathInstancePath.lineTo(0.8f, 18.120138f);
        pathInstancePath.lineTo(2.3047714f, 18.120138f);
        pathInstancePath.lineTo(2.3047714f, 21.8f);
        pathInstancePath.lineTo(4.8703823f, 21.8f);
        pathInstancePath.lineTo(21.666151f, 21.784334f);
        pathInstancePath.lineTo(21.666151f, 18.11097f);
        pathInstancePath.lineTo(23.197655f, 18.11097f);
        pathInstancePath.lineTo(23.197655f, 22.181818f);
        pathInstancePath.cubicTo(23.197655f, 22.744144f, 22.741798f, 23.2f, 22.179474f, 23.2f);
        pathInstancePath.lineTo(4.8703823f, 23.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(1.8181819f, 0.8f);
        pathInstancePath.lineTo(5.916729f, 0.8f);
        pathInstancePath.lineTo(5.916729f, 2.347675f);
        pathInstancePath.lineTo(2.3225772f, 2.347675f);
        pathInstancePath.lineTo(2.3225772f, 5.883533f);
        pathInstancePath.lineTo(0.8f, 5.883533f);
        pathInstancePath.lineTo(0.8f, 1.8181819f);
        pathInstancePath.cubicTo(0.8f, 1.2558556f, 1.2558556f, 0.8f, 1.8181819f, 0.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(22.179474f, 0.8f);
        pathInstancePath.cubicTo(22.741798f, 0.8f, 23.197655f, 1.2558556f, 23.197655f, 1.8181819f);
        pathInstancePath.lineTo(23.197655f, 5.9032164f);
        pathInstancePath.lineTo(21.644531f, 5.9032164f);
        pathInstancePath.lineTo(21.644531f, 2.3631027f);
        pathInstancePath.lineTo(18.140741f, 2.3631027f);
        pathInstancePath.lineTo(18.140741f, 0.8f);
        pathInstancePath.lineTo(22.179474f, 0.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.945455f, 0.8f);
        pathInstancePath.lineTo(15.054545f, 0.8f);
        pathInstancePath.lineTo(15.054545f, 2.3272727f);
        pathInstancePath.lineTo(8.945455f, 2.3272727f);
        pathInstancePath.lineTo(8.945455f, 0.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(0.8f, 8.942418f);
        pathInstancePath.lineTo(2.3272727f, 8.942418f);
        pathInstancePath.lineTo(2.3272727f, 15.037204f);
        pathInstancePath.lineTo(0.8f, 15.037204f);
        pathInstancePath.lineTo(0.8f, 8.942418f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.672728f, 8.945455f);
        pathInstancePath.lineTo(23.2f, 8.945455f);
        pathInstancePath.lineTo(23.2f, 15.04024f);
        pathInstancePath.lineTo(21.672728f, 15.04024f);
        pathInstancePath.lineTo(21.672728f, 8.945455f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-100663296);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint7.setStrokeWidth(1.4f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(3.6129918f, 21.103752f);
        pathInstancePath2.lineTo(20.387997f, 21.103752f);
        pathInstancePath2.cubicTo(20.26201f, 20.916302f, 20.099764f, 20.75753f, 19.931206f, 20.675081f);
        pathInstancePath2.lineTo(14.370157f, 17.954939f);
        pathInstancePath2.cubicTo(13.151746f, 17.358963f, 12.857854f, 15.951832f, 13.730429f, 14.914611f);
        pathInstancePath2.lineTo(14.085618f, 14.4924f);
        pathInstancePath2.cubicTo(14.70045f, 13.761557f, 15.229825f, 12.311421f, 15.229825f, 11.35559f);
        pathInstancePath2.lineTo(15.229825f, 9.670945f);
        pathInstancePath2.cubicTo(15.229825f, 7.8818307f, 13.782598f, 6.43f, 12.0f, 6.43f);
        pathInstancePath2.cubicTo(10.219405f, 6.43f, 8.770175f, 7.8819757f, 8.770175f, 9.670327f);
        pathInstancePath2.lineTo(8.770175f, 11.354709f);
        pathInstancePath2.cubicTo(8.770175f, 12.312657f, 9.297517f, 13.757827f, 9.914351f, 14.490951f);
        pathInstancePath2.lineTo(10.269541f, 14.913103f);
        pathInstancePath2.cubicTo(11.143951f, 15.952363f, 10.846876f, 17.358044f, 9.629946f, 17.95354f);
        pathInstancePath2.lineTo(4.068897f, 20.67481f);
        pathInstancePath2.cubicTo(3.9011364f, 20.756903f, 3.739076f, 20.916063f, 3.6129918f, 21.103752f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.drawPath(pathInstancePath2, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
