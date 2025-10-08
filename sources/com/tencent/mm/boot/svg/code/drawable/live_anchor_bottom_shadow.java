package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import ev4.c;

/* loaded from: classes12.dex */
public class live_anchor_bottom_shadow extends c {
    private final int width = 414;
    private final int height = 490;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 414;
        }
        if (i16 == 1) {
            return 490;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(looper);
        paintInstancePaint3.setFlags(385);
        paintInstancePaint3.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.STROKE);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(1.0f);
        paintInstancePaint4.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint4.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint4.setStrokeMiter(4.0f);
        paintInstancePaint4.setPathEffect(null);
        Path pathInstancePath = c.instancePath(looper);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-1);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(414.0f, 0.0f);
        pathInstancePath2.lineTo(414.0f, 490.0f);
        pathInstancePath2.lineTo(0.0f, 490.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.addPath(pathInstancePath, matrixInstanceMatrix, pathInstancePath2, true);
        canvas.clipPath(pathInstancePath);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(0.0f, 0.0f);
        pathInstancePath3.lineTo(414.0f, 0.0f);
        pathInstancePath3.lineTo(414.0f, 490.0f);
        pathInstancePath3.lineTo(0.0f, 490.0f);
        pathInstancePath3.lineTo(0.0f, 0.0f);
        pathInstancePath3.close();
        Paint paintInstancePaint7 = c.instancePaint(looper);
        paintInstancePaint7.setFlags(385);
        paintInstancePaint7.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint8 = c.instancePaint(looper);
        paintInstancePaint8.setFlags(385);
        paintInstancePaint8.setStyle(Paint.Style.STROKE);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint8.setStrokeWidth(1.0f);
        paintInstancePaint8.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint8.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint8.setStrokeMiter(4.0f);
        paintInstancePaint8.setPathEffect(null);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint6, 7.17385f, 16.9816f, 7.17385f, 490.0f, new int[]{TPMediaCodecProfileLevel.HEVCHighTierLevel62, Integer.MIN_VALUE}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
