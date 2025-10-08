package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class live_visitor_guide_mask_dark extends c {
    private final int width = 64;
    private final int height = 59;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 64;
        }
        if (i16 == 1) {
            return 59;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(64.0f, 0.0f);
            pathInstancePath.lineTo(64.0f, 59.0f);
            pathInstancePath.lineTo(0.0f, 59.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            Paint paintInstancePaint4 = c.instancePaint(looper);
            paintInstancePaint4.setFlags(385);
            paintInstancePaint4.setStyle(Paint.Style.FILL);
            Paint paintInstancePaint5 = c.instancePaint(looper);
            paintInstancePaint5.setFlags(385);
            paintInstancePaint5.setStyle(Paint.Style.STROKE);
            paintInstancePaint4.setColor(-16777216);
            paintInstancePaint5.setStrokeWidth(1.0f);
            paintInstancePaint5.setStrokeCap(Paint.Cap.BUTT);
            paintInstancePaint5.setStrokeJoin(Paint.Join.MITER);
            paintInstancePaint5.setStrokeMiter(4.0f);
            paintInstancePaint5.setPathEffect(null);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 64.0f, 0.0f, 0.0f, 0.0f, 59.0f, 0.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 0.5f, 0.07382151f, 0.5f, 0.6891221f, new int[]{640429100, -13882324, -13882324}, new float[]{0.0f, 1.0f, 1.0f}, matrixInstanceMatrix, 0);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
