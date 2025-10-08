package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fav_addtab_disable extends c {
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
                canvas.saveLayerAlpha(null, 76, 31);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(1.2071068f, 11.207107f);
                pathInstancePath.cubicTo(0.8165825f, 10.816583f, 0.8165825f, 10.183417f, 1.2071068f, 9.792893f);
                pathInstancePath.lineTo(10.707107f, 0.29289323f);
                pathInstancePath.cubicTo(10.894643f, 0.10535684f, 11.148997f, 1.073389E-14f, 11.414213f, 1.0214052E-14f);
                pathInstancePath.lineTo(18.0f, 0.0f);
                pathInstancePath.cubicTo(18.552284f, -1.0145306E-16f, 19.0f, 0.44771525f, 19.0f, 1.0f);
                pathInstancePath.lineTo(19.0f, 7.5857863f);
                pathInstancePath.cubicTo(19.0f, 7.8510027f, 18.894644f, 8.105357f, 18.707108f, 8.292893f);
                pathInstancePath.lineTo(9.207107f, 17.792892f);
                pathInstancePath.cubicTo(8.816583f, 18.183418f, 8.183417f, 18.183418f, 7.7928934f, 17.792892f);
                pathInstancePath.lineTo(1.2071068f, 11.207107f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.8f, 7.5029435f);
                pathInstancePath.lineTo(17.8f, 1.2f);
                pathInstancePath.lineTo(11.497056f, 1.2f);
                pathInstancePath.lineTo(2.1970563f, 10.5f);
                pathInstancePath.lineTo(8.5f, 16.802944f);
                pathInstancePath.lineTo(17.8f, 7.5029435f);
                pathInstancePath.close();
                pathInstancePath.moveTo(14.0f, 6.5f);
                pathInstancePath.cubicTo(13.171573f, 6.5f, 12.5f, 5.8284273f, 12.5f, 5.0f);
                pathInstancePath.cubicTo(12.5f, 4.1715727f, 13.171573f, 3.5f, 14.0f, 3.5f);
                pathInstancePath.cubicTo(14.828427f, 3.5f, 15.5f, 4.1715727f, 15.5f, 5.0f);
                pathInstancePath.cubicTo(15.5f, 5.8284273f, 14.828427f, 6.5f, 14.0f, 6.5f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
