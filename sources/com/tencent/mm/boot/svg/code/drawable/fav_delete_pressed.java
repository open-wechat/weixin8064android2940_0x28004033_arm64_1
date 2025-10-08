package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fav_delete_pressed extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(15.411764f, 4.5000024f);
                pathInstancePath.lineTo(14.610739f, 18.117443f);
                pathInstancePath.cubicTo(14.548554f, 19.17457f, 13.673142f, 20.0f, 12.61419f, 20.0f);
                pathInstancePath.lineTo(5.3858104f, 20.0f);
                pathInstancePath.cubicTo(4.3268576f, 20.0f, 3.4514453f, 19.17457f, 3.3892615f, 18.117443f);
                pathInstancePath.lineTo(2.5882354f, 4.5000024f);
                pathInstancePath.lineTo(0.5f, 4.5000024f);
                pathInstancePath.lineTo(0.5f, 3.5f);
                pathInstancePath.cubicTo(0.5f, 3.2238576f, 0.72385764f, 3.0f, 1.0f, 3.0f);
                pathInstancePath.lineTo(17.0f, 3.0f);
                pathInstancePath.cubicTo(17.276142f, 3.0f, 17.5f, 3.2238576f, 17.5f, 3.5f);
                pathInstancePath.lineTo(17.5f, 4.5000024f);
                pathInstancePath.lineTo(15.411764f, 4.5000024f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.0f, 0.5000341f);
                pathInstancePath.lineTo(11.0f, 0.5000341f);
                pathInstancePath.cubicTo(11.276142f, 0.5000341f, 11.5f, 0.72389174f, 11.5f, 1.0000341f);
                pathInstancePath.lineTo(11.5f, 2.0f);
                pathInstancePath.lineTo(6.5f, 2.0f);
                pathInstancePath.lineTo(6.5f, 1.0000341f);
                pathInstancePath.cubicTo(6.5f, 0.72389174f, 6.7238574f, 0.5000341f, 7.0f, 0.5000341f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.0f, 6.9999814f);
                pathInstancePath.lineTo(6.5f, 15.999994f);
                pathInstancePath.lineTo(8.0f, 15.999994f);
                pathInstancePath.lineTo(7.6000004f, 6.9999814f);
                pathInstancePath.lineTo(6.0f, 6.9999814f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.5f, 6.9999814f);
                pathInstancePath.lineTo(10.0f, 15.999994f);
                pathInstancePath.lineTo(11.5f, 15.999994f);
                pathInstancePath.lineTo(12.0f, 6.9999814f);
                pathInstancePath.lineTo(10.5f, 6.9999814f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
