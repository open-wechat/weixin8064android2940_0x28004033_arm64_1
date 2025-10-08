package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.r0;

/* loaded from: classes12.dex */
public class sdk_oauth_avatar_add_bg extends c {
    private final int width = r0.CTRL_INDEX;
    private final int height = r0.CTRL_INDEX;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = r0.CTRL_INDEX;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-3684404);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 33.0f, 0.0f, 1.0f, 33.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(46.0f, 0.0f);
                pathInstancePath.lineTo(60.0f, 0.0f);
                pathInstancePath.lineTo(60.0f, 46.0f);
                pathInstancePath.lineTo(106.0f, 46.0f);
                pathInstancePath.lineTo(106.0f, 60.0f);
                pathInstancePath.lineTo(60.0f, 60.0f);
                pathInstancePath.lineTo(60.0f, 106.0f);
                pathInstancePath.lineTo(46.0f, 106.0f);
                pathInstancePath.lineTo(46.0f, 60.0f);
                pathInstancePath.lineTo(0.0f, 60.0f);
                pathInstancePath.lineTo(0.0f, 46.0f);
                pathInstancePath.lineTo(46.0f, 46.0f);
                pathInstancePath.lineTo(46.0f, 0.0f);
                pathInstancePath.lineTo(46.0f, 0.0f);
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
