package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import ev4.c;
import x61.r;

/* loaded from: classes12.dex */
public class sns_finder_live_item_bottom_bg extends c {
    private final int width = r.CTRL_INDEX;
    private final int height = 56;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return r.CTRL_INDEX;
        }
        if (i16 == 1) {
            return 56;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(169.0f, 0.0f);
            pathInstancePath.lineTo(169.0f, 56.0f);
            pathInstancePath.lineTo(0.0f, 56.0f);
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 105.5f, 8.42996E-7f, 105.5f, 56.0f, new int[]{0, TPMediaCodecProfileLevel.HEVCHighTierLevel62, 67108864, 167772160, 301989888, 469762048, 654311424, 855638016, 1073741824, 1275068416, 1476395008, 1660944384, 1828716544, 1962934272, 2063597568, 2113929216, Integer.MIN_VALUE}, new float[]{0.0f, 0.0625f, 0.125f, 0.1875f, 0.25f, 0.3125f, 0.375f, 0.4375f, 0.5f, 0.5625f, 0.625f, 0.6875f, 0.75f, 0.8125f, 0.875f, 0.9375f, 1.0f}, matrixInstanceMatrix, 0);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
