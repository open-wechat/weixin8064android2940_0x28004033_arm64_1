package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class remittance_discount_favor extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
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
            canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(20.0f, 0.0f);
            pathInstancePath.lineTo(20.0f, 20.0f);
            pathInstancePath.lineTo(0.0f, 20.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.saveLayerAlpha(null, 0, 31);
            canvas.drawPath(pathInstancePath, c.instancePaint(paintInstancePaint4, looper));
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(18.6525f, 2.614375f);
            pathInstancePath2.cubicTo(18.588991f, 2.030811f, 18.127975f, 1.5700549f, 17.544374f, 1.506875f);
            pathInstancePath2.lineTo(10.770625f, 0.773125f);
            pathInstancePath2.cubicTo(10.394268f, 0.73253405f, 10.019754f, 0.86441797f, 9.751875f, 1.131875f);
            pathInstancePath2.lineTo(1.255625f, 9.62875f);
            pathInstancePath2.cubicTo(0.76764756f, 10.116875f, 0.76764756f, 10.908125f, 1.255625f, 11.39625f);
            pathInstancePath2.lineTo(8.76875f, 18.909374f);
            pathInstancePath2.cubicTo(9.256875f, 19.397352f, 10.048125f, 19.397352f, 10.53625f, 18.909374f);
            pathInstancePath2.lineTo(19.0325f, 10.413125f);
            pathInstancePath2.cubicTo(19.300373f, 10.14525f, 19.432314f, 9.770349f, 19.39125f, 9.39375f);
            pathInstancePath2.lineTo(18.6525f, 2.614375f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(9.6525f, 18.025625f);
            pathInstancePath2.lineTo(2.139375f, 10.5125f);
            pathInstancePath2.lineTo(10.635625f, 2.01625f);
            pathInstancePath2.lineTo(17.41f, 2.749375f);
            pathInstancePath2.lineTo(18.14875f, 9.529375f);
            pathInstancePath2.lineTo(9.6525f, 18.025625f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(13.864375f, 3.915625f);
            pathInstancePath2.cubicTo(12.656252f, 3.915625f, 11.676875f, 4.895002f, 11.676875f, 6.103125f);
            pathInstancePath2.cubicTo(11.676875f, 7.311248f, 12.656252f, 8.290625f, 13.864375f, 8.290625f);
            pathInstancePath2.cubicTo(15.072498f, 8.290625f, 16.051874f, 7.311248f, 16.051874f, 6.103125f);
            pathInstancePath2.cubicTo(16.051874f, 4.895002f, 15.072498f, 3.915625f, 13.864375f, 3.915625f);
            pathInstancePath2.lineTo(13.864375f, 3.915625f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(13.864375f, 7.040625f);
            pathInstancePath2.cubicTo(13.529326f, 7.0405135f, 13.2197895f, 6.8616643f, 13.0523615f, 6.5714483f);
            pathInstancePath2.cubicTo(12.884934f, 6.281232f, 12.885054f, 5.92374f, 13.052674f, 5.6336355f);
            pathInstancePath2.cubicTo(13.220295f, 5.343531f, 13.529952f, 5.1648884f, 13.865f, 5.165f);
            pathInstancePath2.cubicTo(14.382939f, 5.1651726f, 14.802672f, 5.5851855f, 14.8025f, 6.103125f);
            pathInstancePath2.cubicTo(14.802327f, 6.6210647f, 14.382315f, 7.0407977f, 13.864375f, 7.040625f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
