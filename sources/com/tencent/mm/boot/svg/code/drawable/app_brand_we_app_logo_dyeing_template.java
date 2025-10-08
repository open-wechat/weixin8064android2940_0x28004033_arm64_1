package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_we_app_logo_dyeing_template extends c {
    private final int width = 44;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 44;
        }
        if (i16 == 1) {
            return 40;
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
            paintInstancePaint3.setColor(-9074981);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -298.0f, 0.0f, 1.0f, -661.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(322.0f, 663.0f);
            pathInstancePath.cubicTo(320.0f, 664.0f, 316.5f, 668.1991f, 317.0f, 672.0f);
            pathInstancePath.lineTo(317.0f, 689.0f);
            pathInstancePath.cubicTo(316.5f, 691.797f, 313.4775f, 695.2222f, 310.0f, 695.0f);
            pathInstancePath.cubicTo(306.02176f, 695.2222f, 303.0f, 691.797f, 303.0f, 689.0f);
            pathInstancePath.cubicTo(303.0f, 686.67645f, 305.0f, 683.0f, 307.0f, 683.0f);
            pathInstancePath.cubicTo(309.0f, 683.0f, 311.0f, 681.0f, 310.0f, 679.0f);
            pathInstancePath.cubicTo(309.0f, 677.0f, 306.0f, 677.87036f, 305.0f, 678.0f);
            pathInstancePath.cubicTo(304.0f, 678.12964f, 300.0f, 681.0f, 299.0f, 683.0f);
            pathInstancePath.cubicTo(298.0f, 685.0f, 298.0f, 686.8411f, 298.0f, 689.0f);
            pathInstancePath.cubicTo(298.0f, 694.9784f, 302.7195f, 701.0f, 310.0f, 701.0f);
            pathInstancePath.cubicTo(312.23026f, 701.0f, 315.0f, 700.0f, 317.0f, 699.0f);
            pathInstancePath.cubicTo(319.0f, 698.0f, 322.5f, 692.8009f, 322.0f, 689.0f);
            pathInstancePath.lineTo(322.0f, 672.0f);
            pathInstancePath.cubicTo(322.5f, 669.203f, 325.52176f, 666.7778f, 329.0f, 667.0f);
            pathInstancePath.cubicTo(332.9775f, 666.7778f, 337.0f, 669.203f, 337.0f, 672.0f);
            pathInstancePath.cubicTo(337.0f, 674.41455f, 335.0f, 677.0f, 332.0f, 678.0f);
            pathInstancePath.cubicTo(329.0f, 679.0f, 328.0f, 680.0f, 329.0f, 682.0f);
            pathInstancePath.cubicTo(330.0f, 684.0f, 333.0f, 683.0f, 334.0f, 683.0f);
            pathInstancePath.cubicTo(335.0f, 683.0f, 339.0f, 680.0f, 340.0f, 678.0f);
            pathInstancePath.cubicTo(341.0f, 676.0f, 342.0f, 674.1589f, 342.0f, 672.0f);
            pathInstancePath.cubicTo(342.0f, 666.0216f, 336.2805f, 661.0f, 329.0f, 661.0f);
            pathInstancePath.cubicTo(326.76974f, 661.0f, 324.0f, 662.0f, 322.0f, 663.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
